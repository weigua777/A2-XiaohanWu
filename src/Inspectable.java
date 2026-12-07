/**
 * Defines the contract for anything in the park that a member of staff can
 * inspect for safety.
 * <p>
 * The contract is deliberately small: it only describes what every
 * inspectable thing must be able to do. A toilet and a ride have nothing else
 * in common, so anything specific to running an attraction is not part of this
 * interface. Implementing this interface allows the staff class to inspect a
 * ride or a toilet through one shared type.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public interface Inspectable {

    /**
     * Returns a readable name for this inspectable item.
     *
     * @return a description used in inspection messages
     */
    String getInspectionName();

    /**
     * Starts an inspection and closes the item so that it cannot be used
     * until the inspection is finished.
     */
    void startInspection();

    /**
     * Records the outcome of the current inspection.
     *
     * @param result a description of the inspection outcome
     */
    void recordInspectionResult(String result);

    /**
     * Returns the current inspection status of this item.
     *
     * @return the latest inspection result or status
     */
    String getInspectionStatus();

    /**
     * Reports whether this item is currently closed for inspection.
     *
     * @return {@code true} while an inspection is underway
     */
    boolean isClosedForInspection();

    /**
     * Finishes the inspection and reopens the item for normal use.
     */
    void finishInspection();
}
