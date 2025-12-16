package hospital;
import java.util.Scanner;
public class Persona {
    private String dni;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private String direccion;
    private String ciudadProcedencia;

    public String getDni(){ 
        return dni; 
    }
    public void setDni(String dni){ 
        this.dni = dni; 
    }

    public String getNombre(){ 
        return nombre; 
    }
    public void setNombre(String nombre){ 
        this.nombre = nombre; 
    }

    public String getApellido(){ 
        return apellido; 
    }
    public void setApellido(String apellido){ 
        this.apellido = apellido; 
    }

    public String getFechaNacimiento(){ 
        return fechaNacimiento; 
    }
    public void setFechaNacimiento(String fechaNacimiento){ 
        this.fechaNacimiento = fechaNacimiento; 
    }

    public String getDireccion(){ 
        return direccion; 
    }
    public void setDireccion(String direccion){ 
        this.direccion = direccion; 
    }

    public String getCiudadProcedencia(){ 
        return ciudadProcedencia;
    }
    public void setCiudadProcedencia(String ciudadProcedencia){ 
        this.ciudadProcedencia = ciudadProcedencia; 
    }

    public String imprimirDatosPersona(String datos){
        if (datos == null) datos = "";
        datos += "datos de Persona\n";
        datos += "DNI: " + dni + "\n";
        datos += "nombre: " + nombre + " " + apellido + "\n";
        datos += "fecha nacimiento: " + fechaNacimiento + "\n";
        datos += "direccion: " + direccion + "\n";
        datos += "ciudad: " + ciudadProcedencia + "\n";
        return datos;
    }

    public void registrarDatos(Scanner sc) {
        System.out.print("ingrese el DNI:");
        setDni(sc.nextLine());
        System.out.print("ingrese el nombre de la persona:");
        setNombre(sc.nextLine());
        System.out.print("ingrese el apellido de la persona:");
        setApellido(sc.nextLine());
        System.out.print("ingrese fecha de nacimienyo (dd/mm/aaaa)");
        setFechaNacimiento(sc.nextLine());
        System.out.print("ingrese la direccion: ");
        setDireccion(sc.nextLine());
        System.out.print("ingrese la cuidad en donde vive: ");
        setCiudadProcedencia(sc.nextLine());
    }
}
