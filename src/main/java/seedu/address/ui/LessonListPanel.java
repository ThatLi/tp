package seedu.address.ui;

import java.util.List;
import java.util.function.Consumer;

import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import seedu.address.model.person.Person;
import seedu.address.model.sort.LessonRow;

/** Displays one representative lesson per sorted student, numbered in the displayed order. */
public class LessonListPanel {
    private final ListView<LessonRow> root;

    /** Creates a snapshot in the same student order used by indexed commands. */
    public LessonListPanel(List<LessonRow> students) {
        this(students, person -> { });
    }

    /** Creates a sorted list that reports the selected student. */
    public LessonListPanel(List<LessonRow> students, Consumer<Person> onSelection) {
        root = new ListView<>(FXCollections.observableArrayList(students));
        root.getSelectionModel().selectedItemProperty().addListener((observable, oldLesson, lesson) ->
                onSelection.accept(lesson == null ? null : lesson.person()));
        root.getStyleClass().add("lesson-list-panel");
        root.setPlaceholder(new Label("No students to display."));
        root.setCellFactory(list -> new LessonCell());
    }

    public Region getRoot() {
        return root;
    }

    /** Selects the representative lesson for the requested student. */
    public void selectPerson(Person person) {
        for (int index = 0; index < root.getItems().size(); index++) {
            if (root.getItems().get(index).person().equals(person)) {
                if (root.getSelectionModel().getSelectedIndex() != index) {
                    root.getSelectionModel().select(index);
                    root.scrollTo(index);
                }
                return;
            }
        }
        root.getSelectionModel().clearSelection();
    }

    private class LessonCell extends ListCell<LessonRow> {
        @Override
        protected void updateItem(LessonRow lesson, boolean empty) {
            super.updateItem(lesson, empty);
            setText(null);
            setGraphic(null);
            setAccessibleText(null);
            if (!empty && lesson != null) {
                int studentIndex = getIndex() + 1;
                PersonCard card = new PersonCard(lesson.person(), studentIndex, lesson.subject());
                Label slot = new Label(lesson.subject() == null ? "No lesson slot"
                        : lesson.subject().getLessonSlot().toString());
                slot.getStyleClass().add("lesson-slot");
                slot.setMinWidth(Region.USE_PREF_SIZE);
                card.getRoot().setMinWidth(0);
                HBox.setHgrow(card.getRoot(), Priority.ALWAYS);
                HBox row = new HBox(8, card.getRoot(), slot);
                row.setAlignment(Pos.CENTER_LEFT);
                row.getStyleClass().add("lesson-row");
                row.prefWidthProperty().bind(widthProperty().subtract(20));
                setGraphic(row);
                setAccessibleText(card.getRoot().getAccessibleText() + "; Lesson: " + slot.getText());
            }
        }
    }
}
