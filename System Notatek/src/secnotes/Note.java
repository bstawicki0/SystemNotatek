package secnotes;

public class Note {
    private String username;
    private String encryptedContent;

    public Note(String username, String encryptedContent) {
        this.username = username;
        this.encryptedContent = encryptedContent;
    }

    public String getUsername() {
        return username;
    }

    public String getEncryptedContent() {
        return encryptedContent;
    }
}
