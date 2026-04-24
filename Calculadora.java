
package calculadora;

import java.util.Scanner;


public class Calculadora {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        
        System.out.println(" Calculadora Basica ");
        System.out.print("Ingresa el primer numero: ");
        double num1 = lector.nextDouble();
        
        System.out.print("Ingresa el segundo numero: ");
        double num2 = lector.nextDouble();
        
        System.out.println("\nSelecciona una operacion:");
        System.out.println("1. Suma (+)");
        System.out.println("2. Resta (-)");
        System.out.println("3. Multiplicacion (*)");
        System.out.println("4. Division (/)");
        int opcion = lector.nextInt();
        
        double resultado = 0;
        boolean operacionValida = true;

        switch (opcion) {
            case 1:
                resultado = num1 + num2;
                break;
            case 2:
                resultado = num1 - num2;
                break;
            case 3:
                resultado = num1 * num2;
                break;
            case 4:
                if (num2 != 0) {
                    resultado = num1 / num2;
                } else {
                    System.out.println("Error: No se puede dividir entre cero.");
                    operacionValida = false;
                }
                break;
            default:
                System.out.println("Opcion no valida.");
                operacionValida = false;
        }

        if (operacionValida) {
            System.out.println("\nEl resultado es: " + resultado);
        }
        
        lector.close();
    }
}
    
    

