package seedu.address.ui;

import java.util.List;

import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import seedu.address.logic.Messages;
import seedu.address.model.person.OutstandingAmount;
import seedu.address.model.person.Person;

/** Selected student's profile in the Display wireframe's left-hand Card. */
public class StudentDetailCard {
    private final VBox root = new VBox(4.117);
    private Tooltip profileTooltip;

    /** Creates an empty detail card until a student is selected. */
    public StudentDetailCard() {
        root.getStyleClass().add("student-detail-card");
        showPerson(null);
    }

    public Region getRoot() {
        return root;
    }

    /** Replaces all displayed fields, including when the current list becomes empty. */
    public void showPerson(Person person) {
        if (profileTooltip != null) {
            Tooltip.uninstall(root, profileTooltip);
            profileTooltip = null;
        }
        root.getChildren().clear();
        root.setAccessibleText(null);
        if (person == null) {
            root.getChildren().add(label("Select a student", "detail-empty", null));
            return;
        }
        Label name = label(person.getName().fullName, "detail-name", "detailName");
        boolean paid = person.getOutstandingAmount().equals(OutstandingAmount.ZERO);
        Label balance = label(paid ? "PAID" : "$" + person.getOutstandingAmount().toPlainString(),
                paid ? "balance-paid" : "balance-owed", "detailBalance");
        name.setPrefWidth(168.811);
        name.setMinWidth(0);
        name.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(name, Priority.ALWAYS);
        balance.setMinWidth(Region.USE_PREF_SIZE);
        HBox header = new HBox(8.235, name, balance);
        header.getStyleClass().add("detail-header");

        VBox details = new VBox(8.235,
                detailRow(person.getPhone().value, "detailPhone", false),
                detailRow(person.getAddress().value, "detailAddress", true),
                detailRow(person.getStartDate().value, "detailStartDate", false));
        details.getStyleClass().add("detail-fields");
        VBox subjects = new VBox(8.235);
        subjects.getStyleClass().add("detail-subjects");
        List<String> subjectNames = person.getSubjects().stream().map(subject -> subject.value).toList();
        int visibleSubjects = subjectNames.size() > 2 ? 1 : subjectNames.size();
        for (int i = 0; i < visibleSubjects; i++) {
            HBox row = detailRow(subjectNames.get(i), null, false);
            row.getStyleClass().add("detail-subject");
            subjects.getChildren().add(row);
        }
        if (subjectNames.isEmpty()) {
            HBox emptySubject = detailRow("Not specified", null, false);
            emptySubject.getStyleClass().add("detail-subject");
            subjects.getChildren().add(emptySubject);
        } else if (subjectNames.size() > 2) {
            subjects.getChildren().add(overflow(false, Messages.formatSubjects(person)));
        }
        HBox tags = new HBox(8.235);
        tags.getStyleClass().add("detail-tags");
        List<String> tagNames = person.getTags().stream().map(tag -> tag.tagName).sorted().toList();
        for (String tag : tagNames.stream().limit(2).toList()) {
            Label tagLabel = label(tag, "detail-tag", null);
            HBox.setHgrow(tagLabel, Priority.ALWAYS);
            tags.getChildren().add(tagLabel);
        }
        if (tagNames.size() > 2) {
            tags.getChildren().add(overflow(true, Messages.formatTags(person)));
        }
        VBox body = new VBox(12.352, details, subjects, tags);
        root.getChildren().addAll(header, body);
        String profile = Messages.format(person) + "; Tags: " + Messages.formatTags(person)
                + "; Notes: " + person.getNotes();
        root.setAccessibleText(profile);
        profileTooltip = new Tooltip(profile);
        profileTooltip.setWrapText(true);
        profileTooltip.setMaxWidth(420);
        Tooltip.install(root, profileTooltip);
    }

    private static Label label(String text, String styleClass, String id) {
        Label label = new Label(text);
        label.setId(id);
        label.getStyleClass().add(styleClass);
        label.setMinWidth(0);
        label.setEllipsisString("…");
        label.setTooltip(new Tooltip(text));
        return label;
    }

    private static HBox detailRow(String text, String id, boolean wrap) {
        Region icon = new Region();
        icon.getStyleClass().add("detail-icon");
        Label value = label(text, "detail-value", id);
        value.setMaxWidth(Double.MAX_VALUE);
        value.setWrapText(wrap);
        if (wrap) {
            value.getStyleClass().add("detail-address");
        }
        HBox.setHgrow(value, Priority.ALWAYS);
        HBox row = new HBox(16.469, icon, value);
        row.getStyleClass().add("detail-row");
        return row;
    }

    private static Region overflow(boolean tags, String fullText) {
        Region stripes = new Region();
        stripes.getStyleClass().add(tags ? "tag-overflow" : "subject-overflow");
        stripes.setAccessibleText(fullText);
        Tooltip.install(stripes, new Tooltip(fullText));
        return stripes;
    }
}
