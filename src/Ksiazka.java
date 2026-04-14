public class Ksiazka {
    private String tytul;
    private String autor;
    private int rokWydania;
    private boolean czyDostepna;
    public Ksiazka(String tytul, String autor, int rokWydania) {
        this.tytul = tytul;
        this.autor = autor;
        this.rokWydania = rokWydania;
        this.czyDostepna = true;
    }
    public String getTytul() {
        return tytul;
    }
    public boolean isCzyDostepna() {
        return czyDostepna;
    }
    public void wypozycz() {
        if (czyDostepna) {
            czyDostepna = false;
        } else {
            System.out.println("Książka jest już wypożyczona!");
        }
    }
    public void zwroc() {
        czyDostepna = true;
    }
    @Override
    public String toString() {
        return tytul + " - " + autor + " (" + rokWydania + ") "
                + (czyDostepna ? "[Dostępna]" : "[Wypożyczona]");
    }
}