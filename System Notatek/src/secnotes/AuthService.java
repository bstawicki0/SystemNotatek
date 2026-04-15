package secnotes;

import java.util.HashMap;
import java.util.Map;
import java.security.NoSuchAlgorithmException;

public class AuthService {
    // Prosta symulacja bazy danych za pomocą zmapowanych użytkowników
    private Map<String, User> users;

    public AuthService() {
        this.users = new HashMap<>();
    }

    public boolean register(String username, String password) {
        if (users.containsKey(username)) {
            System.out.println("Błąd: Użytkownik o podanej nazwie już istnieje.");
            return false;
        }

        try {
            // Rejestracja wymaga zapisania zhashowanego hasła
            String hash = CryptoUtils.hashSHA256(password);
            users.put(username, new User(username, hash));
            System.out.println("Rejestracja zakończona sukcesem! Możesz się teraz zalogować.");
            return true;
        } catch (NoSuchAlgorithmException e) {
            System.out.println("Krytyczny błąd kryptograficzny podczas rejestracji: " + e.getMessage());
            return false;
        }
    }

    public User login(String username, String password) {
        User user = users.get(username);
        if (user == null) {
            System.out.println("Błąd: Nieprawidłowa nazwa użytkownika lub hasło.");
            return null;
        }

        try {
            // Weryfikacja hasła poprzez porównanie hashów
            String hash = CryptoUtils.hashSHA256(password);
            if (user.getPasswordHash().equals(hash)) {
                System.out.println("Logowanie udane. Witaj, " + username + "!");
                return user;
            } else {
                System.out.println("Błąd: Nieprawidłowa nazwa użytkownika lub hasło.");
                return null;
            }
        } catch (NoSuchAlgorithmException e) {
            System.out.println("Krytyczny błąd kryptograficzny podczas logowania: " + e.getMessage());
            return null;
        }
    }
}
