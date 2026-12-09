package seedu.address.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import seedu.address.model.person.Person;
import seedu.address.model.sort.LessonRow;

/** Displays active students grouped under the subjects they take. */
public class SubjectGroupPanel {
    private final ScrollPane root;
    private final List<PersonCard> cards = new ArrayList<>();

    /** Creates a grouped subject view from the currently displayed students. */
    public SubjectGroupPanel(ObservableList<Person> persons) {
        this(SubjectGrouping.group(persons));
    }

    /** Creates subject groups using the model's sorted lessons and shared student indexes. */
    public SubjectGroupPanel(List<Person> persons, List<LessonRow> orderedLessons) {
        this(SubjectGrouping.group(persons, orderedLessons));
    }

    private SubjectGroupPanel(List<SubjectGrouping.Group> groupedSubjects) {
        this(groupedSubjects, person -> { });
    }

    /** Creates a grouped view that reports the selected student. */
    public SubjectGroupPanel(ObservableList<Person> persons, Consumer<Person> onSelection) {
        this(SubjectGrouping.group(persons), onSelection);
    }

    /** Creates a sorted grouped view that reports the selected student. */
    public SubjectGroupPanel(List<Person> persons, List<LessonRow> lessons, Consumer<Person> onSelection) {
        this(SubjectGrouping.group(persons, lessons), onSelection);
    }

    private SubjectGroupPanel(List<SubjectGrouping.Group> groupedSubjects, Consumer<Person> onSelection) {
        VBox groups = new VBox(12);
        groups.setFillWidth(true);
        for (SubjectGrouping.Group group : groupedSubjects) {
            VBox entries = new VBox(4);
            for (SubjectGrouping.Entry entry : group.entries()) {
                PersonCard card = new PersonCard(entry.person(), entry.displayedIndex(), entry.subject());
                cards.add(card);
                Label lessonSlot = new Label(entry.subject().getLessonSlot().toString());
                lessonSlot.getStyleClass().add("subject-lesson-slot");
                lessonSlot.setMinWidth(Region.USE_PREF_SIZE);
                card.getRoot().setMinWidth(0);
                HBox.setHgrow(card.getRoot(), Priority.ALWAYS);
                HBox row = new HBox(8, card.getRoot(), lessonSlot);
                row.setAlignment(Pos.CENTER_LEFT);
                row.getStyleClass().add("subject-student-row");
                row.setFocusTraversable(true);
                row.setOnMouseClicked(event -> {
                    row.requestFocus();
                    onSelection.accept(entry.person());
                });
                row.setOnKeyPressed(event -> {
                    if (event.getCode() == KeyCode.ENTER || event.getCode() == KeyCode.SPACE) {
                        onSelection.accept(entry.person());
                        event.consume();
                    }
                });
                entries.getChildren().add(row);
            }
            Label heading = new Label(group.displayName());
            heading.getStyleClass().add("subject-group-heading");
            VBox section = new VBox(4, heading, entries);
            section.getStyleClass().add("subject-group");
            groups.getChildren().add(section);
        }

        if (groupedSubjects.isEmpty()) {
            Label emptyMessage = new Label("No subjects found for the active contacts.");
            emptyMessage.getStyleClass().add("subject-group-empty");
            groups.getChildren().add(emptyMessage);
        }

        root = new ScrollPane(groups);
        root.setFitToWidth(true);
        root.setFitToHeight(true);
        root.getStyleClass().add("subject-group-panel");
    }

    public Node getRoot() {
        return root;
    }

    /** Highlights the selected student's index in each subject group without moving the scroll position. */
    public void selectPerson(Person person) {
        cards.forEach(card -> card.setSelected(card.person.equals(person)));
    }

}
