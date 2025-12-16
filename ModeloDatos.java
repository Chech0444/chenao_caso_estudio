package hospital;
public class ModeloDatos{
    private java.util.Map<String, Paciente> pacientesPorDni = new java.util.HashMap<>();
    private java.util.Map<String, EmpleadoEventual> eventualesPorDni = new java.util.HashMap<>();
    private java.util.Map<String, EmpleadoPlanilla> planillaPorDni = new java.util.HashMap<>();
    private java.util.Map<String, Medico> medicosPorNombre = new java.util.HashMap<>();
    private java.util.Map<String, Medico> medicosPorDni = new java.util.HashMap<>();
    private java.util.List<CitaMedica> citas = new java.util.ArrayList<>();

    public void registrarPersona(Paciente p){ 
        pacientesPorDni.put(p.getDni(), p); 
    }
    public void registrarPersona(EmpleadoEventual e){ 
        eventualesPorDni.put(e.getDni(), e); 
    }
    public void registrarPersona(EmpleadoPlanilla e){
         if (!(e instanceof Medico)) planillaPorDni.put(e.getDni(), e); 
    }
    public void registrarPersona(Medico m){ 
        medicosPorDni.put(m.getDni(), m); medicosPorNombre.put(m.getNombre().toLowerCase(), m); 
    }

    public Paciente buscarPacientePorDni(String dni){ 
        return pacientesPorDni.get(dni); 
    }
    public Medico buscarMedicoPorNombre(String nombre){ 
        return medicosPorNombre.get(nombre.toLowerCase()); 
    }

    public void imprimirPacientes(){ 
        if (pacientesPorDni.isEmpty()){ 
            System.out.println("no hay pacientes registrados"); return; 
        } for (Paciente p : pacientesPorDni.values()) System.out.println(p.imprimirDatosPersona("")); 
    }

    public void imprimirEventuales(){ 
        if (eventualesPorDni.isEmpty()) {
             System.out.println("no hay empleados eventuales registrados"); return; 
        } for (EmpleadoEventual e : eventualesPorDni.values()) System.out.println(e.imprimirDatosPersona("")); 
    }

    public void imprimirPlanillaIncluyendoMedicos(){
        if (planillaPorDni.isEmpty() && medicosPorDni.isEmpty()) {
            System.out.println("No hay empleados de planilla ni medicos"); return; 
        }
        if (planillaPorDni.isEmpty()){ 
            System.out.println("\n empleados por planilla "); 
            for (EmpleadoPlanilla e : planillaPorDni.values()) System.out.println(e.imprimirDatosPersona("")); 
        }
        if (medicosPorDni.isEmpty()){ 
            System.out.println("\n Medicos registrados"); 
            for (Medico m : medicosPorDni.values()) System.out.println(m.imprimirDatosPersona("")); 
        }
    }
    public void imprimirMedicos() { if (medicosPorDni.isEmpty()){
        System.out.println("no hay medicos registrados"); return; 
    } for (Medico m : medicosPorDni.values()) System.out.println(m.imprimirDatosPersona("")); 
}

    public void registrarCita(CitaMedica c){
         citas.add(c); 
    }
    public void imprimirCitas(){ 
        if (citas.isEmpty()) {
            System.out.println("no hay citas registradas"); return; 
        } for (CitaMedica c : citas) System.out.println(c.imprimir()); 
    }
}
