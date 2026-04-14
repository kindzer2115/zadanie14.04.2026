import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Biblioteka biblioteka = new Biblioteka();

        biblioteka.dodajKsiazke(new Ksiazka("Pan Tadeusz", "Adam Mickiewicz", 1800));
        biblioteka.dodajKsiazke(new Ksiazka("Lalka", "Bolesław Prus", 1800));
        biblioteka.dodajCzytelnika(new Czytelnik("Jan", "Kowalski", 1));
        biblioteka.dodajCzytelnika(new Czytelnik("Anna", "Nowak", 2));
        Scanner scanner = new Scanner(System.in);
        int wybor;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Dodaj książkę");
            System.out.println("2. Dodaj czytelnika");
            System.out.println("3. Wypożycz książkę");
            System.out.println("4. Oddaj książkę");
            System.out.println("5. Wyświetl książki");
            System.out.println("6. Wyjście");
            System.out.print("Wybierz opcję: ");
            wybor = scanner.nextInt();
            scanner.nextLine();
            switch (wybor) {
                case 1:
                    System.out.print("Tytuł: ");
                    String tytul = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();
                    System.out.print("Rok: ");
                    int rok = scanner.nextInt();
                    biblioteka.dodajKsiazke(new Ksiazka(tytul, autor, rok));
                    break;
                case 2:
                    System.out.print("Imię: ");
                    String imie = scanner.nextLine();
                    System.out.print("Nazwisko: ");
                    String nazwisko = scanner.nextLine();
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    biblioteka.dodajCzytelnika(new Czytelnik(imie, nazwisko, id));
                    break;
                case 3:
                    System.out.print("Podaj ID czytelnika: ");
                    int idW = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Podaj tytuł książki: ");
                    String tytulW = scanner.nextLine();
                    Czytelnik c = biblioteka.znajdzCzytelnika(idW);
                    Ksiazka k = biblioteka.znajdzKsiazke(tytulW);
                    if (c != null && k != null) {
                        c.wypozyczKsiazke(k);
                    } else {
                        System.out.println("Nie znaleziono czytelnika lub książki.");
                    }
                    break;
                case 4:
                    System.out.print("Podaj ID czytelnika: ");
                    int idZ = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Podaj tytuł książki: ");
                    String tytulZ = scanner.nextLine();
                    Czytelnik cz = biblioteka.znajdzCzytelnika(idZ);
                    Ksiazka kz = biblioteka.znajdzKsiazke(tytulZ);
                    if (cz != null && kz != null) {
                        cz.oddajKsiazke(kz);
                    }
                    break;
                case 5:
                    biblioteka.wyswietlWszystkieKsiazki();
                    break;
                case 6:
                    System.out.println("Koniec programu.");
                    break;
                default:
                    System.out.println("Niepoprawna opcja!");
            }
        } while (wybor != 6);
        scanner.close();
    }
}