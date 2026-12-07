/**
 * Represents a member of staff who operates the park's attractions.
 * <p>
 * In addition to the information inherited from {@link Person}, a staff member
 * records a role, such as "Ride Operator". Two constructors are provided: one
 * that takes a role and one that supplies a sensible default when the caller
 * does not know the role yet.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public class Staff extends Person {

    /** The role used when the caller does not supply one. */
    private static final String DEFAULT_ROLE = "General Staff";

    /** The job role of this member of staff. */
    private final String role;

    /**
     * Creates a member of staff with the default role.
     *
     * @param id   the unique identifier; digits only
     * @param name the full name of the staff member
     * @param age  the age of the staff member
     */
    public Staff(String id, String name, int age) {
        this(id, name, age, DEFAULT_ROLE);
    }

    /**
     * Creates a member of staff with the specified role.
     *
     * @param id   the unique identifier; digits only
     * @param name the full name of the staff member
     * @param age  the age of the staff member
     * @param role the job role of the staff member
     * @throws IllegalArgumentException if the role is empty
     */
    public Staff(String id, String name, int age, String role) {
        super(id, name, age);
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Role cannot be empty.");
        }
        this.role = role;
    }

    /**
     * Returns the job role of this member of staff.
     *
     * @return the staff member's role
     */
    public String getRole() {
        return role;
    }

    /**
     * Carries out a safety inspection on any inspectable item.
     * <p>
     * The item is closed while the inspection is underway and reopened when
     * it finishes. Because the parameter type is {@link Inspectable}, this
     * method can inspect a ride or a toilet without knowing which one it is.
     *
     * @param item the item to inspect
     */
    public void performInspection(Inspectable item) {
        if (item == null) {
            System.out.println(getName() + " cannot inspect a null item.");
            return;
        }
        System.out.println(getName() + " begins inspecting the "
                + item.getInspectionName() + ".");
        item.startInspection();
        System.out.println("Closed during inspection: "
                + item.isClosedForInspection());
        item.recordInspectionResult("Passed safety inspection.");
        System.out.println("Inspection status: " + item.getInspectionStatus());
        item.finishInspection();
        System.out.println("Closed after inspection: "
                + item.isClosedForInspection());
    }

    /**
     * Returns a readable description of this member of staff, including the
     * details inherited from {@link Person} and the role.
     *
     * @return a string representation of this staff member
     */
    @Override
    public String toString() {
        return super.toString() + ", Role: " + role;
    }
}
