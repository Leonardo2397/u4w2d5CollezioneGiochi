package leonardoferrante.Classi;

public class GiocoDaTavolo extends Gioco {
    // attributi
    private int numeroGiocatori;
    private int durataMediaPartita;


    // costruttore
    public GiocoDaTavolo(int id, String titolo, int annoPubblicazione, double prezzo, int numeroGiocatori, int durataMediaPartita) {
        super(id, titolo, annoPubblicazione, prezzo);
        this.numeroGiocatori= numeroGiocatori;
        this.durataMediaPartita = durataMediaPartita;
    }

    public int getNumeroGiocatori() {
        return numeroGiocatori;
    }

    public int getDurataMediaPartita() {
        return durataMediaPartita;
    }

    public void setNumeroGiocatori(int numeroGiocatori) {
        this.numeroGiocatori = numeroGiocatori;
    }

    public void setDurataMediaPartita(int durataMediaPartita) {
        this.durataMediaPartita = durataMediaPartita;
    }

    @Override
    public String toString() {
        return super.toString() + ", Giocatori: " + numeroGiocatori + ", Durata media partita: " + durataMediaPartita + " min";
    }
}
