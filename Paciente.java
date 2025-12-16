package hospital;

import java.util.*;

public class Paciente extends Persona {
    private String numeroHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private List<String> alergias = new ArrayList<>();

    public String getNumeroHistoriaClinica(){ 
        return numeroHistoriaClinica; 
    }
    public void setNumeroHistoriaClinica(String numeroHistoriaClinica){ 
        this.numeroHistoriaClinica = numeroHistoriaClinica; 
    }

    public String getSexo(){ 
        return sexo; 
    }
    public void setSexo(String sexo){ 
        this.sexo = sexo; 
    }

    public String getGrupoSanguineo(){ 
        return grupoSanguineo; 
    }
    public void setGrupoSanguineo(String grupoSanguineo){ 
        this.grupoSanguineo = grupoSanguineo; 
    }

    public List<String> getAlergias(){ 
        return alergias; 
    }

    @Override
    public void registrarDatos(java.util.Scanner sc){
        super.registrarDatos(sc);
        System.out.print("numero de historia clinica: ");
        setNumeroHistoriaClinica(sc.nextLine());
        System.out.print("Sexo (M/F/O): ");
        setSexo(sc.nextLine());
        System.out.print("Grupo sanguíneo: ");
        setGrupoSanguineo(sc.nextLine());

        System.out.print("¿Tiene alergias? (pon s si es si o n si es no): ");
        String r = sc.nextLine();
        if (r.equalsIgnoreCase("s")) {
            String med;
            do {
                System.out.print("medicamento: ");
                med = sc.nextLine();
                if (!med.equalsIgnoreCase("fin") && med.length() > 0) alergias.add(med);
            } while (!med.equalsIgnoreCase("fin"));
        }
    }

    @Override
    public String imprimirDatosPersona(String datos) {
        datos = super.imprimirDatosPersona(datos);
        datos += "datos de Paciente\n";
        datos += "historia clnica: " + numeroHistoriaClinica + "\n";
        datos += "sexo: " + sexo + "\n";
        datos += "grupo sanguíneo: " + grupoSanguineo + "\n";
        datos += "alergias: " + (alergias.isEmpty()? "ninguna" : String.join(", ", alergias)) + "\n";
        return datos;
    }
}
