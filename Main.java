import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<MaterialBibliografico> materiales = new ArrayList<>();

        int opcion;

        do {

            System.out.println("\n=== BIBLIOTECA - MENU PRINCIPAL ===");
            System.out.println("1. Agregar material");
            System.out.println("2. Listar materiales");
            System.out.println("3. Simular prestamo (mostrar multa por retraso)");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("\nTipo de material:");
                    System.out.println("1. Libro");
                    System.out.println("2. Revista");
                    System.out.println("3. Pelicula");
                    System.out.print("Seleccione: ");

                    int tipo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Titulo: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Año de publicacion: ");
                    int anio = scanner.nextInt();
                    scanner.nextLine();

                    if (tipo == 1) {

                        System.out.print("Autor: ");
                        String autor = scanner.nextLine();

                        System.out.print("Numero de paginas: ");
                        int paginas = scanner.nextInt();

                        materiales.add(new Libro(titulo, anio, paginas, autor));

                    } else if (tipo == 2) {

                        System.out.print("Periodicidad: ");
                        String periodicidad = scanner.nextLine();

                        System.out.print("Numero de edicion: ");
                        int edicion = scanner.nextInt();

                        materiales.add(new Revista(titulo, anio, periodicidad, edicion));

                    } else if (tipo == 3) {

                        System.out.print("Director: ");
                        String director = scanner.nextLine();

                        System.out.print("Duracion en minutos: ");
                        int duracion = scanner.nextInt();

                        materiales.add(new Pelicula(titulo, anio, duracion, director));
                    }

                    System.out.println("Material agregado correctamente.");
                    break;

                case 2:

                    System.out.println("\n=== LISTA DE MATERIALES ===");

                    if (materiales.isEmpty()) {
                        System.out.println("No hay materiales registrados.");
                    } else {

                        for (MaterialBibliografico m : materiales) {
                            m.mostrarInformacion();
                            System.out.println("----------------------");
                        }
                    }

                    break;

                case 3:

                    if (materiales.isEmpty()) {
                        System.out.println("No hay materiales para prestar.");
                        break;
                    }

                    System.out.println("\nSeleccione material:");

                    for (int i = 0; i < materiales.size(); i++) {
                        System.out.println(i + " - " + materiales.get(i).getTitulo());
                    }

                    int indice = scanner.nextInt();

                    System.out.print("Dias de retraso: ");
                    int dias = scanner.nextInt();

                    double multa = materiales.get(indice).calcularMulta(dias);

                    System.out.println("Multa a pagar: $" + multa);

                    break;

                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida.");

            }

        } while (opcion != 4);

        scanner.close();
    }
}

