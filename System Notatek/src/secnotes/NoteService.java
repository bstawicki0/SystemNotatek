package secnotes;

import java.util.ArrayList;
import java.util.List;
import javax.crypto.SecretKey;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;

public class NoteService {
    // Prosta symulacja bezpiecznej bazy notatek
    private List<Note> notes;
    private SecretKey aesKey;

    public NoteService() {
        this.notes = new ArrayList<>();
        try {
            // Generujemy klucz szyfrujący przy uruchomieniu usługi
            this.aesKey = CryptoUtils.generateAESKey();
        } catch (NoSuchAlgorithmException e) {
            System.err.println("Problem z inicjalizacją systemu szyfrowania: " + e.getMessage());
            System.exit(1);
        }
    }

    public void addNote(User user, String content) {
        try {
            // Przed zapisem szyfrujemy treść
            String encrypted = CryptoUtils.encryptAES(content, aesKey);
            notes.add(new Note(user.getUsername(), encrypted));
            System.out.println("Notatka w pomyślnie zaszyfrowana algorytmem AES i bezpiecznie zapisana.");
        } catch (GeneralSecurityException e) {
            System.out.println("Błąd kryptograficzny podczas szyfrowania notatki AES: " + e.getMessage());
        }
    }

    public void searchNotes(User user, String query) {
        System.out.println("Wyniki wyszukiwania dla '" + query + "':");
        boolean found = false;

        for (Note note : notes) {
            // Pokaż notatki tylko zalogowanego użytkownika
            if (note.getUsername().equals(user.getUsername())) {
                try {
                    // Odszyfrowujemy w pamięci operacyjnej do przeszukania
                    String decrypted = CryptoUtils.decryptAES(note.getEncryptedContent(), aesKey);
                    if (decrypted.toLowerCase().contains(query.toLowerCase())) {
                        System.out.println("- " + decrypted);
                        found = true;
                    }
                } catch (GeneralSecurityException e) {
                    System.out.println("Błąd przy odszyfrowywaniu notatki: " + e.getMessage());
                }
            }
        }

        if (!found) {
            System.out.println("Nie znaleziono notatek zawierających podaną frazę (bądź są uszkodzone).");
        }
    }

    public void viewAllNotes(User user) {
        System.out.println("Twoje notatki:");
        boolean found = false;

        for (Note note : notes) {
            if (note.getUsername().equals(user.getUsername())) {
                try {
                    String decrypted = CryptoUtils.decryptAES(note.getEncryptedContent(), aesKey);
                    System.out.println("- " + decrypted);
                    found = true;
                } catch (GeneralSecurityException e) {
                    System.out.println("Nie udało się odszyfrować notatki o błędnej kryptografii: " + e.getMessage());
                }
            }
        }

        if (!found) {
            System.out.println("Brak notatek do wyświetlenia.");
        }
    }
}
