package hospital;
public class CitaMedica{
    private String codigoCita;
    private Paciente paciente;
    private Medico medico;
    private String fecha;
    private String hora;
    private String servicio;

    public CitaMedica(String codigoCita, Paciente paciente, Medico medico, String fecha, String hora, String servicio){
        this.codigoCita = codigoCita;
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.hora = hora;
        this.servicio = servicio;
    }

    public String imprimir(){
        String datos = "cita Medica \n";
        datos += "codigo: " + codigoCita + "\n";
        datos += "paciente: " + paciente.getNombre() + " " + paciente.getApellido() + "DNI " + paciente.getDni() + "\n";
        datos += "médico: " + medico.getNombre() + " " + medico.getApellido() + " " + medico.getEspecialidad() + "Consultorio " + medico.getNumeroConsultorio() + "\n";
        datos += "servicio: " + servicio + "\n";
        datos += "fecha: " + fecha + " " + hora + "\n";
        return datos;
    }
}
