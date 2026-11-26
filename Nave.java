import java.util.ArrayList;
import java.util.Locale;

/** Administra los cinco espacios fisicos y los planetas de una mision. */
public class Nave {
    private final String nombre;
    private final String codigo;
    private final String comandante;
    private final Modulo[] modulos;
    private final ArrayList<Planeta> planetas;

    public Nave(String nombre, String codigo, String comandante) {
        if (nombre == null || nombre.trim().isEmpty()
                || codigo == null || codigo.trim().isEmpty()
                || comandante == null || comandante.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre, codigo y comandante son obligatorios.");
        }
        this.nombre = nombre.trim();
        this.codigo = codigo.trim();
        this.comandante = comandante.trim();
        this.modulos = new Modulo[5];
        this.planetas = new ArrayList<Planeta>();
    }

    public void instalarModulo(int posicion, Modulo modulo) {
        validarPosicion(posicion);
        if (modulos[posicion] != null) {
            throw new IllegalStateException("La posicion " + posicion + " ya esta ocupada.");
        }
        if (modulo == null) {
            throw new IllegalArgumentException("El modulo no puede ser null.");
        }
        modulos[posicion] = modulo;
    }

    public String consultarModulos() {
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < modulos.length; i++) {
            if (modulos[i] != null) {
                resultado.append("Posicion ").append(i).append(": ")
                        .append(modulos[i]).append(System.lineSeparator());
            }
        }
        return resultado.length() == 0 ? "No hay modulos instalados." : resultado.toString();
    }

    public Modulo consultarModulo(int posicion) {
        validarPosicion(posicion);
        if (modulos[posicion] == null) {
            throw new IllegalStateException("La posicion " + posicion + " esta vacia.");
        }
        return modulos[posicion];
    }

    public void modificarModulo(int posicion, double consumoEnergia, String estado) {
        consultarModulo(posicion).actualizar(consumoEnergia, estado);
    }

    public void retirarModulo(int posicion) {
        consultarModulo(posicion);
        modulos[posicion] = null;
    }

    public void registrarPlaneta(Planeta planeta) {
        if (planeta == null) {
            throw new IllegalArgumentException("El planeta no puede ser null.");
        }
        if (buscarIndicePlaneta(planeta.getCodigo()) != -1) {
            throw new IllegalArgumentException("Ya existe un planeta con ese codigo.");
        }
        planetas.add(planeta);
    }

    public String consultarPlanetas() {
        if (planetas.isEmpty()) {
            return "No hay planetas registrados.";
        }
        StringBuilder resultado = new StringBuilder();
        for (Planeta planeta : planetas) {
            resultado.append(planeta).append(System.lineSeparator());
        }
        return resultado.toString();
    }

    public Planeta buscarPlaneta(String codigo) {
        int indice = buscarIndicePlaneta(codigo);
        return indice == -1 ? null : planetas.get(indice);
    }

    /** Reemplaza solo despues de validar el objeto y la unicidad de su codigo. */
    public void modificarPlaneta(String codigoActual, Planeta nuevo) {
        int indice = buscarIndicePlaneta(codigoActual);
        if (indice == -1) {
            throw new IllegalArgumentException("No existe un planeta con el codigo indicado.");
        }
        if (nuevo == null) {
            throw new IllegalArgumentException("El nuevo planeta no puede ser null.");
        }
        int repetido = buscarIndicePlaneta(nuevo.getCodigo());
        if (repetido != -1 && repetido != indice) {
            throw new IllegalArgumentException("El nuevo codigo pertenece a otro planeta.");
        }
        planetas.set(indice, nuevo);
    }

    public void eliminarPlaneta(String codigo) {
        int indice = buscarIndicePlaneta(codigo);
        if (indice == -1) {
            throw new IllegalArgumentException("No existe un planeta con el codigo indicado.");
        }
        planetas.remove(indice);
    }

    public String generarReporte() {
        int instalados = 0;
        Modulo mayorConsumo = null;
        for (Modulo modulo : modulos) {
            if (modulo != null) {
                instalados++;
                if (mayorConsumo == null
                        || modulo.getConsumoEnergia() > mayorConsumo.getConsumoEnergia()) {
                    mayorConsumo = modulo;
                }
            }
        }

        String salto = System.lineSeparator();
        StringBuilder reporte = new StringBuilder("REPORTE DE MISION").append(salto);
        reporte.append("Nave: ").append(nombre).append(" | Codigo: ").append(codigo)
                .append(" | Comandante: ").append(comandante).append(salto);
        reporte.append("Modulos instalados: ").append(instalados).append(salto);
        reporte.append("Espacios disponibles: ").append(modulos.length - instalados).append(salto);
        reporte.append("Modulo con mayor consumo: ")
                .append(mayorConsumo == null ? "No hay modulos instalados." : mayorConsumo)
                .append(salto);
        reporte.append("Planetas descubiertos: ").append(planetas.size()).append(salto);

        if (planetas.isEmpty()) {
            reporte.append("Mayor habitabilidad: No hay planetas registrados.").append(salto);
            reporte.append("Menor habitabilidad: No hay planetas registrados.").append(salto);
            reporte.append("Promedio de habitabilidad: No disponible.");
        } else {
            Planeta mayor = planetas.get(0);
            Planeta menor = planetas.get(0);
            double suma = 0;
            for (Planeta planeta : planetas) {
                suma += planeta.getHabitabilidad();
                if (planeta.getHabitabilidad() > mayor.getHabitabilidad()) {
                    mayor = planeta;
                }
                if (planeta.getHabitabilidad() < menor.getHabitabilidad()) {
                    menor = planeta;
                }
            }
            reporte.append("Planeta con mayor habitabilidad: ").append(mayor).append(salto);
            reporte.append("Planeta con menor habitabilidad: ").append(menor).append(salto);
            reporte.append("Promedio de habitabilidad: ")
                    .append(String.format(Locale.US, "%.2f", suma / planetas.size()));
        }
        return reporte.toString();
    }

    private void validarPosicion(int posicion) {
        if (posicion < 0 || posicion >= modulos.length) {
            throw new IndexOutOfBoundsException("La posicion debe estar entre 0 y 4.");
        }
    }

    private int buscarIndicePlaneta(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo del planeta es obligatorio.");
        }
        for (int i = 0; i < planetas.size(); i++) {
            if (planetas.get(i).getCodigo().equalsIgnoreCase(codigo.trim())) {
                return i;
            }
        }
        return -1;
    }
}
