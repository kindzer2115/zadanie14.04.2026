import java.util.ArrayList;

public class Biblioteka {

    private ArrayList<Ksiazka> listaKsiazek = new ArrayList<>();

    private ArrayList<Czytelnik> listaCzytelnikow = new ArrayList<>();

    public void dodajKsiazke(Ksiazka k) {

        listaKsiazek.add(k);

    }

    public void dodajCzytelnika(Czytelnik c) {

        listaCzytelnikow.add(c);

    }

    public Ksiazka znajdzKsiazke(String tytul) {

        for (Ksiazka k : listaKsiazek) {

            if (k.getTytul().equalsIgnoreCase(tytul)) {

                return k;

            }

        }

        return null;

    }

    public Czytelnik znajdzCzytelnika(int id) {

        for (Czytelnik c : listaCzytelnikow) {

            if (c.getId() == id) {

                return c;

            }

        }

        return null;

    }

    public void wyswietlDostepneKsiazki() {

        System.out.println("Dostępne książki:");

        for (Ksiazka k : listaKsiazek) {

            if (k.isCzyDostepna()) {

                System.out.println(k);

            }

        }

    }

    public void wyswietlWszystkieKsiazki() {

        for (Ksiazka k : listaKsiazek) {

            System.out.println(k);

        }

    }

}
