/**
 * Represents a show, such as a live performance on a stage.
 * <p>
 * A show runs whenever it has an operator, whether or not anyone is waiting:
 * a performance goes ahead even to an empty house, and an empty performance
 * still counts as a cycle.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public class Show extends Attraction {

    /**
     * Creates a show with the specified identifier, name and capacity.
     *
     * @param id            the unique identifier of the show
     * @param name          the display name of the show
     * @param seatsPerCycle the maximum number of visitors per performance
     */
    public Show(String id, String name, int seatsPerCycle) {
        super(id, name, seatsPerCycle);
    }

    /**
     * Returns the kind of attraction.
     *
     * @return the string "Show"
     */
    @Override
    public String getAttractionType() {
        return "Show";
    }

    /**
     * A show always runs when it has an operator, even if the waiting line is
     * empty.
     *
     * @return always {@code true}
     */
    @Override
    protected boolean canRunCycle() {
        return true;
    }

    /**
     * A show never refuses to run because of its own rule.
     *
     * @return an empty string
     */
    @Override
    protected String getRunBlockReason() {
        return "";
    }
}
