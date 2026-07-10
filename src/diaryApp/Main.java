package diaryApp;

import java.util.Scanner;

public class Main {

    private static final Scanner input = new Scanner(System.in);

    public static String input(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    public static int inputCollector(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(input.nextLine().trim());
    }

    public static void println(String message) {
        System.out.println(message);
    }

    public static void main(String[] args) {

        Diaries diaries = new Diaries();

        while (true) {

            println("""
            ==========================
            DIARY APPLICATION
            ==========================
            1. Create Diary
            2. Delete Diary
            3. Find Diary
            4. Unlock Diary
            5. Lock Diary
            6. Create Entry
            7. Find Entry
            8. Update Entry
            9. Delete Entry
            0. Exit
            """);
            int option = inputCollector("Select an option: ");

            switch (option) {

                case 1:
                    try {
                        String username = input("Enter Username: ");
                        String password = input("Enter Password: ");
                        diaries.add(username, password);
                        println("Diary created successfully.");
                    } catch (Exception e) {
                        println(e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        String username = input("Enter Username: ");
                        String password = input("Enter Password: ");
                        diaries.delete(username, password);
                        println("Diary deleted successfully.");
                    } catch (Exception e) {
                        println(e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        String username = input("Enter Username: ");
                        Diary diary = diaries.findByUsername(username);
                        println("Diary belonging to "
                                + diary.getUsername() + " was found.");
                    } catch (Exception e) {
                        println(e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        String username = input("Enter Username: ");
                        String password = input("Enter Password: ");
                        Diary diary = diaries.findByUsername(username);
                        diary.unlockDiary(password);
                        println("Diary unlocked successfully.");
                    } catch (Exception e) {
                        println(e.getMessage());
                    }
                    break;

                case 5:
                    try {
                        String username = input("Enter Username: ");
                        Diary diary = diaries.findByUsername(username);
                        diary.lockDiary();
                        println("Diary locked successfully.");
                    } catch (Exception e) {
                        println(e.getMessage());
                    }
                    break;

                case 6:
                    try {
                        String username = input("Enter Username: ");
                        String password = input("Enter Password: ");
                        Diary diary = diaries.findByUsername(username);
                        diary.unlockDiary(password);
                        String title = input("Enter Entry Title: ");
                        String body = input("Enter Entry Body: ");
                        diary.createEntry(title, body);

                        println("Entry created successfully.");
                    } catch (Exception e) {
                        println(e.getMessage());
                    }
                    break;

                case 7:
                    try {
                        String username = input("Enter Username: ");
                        Diary diary = diaries.findByUsername(username);
                        int id = inputCollector("Enter Entry ID: ");
                        Entry entry = diary.findEntryById(id);

                        println("""
            ===== ENTRY =====
            Title: %s
            
            Body:
            %s
            """.formatted(entry.getTitle(), entry.getBody()));

                    } catch (Exception e) {
                        println(e.getMessage());
                    }
                    break;

                case 8:
                    try {
                        String username = input("Enter Username: ");
                        String password = input("Enter Password: ");
                        Diary diary = diaries.findByUsername(username);
                        diary.unlockDiary(password);
                        int id = inputCollector("Enter Entry ID: ");
                        String title = input("Enter New Title: ");
                        String body = input("Enter New Body: ");
                        diary.updateEntry(id, title, body);
                        println("Entry updated successfully.");
                    } catch (Exception e) {
                        println(e.getMessage());
                    }
                    break;

                case 9:
                    try {
                        String username = input("Enter Username: ");
                        String password = input("Enter Password: ");
                        Diary diary = diaries.findByUsername(username);
                        diary.unlockDiary(password);
                        int id = inputCollector("Enter Entry ID: ");
                        diary.deleteEntry();
                        println("Entry deleted successfully.");
                    } catch (Exception e) {
                        println(e.getMessage());
                    }
                    break;

                case 0:
                    println("Thank you for using Diary App.");
                    input.close();
                    return;

                default:
                    println("Invalid option.");
            }
        }
    }
}
