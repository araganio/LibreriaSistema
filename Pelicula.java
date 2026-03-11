public class Pelicula extends MaterialBibliografico {

    private int duracion;
    private String director;

    public Pelicula(String titulo, int anioPublicacion, int duracion, String director) {
        super(titulo, anioPublicacion);
        this.duracion = duracion;
        this.director = director;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        if (duracion > 0) {
            this.duracion = duracion;
        }
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        if (director != null && !director.isEmpty()) {
            this.director = director;
        }
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        if (diasRetraso <= 0) {
            return 0;
        }
        return diasRetraso * 10000;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo: Pelicula");
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Director: " + director);
        System.out.println("Duracion: " + duracion + " minutos");
    }
}
