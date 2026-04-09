import java.util.ArrayList;
import java.util.PriorityQueue;

public class Clinica {
    private PriorityQueue<Paciente> colaPAcinetes;
    public Clinica(){
        colaPAcinetes = new PriorityQueue<>();
    }

    public void encolar(Paciente p){
        colaPAcinetes.add(p);
    }

    public Paciente desEncolar() throws Exception {
        if (colaPAcinetes.isEmpty()){
            throw new Exception("No hay Elementos ");}
        return colaPAcinetes.poll();
    }
    public ArrayList<Paciente> listarPacientes(){
        return new ArrayList<>(colaPAcinetes);
    }

}
