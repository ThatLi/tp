package seedu.address.ui;

import java.util.function.Consumer;
import java.util.logging.Logger;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.Region;
import seedu.address.commons.core.LogsCenter;
import seedu.address.model.person.Person;

/**
 * Panel containing the list of persons.
 */
public class PersonListPanel extends UiPart<Region> {
    private static final String FXML = "PersonListPanel.fxml";
    private final Logger logger = LogsCenter.getLogger(PersonListPanel.class);

    @FXML
    private ListView<Person> personListView;

    /**
     * Creates a {@code PersonListPanel} with the given {@code ObservableList}.
     */
    public PersonListPanel(ObservableList<Person> personList) {
        this(personList, person -> { });
    }

    /** Creates a live list that reports mouse and keyboard selection. */
    public PersonListPanel(ObservableList<Person> personList, Consumer<Person> onSelection) {
        super(FXML);
        personListView.getSelectionModel().selectedItemProperty().addListener((observable, oldPerson, person) ->
                onSelection.accept(person));
        personListView.setItems(personList);
        personListView.setCellFactory(listView -> new PersonListViewCell());
    }

    /** Selects and reveals the student requested by the detail card. */
    public void selectPerson(Person person) {
        if (!java.util.Objects.equals(personListView.getSelectionModel().getSelectedItem(), person)) {
            personListView.getSelectionModel().select(person);
            if (person != null) {
                personListView.scrollTo(person);
            }
        }
    }

    /**
     * Custom {@code ListCell} that displays the graphics of a {@code Person} using a {@code PersonCard}.
     */
    class PersonListViewCell extends ListCell<Person> {
        @Override
        protected void updateItem(Person person, boolean empty) {
            super.updateItem(person, empty);

            if (empty || person == null) {
                setAccessibleText(null);
                setGraphic(null);
                setText(null);
            } else {
                Region card = new PersonCard(person, getIndex() + 1).getRoot();
                card.prefWidthProperty().bind(widthProperty().subtract(10));
                setGraphic(card);
                setAccessibleText(card.getAccessibleText());
            }
        }
    }

}
