package ejerciciono12;


public class EjercicioNo12 {


    public static void main(String[] args) {
        double horas_trabajadas, valor_hora, porcentaje_retefuente, salario_bruto, retencion_fuente, salario_neto;
        
        horas_trabajadas = 48;
        valor_hora = 5000;
        porcentaje_retefuente = 0.125;
        
        salario_bruto = Nomina.calcular_salario_bruto(horas_trabajadas, valor_hora);
        retencion_fuente = Nomina.calcular_valor_retefuente(salario_bruto, porcentaje_retefuente);
        salario_neto = Nomina.calcular_salario_neto(salario_bruto, retencion_fuente);
        
        System.out.println("Salario buro:" + salario_bruto);
        System.out.println("Retencion en la fuente:" + retencion_fuente);
        System.out.println("Salario neto:" + salario_neto);
    }
    
}
