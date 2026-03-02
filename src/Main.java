import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Materia matematica = new Materia("Matematica", "MAT");
        Materia italiano = new Materia("Italiano", "ITA");

        Studente studente = new Studente("Chris", "Meka",
                LocalDate.of(2007, 9, 28));

        studente.aggiungiVoto(new Voto(LocalDate.now(), matematica, 7));
        studente.aggiungiVoto(new Voto(LocalDate.now(), italiano, 7));

        Insegnante insegnante = new Insegnante("Maria", "Bianchi",
                LocalDate.of(1980, 3, 22));

        insegnante.aggiungiMateria(matematica);
        insegnante.aggiungiMateria(italiano);

        System.out.println("Media studente: " + studente.calcolaMedia());
    }
}
