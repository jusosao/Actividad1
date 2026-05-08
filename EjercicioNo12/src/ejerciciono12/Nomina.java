package ejerciciono12;


public class Nomina {
    static double calcular_salario_bruto(double horas_trabajadas, double valor_hora){
        return horas_trabajadas * valor_hora;
    }
    
    static double calcular_valor_retefuente(double salario_bruto, double porcentaje_retefuente){
        return salario_bruto * porcentaje_retefuente;
    }
    
    static double calcular_salario_neto(double salario_bruto, double retencion_fuente){
        return salario_bruto - retencion_fuente;
    }
}
