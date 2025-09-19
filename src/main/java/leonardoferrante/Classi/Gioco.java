package leonardoferrante.Classi;

public abstract class Gioco {
    // attributi
    private int id;
    private String titolo;
    private int annoPubblicazione;
    private double prezzo;


    // costruttore
    public Gioco(int id, String titolo, int annoPubblicazione, double prezzo) {
        this.id= id;
        this.titolo = titolo;
        this.annoPubblicazione=annoPubblicazione;
        this.prezzo= prezzo;
    }

    // getter setter
    public int getId() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    public int getAnnoPubblicazione() {
        return annoPubblicazione;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setTitolo(String titolo) {
        this.titolo= titolo;
    }

    public void setAnnoPubblicazione(int annoPubblicazione) {
        this.annoPubblicazione= annoPubblicazione;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo= prezzo;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Titolo: " + titolo + ", Anno: " + annoPubblicazione + ", Prezzo: " + prezzo;
    }

}
