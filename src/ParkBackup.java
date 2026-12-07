import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Saves the park to a text file and loads it back.
 * <p>
 * A single file is used because the park is one complete snapshot: every
 * attraction, its operator, its waiting visitors and its visit history. Each
 * line is one record and the values are separated by a vertical bar. A
 * vertical bar is preferred to a comma because names may contain commas, which
 * would make the format ambiguous. For example:
 * <pre>
 * ATTRACTION|Ride|R01|Thunder Coaster|2|3
 * OPERATOR|R01|1001|Alice Johnson|34|Ride Operator
 * WAITING|R01|2001|John Carter|25|Adult
 * HISTORY|R01|2002|Mary Lee|30|Child
 * </pre>
 * A bad line is reported and skipped so that one damaged record does not lose
 * the rest of the park's data. Buffered readers and writers are used so that
 * the program does not perform one disk operation per character, and
 * try-with-resources closes them even if an error occurs.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public class ParkBackup {

    /**
     * Prevents instantiation because this class only provides static methods.
     */
    private ParkBackup() {
    }

    /** The separator used in the file. */
    private static final String SEPARATOR = "|";

    /** The separator pattern used by {@link String#split(String)}. */
    private static final String SPLIT_PATTERN = "\\|";

    /**
     * Saves every attraction in the park to a text file.
     *
     * @param park     the park to save
     * @param fileName the name of the file to write
     */
    public static void save(ThemePark park, String fileName) {
        if (park == null) {
            System.out.println("Error: cannot save a null park.");
            return;
        }

        File file = new File(fileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Attraction attraction : park.getAllAttractions()) {
                writer.write("ATTRACTION" + SEPARATOR
                        + attraction.getAttractionType() + SEPARATOR
                        + attraction.getId() + SEPARATOR
                        + attraction.getName() + SEPARATOR
                        + attraction.getSeatsPerCycle() + SEPARATOR
                        + attraction.getCycleCount());
                writer.newLine();

                Staff operator = attraction.getOperator();
                if (operator != null) {
                    writer.write("OPERATOR" + SEPARATOR
                            + attraction.getId() + SEPARATOR
                            + operator.getId() + SEPARATOR
                            + operator.getName() + SEPARATOR
                            + operator.getAge() + SEPARATOR
                            + operator.getRole());
                    writer.newLine();
                }

                for (Visitor visitor : attraction.getWaitingLineSnapshot()) {
                    writer.write("WAITING" + SEPARATOR
                            + attraction.getId() + SEPARATOR
                            + visitor.getId() + SEPARATOR
                            + visitor.getName() + SEPARATOR
                            + visitor.getAge() + SEPARATOR
                            + visitor.getTicketType());
                    writer.newLine();
                }

                for (Visitor visitor : attraction.getVisitHistorySnapshot()) {
                    writer.write("HISTORY" + SEPARATOR
                            + attraction.getId() + SEPARATOR
                            + visitor.getId() + SEPARATOR
                            + visitor.getName() + SEPARATOR
                            + visitor.getAge() + SEPARATOR
                            + visitor.getTicketType());
                    writer.newLine();
                }
            }
            System.out.println("Park saved successfully to "
                    + file.getAbsolutePath() + ".");
        } catch (IOException exception) {
            System.out.println("Error: the park could not be saved to "
                    + fileName + ": " + exception.getMessage());
        }
    }

    /**
     * Loads a park from a text file. If the file is missing or a line cannot
     * be parsed, the problem is reported and the method continues with the
     * records it can read.
     *
     * @param fileName the name of the file to read
     * @return the restored park, which is empty if nothing could be loaded
     */
    public static ThemePark load(String fileName) {
        ThemePark park = new ThemePark();
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("Error: the file " + fileName
                    + " does not exist. An empty park was created.");
            return park;
        }

        int attractionsLoaded = 0;
        int badLines = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] parts = line.split(SPLIT_PATTERN, -1);
                    String recordType = parts[0];

                    if (recordType.equals("ATTRACTION")) {
                        if (parts.length != 6) {
                            throw new IllegalArgumentException(
                                    "an ATTRACTION record needs 6 fields");
                        }
                        Attraction attraction = createAttraction(
                                parts[1], parts[2], parts[3],
                                Integer.parseInt(parts[4]));
                        attraction.restoreCycleCount(Integer.parseInt(parts[5]));
                        park.restoreAttraction(attraction);
                        attractionsLoaded++;
                    } else if (recordType.equals("OPERATOR")) {
                        if (parts.length != 6) {
                            throw new IllegalArgumentException(
                                    "an OPERATOR record needs 6 fields");
                        }
                        Attraction attraction = getRequiredAttraction(
                                park, parts[1]);
                        Staff operator = new Staff(parts[2], parts[3],
                                Integer.parseInt(parts[4]), parts[5]);
                        attraction.restoreOperator(operator);
                    } else if (recordType.equals("WAITING")) {
                        if (parts.length != 6) {
                            throw new IllegalArgumentException(
                                    "a WAITING record needs 6 fields");
                        }
                        Attraction attraction = getRequiredAttraction(
                                park, parts[1]);
                        Visitor visitor = new Visitor(parts[2], parts[3],
                                Integer.parseInt(parts[4]), parts[5]);
                        attraction.restoreWaitingVisitor(visitor);
                    } else if (recordType.equals("HISTORY")) {
                        if (parts.length != 6) {
                            throw new IllegalArgumentException(
                                    "a HISTORY record needs 6 fields");
                        }
                        Attraction attraction = getRequiredAttraction(
                                park, parts[1]);
                        Visitor visitor = new Visitor(parts[2], parts[3],
                                Integer.parseInt(parts[4]), parts[5]);
                        attraction.restoreVisit(visitor);
                    } else {
                        throw new IllegalArgumentException(
                                "unknown record type " + recordType);
                    }
                } catch (IllegalArgumentException exception) {
                    System.out.println("Warning: line " + lineNumber
                            + " was skipped: " + exception.getMessage());
                    badLines++;
                }
            }

            System.out.println("Park loaded from " + file.getAbsolutePath() + ".");
            System.out.println("Attractions loaded: " + attractionsLoaded
                    + "; bad lines skipped: " + badLines + ".");
        } catch (FileNotFoundException exception) {
            System.out.println("Error: the file " + fileName
                    + " could not be opened.");
        } catch (IOException exception) {
            System.out.println("Error: the file " + fileName
                    + " could not be read: " + exception.getMessage());
        }

        return park;
    }

    /**
     * Creates a ride or a show from the values stored in the file.
     *
     * @param type          the saved attraction type
     * @param id            the saved identifier
     * @param name          the saved name
     * @param seatsPerCycle the saved capacity
     * @return the recreated attraction
     */
    private static Attraction createAttraction(String type, String id,
            String name, int seatsPerCycle) {
        if (type.equals("Ride")) {
            return new Ride(id, name, seatsPerCycle);
        }
        if (type.equals("Show")) {
            return new Show(id, name, seatsPerCycle);
        }
        throw new IllegalArgumentException(
                "unknown attraction type " + type);
    }

    /**
     * Returns the attraction referenced by a record, or reports a bad line.
     *
     * @param park          the park being restored
     * @param attractionId  the referenced identifier
     * @return the matching attraction
     */
    private static Attraction getRequiredAttraction(ThemePark park,
            String attractionId) {
        Attraction attraction = park.getAttraction(attractionId);
        if (attraction == null) {
            throw new IllegalArgumentException(
                    "unknown attraction ID " + attractionId);
        }
        return attraction;
    }
}
