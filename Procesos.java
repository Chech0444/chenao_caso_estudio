package hospital;

public class Procesos {
    private java.util.Scanner sc = new java.util.Scanner(System.in);
    private ModeloDatos modelo = new ModeloDatos();

    public Procesos() { menu(); }

    private void menu() {
        String op;
        do {
            System.out.println("\n MENU");
            System.out.println("1. registrar Paciente");
            System.out.println("2. registrar Empleado (Eventual / Planilla / Medico)");
            System.out.println("3. registrar Cita Medica");
            System.out.println("4. imprimir Información");
            System.out.println("0. salir");
            System.out.print("Opcion: ");
            op = sc.nextLine();
            if (op.equals("1")) registrarPaciente();
            else if (op.equals("2")) registrarEmpleado();
            else if (op.equals("3")) registrarCita();
            else if (op.equals("4")) imprimir();
        } while (!op.equals("0"));
    }

    private void registrarPaciente() {
        Paciente p = new Paciente();
        p.registrarDatos(sc);
        modelo.registrarPersona(p);
        System.out.println("paciente registrado");
    }

    private void registrarEmpleado() {
        System.out.println("tipo: 1) eventual  2) planilla  3) medico");
        String t = sc.nextLine();
        if (t.equals("1")) {
            EmpleadoEventual e = new EmpleadoEventual();
            e.registrarDatos(sc);
            modelo.registrarPersona(e);
            System.out.println("eventual registrado");
        } else if (t.equals("2")) {
            EmpleadoPlanilla e = new EmpleadoPlanilla();
            e.registrarDatos(sc);
            modelo.registrarPersona(e);
            System.out.println("planilla registrado");
        } else if (t.equals("3")) {
            Medico m = new Medico();
            m.registrarDatos(sc);
            modelo.registrarPersona(m);
            System.out.println("medico registrado");
        }
    }

    private void registrarCita() {
        System.out.print("DNI del paciente: ");
        String dni = sc.nextLine();
        Paciente p = modelo.buscarPacientePorDni(dni);
        if (p == null) { System.out.println("paciente no encontrado."); return; }

        System.out.print("nombre del medico: ");
        String nom = sc.nextLine();
        Medico m = modelo.buscarMedicoPorNombre(nom);
        if (m == null) { System.out.println("medico no encontrado"); return; }

        System.out.print("servicio: "); String servicio = sc.nextLine();
        System.out.print("fecha (AAAA-MM-DD): "); String fecha = sc.nextLine();
        System.out.print("hora (HH:MM): "); String hora = sc.nextLine();

        String codigo = java.util.UUID.randomUUID().toString().substring(0, 8);
        CitaMedica c = new CitaMedica(codigo, p, m, fecha, hora, servicio);
        modelo.registrarCita(c);
        System.out.println("cita registrada.");
    }

    private void imprimir() {
        System.out.println("1) pacientes  2) eventuales  3) planilla(medicos)  4) medicos  5) citas");
        String op = sc.nextLine();
        if (op.equals("1")) modelo.imprimirPacientes();
        else if (op.equals("2")) modelo.imprimirEventuales();
        else if (op.equals("3")) modelo.imprimirPlanillaIncluyendoMedicos();
        else if (op.equals("4")) modelo.imprimirMedicos();
        else if (op.equals("5")) modelo.imprimirCitas();
    }
}
