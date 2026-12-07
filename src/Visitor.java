/**
 * Represents a visitor who comes to enjoy the park's attractions.
 * <p>
 * In addition to the information inherited from {@link Person}, a visitor
 * records a ticket type, such as "Adult" or "Child". Visitors can be ordered
 * by age because this class implements {@link Comparable}. Two visitors are
 * considered the same person when they share the same identifier, which is
 * the equality behaviour inherited from {@link Person}.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public class Visitor extends Person implements Comparable<Visitor> {

    /** The ticket type used when the caller does not supply one. */
    private static final String DEFAULT_TICKET_TYPE = "Standard";

    /** The ticket type held by this visitor. */
    private final String ticketType;

    /**
     * Creates a visitor with the default ticket type.
     *
     * @param id   the unique identifier; digits only
     * @param name the full name of the visitor
     * @param age  the age of the visitor
     */
    public Visitor(String id, String name, int age) {
        this(id, name, age, DEFAULT_TICKET_TYPE);
    }

    /**
     * Creates a visitor with the specified ticket type.
     *
     * @param id         the unique identifier; digits only
     * @param name       the full name of the visitor
     * @param age        the age of the visitor
     * @param ticketType the ticket type held by the visitor
     * @throws IllegalArgumentException if the ticket type is empty
     */
    public Visitor(String id, String name, int age, String ticketType) {
        super(id, name, age);
        if (ticketType == null || ticketType.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Ticket type cannot be empty.");
        }
        this.ticketType = ticketType;
    }

    /**
     * Returns the ticket type held by this visitor.
     *
     * @return the visitor's ticket type
     */
    public String getTicketType() {
        return ticketType;
    }

    /**
     * Compares this visitor with another visitor by age.
     * <p>
     * Younger visitors come before older visitors. When two visitors have the
     * same age, the identifier decides the order so that the result is always
     * predictable and consistent with {@link Person#equals(Object)}.
     *
     * @param other the visitor to compare with
     * @return a negative number if this visitor is younger, zero if the ages
     *         are equal, or a positive number if this visitor is older
     */
    @Override
    public int compareTo(Visitor other) {
        if (this.getAge() < other.getAge()) {
            return -1;
        }
        if (this.getAge() > other.getAge()) {
            return 1;
        }
        return this.getId().compareTo(other.getId());
    }

    /**
     * Returns a readable description of this visitor, including the details
     * inherited from {@link Person} and the ticket type.
     *
     * @return a string representation of this visitor
     */
    @Override
    public String toString() {
        return super.toString() + ", Ticket: " + ticketType;
    }
}
