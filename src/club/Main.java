package club;

import java.util.ArrayList;
import java.util.Scanner;
import club.Socio.Tipo;


// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int op;
        Club c = new Club();



        do{
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio");
            System.out.println("5. Aumentar fondos de la cuenta de un socio");
            System.out.println("6. Eliminar socio.");
            System.out.println("7. Salir");
            op = pedirOpcionEnRango(sc, "Ingrese una opcion: ", 1, 6);
            switch (op){
                case 1:{



                    String cedula = pedirSoloEnterosPositivos(sc, "Ingrese la cédula del nuevo socio: ");
                    String nombre = pedirSoloLetras(sc, "Ingrese el nombre del nuevo socio: ");
                    int t = pedirOpcionEnRango(sc, "Ingrese el tipo (1 para VIP, 2 para REGULAR): ", 1, 2);
                    Tipo tipo = (t == 1) ? Tipo.VIP : Tipo.REGULAR;
                    try {
                        System.out.println("DEBUG ID CLUB EN AFILIAR: " + System.identityHashCode(c));
                        c.afiliarSocio(cedula, nombre, tipo);
                        System.out.println("Socio afiliado con éxito.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }

                }





                break;
                case 2:{
                    String cedula = pedirSoloEnterosPositivos(sc, "Ingrese la cédula del socio: ");

                    Socio s = c.buscarSocio(cedula);
                    if (s != null) {
                        String autor = pedirSoloLetras(sc, "Ingrese el nombre del autorizado: ");
                        c.agregarAutorizadoSocio(cedula, autor);
                        System.out.println("Proceso finalizado.");
                    } else {System.out.println("El socio con esa cédula no existe.");
                    }

                }break;
                case 3:{String cedula = pedirSoloEnterosPositivos(sc, "Ingrese la cédula del socio: ");
                    Socio s = c.buscarSocio(cedula);
                    if (s != null) {
                        ArrayList<Factura> facturas = s.darFacturas();
                        if (facturas.isEmpty()) {
                            System.out.println("El socio no tiene facturas pendientes.");
                        } else {
                            System.out.println("Facturas del socio:");
                            for (int i = 0; i < facturas.size(); i++) {
                                System.out.println(i + ". " + facturas.get(i).toString());
                            }
                            int maxIdx = facturas.size() - 1;
                            int index = pedirOpcionEnRango(sc, "Seleccione el índice de la factura a pagar (0 a " + maxIdx + "): ", 0, maxIdx);

                            double fondosAntes = s.darFondos();
                            c.pagarFacturaSocio(cedula, index);
                            if (s.darFondos() < fondosAntes) {
                                System.out.println("Factura pagada con éxito.");
                            }
                        }
                    } else {
                        System.out.println("El socio no existe.");
                    }

                    break;
                }
                case 4:{

                    String cedula = pedirSoloEnterosPositivos(sc, "Ingrese la cédula del socio: ");
                    Socio s = c.buscarSocio(cedula);
                    if (s != null) {

                        String cliente = pedirSoloLetras(sc, "Ingrese el nombre de quien consume (Socio o Autorizado): ");
                        System.out.print("Ingrese el concepto del consumo: ");
                        String concepto = sc.nextLine();
                        double valor = pedirDoublePositivo(sc, "Ingrese el valor del consumo: ");

                        c.registrarConsumo(cedula, cliente, concepto, valor);
                    } else {
                        System.out.println("El socio con esa cédula no existe.");
                    }

                }break;
                case 5: {String cedula = pedirSoloEnterosPositivos(sc, "Ingrese la cédula del socio: ");
                    double monto = pedirDoublePositivo(sc, "Ingrese el monto a aumentar: ");

                    try {
                        c.aumentarFondosSocio(cedula, monto);
                        System.out.println("Fondos actualizados exitosamente.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }


                }break;
                case 6:
                    String cedulaEliminar = pedirSoloEnterosPositivos(sc, "Ingrese la cédula del socio a eliminar: ");


                    boolean eliminado = c.eliminarSocio(cedulaEliminar);

                    if (eliminado) {
                        System.out.println("Socio eliminado del club exitosamente.");
                    } else {

                          }
                    break;

                case 7:
                    System.out.println("Gracias por usar el sistema!");
                    break;
                default:
                    System.out.println("opcion invalida");
            }

        }while(op!=7);



    }
    public static String pedirSoloLetras(Scanner sc, String mensaje) {
        String input;
        while (true) {
            System.out.print(mensaje);
            input = sc.nextLine();
            if (input.matches("[a-zA-Z\\s]+")) {
                return input;
            } else {
                System.out.println("Error: Solo se permiten letras (sin números ni caracteres especiales).");
            }
        }
    }
    public static String pedirSoloEnterosPositivos(Scanner sc, String mensaje) {
        String input;
        while (true) {
            System.out.print(mensaje);
            input = sc.nextLine();
            if (input.matches("\\d+") && Long.parseLong(input) > 0) {
                return input;
            } else {
                System.out.println("Error: Ingrese solo números enteros positivos (sin letras ni espacios).");
            }
        }
    }
    public static int pedirOpcionEnRango(Scanner sc, String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String input = sc.nextLine();

            try {
                int valor = Integer.parseInt(input);
                if (valor >= min && valor <= max) {
                    return valor;
                } else {
                    System.out.println("Error: Por favor ingrese un número entre " + min + " y " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Eso no es un número válido.");
            }
}
    }
    public static double pedirDoublePositivo(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine();
            try {
                double valor = Double.parseDouble(entrada);
                if (valor > 0) {
                    return valor;
                } else {
                    System.out.println("Error: El valor debe ser mayor a cero.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese solo números (use punto '.' para decimales).");
}
        }
    }
}
