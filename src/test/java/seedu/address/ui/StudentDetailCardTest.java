package seedu.address.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import seedu.address.model.person.Person;
import seedu.address.testutil.PersonBuilder;

public class StudentDetailCardTest extends FxTestSupport {
    @Test
    public void selection_displaysProfileAndClearsStaleDetails() throws Exception {
        runOnFxThread(() -> {
            StudentDetailCard card = new StudentDetailCard();
            Person person = new PersonBuilder().withName("John Doe").withOutstandingAmount("20")
                    .withSubjects("Math", "English", "Science").withTags("Sec 3", "House", "Revision").build();
            card.showPerson(person);
            Scene scene = new Scene(card.getRoot());
            scene.getStylesheets().add(getClass().getResource("/view/TuteeDex.css").toExternalForm());
            card.getRoot().resize(269, 360);
            card.getRoot().applyCss();
            card.getRoot().layout();
            assertEquals(66, ((Label) card.getRoot().lookup("#detailAddress")).getHeight(), 1);
            assertTrue(card.getRoot().lookup("#detailAddress").lookup(".text").getLayoutBounds().getHeight() > 45,
                    "The address must display two lines before truncating");
            assertEquals("John Doe", ((Label) card.getRoot().lookup("#detailName")).getText());
            assertEquals("$20", ((Label) card.getRoot().lookup("#detailBalance")).getText());
            assertEquals(person.getPhone().value, ((Label) card.getRoot().lookup("#detailPhone")).getText());
            assertNotNull(card.getRoot().lookup(".subject-overflow"));
            assertNotNull(card.getRoot().lookup(".tag-overflow"));
            assertTrue(card.getRoot().getAccessibleText().contains("Science"));
            card.showPerson(new PersonBuilder().withOutstandingAmount("0.00").build());
            assertNull(card.getRoot().lookup(".subject-overflow"));
            assertNull(card.getRoot().lookup(".tag-overflow"));
            assertTrue(card.getRoot().lookup("#detailBalance").getStyleClass().contains("balance-paid"));
            assertEquals("PAID", ((Label) card.getRoot().lookup("#detailBalance")).getText());
            card.showPerson(person);
            assertEquals("$20", ((Label) card.getRoot().lookup("#detailBalance")).getText());
            card.showPerson(null);
            assertNull(card.getRoot().lookup("#detailPhone"));
        });
    }
}
