/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicioswitch;

import java.util.Scanner;

/**
 *
 * @author PC
 */
public class EjercicioSwitch {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int opcion;
        String pregunta;
        do {
            System.out.println("<<<<<<<<<MENU>>>>>>>>>>");
            System.out.println("1. Cslculadora");
            System.out.println("2. Meses del año");
            System.out.println("3. Descuento de un producto");
            System.out.println("4. Cálculos de geometría");
            System.out.println("5. Salir");
            System.out.println("INGRESE LA OPCION QUE DESEA EJECUTAR: ");
            opcion = lector.nextInt();
            switch (opcion) {
                case 1: {
                    System.out.println("CALCULADORA");
                    calculadora();
                    break;
                }
                case 2: {
                    System.out.println("MESES DEL AÑO");
                    calendario();
                    break;
                }
                case 3: {
                    System.out.println("DESCUENTO");
                    descuentos();
                    break;
                }
                case 4: {
                    System.out.println("GEOMETRÍA");
                    geometria();
                    break;
                }
                case 5: {
                    System.out.println("ADIOS :DDDDD");
                    break;
                }
                default: {
                    System.out.println("ERROR - LA OPCION NO EXISTE");
                    break;
                }
            }
            System.out.println("¿Desea regresar al menu principal?");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void calculadora() {
        Scanner lector = new Scanner(System.in);
        char opcion;
        String pregunta;
        int num1, num2;
        do {
            System.out.println("OPERACIONES BASICAS");
            System.out.println("presion S para sumar");
            System.out.println("presion R para restar");
            System.out.println("presion M para multiplicar");
            System.out.println("presion D para dividir");
            System.out.println("presion V para regresar al menú principal");
            opcion = lector.next().charAt(0);
            switch (opcion) {
                case 's':
                case 'S': {
                    System.out.println("--SUMA--");
                    do {
                        System.out.println("Ingrese un numero para sumar: ");
                        num1 = lector.nextInt();
                        System.out.println("Ingrese el otro número: ");
                        num2 = lector.nextInt();
                        System.out.println("El resultado es: " + (num1 + num2));
                        System.out.println("¿Quieres seguir sumando?");
                        pregunta = lector.next().toUpperCase();
                    } while (pregunta.equals("SI"));
                    break;
                }
                case 'r':
                case 'R': {
                    System.out.println("--RESTA--");
                    do {
                        System.out.println("Ingrese un numero para restar: ");
                        num1 = lector.nextInt();
                        System.out.println("Ingrese el otro número: ");
                        num2 = lector.nextInt();
                        System.out.println("El resultado es: " + (num1 - num2));
                        System.out.println("¿Quieres seguir restando?");
                        pregunta = lector.next().toUpperCase();
                    } while (pregunta.equals("SI"));
                    break;
                }
                case 'm':
                case 'M': {
                    System.out.println("--MULTIPLIACION--");
                    do {
                        System.out.println("Ingrese un numero para multiplicar: ");
                        num1 = lector.nextInt();
                        System.out.println("Ingrese el otro número: ");
                        num2 = lector.nextInt();
                        System.out.println("El resultado es: " + (num1 * num2));
                        System.out.println("¿Quieres seguir multiplicando?");
                        pregunta = lector.next().toUpperCase();
                    } while (pregunta.equals("SI"));
                    break;
                }
                case 'd':
                case 'D': {
                    System.out.println("--DIVISION--");
                    do {
                        System.out.println("Ingrese un numero para dividir: ");
                        num1 = lector.nextInt();
                        System.out.println("Ingrese el otro número: ");
                        num2 = lector.nextInt();
                        System.out.println("El resultado es: " + (num1 / num2));
                        System.out.println("¿Quieres seguir dividiendo?");
                        pregunta = lector.next().toUpperCase();
                    } while (pregunta.equals("SI"));
                    break;
                }
                case 'v':
                case 'V': {
                    System.out.println("REGRESANDO...");
                    return;
                }
                default: {
                    System.out.println("ERROR - LA OPCION NO EXITE");
                    break;
                }
            }
            System.out.println("¿Quiere regresar al menu de calculadora?");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void calendario() {
        Scanner lector = new Scanner(System.in);
        int mes, año;
        String pregunta;
        do {
            System.out.println("---CALENDARIO---");
            System.out.println("Ingrese el mes en numero: ");
            mes = lector.nextInt();
            System.out.println("Ingrese el año: ");
            año = lector.nextInt();
            switch (mes) {
                case 1: {
                    System.out.println("ENERO del año " + año + " tiene 31 dias");
                    break;
                }
                case 2: {
                    if ((año % 4) == 0) {
                        System.out.println("FEBRERO del año " + año + " tiene 29 dias");
                    } else {
                        System.out.println("FEBRERO del año " + año + " tiene 28 dias");
                    }
                    break;
                }
                case 3: {
                    System.out.println("MARZO del año " + año + " tiene 31 dias");
                    break;
                }
                case 4: {
                    System.out.println("ABRIL del año " + año + " tiene 30 dias");
                    break;
                }
                case 5: {
                    System.out.println("MAYO del año " + año + " tiene 31 dias");
                    break;
                }
                case 6: {
                    System.out.println("JUNIO del año " + año + " tiene 30 dias");
                    break;
                }
                case 7: {
                    System.out.println("JULIO del año " + año + " tiene 31 dias");
                    break;
                }
                case 8: {
                    System.out.println("AGOSTO del año " + año + " tiene 31 dias");
                    break;
                }
                case 9: {
                    System.out.println("SEPTIEMBRE del año " + año + " tiene 30 dias");
                    break;
                }
                case 10: {
                    System.out.println("OCTUBRE del año " + año + " tiene 31 dias");
                    break;
                }
                case 11: {
                    System.out.println("NOVIEMBRE del año " + año + " tiene 30 dias");
                    break;
                }
                case 12: {
                    System.out.println("DICIEMBRE del año " + año + " tiene 31 dias");
                    break;
                }
            }
            System.out.println("¿Continuar en calendario?");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void descuentos() {
        Scanner lector = new Scanner(System.in);
        int monto;
        String pregunta;
        do {
            System.out.println("Ingrese el monto gastado");
            monto = lector.nextInt();
            if ((monto >= 501) && (monto <= 1000)) {
                System.out.println("SUBTOTAL: " + monto);
                System.out.println("Descuento 5%: " + monto * 0.05);
                System.out.println("TOTAL: " + (monto - (monto * 0.05)));
            } else if ((monto >= 1001) && (monto <= 7000)) {
                System.out.println("SUBTOTAL: " + monto);
                System.out.println("Descuento 11%: " + monto * 0.11);
                System.out.println("TOTAL: " + (monto - (monto * 0.11)));
            } else if ((monto >= 7001) && (monto <= 15000)) {
                System.out.println("SUBTOTAL: " + monto);
                System.out.println("Descuento 18%: " + monto * 0.18);
                System.out.println("TOTAL: " + (monto - (monto * 0.18)));
            } else if (monto >= 15001) {
                System.out.println("SUBTOTAL: " + monto);
                System.out.println("Descuento 25%: " + monto * 0.25);
                System.out.println("TOTAL: " + (monto - (monto * 0.25)));
            } else {
                System.out.println("SUBTOTAL: " + monto);
                System.out.println("Descuento 00%: - -");
                System.out.println("TOTAL: " + monto);
            }
            System.out.println("¿REALIZAR UN NUEVO DESCUENTO?");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void geometria() {
        Scanner lector = new Scanner(System.in);
        String opcion, pregunta, pregunta2;
        int num1, num2, num3, num4;
        System.out.println("---CALCULOS GEOMETRICOS---");
        do {
            System.out.println("Ingrese el nombre de la figura geométrica para calcular el área y perímetro: ");
            opcion = lector.next().toUpperCase();
            switch (opcion) {
                case "CUADRADO": {
                    System.out.println("|||CUADRADO|||");
                    do {
                        System.out.println("Ingrese el tamaño del lado del cuadrado: ");
                        num1 = lector.nextInt();
                        System.out.println("EL PERIMETRO DE SU CUADRADO ES: " + (num1 * 4) + " cm");
                        System.out.println("EL ÁREA ES: " + (num1 * num1) + " cm cuadrados");
                        System.out.println("¿Continuar con cuadrados?");
                        pregunta2 = lector.next().toUpperCase();
                    } while (pregunta2.equals("SI"));
                    break;
                }
                case "RECTANGULO": {
                    System.out.println("|||RECTANGULO|||");
                    do {
                        System.out.println("Ingrese el largo del rectángulo: ");
                        num1 = lector.nextInt();
                        System.out.println("Ingrese el ancho del rectangulo: ");
                        num2 = lector.nextInt();
                        System.out.println("EL PERIMETRO ES: " + (2 * (num1 + num2)) + "cm");
                        System.out.println("EL AREA ES: " + (num1 * num2) + "cm cuadrados");
                        System.out.println("¿Continuar con rectangulos?");
                        pregunta2 = lector.next().toUpperCase();
                    } while (pregunta2.equals("SI"));
                    break;
                }
                case "TRIANGULO": {
                    System.out.println("|||TRIANGULO|||");
                    do {
                        System.out.println("Ingrese el primer lado del trangulo: ");
                        num1 = lector.nextInt();
                        System.out.println("Ingrese el segundo lado del trangulo: ");
                        num2 = lector.nextInt();
                        System.out.println("Ingrese el ancho del trangulo: ");
                        num3 = lector.nextInt();
                        System.out.println("Ingrese la altura del trangulo: ");
                        num4 = lector.nextInt();
                        System.out.println("EL PERIMETRO DE SU TRIANGULO ES: " + (num1 + num2 + num3) + "cm");
                        System.out.println("EL ÁREA ES: " + ((num1 * num4) / 2));
                        System.out.println("¿Continuar con triangulos?");
                        pregunta2 = lector.next().toUpperCase();
                    } while (pregunta2.equals("SI"));
                    break;
                }
                default: {
                    System.out.println("LA OPCION ESCRITA NO EXISTE");
                    break;
                }
            }
            System.out.println("¿Continuar haciendo cálculos?");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }
}
