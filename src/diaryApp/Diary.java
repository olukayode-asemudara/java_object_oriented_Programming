package diaryApp;

import java.util.ArrayList;
import java.util.List;

public class Diary {

    private String username;
    private String password;
    private boolean isLocked;
    private List<Entry> entries;

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList<>();
    }

    public void unlockDiary(String password) {
        if (!this.password.equals(password)) {
            throw new IllegalArgumentException("Incorrect password");
        }
        isLocked = false;
    }

    public void lockDiary() {
        isLocked = true;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void createEntry(String title, String body) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }
        int id = entries.size() + 1;
        entries.add(new Entry(id, title, body));
    }

    public void deleteEntry() {
        if (!entries.isEmpty()) {
            entries.remove(entries.size() - 1);
        }
    }

    public Entry findEntryById(int id) {
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        throw new IllegalArgumentException("Entry not found");
    }

    public void updateEntry(int id, String title, String body) {
        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }
        Entry entry = findEntryById(id);
        entry.setTitle(title);
        entry.setBody(body);
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}