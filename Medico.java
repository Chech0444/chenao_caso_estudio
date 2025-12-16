package hospital;
public class Medico extends EmpleadoPlanilla{
    private String especialidad;
    private String numeroConsultorio;

    public String getEspecialidad(){
        return especialidad; 
    }
    public void setEspecialidad(String especialidad){ 
        this.especialidad = especialidad; 
    }

    public String getNumeroConsultorio(){ 
        return numeroConsultorio; 
    }
    public void setNumeroConsultorio(String numeroConsultorio){ 
        this.numeroConsultorio = numeroConsultorio; 
    }

    @Override
    public void registrarDatos(java.util.Scanner sc){
        super.registrarDatos(sc);
        System.out.print("especialidad: "); setEspecialidad(sc.nextLine());
        System.out.print("numero de consultorio: "); setNumeroConsultorio(sc.nextLine());
    }

    @Override
    public String imprimirDatosPersona(String datos){
        datos = super.imprimirDatosPersona(datos);
        datos += "medico\n";
        datos += "especialidad: " + especialidad + "\n";
        datos += "consultorio: " + numeroConsultorio + "\n";
        return datos;
    }
}
