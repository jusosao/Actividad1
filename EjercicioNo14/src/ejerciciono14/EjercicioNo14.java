package ejerciciono14;

import java.util.Scanner;
        
public class EjercicioNo14 {


    public static void main(String[] args) {
        int numero;
        double cuadrado, cubo;
        
        Scanner entrada_teclado = new Scanner(System.in);
        System.out.println("Ingrese el numero:");
        
        numero = entrada_teclado.nextInt();
        
        cuadrado = Potencias.hallar_cuadrado(numero);
        cubo = Potencias.hallar_cubo(numero);
        
        System.out.println("El cuadrado de " + numero + " es: " + cuadrado);
        System.out.println("El cubo  de " + numero + " es: " + cubo);
    }
    
}
