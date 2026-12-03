package cl.duoc.llanquihuetour.model;

public class RutaGastronomica extends ServicioTuristico {

    private int numeroParadas;

    public RutaGastronomica(String nombre, int duracionHoras, int numeroParadas) {
        super(nombre, duracionHoras);
        this.numeroParadas = numeroParadas;
    }

    public int getNumeroParadas() {
        return numeroParadas;
    }

    @Override
    public String toString() {
        return "Ruta Gastronómica -> " + super.toString() + " | Paradas: " + numeroParadas;
    }
}
