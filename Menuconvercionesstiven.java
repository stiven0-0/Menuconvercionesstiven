/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.menuconvercionesstiven;

import javax.swing.JOptionPane;

/**
 *
 * @author 1
 */
public class Menuconvercionesstiven {
    public static void main(String[] args) {
        int opcion = 0;
        do {
            String opcionStr = JOptionPane.showInputDialog(
                    null,
                    "=== MENU PRINCIPAL ===\n" +
                    "1. Conversion Masa y Peso (Punto a)\n" +
                    "2. Conversion Longitud Sistema Metrico (Punto b)\n" +
                    "3. Conversion Longitud Sistema Ingles (Punto c)\n" +
                    "4. Conversion Almacenamiento de Datos (Punto d)\n" +
                    "5. Conversion Divisas (Punto e)\n" +
                    "6. Despedida (Punto f)\n" +
                    "7. Operaciones con numero de 6 cifras (Punto a)\n" +
                    "8. Verificar numero capicua de 4 cifras (Punto b)\n" +
                    "9. Calculo de salario bruto y neto (Punto c)\n" +
                    "10. Total a pagar en facturas con descuentos (Punto d)\n" +
                    "11. Clasificacion de pares e impares (Punto e)\n" +
                    "12. Serie matematica con X y N (Punto f)\n" +
                    "13. Salir\n" +
                    "Seleccione una opcion:",
                    "Menu Principal",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (opcionStr == null) {
                opcion = 13;
                JOptionPane.showMessageDialog(null, "Operación cancelada. Saliendo del programa.");
            } else {
                try {
                    opcion = Integer.parseInt(opcionStr);

                    switch (opcion) {
                        case 1:
                            conversionMasaPeso();
                            break;
                        case 2:
                            conversionLongitudMetrico();
                            break;
                        case 3:
                            conversionLongitudIngles();
                            break;
                        case 4:
                            conversionAlmacenamiento();
                            break;
                        case 5:
                            conversionDivisas();
                            break;
                        case 6:
                            despedida();
                            break;
                        case 7:
                            condicionalA();
                            break;
                        case 8:
                            condicionalB();
                            break;
                        case 9:
                            condicionalC();
                            break;
                        case 10:
                            condicionalD();
                            break;
                        case 11:
                            condicionalE();
                            break;
                        case 12:
                            condicionalF();
                            break;
                        case 13:
                            JOptionPane.showMessageDialog(null, "¡Gracias por usar el programa!");
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Opción inválida. Por favor, seleccione una opción entre 1 y 13.");
                            break;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número entero.");
                }
            }
        } while (opcion != 13);
    }
    private static void conversionMasaPeso() {
        String inputUnidad;
        int unidad = -1;
        String inputCantidad;
        double cantidad = -1.0;

        while (unidad < 1 || unidad > 3) {
            inputUnidad = JOptionPane.showInputDialog(
                    null,
                    "--- Conversion de Masa y Peso ---\n" +
                    "Seleccione la unidad de entrada:\n" +
                    "1. Libras\n" +
                    "2. Onzas\n" +
                    "3. Gramos",
                    "Unidad de Masa/Peso",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputUnidad == null) return;
            try {
                unidad = Integer.parseInt(inputUnidad);
                if (unidad < 1 || unidad > 3) {
                    JOptionPane.showMessageDialog(null, "Unidad inválida. Por favor, seleccione 1, 2 o 3.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número (1, 2 o 3).");
                unidad = -1;
            }
        }
        while (cantidad < 0) {
            inputCantidad = JOptionPane.showInputDialog(
                    null,
                    "Ingrese la cantidad a convertir:",
                    "Cantidad",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputCantidad == null) return;
            try {
                cantidad = Double.parseDouble(inputCantidad);
                if (cantidad < 0) {
                    JOptionPane.showMessageDialog(null, "Cantidad inválida. No se permiten números negativos.");
                    cantidad = -1.0;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número para la cantidad.");
                cantidad = -1.0;
            }
        }
        double libras = 0, onzas = 0, gramos = 0;

        switch (unidad) {
            case 1:
                libras = cantidad;
                gramos = libras * 453.592;
                onzas = libras * 16;
                break;
            case 2:
                onzas = cantidad;
                libras = onzas / 16;
                gramos = onzas * 28.3495;
                break;
            case 3:
                gramos = cantidad;
                libras = gramos / 453.592;
                onzas = gramos / 28.3495;
                break;
        }
        JOptionPane.showMessageDialog(
                null,
                String.format("%.2f libras\n%.2f onzas\n%.2f gramos", libras, onzas, gramos),
                "Resultado Conversión Masa/Peso",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    private static void conversionLongitudMetrico() {
        String inputUnidad;
        int unidad = -1;
        String inputCantidad;
        double cantidad = -1.0;

        while (unidad < 1 || unidad > 3) {
            inputUnidad = JOptionPane.showInputDialog(
                    null,
                    "--- Conversion Longitud Sistema Metrico ---\n" +
                    "Seleccione la unidad de entrada:\n" +
                    "1. Metros\n" +
                    "2. Centímetros\n" +
                    "3. Milímetros",
                    "Unidad de Longitud",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (inputUnidad == null) return;
            try {
                unidad = Integer.parseInt(inputUnidad);
                if (unidad < 1 || unidad > 3) {
                    JOptionPane.showMessageDialog(null, "Unidad inválida. Por favor, seleccione 1, 2 o 3.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número (1, 2 o 3).");
                unidad = -1;
            }
        }
        while (cantidad < 0) {
            inputCantidad = JOptionPane.showInputDialog(
                    null,
                    "Ingrese la cantidad a convertir:",
                    "Cantidad",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputCantidad == null) return;
            try {
                cantidad = Double.parseDouble(inputCantidad);
                if (cantidad < 0) {
                    JOptionPane.showMessageDialog(null, "Cantidad inválida. No se permiten números negativos.");
                    cantidad = -1.0;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número para la cantidad.");
                cantidad = -1.0;
            }
        }
        double metros = 0, centimetros = 0, milimetros = 0;

        switch (unidad) {
            case 1:
                metros = cantidad;
                centimetros = metros * 100;
                milimetros = metros * 1000;
                break;
            case 2:
                centimetros = cantidad;
                metros = centimetros / 100;
                milimetros = centimetros * 10;
                break;
            case 3:
                milimetros = cantidad;
                metros = milimetros / 1000;
                centimetros = milimetros / 10;
                break;
        }

        JOptionPane.showMessageDialog(
                null,
                String.format("%.2f metros\n%.2f centímetros\n%.2f milímetros", metros, centimetros, milimetros),
                "Resultado Conversión Longitud Metrico",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    private static void conversionLongitudIngles() {
        String inputUnidad;
        int unidad = -1;
        String inputCantidad;
        double cantidad = -1.0;
        while (unidad < 1 || unidad > 3) {
            inputUnidad = JOptionPane.showInputDialog(
                    null,
                    "--- Conversion Longitud Sistema Ingles ---\n" +
                    "Seleccione la unidad de entrada:\n" +
                    "1. Pies\n" +
                    "2. Pulgadas\n" +
                    "3. Yardas",
                    "Unidad de Longitud",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputUnidad == null) return;
            try {
                unidad = Integer.parseInt(inputUnidad);
                if (unidad < 1 || unidad > 3) {
                    JOptionPane.showMessageDialog(null, "Unidad inválida. Por favor, seleccione 1, 2 o 3.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número (1, 2 o 3).");
                unidad = -1;
            }
        }
        while (cantidad < 0) {
            inputCantidad = JOptionPane.showInputDialog(
                    null,
                    "Ingrese la cantidad a convertir:",
                    "Cantidad",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputCantidad == null) return;
            try {
                cantidad = Double.parseDouble(inputCantidad);
                if (cantidad < 0) {
                    JOptionPane.showMessageDialog(null, "Cantidad inválida. No se permiten números negativos.");
                    cantidad = -1.0;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número para la cantidad.");
                cantidad = -1.0;
            }
        }
        double pies = 0, pulgadas = 0, yardas = 0;
        switch (unidad) {
            case 1:
                pies = cantidad;
                pulgadas = pies * 12;
                yardas = pies / 3;
                break;
            case 2:
                pulgadas = cantidad;
                pies = pulgadas / 12;
                yardas = pulgadas / 36;
                break;
            case 3:
                yardas = cantidad;
                pies = yardas * 3;
                pulgadas = yardas * 36;
                break;
        }
        JOptionPane.showMessageDialog(
                null,
                String.format("%.2f pies\n%.2f pulgadas\n%.2f yardas", pies, pulgadas, yardas),
                "Resultado Conversión Longitud Ingles",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    private static void conversionAlmacenamiento() {
        String inputUnidad;
        int unidad = -1;
        String inputCantidad;
        double cantidad = -1.0;
        while (unidad < 1 || unidad > 3) {
            inputUnidad = JOptionPane.showInputDialog(
                    null,
                    "--- Conversion Almacenamiento de Datos ---\n" +
                    "Seleccione la unidad de entrada:\n" +
                    "1. Bits\n" +
                    "2. Bytes\n" +
                    "3. Kilobytes",
                    "Unidad de Almacenamiento",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputUnidad == null) return;
            try {
                unidad = Integer.parseInt(inputUnidad);
                if (unidad < 1 || unidad > 3) {
                    JOptionPane.showMessageDialog(null, "Unidad inválida. Por favor, seleccione 1, 2 o 3.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número (1, 2 o 3).");
                unidad = -1;
            }
        }
        while (cantidad < 0) {
            inputCantidad = JOptionPane.showInputDialog(
                    null,
                    "Ingrese la cantidad a convertir:",
                    "Cantidad",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputCantidad == null) return;
            try {
                cantidad = Double.parseDouble(inputCantidad);
                if (cantidad < 0) {
                    JOptionPane.showMessageDialog(null, "Cantidad inválida. No se permiten números negativos.");
                    cantidad = -1.0;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número para la cantidad.");
                cantidad = -1.0;
            }
        }
        double bits = 0, bytes = 0, kilobytes = 0;

        switch (unidad) {
            case 1:
                bits = cantidad;
                bytes = bits / 8;
                kilobytes = bytes / 1024;
                break;
            case 2:
                bytes = cantidad;
                bits = bytes * 8;
                kilobytes = bytes / 1024;
                break;
            case 3:
                kilobytes = cantidad;
                bytes = kilobytes * 1024;
                bits = bytes * 8;
                break;
        }
        JOptionPane.showMessageDialog(
                null,
                String.format("%.2f bits\n%.2f bytes\n%.2f kilobytes", bits, bytes, kilobytes),
                "Resultado Conversión Almacenamiento",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    private static void conversionDivisas() {
        String inputOpcionDivisa;
        int opcionDivisa = -1;
        String inputCantidad;
        double cantidad = -1.0;
        while (opcionDivisa < 1 || opcionDivisa > 3) {
            inputOpcionDivisa = JOptionPane.showInputDialog(
                    null,
                    "--- Conversion de Divisas ---\n" +
                    "Seleccione la divisa a convertir:\n" +
                    "1. Pesos a Dólares/Euros\n" +
                    "2. Dólares a Pesos/Euros\n" +
                    "3. Euros a Dólares/Pesos",
                    "Opcion Divisa",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputOpcionDivisa == null) return;
            try {
                opcionDivisa = Integer.parseInt(inputOpcionDivisa);
                if (opcionDivisa < 1 || opcionDivisa > 3) {
                    JOptionPane.showMessageDialog(null, "Opcion de divisa invalida. Por favor, seleccione 1, 2 o 3.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número (1, 2 o 3).");
                opcionDivisa = -1;
            }
        }
        while (cantidad < 0) {
            inputCantidad = JOptionPane.showInputDialog(
                    null,
                    "Ingrese la cantidad a convertir:",
                    "Cantidad",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputCantidad == null) return;
            try {
                cantidad = Double.parseDouble(inputCantidad);
                if (cantidad < 0) {
                    JOptionPane.showMessageDialog(null, "Cantidad invalida. No se permiten números negativos.");
                    cantidad = -1.0;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número para la cantidad.");
                cantidad = -1.0;
            }
        }
        double resultado = 0;
        String monedaOrigen = "", monedaDestino1 = "", monedaDestino2 = "";
        switch (opcionDivisa) {
            case 1:
                monedaOrigen = "Pesos";
                monedaDestino1 = "Dólares";
                monedaDestino2 = "Euros";
                resultado = cantidad * 0.00024;
                double resultadoEuros = cantidad * 0.00022;
                JOptionPane.showMessageDialog(
                        null,
                        String.format("%.2f %s = %.6f %s = %.6f %s", cantidad, monedaOrigen, resultado, monedaDestino1, resultadoEuros, monedaDestino2),
                        "Resultado Divisas",
                        JOptionPane.INFORMATION_MESSAGE
                );
                break;
            case 2:
                monedaOrigen = "Dólares";
                monedaDestino1 = "Pesos";
                monedaDestino2 = "Euros";
                resultado = cantidad * 4200;
                double resultadoEuros2 = cantidad * 0.92;
                JOptionPane.showMessageDialog(
                        null,
                        String.format("%.2f %s = %.2f %s = %.2f %s", cantidad, monedaOrigen, resultado, monedaDestino1, resultadoEuros2, monedaDestino2),
                        "Resultado Divisas",
                        JOptionPane.INFORMATION_MESSAGE
                );
                break;
            case 3:
                monedaOrigen = "Euros";
                monedaDestino1 = "Dólares";
                monedaDestino2 = "Pesos";
                resultado = cantidad * 1.09;
                double resultadoPesos = cantidad * 4580;
                JOptionPane.showMessageDialog(
                        null,
                        String.format("%.2f %s = %.2f %s = %.2f %s", cantidad, monedaOrigen, resultado, monedaDestino1, resultadoPesos, monedaDestino2),
                        "Resultado Divisas",
                        JOptionPane.INFORMATION_MESSAGE
                );
                break;
        }
    }
    private static void despedida() {
        String nombre = JOptionPane.showInputDialog(
                null,
                "Ingrese su nombre:",
                "Despedida",
                JOptionPane.QUESTION_MESSAGE
        );
        if (nombre != null && !nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "¡Hasta luego, " + nombre + "!");
        } else {
            JOptionPane.showMessageDialog(null, "¡Hasta luego!");
        }
    }
    private static void condicionalA() {
        String inputNum;
        int num = -1;

        while (true) {
            inputNum = JOptionPane.showInputDialog(
                    null,
                    "Ingrese un numero entero positivo de 6 cifras:",
                    "Operaciones con 6 Cifras",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputNum == null) return;
            try {
                num = Integer.parseInt(inputNum);
                if (num < 0) {
                    JOptionPane.showMessageDialog(null, "Número inválido. No se permiten números negativos.");
                } else if (String.valueOf(num).length() != 6) {
                    JOptionPane.showMessageDialog(null, "El número no tiene 6 cifras.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número entero.");
            }
        }
        int[] dig = new int[6];
        String s = String.valueOf(num);
        for (int i = 0; i < 6; i++) {
            dig[i] = Character.getNumericValue(s.charAt(i));
        }
        String resultado = "Suma de las dos cifras del centro: " + (dig[2] + dig[3]) + "\n" +
                "Multiplicacion del primer y ultimo digito: " + (dig[0] * dig[5]) + "\n" +
                "Resta del segundo menos la quinta cifra: " + (dig[1] - dig[4]);
        JOptionPane.showMessageDialog(
                null,
                resultado,
                "Resultado Operaciones 6 Cifras",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    private static void condicionalB() {
        String inputNum;
        int num = -1;
        while (true) {
            inputNum = JOptionPane.showInputDialog(
                    null,
                    "Ingrese un numero de 4 cifras:",
                    "Verificar Número Capicúa",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (inputNum == null) return;

            try {
                num = Integer.parseInt(inputNum);
                if (num < 0) {
                    JOptionPane.showMessageDialog(null, "Número inválido. No se permiten números negativos.");
                } else if (String.valueOf(num).length() != 4) {
                    JOptionPane.showMessageDialog(null, "El número no tiene 4 cifras.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número entero.");
            }
        }
        String s = String.valueOf(num);
        String invertido = new StringBuilder(s).reverse().toString();

        String mensaje;
        if (s.equals(invertido)) {
            mensaje = num + " es capicúa.";
        } else {
            mensaje = num + " no es capicúa.";
        }
        JOptionPane.showMessageDialog(
                null,
                mensaje,
                "Resultado Número Capicúa",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    private static void condicionalC() {
        String inputCodigo;
        String codigo;
        String inputHoras;
        int horas = -1;

        while (true) {
            inputCodigo = JOptionPane.showInputDialog(
                    null,
                    "Ingrese el codigo del trabajador:",
                    "Cálculo de Salario",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputCodigo == null) return;
            if (!inputCodigo.trim().isEmpty()) {
                codigo = inputCodigo;
                break;
            } else {
                JOptionPane.showMessageDialog(null, "El código del trabajador no puede estar vacío.");
            }
        }
        while (horas < 0) {
            inputHoras = JOptionPane.showInputDialog(
                    null,
                    "Ingrese numero de horas trabajadas en la semana:",
                    "Cálculo de Salario",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputHoras == null) return;
            try {
                horas = Integer.parseInt(inputHoras);
                if (horas < 0) {
                    JOptionPane.showMessageDialog(null, "Horas inválidas. No se permiten números negativos.");
                    horas = -1;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número entero para las horas.");
                horas = -1;
            }
        }
        double salario;
        if (horas <= 48) {
            salario = horas * 20000;
        } else {
            salario = (48 * 20000) + ((horas - 48) * 25000);
        }
        double descuento;
        if (salario <= 500000) {
            descuento = salario * 0.10;
        } else if (salario <= 1000000) {
            descuento = salario * 0.15;
        } else if (salario <= 4000000) {
            descuento = salario * 0.25;
        } else {
            descuento = salario * 0.30;
        }
        double salarioNeto = salario - descuento;

        String resultado = "Codigo: " + codigo + "\n" +
                "Salario bruto: $" + String.format("%.2f", salario) + "\n" +
                "Descuento: $" + String.format("%.2f", descuento) + "\n" +
                "Salario neto: $" + String.format("%.2f", salarioNeto);

        JOptionPane.showMessageDialog(
                null,
                resultado,
                "Resultado Salario",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    private static void condicionalD() {
        String inputVenta;
        double venta = -1.0;
        String inputCompras;
        int compras = -1;
        while (venta < 0) {
            inputVenta = JOptionPane.showInputDialog(
                    null,
                    "Ingrese el valor de la venta:",
                    "Total a Pagar",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputVenta == null) return;

            try {
                venta = Double.parseDouble(inputVenta);
                if (venta < 0) {
                    JOptionPane.showMessageDialog(null, "Valor de venta invalido. No se permiten números negativos.");
                    venta = -1.0;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número para el valor de la venta.");
                venta = -1.0;
            }
        }
        while (compras < 0) {
            inputCompras = JOptionPane.showInputDialog(
                    null,
                    "Ingrese numero de compras del cliente:",
                    "Total a Pagar",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputCompras == null) return;

            try {
                compras = Integer.parseInt(inputCompras);
                if (compras < 0) {
                    JOptionPane.showMessageDialog(null, "Número de compras invalido. No se permiten números negativos.");
                    compras = -1;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número entero para el número de compras.");
                compras = -1;
            }
        }
        double descuento = 0;
        if (venta < 2500000) {
            descuento = 0;
        } else if (venta <= 6500000) {
            descuento = venta * 0.02;
        } else if (venta < 10000000) {
            descuento = venta * 0.035;
        } else if (venta <= 15000000) {
            descuento = venta * 0.04;
        } else {
            descuento = venta * 0.05;
        }
        if (compras <= 2) {
            descuento += 50000;
        } else if (compras <= 4) {
            descuento += 75000;
        } else {
            descuento += 100000;
        }
        double total = venta - descuento;
        String resultado = "Valor venta: $" + String.format("%.2f", venta) + "\n" +
                "Descuento total: $" + String.format("%.2f", descuento) + "\n" +
                "Total a pagar: $" + String.format("%.2f", total);
        JOptionPane.showMessageDialog(
                null,
                resultado,
                "Resultado Total a Pagar",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    private static void condicionalE() {
        int num;
        int pares = 0, impares = 0;

        while (true) {
            String inputNum = JOptionPane.showInputDialog(
                    null,
                    "Ingrese numeros (0 para terminar):",
                    "Clasificación Pares e Impares",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputNum == null) return;
            try {
                num = Integer.parseInt(inputNum);
                if (num == 0) {
                    break;
                }
                if (num % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número entero.");
            }
        }
        String resultado = "cantidad de pares: " + pares + "\n" +
                "cantidad de impares: " + impares;
        JOptionPane.showMessageDialog(
                null,
                resultado,
                "resultado pares e impares",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    private static void condicionalF() {
        String inputX;
        double x = -1.0;
        String inputN;
        int n = -1;
        while (x < 0) {
            inputX = JOptionPane.showInputDialog(
                    null,
                    "ingrese valor de X:",
                    "serie matemática",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputX == null) return;

            try {
                x = Double.parseDouble(inputX);
                if (x < 0) {
                    JOptionPane.showMessageDialog(null, "valor de X invalido. no se permiten números negativos.");
                    x = -1.0;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "entrada inválida. por favor, ingrese un número para X.");
                x = -1.0;
            }
        }
        while (n <= 0 || n % 2 != 0) {
            inputN = JOptionPane.showInputDialog(
                    null,
                    "ingrese valor de N (un número entero positivo y par):",
                    "serie matemática",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (inputN == null) return;

            try {
                n = Integer.parseInt(inputN);
                if (n <= 0 || n % 2 != 0) {
                    JOptionPane.showMessageDialog(null, "valor de N invalido. por favor, ingrese un número entero positivo y par.");
                    n = -1;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "entrada inválida. por favor, ingrese un número entero para N.");
                n = -1;
            }
        }
        double suma = 0;
        for (int i = 2; i <= n; i += 2) {
            suma += Math.pow(x, i) / i;
        }

        String resultado = "serie: (x^2/2 + x^4/4 + x^6/6 + ... + x^n/n)\n" +
                "resultado = " + String.format("%.6f", suma);

        JOptionPane.showMessageDialog(
                null,
                resultado,
                "resultado serie matemática",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
