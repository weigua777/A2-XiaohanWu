import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Manages the whole collection of attractions in the park.
 * <p>
 * Attractions are stored in a {@link HashMap} keyed by their identifier, so an
 * attraction can be found directly with one lookup instead of searching
 * through a list. A {@link HashSet} is used when counting distinct visitors,
 * because the same visitor may be served by several attractions but must only
 * be counted once.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public class ThemePark {

    /** All attractions in the park, keyed by their unique identifier. */
    private final HashMap<String, Attraction> attractions;

    /** The park-wide number of visitors served, updated by concurrent tasks. */
    private int parkWideServedCount;

    /**
     * Creates an empty park with no attractions.
     */
    public ThemePark() {
        this.attractions = new HashMap<>();
        this.parkWideServedCount = 0;
    }

    /**
     * Registers an attraction so that it becomes part of the park.
     *
     * @param attraction the attraction to register
     */
    public void registerAttraction(Attraction attraction) {
        if (attraction == null) {
            System.out.println("Warning: cannot register a null attraction.");
            return;
        }
        if (attractions.containsKey(attraction.getId())) {
            System.out.println("Warning: an attraction with ID "
                    + attraction.getId() + " is already registered.");
            return;
        }
        attractions.put(attraction.getId(), attraction);
        System.out.println(attraction.getAttractionType() + " "
                + attraction.getName() + " registered with ID "
                + attraction.getId() + ".");
    }

    /**
     * Looks up an attraction by its identifier.
     *
     * @param id the identifier to look for
     * @return the matching attraction, or {@code null} if there is none
     */
    public Attraction findAttraction(String id) {
        Attraction attraction = attractions.get(id);
        if (attraction == null) {
            System.out.println("No attraction found with ID " + id + ".");
        } else {
            System.out.println("Found " + attraction.getAttractionType()
                    + " " + attraction.getName() + " with ID " + id + ".");
        }
        return attraction;
    }

    /**
     * Returns an attraction without printing a lookup message.
     *
     * @param id the identifier to look for
     * @return the matching attraction, or {@code null} if there is none
     */
    public Attraction getAttraction(String id) {
        return attractions.get(id);
    }

    /**
     * Adds an already reconstructed attraction when a saved park is loaded.
     * No message is printed because the loader reports the overall result.
     *
     * @param attraction the attraction to restore
     */
    void restoreAttraction(Attraction attraction) {
        if (attraction != null) {
            attractions.put(attraction.getId(), attraction);
        }
    }

    /**
     * Returns the number of attractions registered in the park.
     *
     * @return the number of attractions
     */
    public int getAttractionCount() {
        return attractions.size();
    }

    /**
     * Returns the number of visit records for one attraction. A visitor who
     * attended several times counts once per visit.
     *
     * @param id the identifier of the attraction
     * @return the number of seats served, or zero if the attraction is unknown
     */
    public int getSeatsServed(String id) {
        Attraction attraction = attractions.get(id);
        if (attraction == null) {
            System.out.println("Warning: no attraction found with ID " + id + ".");
            return 0;
        }
        return attraction.getVisitCount();
    }

    /**
     * Returns the total number of visit records across every attraction.
     *
     * @return the total number of seats served
     */
    public int getTotalSeatsServed() {
        int total = 0;
        for (Attraction attraction : attractions.values()) {
            total = total + attraction.getVisitCount();
        }
        return total;
    }

    /**
     * Returns the number of distinct visitors the park has admitted. A
     * visitor who attended several attractions is counted only once because
     * visitors are identified by their ID.
     *
     * @return the number of distinct visitors
     */
    public int getDistinctVisitorCount() {
        HashSet<Visitor> distinctVisitors = new HashSet<>();
        for (Attraction attraction : attractions.values()) {
            ArrayList<Visitor> history = attraction.getVisitHistorySnapshot();
            for (Visitor visitor : history) {
                distinctVisitors.add(visitor);
            }
        }
        return distinctVisitors.size();
    }

    /**
     * Displays a report showing how busy each attraction has been.
     */
    public void displayAttractionReport() {
        System.out.println("Attraction report:");
        if (attractions.isEmpty()) {
            System.out.println("  (no attractions registered)");
            return;
        }
        for (Attraction attraction : attractions.values()) {
            System.out.println("  " + attraction.getAttractionType() + " "
                    + attraction.getName() + " (ID " + attraction.getId()
                    + "): " + attraction.getVisitCount()
                    + " visit record(s), " + attraction.getCycleCount()
                    + " cycle(s).");
        }
    }

    /**
     * Returns a copy of all registered attractions.
     *
     * @return a new list containing every attraction in the park
     */
    public ArrayList<Attraction> getAllAttractions() {
        return new ArrayList<>(attractions.values());
    }

    /**
     * Adds to the park-wide total of visitors served. This method is
     * synchronized so that updates from several attractions running at the
     * same time cannot overwrite each other.
     *
     * @param served the number of visitors served by one cycle
     */
    public synchronized void addServedCount(int served) {
        if (served > 0) {
            parkWideServedCount = parkWideServedCount + served;
        }
    }

    /**
     * Returns the park-wide total of visitors served.
     *
     * @return the shared total
     */
    public synchronized int getParkWideServedCount() {
        return parkWideServedCount;
    }
}
