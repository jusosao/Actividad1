package ejerciciono4;


public class Edades {
    static int calcular_edad_albert(int edad_juan) { 
        return 2 * edad_juan/3;
    } 
    static int calcular_edad_ana(int edad_juan) { 
        return 4 * edad_juan/3; 
    } 
    static int calcular_edad_mama(int edad_juan, int edad_albert, int edad_ana) { 
        return edad_juan + edad_albert + edad_ana;
    }
}