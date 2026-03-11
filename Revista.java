public class Revista extends MaterialBibliografico {

    private String periodicidad;
    private int numeroEdicion;

    public Revista(String titulo, int anioPublicacion, String periodicidad, int numeroEdicion) {
        super(titulo, anioPublicacion);
        this.periodicidad = periodicidad;
        this.numeroEdicion = numeroEdicion;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        if (periodicidad != null && !periodicidad.isEmpty()) {
            this.periodicidad = periodicidad;
        }
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        if (numeroEdicion > 0) {
            this.numeroEdicion = numeroEdicion;
        }
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        if (diasRetraso <= 0) {
            return 0;
        }
        return diasRetraso * 3000;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo: Revista");
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Periodicidad: " + periodicidad);
        System.out.println("Numero de edicion: " + numeroEdicion);
    }
}
