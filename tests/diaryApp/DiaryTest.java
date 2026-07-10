package diaryApp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiaryTest {

    private Diary diary;
    @BeforeEach
    void setUp() {
        diary = new Diary("Olukayode", "1234");
    }

    @Test
    void diaryIsLockedImmediatelyAfterCreationTest() {
        assertTrue(diary.isLocked());
    }

    @Test
    void unlockDiaryWithCorrectPasswordTest() {
        diary.unlockDiary("1234");
        assertFalse(diary.isLocked());
    }

    @Test
    void unlockDiaryWithWrongPasswordThrowsExceptionTest() {
        assertThrows(IllegalArgumentException.class,
                () -> diary.unlockDiary("4321"));
    }

    @Test
    void lockDiaryAfterUnlockingTest() {
        diary.unlockDiary("1234");
        diary.lockDiary();
        assertTrue(diary.isLocked());
    }

    @Test
    void createEntryWhenDiaryIsUnlockedTest() {
        diary.unlockDiary("1234");
        diary.createEntry("Glass ceiling Effect", "the invisible, unwritten barrier that prevents qualified women and minorities from advancing to top corporate leadership and executive positions. ");
        Entry entry = diary.findEntryById(1);
        assertEquals("Java", entry.getTitle());
    }

    @Test
    void cannotCreateEntryWhenDiaryIsLockedTest() {
        assertThrows(IllegalStateException.class,
                () -> diary.createEntry("Boy on a swing", "Boy on a swing' is a poem that places infernal racial discrimination on a moral slab"));
    }

    @Test
    void findEntryByIdReturnsCorrectEntryTest() {
        diary.unlockDiary("1234");
        diary.createEntry("Sun Rising", "Busy old fool, unruly Sun, Why dost thou thus, Through windows, and through curtains, call on us? Must to thy motions lovers' seasons run?");
        Entry entry = diary.findEntryById(1);
        assertEquals(1, entry.getId());
    }

    @Test
    void updateEntryChangesTitleAndBodyTest() {
        diary.unlockDiary("1234");
        diary.createEntry("Ambassadors of poverty", "Ambassadors of poverty are The corrupt masters of the economy With their head abroad And anus at home Patriots in reverse order");
        diary.updateEntry(1, "Boy on a swing", "Boy on a swing' is a poem that places infernal racial discrimination on a moral slab");
        Entry entry = diary.findEntryById(1);
        assertAll(
                () -> assertEquals("New", entry.getTitle()),
                () -> assertEquals("New Body", entry.getBody())
        );
    }

    @Test
    void deletingEntryRemovesItFromDiaryTest() {
        diary.unlockDiary("1234");
        diary.createEntry("Old man and the sea", "He was an old man who fished alone in a skiff in the Gulf Stream and he had gone eighty-four days now without taking a fish");
        diary.deleteEntry();
        assertThrows(IllegalArgumentException.class,
                () -> diary.findEntryById(1));
    }
}