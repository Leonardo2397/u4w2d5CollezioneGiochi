package leonardoferrante;




import com.github.javafaker.Faker;
import leonardoferrante.Classi.*;

import java.util.*;
import leonardoferrante.Exceptions.DuplicateException;
import leonardoferrante.Exceptions.InvalidIdException;

public class CollezioneGiochi {
    private List<Videogioco> videogiochi;
    private List<GiocoDaTavolo> giochiDaTavolo;
    private Scanner scanner;
    private Faker faker;

    public CollezioneGiochi() {
        videogiochi = new ArrayList<>();
        giochiDaTavolo = new ArrayList<>();
        scanner = new Scanner(System.in);
        faker = new Faker();
    }

    public static void main(String[] args) {
        CollezioneGiochi app = new CollezioneGiochi();
        app.menu();
    }

    //  MENU
    private void menu() {
        int scelta;
        do {
            System.out.println("\n--- Menu principale ---");
            System.out.println("1. Genera collezione casuale");
            System.out.println("2. Visualizza videogiochi");
            System.out.println("3. Visualizza giochi da tavolo");
            System.out.println("4. Aggiungi videogioco");
            System.out.println("5. Aggiungi gioco da tavolo");
            System.out.println("6. Ricerca per ID");
            System.out.println("7. Ricerca per prezzo");
            System.out.println("8. Ricerca per numero di giocatori");
            System.out.println("9. Rimuovi gioco per ID");
            System.out.println("10. Aggiorna gioco");
            System.out.println("11. Statistiche");
            System.out.println("0. Esci");
            System.out.print("Scelta: ");

            scelta = scanner.nextInt();
            scanner.nextLine();

            switch (scelta) {
                case 1 -> generaCollezioneCasuale(5, 5);
                case 2 -> videogiochi.forEach(System.out::println);
                case 3 -> giochiDaTavolo.forEach(System.out::println);
                case 4 -> aggiungiVideogioco();
                case 5 -> aggiungiGiocoDaTavolo();
                case 6 -> ricercaPerId();
                case 7 -> ricercaPerPrezzo();
                case 8 -> ricercaPerGiocatori();
                case 9 -> rimuoviPerId();
                case 10 -> aggiornaGioco();
                case 11 -> mostraStatistiche();
                case 0 -> System.out.println("Uscita...");
                default -> System.out.println("Scelta non valida");
            }
        } while (scelta != 0);
    }

    //  GENERAZIONE GIOCHI CASUALI
    private void generaCollezioneCasuale(int numVideogiochi, int numGiochiDaTavolo) {
        for (int i = 0; i < numVideogiochi; i++) {
            int id = faker.number().numberBetween(1, 1000);
            String titolo = faker.esports().game();
            int anno = faker.number().numberBetween(1980, 2025);
            double prezzo = faker.number().randomDouble(2, 10, 100);
            String piattaforma = faker.esports().game();
            int durata = faker.number().numberBetween(1, 100);
            String genere = faker.esports().game();

            videogiochi.add(new Videogioco(id, titolo, anno, prezzo, piattaforma, durata, genere));
        }


        // ho usato lorem ipsum sotto consiglio di internet perchè non trovavo un modo
        // du generare giochi da tavolo
        for (int i = 0; i < numGiochiDaTavolo; i++) {
            int id = faker.number().numberBetween(1001, 2000);
            String titolo = faker.lorem().word() + " " + faker.lorem().word();
            int anno = faker.number().numberBetween(1980, 2025);
            double prezzo = faker.number().randomDouble(2, 10, 100);
            int numGiocatori = faker.number().numberBetween(2, 8);
            int durataPartita = faker.number().numberBetween(10, 120);

            giochiDaTavolo.add(new GiocoDaTavolo(id, titolo, anno, prezzo, numGiocatori, durataPartita));
        }

        System.out.println("Collezione generata: " + videogiochi.size() + " videogiochi, "
                + giochiDaTavolo.size() + " giochi da tavolo.");
    }

    //  COLLEZIONE COMPLETA
    private List<Gioco> getCollezioneCompleta() {
        List<Gioco> completa = new ArrayList<>();
        completa.addAll(videogiochi);
        completa.addAll(giochiDaTavolo);
        return completa;
    }

    //AGGIUNGIERE VIDEOGIOCO
    private void aggiungiVideogioco() {
        try {
            System.out.println("id: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            if (getCollezioneCompleta().stream().anyMatch(g -> g.getId() == id))
                throw new DuplicateException("id duplicato");

            System.out.println("Titolo: ");
            String titolo = scanner.nextLine();
            System.out.println("anno pubblicazione: ");
            int anno = scanner.nextInt();
            System.out.print("Prezzo: ");
            double prezzo = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Piattaforma: ");
            String piattaforma = scanner.nextLine();
            System.out.print("Durata gioco: ");
            int durata = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Genere: ");
            String genere = scanner.nextLine();

            videogiochi.add(new Videogioco(id, titolo, anno, prezzo, piattaforma, durata, genere));
            System.out.println("videogioco aggiunto");
        } catch (DuplicateException e) {
            System.out.println(e.getMessage());
        }
    }

    // AGGIUNGI GIOCOP DA TAVOLO
    private void aggiungiGiocoDaTavolo() {
        try {
            System.out.println("id: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            if (getCollezioneCompleta().stream().anyMatch(g -> g.getId() == id))
                throw new DuplicateException("id duplicato");

            System.out.print("Titolo: ");
            String titolo = scanner.nextLine();
            System.out.print("Anno pubblicazione: ");
            int anno = scanner.nextInt();
            System.out.print("Prezzo: ");
            double prezzo = scanner.nextDouble();
            System.out.print("Numero giocatori: ");
            int numGiocatori = scanner.nextInt();
            System.out.print("Durata media partita: ");
            int durata = scanner.nextInt();
            scanner.nextLine();


            giochiDaTavolo.add(new GiocoDaTavolo(id, titolo, anno, prezzo, numGiocatori, durata));
            System.out.println("gioco da tavolo aggiunto");
        } catch (DuplicateException e) {
            System.out.println(e.getMessage());
        }
    }

    // RICERCA PER ID
    private void ricercaPerId() {
        try {
            System.out.println("inserisci id da cercare:  ");
            int id = scanner.nextInt(); scanner.nextLine();
            Gioco g = getCollezioneCompleta().stream()
                    .filter(gioco-> gioco.getId() == id)
                    .findFirst()
                    .orElseThrow(() -> new InvalidIdException("id non trovato"));
            System.out.println("trovato: " + g);
        } catch (InvalidIdException e) {
            System.out.println(e.getMessage());
        }
    }

    // RICERCA PREZZO
    private void ricercaPerPrezzo() {
        System.out.println("prezzo massimo: ");
        double prezzoMax = scanner.nextDouble(); scanner.nextLine();
        List<Gioco> risultati = getCollezioneCompleta().stream()
                .filter(g -> g.getPrezzo() <= prezzoMax)
                .toList();
        risultati.forEach(System.out::println);
    }

    // ricerca numero di giocatori
    private void ricercaPerGiocatori() {
        System.out.println("numero giocatori: ");
        int num = scanner.nextInt(); scanner.nextLine();
        List<GiocoDaTavolo> risultati = giochiDaTavolo.stream()
                .filter(g -> g.getNumeroGiocatori() == num)
                .toList();
        risultati.forEach(System.out::println);
    }

    // rimuovere tramite id
    private void rimuoviPerId() {
        try {
            System.out.println("inserisci id da rimuovere: ");
            int id = scanner.nextInt(); scanner.nextLine();
            boolean removed = videogiochi.removeIf(g -> g.getId() == id) || giochiDaTavolo.removeIf(g -> g.getId() == id);
            if ( !removed) throw new InvalidIdException("id non trovato");
            System.out.println("rimosso con successo");
        } catch (InvalidIdException e) {
            System.out.println(e.getMessage());
        }
    }


    // Aggiornamento di elemento esistente

    private void aggiornaGioco() {
        try {
            System.out.println("id gioco da aggiornare");
            int id = scanner.nextInt(); scanner.nextLine();
            Gioco g = getCollezioneCompleta().stream()
                    .filter(gioco -> gioco.getId() == id)
                    .findFirst()
                    .orElseThrow(() -> new InvalidIdException("id non trovato"));

            System.out.println("nuovo titolo");
            g.setTitolo(scanner.nextLine());
            System.out.println("nuovo anno");
            g.setAnnoPubblicazione(scanner.nextInt());
            System.out.println("nuovo prezzo");
            g.setPrezzo(scanner.nextDouble()); scanner.nextLine();

            if(g instanceof Videogioco v) {
                System.out.println("nuova piattaforma");
                v.setPiattaforma(scanner.nextLine());
                System.out.println("nuova durata: ");
                v.setDurataGioco(scanner.nextInt()); scanner.nextLine();
                System.out.println("nuovo genere: ");
                v.setGenere(scanner.nextLine());
            } else if ( g instanceof  GiocoDaTavolo gdt) {
                System.out.println("nuovo numero giocatori");
                gdt.setNumeroGiocatori(scanner.nextInt());
                System.out.println("nuova durata media partita");
                gdt.setDurataMediaPartita(scanner.nextInt()); scanner.nextLine();
            }

            System.out.println("aggiornamento completo: " + g);
        } catch (InvalidIdException e) {
            System.out.println(e.getMessage());
        }
    }


    // statistiche

    private void mostraStatistiche() {
        long numVideogiochi = videogiochi.size();
        long numGiochiDaTavolo = giochiDaTavolo.size();
        Optional<Gioco> maxPrezzo = getCollezioneCompleta().stream()
                .max(Comparator.comparingDouble(Gioco::getPrezzo));
        double mediaPrezzi = getCollezioneCompleta().stream().mapToDouble(Gioco::getPrezzo)
                .average().orElse(0);

        System.out.println("statistiche");
        System.out.println("videogiochi: " + numVideogiochi);
        System.out.println("giochi da tavolo: " + numGiochiDaTavolo);
        maxPrezzo.ifPresent(g -> System.out.println("gioco più costoso: " + g));
        System.out.println("Prezzo medio collezione: " + mediaPrezzi);
    }
}

