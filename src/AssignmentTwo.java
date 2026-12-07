import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Entry point for the theme park attraction and visitor management system.
 * <p>
 * The {@code main} method is divided into the eight parts of the assessment.
 * Each part is demonstrated by its own private method and prints its results
 * to the console, because the console is the only window into the running
 * system.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public class AssignmentTwo {

    /**
     * Prevents instantiation because this class only provides static methods.
     */
    private AssignmentTwo() {
    }

    /**
     * Runs the demonstration for all eight parts of the system.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("Theme Park Attraction and Visitor Management System");
        System.out.println("===================================================");
        System.out.println();

        // ==================== Part 1: Modelling the park's people ====================
        demonstratePeople();

        // ==================== Part 2: Modelling the park's attractions ====================
        demonstrateAttractions();

        // ==================== Part 3: The waiting line ====================
        demonstrateWaitingLine();

        // ==================== Part 4: The visit history ====================
        demonstrateVisitHistory();

        // ==================== Part 5: Operating an attraction ====================
        demonstrateOperatingAttraction();

        // ==================== Part 6: Managing the park ====================
        demonstrateParkManagement();

        // ==================== Part 7: Backing up and restoring the park ====================
        demonstrateBackupAndRestore();

        // ==================== Part 8: Running the park concurrently ====================
        demonstrateConcurrentOperation();
    }

    /**
     * Demonstrates Part 1: creating staff and visitors, printing their full
     * details, ordering visitors by age, and showing that two visitor objects
     * with the same identifier represent the same person.
     */
    private static void demonstratePeople() {
        printSection("Part 1: Modelling the Park's People");

        // Create staff members. The second one uses the default role.
        Staff staff1 = new Staff("1001", "Alice Johnson", 34, "Ride Operator");
        Staff staff2 = new Staff("1002", "Bob Smith", 28);

        System.out.println("Staff members:");
        System.out.println(staff1);
        System.out.println(staff2);
        System.out.println();

        // Create visitors with different ages and ticket types.
        Visitor visitor1 = new Visitor("2001", "John Carter", 25, "Adult");
        Visitor visitor2 = new Visitor("2002", "Mary Lee", 30, "Child");
        Visitor visitor3 = new Visitor("2003", "David Kim", 19, "Student");
        Visitor visitor4 = new Visitor("2004", "Amy Chen", 25, "Adult");

        ArrayList<Visitor> visitors = new ArrayList<>();
        visitors.add(visitor1);
        visitors.add(visitor2);
        visitors.add(visitor3);
        visitors.add(visitor4);

        System.out.println("Visitors in the order they were created:");
        for (Visitor visitor : visitors) {
            System.out.println(visitor);
        }
        System.out.println();

        // Sort the visitors by age using their natural ordering.
        Collections.sort(visitors);

        System.out.println("Visitors ordered by age (same age ordered by ID):");
        for (Visitor visitor : visitors) {
            System.out.println(visitor);
        }
        System.out.println();

        // Two different objects with the same identifier are the same visitor.
        Visitor visitor1Copy = new Visitor("2001", "John Carter", 25, "Adult");
        System.out.println("Is visitor 2001 equal to a new object with ID 2001? "
                + visitor1.equals(visitor1Copy));
        System.out.println("Is visitor 2001 equal to visitor 2002? "
                + visitor1.equals(visitor2));
        System.out.println();

        // Show that an invalid identifier is rejected by the constructor.
        System.out.println("Attempting to create a visitor with a non-numeric ID:");
        try {
            Visitor invalidVisitor = new Visitor("V2005", "Invalid Visitor", 20, "Adult");
            System.out.println("Unexpected success: " + invalidVisitor);
        } catch (IllegalArgumentException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }
        System.out.println();
    }

    /**
     * Demonstrates Part 2: creating a ride, a show and a toilet, assigning
     * and removing an operator, and having staff inspect a ride and a toilet
     * through the shared {@link Inspectable} type.
     */
    private static void demonstrateAttractions() {
        printSection("Part 2: Modelling the Park's Attractions");

        Ride ride = new Ride("R01", "Thunder Coaster", 4);
        Show show = new Show("S01", "Magic Show", 10);
        Toilet toilet = new Toilet("T01", "Main Plaza");

        System.out.println(ride);
        System.out.println(show);
        System.out.println(toilet);
        System.out.println();

        Staff operator = new Staff("1001", "Alice Johnson", 34, "Ride Operator");

        System.out.println("Assigning and removing an operator:");
        ride.assignOperator(operator);
        Staff currentOperator = ride.getOperator();
        if (currentOperator != null) {
            System.out.println("Operator of " + ride.getName() + ": "
                    + currentOperator.getName());
        }
        ride.removeOperator();
        if (ride.getOperator() == null) {
            System.out.println("Operator of " + ride.getName() + ": none");
        }
        ride.assignOperator(operator);
        show.assignOperator(operator);
        System.out.println();

        System.out.println("Inspecting a ride:");
        operator.performInspection(ride);
        System.out.println();

        System.out.println("Inspecting a toilet:");
        operator.performInspection(toilet);
        System.out.println();

        // A Show does not implement Inspectable, so it cannot be passed to
        // performInspection. This is enforced by the compiler.
        System.out.println("A show is not inspectable, so no inspection is performed on it.");
        System.out.println();
    }

    /**
     * Demonstrates Part 3: adding visitors to a waiting line, displaying the
     * line in arrival order, removing the next visitor to be served, and
     * displaying the line again.
     */
    private static void demonstrateWaitingLine() {
        printSection("Part 3: The Waiting Line");

        Ride ride = new Ride("R03", "Ferris Wheel", 2);

        Visitor visitor1 = new Visitor("2101", "Liam Brown", 22, "Adult");
        Visitor visitor2 = new Visitor("2102", "Olivia Green", 27, "Adult");
        Visitor visitor3 = new Visitor("2103", "Noah White", 18, "Student");

        System.out.println("Visitors join the line in arrival order:");
        ride.joinLine(visitor1);
        ride.joinLine(visitor2);
        ride.joinLine(visitor3);
        System.out.println();

        System.out.println("The waiting line in arrival order:");
        ride.displayWaitingLine();
        System.out.println();

        System.out.println("Removing the visitor who should be served next:");
        Visitor servedVisitor = ride.removeNextWaitingVisitor();
        if (servedVisitor != null) {
            System.out.println("Removed from the line: " + servedVisitor.getName());
        }
        System.out.println();

        System.out.println("The waiting line after the removal:");
        ride.displayWaitingLine();
        System.out.println();

        System.out.println("Trying to remove a visitor from an empty line:");
        Ride emptyRide = new Ride("R04", "Carousel", 1);
        emptyRide.removeNextWaitingVisitor();
        System.out.println();
    }

    /**
     * Demonstrates Part 4: recording visitors in the visit history, checking
     * whether a visitor appears, reporting the count, and displaying the
     * history in two different orders.
     */
    private static void demonstrateVisitHistory() {
        printSection("Part 4: The Visit History");

        Ride ride = new Ride("R05", "Log Flume", 3);

        Visitor visitor1 = new Visitor("2201", "John Carter", 25, "Adult");
        Visitor visitor2 = new Visitor("2202", "Mary Lee", 30, "Child");
        Visitor visitor3 = new Visitor("2203", "David Kim", 19, "Student");
        Visitor visitor4 = new Visitor("2204", "Amy Chen", 25, "Adult");
        Visitor visitor1Again = new Visitor("2201", "John Carter", 25, "Adult");

        System.out.println("Recording visitors in the visit history:");
        ride.recordVisit(visitor1);
        ride.recordVisit(visitor2);
        ride.recordVisit(visitor3);
        ride.recordVisit(visitor4);
        ride.recordVisit(visitor1Again);
        System.out.println();

        System.out.println("Checking whether specific visitors appear in the history:");
        ride.hasVisited(new Visitor("2202", "Mary Lee", 30, "Child"));
        ride.hasVisited(new Visitor("2299", "Unknown Guest", 40, "Adult"));
        System.out.println();

        System.out.println("Number of visit records: " + ride.getVisitCount());
        System.out.println();

        System.out.println("History in the order visitors were served:");
        ride.displayVisitHistory();
        System.out.println();

        System.out.println("History ordered by age:");
        ride.displayVisitHistoryByAge();
        System.out.println();

        System.out.println("History ordered by name, then ticket type:");
        ride.displayVisitHistoryByName();
        System.out.println();
    }

    /**
     * Demonstrates Part 5: running cycles of a ride and a show, including the
     * cases where a ride correctly refuses to run and a show runs to an empty
     * house.
     */
    private static void demonstrateOperatingAttraction() {
        printSection("Part 5: Operating an Attraction");

        Staff operator = new Staff("1101", "Alice Johnson", 34, "Ride Operator");

        Ride ride = new Ride("R06", "Thunder Coaster", 2);
        ride.assignOperator(operator);

        Visitor visitor1 = new Visitor("2301", "Liam Brown", 22, "Adult");
        Visitor visitor2 = new Visitor("2302", "Olivia Green", 27, "Adult");
        Visitor visitor3 = new Visitor("2303", "Noah White", 18, "Student");
        ride.joinLine(visitor1);
        ride.joinLine(visitor2);
        ride.joinLine(visitor3);
        System.out.println();

        System.out.println("Ride before any cycle:");
        ride.displayWaitingLine();
        ride.displayVisitHistory();
        System.out.println("Cycles run: " + ride.getCycleCount());
        System.out.println();

        System.out.println("Running the first ride cycle:");
        ride.runCycle();
        System.out.println();

        System.out.println("Running the second ride cycle:");
        ride.runCycle();
        System.out.println();

        System.out.println("Running a third ride cycle with an empty line:");
        ride.runCycle();
        System.out.println();

        System.out.println("Ride after three attempted cycles:");
        ride.displayWaitingLine();
        ride.displayVisitHistory();
        System.out.println("Cycles run: " + ride.getCycleCount());
        System.out.println();

        System.out.println("A ride with no operator refuses to run:");
        Ride unoperatedRide = new Ride("R07", "Teacups", 2);
        unoperatedRide.joinLine(new Visitor("2304", "Emma Stone", 24, "Adult"));
        unoperatedRide.runCycle();
        System.out.println();

        System.out.println("A ride closed for inspection refuses to run:");
        ride.startInspection();
        ride.joinLine(new Visitor("2305", "Jack Turner", 29, "Adult"));
        ride.runCycle();
        ride.recordInspectionResult("Passed safety inspection.");
        ride.finishInspection();
        System.out.println("Inspection finished; ride closed: "
                + ride.isClosedForInspection());
        System.out.println();

        System.out.println("A show runs even when nobody is waiting:");
        Show show = new Show("S02", "Magic Show", 5);
        show.assignOperator(operator);
        show.runCycle();
        show.joinLine(new Visitor("2306", "Sophia Reed", 21, "Adult"));
        show.joinLine(new Visitor("2307", "Lucas Hall", 26, "Adult"));
        show.runCycle();
        show.displayWaitingLine();
        show.displayVisitHistory();
        System.out.println("Cycles run: " + show.getCycleCount());
        System.out.println();
    }

    /**
     * Demonstrates Part 6: registering attractions of different kinds,
     * looking one up by identifier, reporting each attraction's visitor count
     * and reporting the number of distinct visitors across the whole park.
     */
    private static void demonstrateParkManagement() {
        printSection("Part 6: Managing the Park");

        ThemePark park = new ThemePark();
        Staff operator = new Staff("1201", "Alice Johnson", 34, "Ride Operator");

        Ride coaster = new Ride("R10", "Thunder Coaster", 2);
        Show magic = new Show("S10", "Magic Show", 2);
        Ride wheel = new Ride("R11", "Ferris Wheel", 2);

        System.out.println("Registering attractions:");
        park.registerAttraction(coaster);
        park.registerAttraction(magic);
        park.registerAttraction(wheel);
        System.out.println();

        coaster.assignOperator(operator);
        magic.assignOperator(operator);
        wheel.assignOperator(operator);
        System.out.println();

        Visitor visitor1 = new Visitor("2401", "John Carter", 25, "Adult");
        Visitor visitor2 = new Visitor("2402", "Mary Lee", 30, "Child");
        Visitor visitor3 = new Visitor("2403", "David Kim", 19, "Student");

        System.out.println("Serving visitors at the attractions:");
        coaster.joinLine(visitor1);
        coaster.joinLine(visitor2);
        coaster.runCycle();

        magic.joinLine(visitor2);
        magic.joinLine(visitor3);
        magic.runCycle();

        wheel.joinLine(visitor1);
        wheel.runCycle();
        System.out.println();

        System.out.println("Looking up an attraction by ID:");
        Attraction found = park.findAttraction("R10");
        if (found != null) {
            System.out.println("  " + found);
        }
        park.findAttraction("R99");
        System.out.println();

        System.out.println("Seats served by each attraction:");
        park.displayAttractionReport();
        System.out.println("R10 seats served: " + park.getSeatsServed("R10"));
        System.out.println("S10 seats served: " + park.getSeatsServed("S10"));
        System.out.println("R11 seats served: " + park.getSeatsServed("R11"));
        System.out.println();
        System.out.println("Total seats served across the park: "
                + park.getTotalSeatsServed());
        System.out.println("Distinct visitors admitted across the park: "
                + park.getDistinctVisitorCount());
        System.out.println();
        System.out.println("John attended R10 and R11, and Mary attended R10 and S10,");
        System.out.println("so the five seat records represent only three distinct visitors.");
        System.out.println();
    }

    /**
     * Demonstrates Part 7: saving a populated park, loading it into a fresh
     * park and confirming that operators, waiting visitors and visit history
     * all match. It also shows how a missing file and a damaged line are
     * handled without losing the rest of the data.
     */
    private static void demonstrateBackupAndRestore() {
        printSection("Part 7: Backing Up and Restoring the Park");

        ThemePark original = new ThemePark();
        Staff operator = new Staff("1301", "Alice Johnson", 34, "Ride Operator");

        Ride coaster = new Ride("R20", "Thunder Coaster", 2);
        Show magic = new Show("S20", "Magic Show", 3);
        original.registerAttraction(coaster);
        original.registerAttraction(magic);
        coaster.assignOperator(operator);
        magic.assignOperator(operator);

        Visitor visitor1 = new Visitor("2501", "John Carter", 25, "Adult");
        Visitor visitor2 = new Visitor("2502", "Mary Lee", 30, "Child");
        Visitor visitor3 = new Visitor("2503", "David Kim", 19, "Student");
        Visitor visitor4 = new Visitor("2504", "Amy Chen", 25, "Adult");

        coaster.joinLine(visitor1);
        coaster.joinLine(visitor2);
        coaster.joinLine(visitor3);
        coaster.runCycle();

        magic.joinLine(visitor1);
        magic.joinLine(visitor2);
        magic.joinLine(visitor3);
        magic.joinLine(visitor4);
        magic.runCycle();
        System.out.println();

        System.out.println("Original park before saving:");
        original.displayAttractionReport();
        printAttractionDetails(original, "R20");
        printAttractionDetails(original, "S20");
        System.out.println();

        String fileName = "park-data.txt";
        ParkBackup.save(original, fileName);
        System.out.println();

        System.out.println("Loading the saved park into a fresh park:");
        ThemePark restored = ParkBackup.load(fileName);
        System.out.println();
        System.out.println("Restored park:");
        restored.displayAttractionReport();
        printAttractionDetails(restored, "R20");
        printAttractionDetails(restored, "S20");
        System.out.println();

        System.out.println("Handling a missing file:");
        ThemePark missingPark = ParkBackup.load("missing-park.txt");
        System.out.println("Attractions loaded from the missing file: "
                + missingPark.getAttractionCount());
        System.out.println();

        System.out.println("Handling a corrupted file:");
        writeCorruptedTestFile("corrupted-park.txt");
        ThemePark corruptedPark = ParkBackup.load("corrupted-park.txt");
        System.out.println("Attractions loaded from the corrupted file: "
                + corruptedPark.getAttractionCount());
        System.out.println("Valid history records kept for R99: "
                + corruptedPark.getSeatsServed("R99"));
        System.out.println();
    }

    /**
     * Prints the operator, waiting line and visit history of one attraction.
     *
     * @param park         the park containing the attraction
     * @param attractionId the identifier of the attraction
     */
    private static void printAttractionDetails(ThemePark park,
            String attractionId) {
        Attraction attraction = park.getAttraction(attractionId);
        if (attraction == null) {
            System.out.println("Attraction " + attractionId
                    + " was not restored.");
            return;
        }
        System.out.println(attraction);
        attraction.displayWaitingLine();
        attraction.displayVisitHistory();
    }

    /**
     * Creates a small file containing one valid attraction record, one badly
     * formed waiting record and one valid history record.
     *
     * @param fileName the name of the test file to create
     */
    private static void writeCorruptedTestFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("ATTRACTION|Ride|R99|Broken Ride|2|0");
            writer.newLine();
            writer.write("WAITING|R99|not-a-number|Bad Visitor|25|Adult");
            writer.newLine();
            writer.write("HISTORY|R99|2901|John Carter|25|Adult");
            writer.newLine();
        } catch (IOException exception) {
            System.out.println("Warning: could not create the test file: "
                    + exception.getMessage());
        }
    }

    /**
     * Demonstrates Part 8: running a ride and a show at the same time on a
     * fixed thread pool, updating a shared park-wide total safely, and
     * waiting for every task to finish before reporting the result.
     */
    private static void demonstrateConcurrentOperation() {
        printSection("Part 8: Running the Park Concurrently");

        ThemePark park = new ThemePark();
        Staff operator = new Staff("1401", "Alice Johnson", 34, "Ride Operator");

        Ride coaster = new Ride("R30", "Thunder Coaster", 2);
        Show magic = new Show("S30", "Magic Show", 3);
        park.registerAttraction(coaster);
        park.registerAttraction(magic);
        coaster.assignOperator(operator);
        magic.assignOperator(operator);

        for (int i = 1; i <= 10; i++) {
            coaster.joinLine(new Visitor("3100" + i,
                    "Coaster Guest " + i, 20 + i, "Adult"));
        }
        for (int i = 1; i <= 8; i++) {
            magic.joinLine(new Visitor("3200" + i,
                    "Show Guest " + i, 20 + i, "Adult"));
        }
        System.out.println();

        System.out.println("Starting both attractions at the same time:");
        AttractionTask rideTask = new AttractionTask(coaster, park, 4, 150);
        AttractionTask showTask = new AttractionTask(magic, park, 4, 200);

        ExecutorService pool = Executors.newFixedThreadPool(2);
        pool.execute(rideTask);
        pool.execute(showTask);
        pool.shutdown();

        while (!pool.isTerminated()) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException exception) {
                System.out.println("The main thread was interrupted while waiting.");
                break;
            }
        }

        System.out.println();
        System.out.println("All attraction tasks have finished.");
        System.out.println("Ride cycles: " + coaster.getCycleCount()
                + ", ride visitors served: " + coaster.getVisitCount());
        System.out.println("Show cycles: " + magic.getCycleCount()
                + ", show visitors served: " + magic.getVisitCount());

        int historyTotal = coaster.getVisitCount() + magic.getVisitCount();
        System.out.println("Park-wide shared total: "
                + park.getParkWideServedCount());
        System.out.println("Sum of attraction histories: " + historyTotal);
        System.out.println("Do the two totals match? "
                + (park.getParkWideServedCount() == historyTotal));
        System.out.println();
    }

    /**
     * Prints a section heading followed by a separator line.
     *
     * @param title the title of the section
     */
    private static void printSection(String title) {
        System.out.println(title);
        for (int i = 0; i < title.length(); i++) {
            System.out.print("-");
        }
        System.out.println();
        System.out.println();
    }
}
