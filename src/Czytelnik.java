import java.util.ArrayList;
public class Czytelnik {
    private String imie;
    private String nazwisko;
    private int id;
    private ArrayList<Ksiazka> listaWypozyczonychKsiazek;
    public Czytelnik(String imie, String nazwisko, int id) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.id = id;
        this.listaWypozyczonychKsiazek = new ArrayList<>();
    }
    public int getId() {
        return id;
    }
    public void wypozyczKsiazke(Ksiazka k) {
        if (k.isCzyDostepna()) {
            k.wypozycz();
            listaWypozyczonychKsiazek.add(k);
            System.out.println("Wypożyczono książkę: " + k.getTytul());
        } else {
            System.out.println("Nie można wypożyczyć – książka niedostępna.");
        }
    }
    public void oddajKsiazke(Ksiazka k) {
        if (listaWypozyczonychKsiazek.contains(k)) {
            k.zwroc();
            listaWypozyczonychKsiazek.remove(k);
            System.out.println("Zwrócono książkę: " + k.getTytul());
        } else {
            System.out.println("Ta książka nie jest wypożyczona przez tego czytelnika.");
        }
    }
    public void wyswietlWypozyczoneKsiazki() {
        System.out.println("Wypożyczone książki:");
        for (Ksiazka k : listaWypozyczonychKsiazek) {
            System.out.println(k);
        }
    }
    @Override
    public String toString() {
        return id + ": " + imie + " " + nazwisko;
    }
}