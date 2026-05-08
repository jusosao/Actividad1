package ejerciciono5;


public class EjercicioNo5 {


    public static void main(String[] args) {
        double suma, x, y;
        
        suma = 0;
        x = 20;
        y = 40;
        
        suma = suma + x;
        x = Calculos.calcular_x(x, y);
        suma = suma + x/y;
        
        System.out.println("El valor de la suma es:" + suma);
    }
}
