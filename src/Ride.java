/**
 * Represents a ride, such as a roller coaster or a merry-go-round.
 * <p>
 * A ride only runs when it has an operator, at least one visitor waiting, and
 * it is not closed for a safety inspection. It is therefore {@link Inspectable}
 * even though a show is not.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public class Ride extends Attraction implements Inspectable {

    /** Whether the ride is currently closed for inspection. */
    private boolean closedForInspection;

    /** The latest inspection status of the ride. */
    private String inspectionStatus;

    /**
     * Creates a ride with the specified identifier, name and capacity.
     *
     * @param id            the unique identifier of the ride
     * @param name          the display name of the ride
     * @param seatsPerCycle the maximum number of visitors per cycle
     */
    public Ride(String id, String name, int seatsPerCycle) {
        super(id, name, seatsPerCycle);
        this.closedForInspection = false;
        this.inspectionStatus = "No inspection has been carried out yet.";
    }

    /**
     * Returns the kind of attraction.
     *
     * @return the string "Ride"
     */
    @Override
    public String getAttractionType() {
        return "Ride";
    }

    /**
     * A ride may run only when it is not closed for inspection and at least
     * one visitor is waiting.
     *
     * @return {@code true} if a cycle may run
     */
    @Override
    protected boolean canRunCycle() {
        return !closedForInspection && !isWaitingLineEmpty();
    }

    /**
     * Returns the reason why the ride cannot run.
     *
     * @return a description of the blocking condition
     */
    @Override
    protected String getRunBlockReason() {
        if (closedForInspection) {
            return "the ride is closed for inspection";
        }
        return "no visitors are waiting";
    }

    /**
     * Returns a readable name for inspection messages.
     *
     * @return the inspection name of this ride
     */
    @Override
    public String getInspectionName() {
        return "ride " + getName();
    }

    /**
     * Closes the ride and marks an inspection as in progress.
     */
    @Override
    public void startInspection() {
        closedForInspection = true;
        inspectionStatus = "Inspection in progress.";
    }

    /**
     * Records the result of the current inspection.
     *
     * @param result the inspection outcome
     */
    @Override
    public void recordInspectionResult(String result) {
        inspectionStatus = result;
    }

    /**
     * Returns the latest inspection status of the ride.
     *
     * @return the inspection status
     */
    @Override
    public String getInspectionStatus() {
        return inspectionStatus;
    }

    /**
     * Reports whether the ride is closed for inspection.
     *
     * @return {@code true} while an inspection is underway
     */
    @Override
    public boolean isClosedForInspection() {
        return closedForInspection;
    }

    /**
     * Reopens the ride after the inspection has finished.
     */
    @Override
    public void finishInspection() {
        closedForInspection = false;
    }
}
