import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Queue;

/**
 * Represents the shared state and behaviour of every attraction in the park.
 * <p>
 * This class is abstract because a "generic attraction" is never useful: every
 * attraction is either a ride or a show. The shared machinery — the waiting
 * line, the visit history, the operator and the cycle counter — lives here so
 * that it is written once and inherited by both kinds of attraction.
 * <p>
 * Each concrete subclass supplies its own rule for whether a cycle may run by
 * implementing {@link #canRunCycle()} and {@link #getRunBlockReason()}.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public abstract class Attraction {

    /** The unique identifier of the attraction. */
    private final String id;

    /** The display name of the attraction. */
    private final String name;

    /** The maximum number of visitors served in one cycle. */
    private final int seatsPerCycle;

    /** The member of staff currently operating the attraction. */
    private Staff operator;

    /**
     * The visitors waiting for the attraction, in arrival order.
     * <p>
     * The field is declared as the {@link Queue} interface and implemented
     * with an {@link ArrayDeque}. A queue gives first-in-first-out behaviour,
     * and {@code ArrayDeque} offers constant-time insertion at the back and
     * removal from the front. An {@link ArrayList} would have to shift every
     * remaining element when the first visitor is removed, and a stack would
     * serve the newest visitor first, which is the wrong order.
     */
    private final Queue<Visitor> waitingLine;

    /**
     * The visitors the attraction has already served, in service order.
     * <p>
     * An {@link ArrayList} is used because the history needs fast iteration,
     * indexed access for displaying and sorting, and it is allowed to contain
     * the same visitor more than once.
     */
    private final ArrayList<Visitor> visitHistory;

    /** The number of cycles this attraction has completed today. */
    private int cycleCount;

    /**
     * Creates an attraction with the specified identifier, name and capacity.
     *
     * @param id            the unique identifier of the attraction
     * @param name          the display name of the attraction
     * @param seatsPerCycle the maximum number of visitors served per cycle
     * @throws IllegalArgumentException if the id or name is empty, or the
     *                                  capacity is not positive
     */
    protected Attraction(String id, String name, int seatsPerCycle) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Attraction ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Attraction name cannot be empty.");
        }
        if (seatsPerCycle <= 0) {
            throw new IllegalArgumentException(
                    "Seats per cycle must be positive.");
        }
        this.id = id;
        this.name = name;
        this.seatsPerCycle = seatsPerCycle;
        this.waitingLine = new ArrayDeque<>();
        this.visitHistory = new ArrayList<>();
        this.cycleCount = 0;
    }

    /**
     * Returns the unique identifier of this attraction.
     *
     * @return the attraction's identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the display name of this attraction.
     *
     * @return the attraction's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the maximum number of visitors served in one cycle.
     *
     * @return the capacity of one cycle
     */
    public int getSeatsPerCycle() {
        return seatsPerCycle;
    }

    /**
     * Returns the number of cycles this attraction has completed.
     *
     * @return the number of completed cycles
     */
    public int getCycleCount() {
        return cycleCount;
    }

    /**
     * Returns the member of staff currently operating this attraction.
     *
     * @return the operator, or {@code null} if there is none
     */
    public Staff getOperator() {
        return operator;
    }

    /**
     * Reports whether this attraction currently has an operator.
     *
     * @return {@code true} if an operator is assigned
     */
    public boolean hasOperator() {
        return operator != null;
    }

    /**
     * Assigns a member of staff to operate this attraction.
     *
     * @param staff the staff member to assign
     */
    public void assignOperator(Staff staff) {
        if (staff == null) {
            System.out.println("Warning: cannot assign a null operator to "
                    + name + ".");
            return;
        }
        this.operator = staff;
        System.out.println(staff.getName() + " is now the operator of "
                + name + ".");
    }

    /**
     * Removes the current operator from this attraction.
     */
    public void removeOperator() {
        if (operator == null) {
            System.out.println("Warning: " + name
                    + " has no operator to remove.");
            return;
        }
        System.out.println(operator.getName()
                + " has been removed as operator of " + name + ".");
        this.operator = null;
    }

    /**
     * Returns the kind of attraction, for example "Ride" or "Show".
     *
     * @return the kind of attraction
     */
    public abstract String getAttractionType();

    /**
     * Reports whether the attraction is allowed to run a cycle in its current
     * state. The operator is checked by {@link #runCycle()}, so subclasses
     * only need to describe their own extra rule.
     *
     * @return {@code true} if a cycle may run
     */
    protected abstract boolean canRunCycle();

    /**
     * Returns the reason why a cycle cannot run, used when
     * {@link #canRunCycle()} returns {@code false}.
     *
     * @return a short reason for refusing to run
     */
    protected abstract String getRunBlockReason();

    /**
     * Reports whether the waiting line is empty.
     *
     * @return {@code true} if no visitor is waiting
     */
    protected boolean isWaitingLineEmpty() {
        return waitingLine.isEmpty();
    }

    /**
     * Adds a visitor to the end of the waiting line.
     *
     * @param visitor the visitor joining the line
     */
    public void joinLine(Visitor visitor) {
        if (visitor == null) {
            System.out.println("Warning: cannot add a null visitor to the line at "
                    + name + ".");
            return;
        }
        waitingLine.offer(visitor);
        System.out.println(visitor.getName() + " joined the line at "
                + name + ".");
    }

    /**
     * Removes and returns the visitor at the front of the waiting line.
     *
     * @return the next visitor to be served, or {@code null} if the line is
     *         empty
     */
    public Visitor removeNextWaitingVisitor() {
        Visitor next = waitingLine.poll();
        if (next == null) {
            System.out.println("No visitor is waiting at " + name + ".");
            return null;
        }
        System.out.println("Next visitor to be served at " + name + ": "
                + next.getName() + ".");
        return next;
    }

    /**
     * Displays every waiting visitor in the order they joined the line.
     */
    public void displayWaitingLine() {
        System.out.println("Waiting line at " + name + " ("
                + waitingLine.size() + " visitor(s)):");
        if (waitingLine.isEmpty()) {
            System.out.println("  (empty)");
            return;
        }
        int position = 1;
        for (Visitor visitor : waitingLine) {
            System.out.println("  " + position + ". " + visitor);
            position++;
        }
    }

    /**
     * Returns a copy of the waiting line so that callers cannot change the
     * attraction's internal queue.
     *
     * @return a new list containing the waiting visitors in order
     */
    public ArrayList<Visitor> getWaitingLineSnapshot() {
        return new ArrayList<>(waitingLine);
    }

    /**
     * Records a visitor in the attraction's visit history.
     * <p>
     * The history is a log of visits, not a set of unique people, so the same
     * visitor may appear more than once if they ride the same attraction again.
     *
     * @param visitor the visitor who has been served
     */
    public void recordVisit(Visitor visitor) {
        if (visitor == null) {
            System.out.println("Warning: cannot record a null visitor at "
                    + name + ".");
            return;
        }
        visitHistory.add(visitor);
        System.out.println(visitor.getName()
                + " was recorded in the visit history of " + name + ".");
    }

    /**
     * Reports whether a visitor already appears in the visit history.
     * <p>
     * The comparison uses {@link Visitor#equals(Object)}, which identifies a
     * visitor by their ID.
     *
     * @param visitor the visitor to look for
     * @return {@code true} if the visitor appears in the history
     */
    public boolean hasVisited(Visitor visitor) {
        boolean found = visitHistory.contains(visitor);
        String nameToShow = "null";
        if (visitor != null) {
            nameToShow = visitor.getName();
        }
        System.out.println("Has " + nameToShow + " visited " + name
                + "? " + found);
        return found;
    }

    /**
     * Returns the number of records in the visit history.
     *
     * @return the number of visitors served so far
     */
    public int getVisitCount() {
        return visitHistory.size();
    }

    /**
     * Displays the visit history in the order visitors were served.
     */
    public void displayVisitHistory() {
        System.out.println("Visit history of " + name + " ("
                + visitHistory.size() + " record(s)):");
        if (visitHistory.isEmpty()) {
            System.out.println("  (empty)");
            return;
        }
        int index = 1;
        for (Visitor visitor : visitHistory) {
            System.out.println("  " + index + ". " + visitor);
            index++;
        }
    }

    /**
     * Displays the visit history ordered by visitor age.
     */
    public void displayVisitHistoryByAge() {
        ArrayList<Visitor> sorted = new ArrayList<>(visitHistory);
        Collections.sort(sorted);
        System.out.println("Visit history of " + name
                + " ordered by age:");
        for (Visitor visitor : sorted) {
            System.out.println("  " + visitor);
        }
    }

    /**
     * Displays the visit history ordered by visitor name and then by ticket
     * type, using a separate comparator.
     */
    public void displayVisitHistoryByName() {
        ArrayList<Visitor> sorted = new ArrayList<>(visitHistory);
        Collections.sort(sorted, new VisitorNameComparator());
        System.out.println("Visit history of " + name
                + " ordered by name, then ticket type:");
        for (Visitor visitor : sorted) {
            System.out.println("  " + visitor);
        }
    }

    /**
     * Returns a copy of the visit history so that callers cannot change the
     * attraction's internal list.
     *
     * @return a new list containing the served visitors
     */
    public ArrayList<Visitor> getVisitHistorySnapshot() {
        return new ArrayList<>(visitHistory);
    }

    /**
     * Runs one cycle of this attraction.
     * <p>
     * The operator is checked here because every attraction needs one. The
     * subclass then decides whether its own rule allows a cycle to run. When
     * a cycle runs, visitors are taken from the front of the waiting line,
     * added to the visit history and counted as served.
     *
     * @return the number of visitors served in this cycle
     */
    public int runCycle() {
        if (operator == null) {
            System.out.println(name
                    + " refused to run: no operator is assigned.");
            return 0;
        }
        if (!canRunCycle()) {
            System.out.println(name + " refused to run: "
                    + getRunBlockReason() + ".");
            return 0;
        }

        int served = 0;
        while (served < seatsPerCycle && !waitingLine.isEmpty()) {
            Visitor visitor = waitingLine.poll();
            visitHistory.add(visitor);
            System.out.println("  " + visitor.getName()
                    + " was taken from the line at " + name + ".");
            served++;
        }
        cycleCount++;
        System.out.println(name + " completed cycle " + cycleCount
                + " and served " + served + " visitor(s).");
        return served;
    }

    /**
     * Restores the cycle counter when a saved park is loaded.
     *
     * @param count the saved number of completed cycles
     */
    void restoreCycleCount(int count) {
        if (count >= 0) {
            cycleCount = count;
        }
    }

    /**
     * Restores the operator when a saved park is loaded.
     *
     * @param staff the saved operator
     */
    void restoreOperator(Staff staff) {
        if (staff != null) {
            operator = staff;
        }
    }

    /**
     * Restores one waiting visitor when a saved park is loaded.
     *
     * @param visitor the saved waiting visitor
     */
    void restoreWaitingVisitor(Visitor visitor) {
        if (visitor != null) {
            waitingLine.offer(visitor);
        }
    }

    /**
     * Restores one visit record when a saved park is loaded.
     *
     * @param visitor the saved visitor
     */
    void restoreVisit(Visitor visitor) {
        if (visitor != null) {
            visitHistory.add(visitor);
        }
    }

    /**
     * Returns a readable description of this attraction, including its
     * identifier, name, capacity, operator and cycle count.
     *
     * @return a string representation of this attraction
     */
    @Override
    public String toString() {
        String operatorName = "none";
        if (operator != null) {
            operatorName = operator.getName();
        }
        return getAttractionType() + " [ID: " + id + ", Name: " + name
                + ", Seats per cycle: " + seatsPerCycle
                + ", Operator: " + operatorName
                + ", Cycles run: " + cycleCount + "]";
    }
}
