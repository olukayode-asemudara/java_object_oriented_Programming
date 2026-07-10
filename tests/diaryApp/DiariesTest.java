package diaryApp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiariesTest {

    private Diaries diaries;

    @BeforeEach
    void setUp() {
        diaries = new Diaries();
    }

    @Test
    void addDiaryTest() {
        diaries.add("Olukayode", "1234");
        Diary diary = diaries.findByUsername("Olukayode");
        assertEquals("Olukayode", diary.getUsername());
    }

    @Test
    void findDiaryByUsernameTest() {
        diaries.add("Olukayode", "1212");
        Diary diary = diaries.findByUsername("Olukayode");
        assertEquals("Olukayode", diary.getUsername());
    }

    @Test
    void deleteDiaryTest() {
        diaries.add("Olukayode", "1234");
        diaries.delete("Olukayode", "1234");
        assertThrows(IllegalArgumentException.class,
                () -> diaries.findByUsername("Olukayode"));
    }

    @Test
    void cannotDeleteDiaryWithWrongPasswordTest() {
        diaries.add("Olukayode", "1234");
        assertThrows(IllegalArgumentException.class,
                () -> diaries.delete("Olukayode", "0000"));
    }

    @Test
    void duplicateUsernameThrowsExceptionTest() {
        diaries.add("Olukayode", "1234");
        assertThrows(IllegalArgumentException.class,
                () -> diaries.add("Olukayode", "9999"));
    }

    @Test
    void searchingForUnknownDiaryThrowsExceptionTest() {
        assertThrows(IllegalArgumentException.class,
                () -> diaries.findByUsername("Unknown"));
    }
}