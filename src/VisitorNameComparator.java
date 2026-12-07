import java.util.Comparator;

/**
 * Orders visitors by name and then by ticket type.
 * <p>
 * This is a separate comparator rather than the natural ordering of
 * {@link Visitor}: visitors already have a natural order by age, and a class
 * can only have one natural order. A comparator supplies an additional,
 * independent ordering without changing the visitor class.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public class VisitorNameComparator implements Comparator<Visitor> {

    /**
     * Creates a comparator for visitor names. The comparator holds no state,
     * so one instance can be reused.
     */
    public VisitorNameComparator() {
    }

    /**
     * Compares two visitors by name, then ticket type, then identifier.
     *
     * @param first  the first visitor
     * @param second the second visitor
     * @return a negative number, zero or a positive number depending on the
     *         order of the two visitors
     */
    @Override
    public int compare(Visitor first, Visitor second) {
        int nameComparison = first.getName().compareTo(second.getName());
        if (nameComparison != 0) {
            return nameComparison;
        }
        int ticketComparison = first.getTicketType()
                .compareTo(second.getTicketType());
        if (ticketComparison != 0) {
            return ticketComparison;
        }
        return first.getId().compareTo(second.getId());
    }
}
