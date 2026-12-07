/**
 * Represents a toilet in the park.
 * <p>
 * A toilet is not an attraction and shares no ancestor with a ride, but it is
 * inspected by staff for safety. It therefore implements {@link Inspectable}
 * directly.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public class Toilet implements Inspectable {

    /** The unique identifier of the toilet. */
    private final String id;

    /** The location of the toilet in the park. */
    private final String location;

    /** Whether the toilet is currently closed for inspection. */
    private boolean closedForInspection;

    /** The latest inspection status of the toilet. */
    private String inspectionStatus;

    /**
     * Creates a toilet at the specified location.
     *
     * @param id       the unique identifier of the toilet
     * @param location the location of the toilet in the park
     * @throws IllegalArgumentException if the id or location is empty
     */
    public Toilet(String id, String location) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Toilet ID cannot be empty.");
        }
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Toilet location cannot be empty.");
        }
        this.id = id;
        this.location = location;
        this.closedForInspection = false;
        this.inspectionStatus = "No inspection has been carried out yet.";
    }

    /**
     * Returns the unique identifier of this toilet.
     *
     * @return the toilet's identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the location of this toilet.
     *
     * @return the toilet's location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Returns a readable name for inspection messages.
     *
     * @return the inspection name of this toilet
     */
    @Override
    public String getInspectionName() {
        return "toilet at " + location;
    }

    /**
     * Closes the toilet and marks an inspection as in progress.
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
     * Returns the latest inspection status of the toilet.
     *
     * @return the inspection status
     */
    @Override
    public String getInspectionStatus() {
        return inspectionStatus;
    }

    /**
     * Reports whether the toilet is closed for inspection.
     *
     * @return {@code true} while an inspection is underway
     */
    @Override
    public boolean isClosedForInspection() {
        return closedForInspection;
    }

    /**
     * Reopens the toilet after the inspection has finished.
     */
    @Override
    public void finishInspection() {
        closedForInspection = false;
    }

    /**
     * Returns a readable description of this toilet.
     *
     * @return a string representation of this toilet
     */
    @Override
    public String toString() {
        return "Toilet [ID: " + id + ", Location: " + location + "]";
    }
}
