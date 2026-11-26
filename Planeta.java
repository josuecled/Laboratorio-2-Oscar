/** Sus valores se validan al construirlo; la nave reemplaza el objeto al modificarlo. */
public class Planeta {
    private final String codigo;
    private final String nombre;
    private final double distancia;
    private final double temperatura;
    private final double habitabilidad;

    public Planeta(String codigo, String nombre, double distancia,
                   double temperatura, double habitabilidad) {
        if (codigo == null || codigo.trim().isEmpty()
                || nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo y el nombre del planeta son obligatorios.");
        }
        if (!Double.isFinite(distancia) || distancia <= 0) {
            throw new IllegalArgumentException("La distancia debe ser mayor que 0 y finita.");
        }
        if (!Double.isFinite(temperatura)) {
            throw new IllegalArgumentException("La temperatura debe ser finita.");
        }
        if (!Double.isFinite(habitabilidad) || habitabilidad < 0 || habitabilidad > 100) {
            throw new IllegalArgumentException("La habitabilidad debe estar entre 0 y 100.");
        }
        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.distancia = distancia;
        this.temperatura = temperatura;
        this.habitabilidad = habitabilidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getHabitabilidad() {
        return habitabilidad;
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo + " | Nombre: " + nombre + " | Distancia: " + distancia
                + " | Temperatura: " + temperatura + " | Habitabilidad: " + habitabilidad;
    }
}
