package leonardoferrante.Classi;

public class Videogioco extends Gioco {
    // attributi
    private String piattaforma;
    private int durataGioco;
    private String genere;

    //costruttore
    public Videogioco (int id, String titolo, int annoPubblicazione, double prezzo, String piattaforma, int durataGioco, String genere) {
        super(id,titolo, annoPubblicazione, prezzo);
        this.piattaforma= piattaforma;
        this.durataGioco= durataGioco;
        this.genere= genere;
    }

    // getter setter
    public String getPiattaforma() {
        return piattaforma;
    }

    public int getDurataGioco() {
        return durataGioco;
    }

    public String getGenere() {
        return genere;
    }

    public void setPiattaforma(String piattaforma) {
        this.piattaforma= piattaforma;
    }

    public void setDurataGioco(int durataGioco) {
        this.durataGioco = durataGioco;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    @Override
    public String toString() {
        return super.toString() + ", Piattaforma: " + piattaforma + ", Durata: " + durataGioco + "h, Genere: " + genere;
    }



}
