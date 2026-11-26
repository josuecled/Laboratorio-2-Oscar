/** Representa un modulo que puede instalarse en la nave. */
public class Modulo {
    private final String codigo;
    private final String nombre;
    private final String tipo;
    private double consumoEnergia;
    private String estado;

    public Modulo(String codigo, String nombre, String tipo,
                  double consumoEnergia, String estado) {
        if (codigo == null || codigo.trim().isEmpty()
                || nombre == null || nombre.trim().isEmpty()
                || tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("Codigo, nombre y tipo son obligatorios.");
        }
        if (!Double.isFinite(consumoEnergia) || consumoEnergia <= 0) {
            throw new IllegalArgumentException("El consumo de energia debe ser mayor que 0 y finito.");
        }
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("El estado es obligatorio.");
        }
        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.tipo = tipo.trim();
        this.consumoEnergia = consumoEnergia;
        this.estado = estado.trim();
    }

    public double getConsumoEnergia() {
        return consumoEnergia;
    }

    /** Valida todos los valores antes de modificar el modulo. */
    public void actualizar(double consumoEnergia, String estado) {
        if (!Double.isFinite(consumoEnergia) || consumoEnergia <= 0) {
            throw new IllegalArgumentException("El consumo de energia debe ser mayor que 0 y finito.");
        }
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("El estado es obligatorio.");
        }
        this.consumoEnergia = consumoEnergia;
        this.estado = estado.trim();
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo + " | Nombre: " + nombre + " | Tipo: " + tipo
                + " | Consumo de energia: " + consumoEnergia + " | Estado: " + estado;
    }
}
