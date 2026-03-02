import java.time.LocalDate;
import java.util.ArrayList;

public class Insegnante extends Persona {

    private ArrayList<Materia> materieInsegnate;

    public Insegnante(String nome, String cognome, LocalDate dataDiNascita) {
        super(nome, cognome, dataDiNascita);
        materieInsegnate = new ArrayList<>();
    }

    public void aggiungiMateria(Materia materia) {
        materieInsegnate.add(materia);
    }

    public ArrayList<Materia> getMaterieInsegnate() {
        return materieInsegnate;
    }
}
