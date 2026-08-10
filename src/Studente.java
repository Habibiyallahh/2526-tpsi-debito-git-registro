import java.util.ArrayList;
import java.util.List;


public class Studente {
    private String nome;
    private String matricola;
    private List<Integer> voti;


    public Studente(String nome, String matricola) {
        this.nome = nome;
        this.matricola = matricola;
        this.voti = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getMatricola() {
        return matricola;
    }

    public List<Integer> getVoti() {
        return voti;
    }

    public void aggiungiVoto(int voto) {
        voti.add(voto);
    }

    public double calcolaMedia() {
        if (voti.isEmpty()) {
            return 0;   // caso lista vuota
        }
        int somma = 0;
        for (int v : voti) {
            somma += v;
        }
        return (double) somma / voti.size();
    }

    public void stampaReport() {
        System.out.println("REPORT STUDENTE     ");
        System.out.println("Nome: " + nome);
        System.out.println("Matricola: " + matricola);
        System.out.println("Voti: " + voti);

    }
}
