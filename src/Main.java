import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner Leer = new Scanner(System.in);
        ArrayList<Libros> libros = new ArrayList<>();
        int opcion = 0;


        do {
            System.out.println("\n\n *** MENU DE LIBROS ***\n");
            System.out.println("1. Agregar un libro");
            System.out.println("2. Mostrar todos los libros");
            System.out.println("3. Calcular informacion de los libros");
            System.out.println("4. Consultar información de un libro");
            System.out.println("5. Salir");
            System.out.print("Ingrese una opción: ");
            
            try {
                opcion = Leer.nextInt();
                Leer.nextLine(); // Limpiar el buffer del scanner

                switch (opcion) {
                    case 1:
                        System.out.println("Agregando un libro...");
                        System.out.print("Ingrese el ISBN : ");
                        String ISBN = Leer.nextLine();
                        System.out.print("Ingrese el título: ");
                        String titulo = Leer.nextLine();
                        System.out.print("Ingrese el autor: ");
                        String autor = Leer.nextLine();
                        System.out.print("Ingrese la editorial: ");
                        String editorial = Leer.nextLine();
                        System.out.print("Ingrese el año de publicación: ");
                        int anioPublicacion = Leer.nextInt();
                        System.out.print("Ingrese el precio del libro: ");
                        int precio = Leer.nextInt();
                        libros.add(new Libros(ISBN, titulo, autor, editorial, anioPublicacion, precio));
                        break;
                    case 2:
                        if(libros.isEmpty()) {
                            System.out.println("No hay libros registrados.");
                        } else {
                            for(int i = 0; i < libros.size(); i++) {
                                System.out.println(libros.get(i));

                            }
                        }

                        break;
                    case 3:
                        int opcion2 = 0;
                    
                        // Código para calcular información de los libros   
                        // Menu interno para calcular información de los libros
                        do {
                         System.out.println("\n *** CALCULAR INFORMACIÓN DE LOS LIBROS ***\n");
                         System.out.println("\n Ingrese una de las siguientes opciones:\n");
                         System.out.println("1. Calcular el precio promedio de los libros");
                         System.out.println("2. Calcular el libro más barato");
                         System.out.println("3. Calcular el libro más caro");
                         System.out.println("4. Volver al menú principal");
                         System.out.print("Ingrese una opción: ");

                         try {
                            opcion2 = Leer.nextInt();
                            Leer.nextLine(); // Limpiar el buffer del scanner

                            switch (opcion2) {
                                case 1:
                                    // Código para calcular el precio promedio de los libros
                                     if(libros.isEmpty()) {
                                        System.out.println("No hay libros registrados para calcular el precio promedio.");
                                    } else {
                                        int sumaPrecios = 0;
                                        for(Libros libro : libros) {
                                            sumaPrecios += libro.getPrecio();
                                        }
                                        double precioPromedio = (double) sumaPrecios / libros.size();
                                        System.out.printf("El precio promedio de los libros es: $%.2f%n", precioPromedio);
                                    }

                                    break;
                                case 2:
                                    // Código para calcular el libro más barato
                                        if(libros.isEmpty()) {
                                            System.out.println("No hay libros registrados para calcular el libro más barato.");
                                        } else {
                                            Libros libromasbarato = Collections.min(libros, (libro1, libro2) -> Integer.compare(libro1.getPrecio(), libro2.getPrecio()));
                                            System.out.printf("El libro más barato es:\n" + libromasbarato);
                                        }
                                    break;
                                case 3:
                                    // Código para calcular el libro más caro
                                    if(libros.isEmpty()) {
                                        System.out.println("No hay libros registrados para calcular el libro más caro.");
                                    } else {
                                        Libros libromascaro = Collections.max(libros, (libro1, libro2) -> Integer.compare(libro1.getPrecio(), libro2.getPrecio()));
                                        System.out.printf("El libro más caro es:\n" + libromascaro);
                                    }
                                        break;
                                case 4:
                                    System.out.println("Volviendo al menú principal...");
                                    break;
                                    default:
                                        System.out.println("Opción inválida. Por favor, ingrese un número del 1 al 4.");
                                }

                            } catch (Exception e) {
                            System.out.println("Error: Entrada no válida. Por favor, ingrese un número del 1 al 4.");
                            Leer.nextLine(); // Limpiar el buffer del scanner
                            }
                        } while (opcion2 != 4);

                        break;
                    case 4:
                        // Código para consultar información de un libro
                        if (libros.isEmpty()) {
                            System.out.println("No hay libros registrados para consultar.");
                        } else {
                            System.out.print("Ingrese el ISBN del libro que desea consultar: ");
                            String isbnConsulta = Leer.nextLine();
                            boolean libroEncontrado = false;
                            for(Libros libro : libros) {
                                if(libro.getISBN().equals(isbnConsulta)) {
                                    System.out.println("Información del libro:\n" + libro);
                                    libroEncontrado = true;
                                    break;
                                }
                            }
                            if(!libroEncontrado) {
                                System.out.println("No se encontró un libro con el ISBN proporcionado.");
                            }
                        }
                        break;
                    case 5:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción inválida. Por favor, ingrese un número del 1 al 5.");
                        
                }
            }


            catch (Exception e) {
                System.out.println("Error: Entrada no válida. Por favor, ingrese un número del 1 al 5.");
                Leer.nextLine(); // Limpiar el buffer del scanner
            }
        } while (opcion !=5);
        
        Leer.close();
    }
}
