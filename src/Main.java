import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quanti studenti vuoi registrare? ");
        int numeroStudenti = scanner.nextInt();
        scanner.nextLine(); // pulisce il buffer

        Studente[] studenti = new Studente[numeroStudenti];

        for (int i = 0; i < numeroStudenti; i++) {
            System.out.println("\n--- Studente " + (i + 1) + " ---");

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Matricola: ");
            String matricola = scanner.nextLine();

            studenti[i] = new Studente(nome, matricola);

            System.out.print("Quanti voti vuoi inserire per questo studente? ");
            int numeroVoti = scanner.nextInt();

            for (int j = 0; j < numeroVoti; j++) {
                System.out.print("Inserisci voto " + (j + 1) + ": ");
                int voto = scanner.nextInt();
                studenti[i].aggiungiVoto(voto);
            }
            scanner.nextLine(); // pulisce il buffer
        }

        System.out.println("\n RISULTATI");
        for (Studente s : studenti) {
            s.stampaReport();
        }

    }
}



