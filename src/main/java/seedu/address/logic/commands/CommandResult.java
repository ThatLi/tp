package seedu.address.logic.commands;

import static java.util.Objects.requireNonNull;

import java.util.Objects;
import java.util.Optional;

import seedu.address.commons.util.ToStringBuilder;
import seedu.address.model.person.Person;

/**
 * Represents the result of a command execution.
 */
public class CommandResult {

    /** The list presentation requested by a successful command. */
    public enum ListPresentation {
        CONTACTS, SUBJECT_GROUPS, UNCHANGED,
        /** Rebuilds the current presentation without switching between contacts and subject groups. */
        REFRESH
    }

    private final String feedbackToUser;

    /** Help information should be shown to the user. */
    private final boolean showHelp;

    /** The application should exit. */
    private final boolean exit;

    private final ListPresentation listPresentation;
    private final Person personToView;

    /**
     * Constructs a {@code CommandResult} with the specified fields.
     */
    public CommandResult(String feedbackToUser, boolean showHelp, boolean exit) {
        this(feedbackToUser, showHelp, exit, ListPresentation.CONTACTS);
    }

    /** Constructs a result with explicit UI presentation state. */
    public CommandResult(String feedbackToUser, boolean showHelp, boolean exit, ListPresentation listPresentation) {
        this(feedbackToUser, showHelp, exit, listPresentation, null);
    }

    private CommandResult(String feedbackToUser, boolean showHelp, boolean exit,
            ListPresentation listPresentation, Person personToView) {
        this.feedbackToUser = requireNonNull(feedbackToUser);
        this.showHelp = showHelp;
        this.exit = exit;
        this.listPresentation = requireNonNull(listPresentation);
        this.personToView = personToView;
    }

    /** Selects a student's detail card without changing the current list presentation. */
    public CommandResult(String feedbackToUser, Person personToView) {
        this(feedbackToUser, false, false, ListPresentation.UNCHANGED, requireNonNull(personToView));
    }

    /** Constructs a result with a list presentation and no help or exit action. */
    public CommandResult(String feedbackToUser, ListPresentation listPresentation) {
        this(feedbackToUser, false, false, listPresentation);
    }

    /**
     * Constructs a {@code CommandResult} with the specified {@code feedbackToUser},
     * and other fields set to their default value.
     */
    public CommandResult(String feedbackToUser) {
        this(feedbackToUser, false, false);
    }

    public Optional<Person> getPersonToView() {
        return Optional.ofNullable(personToView);
    }

    public String getFeedbackToUser() {
        return feedbackToUser;
    }

    public boolean isShowHelp() {
        return showHelp;
    }

    public boolean isExit() {
        return exit;
    }

    public ListPresentation getListPresentation() {
        return listPresentation;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }

        // instanceof handles nulls
        if (!(other instanceof CommandResult otherCommandResult)) {
            return false;
        }

        return feedbackToUser.equals(otherCommandResult.feedbackToUser)
                && showHelp == otherCommandResult.showHelp
                && exit == otherCommandResult.exit
                && listPresentation == otherCommandResult.listPresentation
                && Objects.equals(personToView, otherCommandResult.personToView);
    }

    @Override
    public int hashCode() {
        return Objects.hash(feedbackToUser, showHelp, exit, listPresentation, personToView);
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .add("feedbackToUser", feedbackToUser)
                .add("showHelp", showHelp)
                .add("exit", exit)
                .add("listPresentation", listPresentation)
                .add("personToView", personToView)
                .toString();
    }

}
