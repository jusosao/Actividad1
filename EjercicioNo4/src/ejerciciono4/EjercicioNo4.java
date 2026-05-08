package ejerciciono4;

import java.util.Scanner;

public class EjercicioNo4 {


    public static void main(String[] args) {
        int edad_juan, edad_albert, edad_ana, edad_mama;
        
        Scanner entrada_teclado = new Scanner(System.in); 
        System.out.println("Ingrese la edad de Juan: "); 
		
	edad_juan = entrada_teclado.nextInt();
	edad_albert = Edades.calcular_edad_albert(edad_juan);
	edad_ana = Edades.calcular_edad_ana(edad_juan); 
	edad_mama = Edades.calcular_edad_mama(edad_juan, edad_albert, edad_ana); 

	System.out.println("Las edades son:"); 
	System.out.println("Edad Juan:" + edad_juan);
	System.out.println("Edad ALbert:" + edad_albert);
	System.out.println("Edad Ana:" + edad_ana); 
        System.out.println("Edad Mama:" + edad_mama);
    }
    
}
