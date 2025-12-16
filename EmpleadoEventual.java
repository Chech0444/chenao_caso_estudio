package hospital;
public class EmpleadoEventual extends Empleado{
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    public double getHonorariosPorHora(){
        return honorariosPorHora; 
    }
    public void setHonorariosPorHora(double honorariosPorHora){
        this.honorariosPorHora = honorariosPorHora; 
    }

    public String getFechaTerminoContrato(){
        return fechaTerminoContrato; 
    }
    public void setFechaTerminoContrato(String fechaTerminoContrato){
        this.fechaTerminoContrato = fechaTerminoContrato; 
    }

    @Override
    public void registrarDatos(java.util.Scanner sc){
        super.registrarDatos(sc);
        System.out.print("honorariospor hora: ");
        try { setHonorariosPorHora(Double.parseDouble(sc.nextLine())); 
        } catch (Exception e) { setHonorariosPorHora(0); }
        System.out.print("fecha de termino de contrato (aaaa-mm-dd): ");
        setFechaTerminoContrato(sc.nextLine());
    }

    @Override
    public String imprimirDatosPersona(String datos){
        datos = super.imprimirDatosPersona(datos);
        datos += "empleado eventual\n";
        datos += "honorarios por hora: " + honorariosPorHora + "\n";
        datos += "fin contrato: " + fechaTerminoContrato + "\n";
        return datos;
    }
}
