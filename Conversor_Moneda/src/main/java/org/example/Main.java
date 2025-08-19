package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        String miApiKey = "a409b56d5a447050de6b64e9"; // Tu API Key
        ApiService api = new ApiService(miApiKey);

        System.out.println("====================================");
        System.out.println(" ¡Bienvenido/a al Conversor de Monedas! ");
        System.out.println("====================================");

        while (opcion != 7) {
            System.out.println("\nSelecciona una opción:");
            System.out.println("1) Dólar (USD) -> Peso Argentino (ARS)");
            System.out.println("2) Peso Argentino (ARS) -> Dólar (USD)");
            System.out.println("3) Dólar (USD) -> Real Brasileño (BRL)");
            System.out.println("4) Real Brasileño (BRL) -> Dólar (USD)");
            System.out.println("5) Dólar (USD) -> Peso Colombiano (COP)");
            System.out.println("6) Peso Colombiano (COP) -> Dólar (USD)");
            System.out.println("7) Salir");

            System.out.print("Ingrese su opción: ");
            opcion = scanner.nextInt();

            if (opcion >= 1 && opcion <= 6) {
                System.out.print("Ingrese el valor que desea convertir: ");
                double valor = scanner.nextDouble();

                try {
                    double resultado = 0;
                    String monedaOrigen = "";
                    String monedaDestino = "";

                    switch (opcion) {
                        case 1:
                            monedaOrigen = "USD";
                            monedaDestino = "ARS";
                            break;
                        case 2:
                            monedaOrigen = "ARS";
                            monedaDestino = "USD";
                            break;
                        case 3:
                            monedaOrigen = "USD";
                            monedaDestino = "BRL";
                            break;
                        case 4:
                            monedaOrigen = "BRL";
                            monedaDestino = "USD";
                            break;
                        case 5:
                            monedaOrigen = "USD";
                            monedaDestino = "COP";
                            break;
                        case 6:
                            monedaOrigen = "COP";
                            monedaDestino = "USD";
                            break;
                    }

                    double tasa = api.obtenerTasa(monedaOrigen, monedaDestino);
                    resultado = valor * tasa;

                    System.out.printf("El valor de %.2f %s corresponde a %.2f %s%n",
                            valor, monedaOrigen, resultado, monedaDestino);

                } catch (Exception e) {
                    System.out.println("Error en la conversión: " + e.getMessage());
                }

            } else if (opcion == 7) {
                System.out.println("¡Gracias por usar el conversor! Hasta luego.");
            } else {
                System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
        scanner.close();
    }
}