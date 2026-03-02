import java.time.LocalDate;
import java.util.ArrayList;

public class Studente extends Persona {

    private ArrayList<Voto> voti;

    public Studente(String nome, String cognome, LocalDate dataDiNascita) {
        super(nome, cognome, dataDiNascita);
        voti = new ArrayList<>();
    }

    public void aggiungiVoto(Voto voto) {
        voti.add(voto);
    }

    public ArrayList<Voto> getVoti() {
        return voti;
    }

    public double calcolaMedia() {
        if (voti.size() == 0) {
            return 0;
        }

        double somma = 0;

        for (int i = 0; i < voti.size(); i++) {
            somma += voti.get(i).getValore();
        }

        return somma / voti.size();
    }
}