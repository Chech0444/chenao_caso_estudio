package hospital;
public class Empleado extends Persona{
    private String codigoEmpleado;
    private int horasExtras;
    private String fechaIngreso;
    private String area;
    private String cargo;

    public String getCodigoEmpleado(){ 
        return codigoEmpleado; 
    }
    public void setCodigoEmpleado(String codigoEmpleado){ 
        this.codigoEmpleado = codigoEmpleado; 
    }

    public int getHorasExtras(){ 
        return horasExtras; 
    }
    public void setHorasExtras(int horasExtras){
        this.horasExtras = horasExtras; 
    }

    public String getFechaIngreso(){
        return fechaIngreso; 
    }
    public void setFechaIngreso(String fechaIngreso){
        this.fechaIngreso = fechaIngreso; 
    }

    public String getArea(){
        return area; 
    }
    public void setArea(String area){
        this.area = area; 
    }

    public String getCargo(){ 
        return cargo; 
    }
    public void setCargo(String cargo){ 
        this.cargo = cargo; 
    }

    @Override
    public void registrarDatos(java.util.Scanner sc){
        super.registrarDatos(sc);
        System.out.print("cdigo de empleado: "); setCodigoEmpleado(sc.nextLine());
        System.out.print("fecha de ingreso (aaaa-mm-dd): "); setFechaIngreso(sc.nextLine());
        System.out.print("area: "); setArea(sc.nextLine());
        System.out.print("cargo: "); setCargo(sc.nextLine());
        System.out.print("horas extras: ");
        try{ setHorasExtras(Integer.parseInt(sc.nextLine())); 
        } catch(Exception e) { setHorasExtras(0); }
    }

    @Override
    public String imprimirDatosPersona(String datos){
        datos = super.imprimirDatosPersona(datos);
        datos += "datos de empleado \n";
        datos += "codigo: " + codigoEmpleado + "\n";
        datos += "fecha ingreso: " + fechaIngreso + "\n";
        datos += "area: " + area + "\n";
        datos += "cargo: " + cargo + "\n";
        datos += "horas extra: " + horasExtras + "\n";
        return datos;
    }
}
