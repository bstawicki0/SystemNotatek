package secnotes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthService authService = new AuthService();
        NoteService noteService = new NoteService();
        User loggedUser = null;

        System.out.println("=========================================");
        System.out.println("  Bezpieczny System Przechowywania Notatek");
        System.out.println("=========================================");

        while (true) {
            if (loggedUser == null) {
                System.out.println("\n[MENU GŁÓWNE]");
                System.out.println("1. Rejestracja nowego użytkownika");
                System.out.println("2. Logowanie do systemu");
                System.out.println("3. Zakończ program");
                System.out.print("Twój wybor: ");

                String option = scanner.nextLine();
                switch (option) {
                    case "1":
                        System.out.print("Podaj nazwę użytkownika do rejestracji: ");
                        String regUser = scanner.nextLine();
                        System.out.print("Podaj bezpieczne hasło: ");
                        String regPass = scanner.nextLine();
                        authService.register(regUser, regPass);
                        break;
                    case "2":
                        System.out.print("Nazwa użytkownika: ");
                        String loginUser = scanner.nextLine();
                        System.out.print("Hasło: ");
                        String loginPass = scanner.nextLine();
                        loggedUser = authService.login(loginUser, loginPass);
                        break;
                    case "3":
                        System.out.println("Bezpieczne zamykanie aplikacji. Do widzenia!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Nie rozumiem. Zły wybór.");
                }
            } else {
                System.out.println("\n[MENU UŻYTKOWNIKA - " + loggedUser.getUsername() + "]");
                System.out.println("1. Dodaj nową tajną notatkę");
                System.out.println("2. Wyszukaj frazę w swoich notatkach");
                System.out.println("3. Wyświetl wszystkie swoje odszyfrowane notatki");
                System.out.println("4. Wyloguj się");
                System.out.print("Twój wybor: ");

                String option = scanner.nextLine();
                switch (option) {
                    case "1":
                        System.out.print("Wpisz treść notatki do zaszyfrowania: ");
                        String content = scanner.nextLine();
                        noteService.addNote(loggedUser, content);
                        break;
                    case "2":
                        System.out.print("Pokaż frazę tekstu do wyszukania: ");
                        String query = scanner.nextLine();
                        noteService.searchNotes(loggedUser, query);
                        break;
                    case "3":
                        noteService.viewAllNotes(loggedUser);
                        break;
                    case "4":
                        System.out.println("Konto wylogowane. Pamięć zachowana w sesji (szyfrowana).");
                        loggedUser = null;
                        break;
                    default:
                        System.out.println("Opcja nie istnieje. Spróbuj powtórnie.");
                }
            }
        }
    }
}
