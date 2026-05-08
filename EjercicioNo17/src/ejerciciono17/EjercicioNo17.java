package ejerciciono17;

import java.util.Scanner;

public class EjercicioNo17 {


    public static void main(String[] args) {
        double radio, area, longitud;
        
        Scanner entrada_teclado = new Scanner(System.in);
        System.out.println("Ingrese el radio del circulo: ");
        
        radio = entrada_teclado.nextDouble();
        
        area = Calculos.hallar_area(radio);
        longitud = Calculos.hallar_longitud(radio);
        
        System.out.println("El area es: " + area);
        System.out.println("La longitud de la circunferencia es: " + longitud);
    }
    
}
