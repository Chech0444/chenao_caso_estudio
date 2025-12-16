package hospital;
public class EmpleadoPlanilla extends Empleado{
    private double salarioMensual;
    private double porcentajeAdicionalHoraExtra;

    public double getSalarioMensual(){
        return salarioMensual; 
    }
    public void setSalarioMensual(double salarioMensual){
        this.salarioMensual = salarioMensual; 
    }

    public double getPorcentajeAdicionalHoraExtra(){
        return porcentajeAdicionalHoraExtra; 
    }
    public void setPorcentajeAdicionalHoraExtra(double porcentajeAdicionalHoraExtra){
        this.porcentajeAdicionalHoraExtra = porcentajeAdicionalHoraExtra; 
    }

    @Override
    public void registrarDatos(java.util.Scanner sc){
        super.registrarDatos(sc);
        System.out.print("salario mensual: ");
        try { setSalarioMensual(Double.parseDouble(sc.nextLine())); 
        } catch (Exception e) { setSalarioMensual(0); }
        System.out.print("adicional por hora: ");
        try { setPorcentajeAdicionalHoraExtra(Double.parseDouble(sc.nextLine()));
        } catch (Exception e) { setPorcentajeAdicionalHoraExtra(0); }
    }

    @Override
    public String imprimirDatosPersona(String datos){
        datos = super.imprimirDatosPersona(datos);
        datos += "empleado planilla\n";
        datos += "salario mensual: " + salarioMensual + "\n";
        datos += "adicional por hora: " + porcentajeAdicionalHoraExtra + "\n";
        return datos;
    }
}
