import java.util.Objects;

/**
 * Represents a person in the theme park.
 * <p>
 * This abstract class holds the information that every person in the park
 * shares: a numeric identifier, a name and an age. It is abstract because a
 * "plain person" is never created by the system; every person is either a
 * member of staff or a visitor.
 * <p>
 * The fields are private and can only be read through getters, so an object
 * can never be put into an invalid state after it has been created. All
 * validation happens in the constructor.
 *
 * @author Xiaohan Wu (Student ID: 25259447)
 */
public abstract class Person {

    /** The unique identifier of the person. It may contain digits only. */
    private final String id;

    /** The full name of the person. */
    private final String name;

    /** The age of the person in years. */
    private final int age;

    /**
     * Creates a person with the specified identifier, name and age.
     *
     * @param id   the unique identifier; digits only
     * @param name the full name of the person
     * @param age  the age of the person; zero or greater
     * @throws IllegalArgumentException if the id is not numeric, the name is
     *                                  empty, or the age is negative
     */
    protected Person(String id, String name, int age) {
        if (!isNumeric(id)) {
            throw new IllegalArgumentException(
                    "ID must contain digits only.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Name cannot be empty.");
        }
        if (age < 0) {
            throw new IllegalArgumentException(
                    "Age cannot be negative.");
        }
        this.id = id;
        this.name = name;
        this.age = age;
    }

    /**
     * Checks whether a string contains digits only.
     *
     * @param value the string to check
     * @return {@code true} if the string is not null, not empty and contains
     *         only the characters '0' to '9'
     */
    private static boolean isNumeric(String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            char character = value.charAt(i);
            if (character < '0' || character > '9') {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns the unique identifier of this person.
     *
     * @return the person's identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the full name of this person.
     *
     * @return the person's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the age of this person.
     *
     * @return the person's age
     */
    public int getAge() {
        return age;
    }

    /**
     * Returns a readable description of the fields shared by every person.
     *
     * @return a string containing the id, name and age
     */
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }

    /**
     * Indicates whether some other object is "equal to" this person.
     * <p>
     * Two people are considered the same when they are of the same concrete
     * class and have the same identifier. The identifier is the only piece of
     * information that uniquely identifies a person in the park.
     *
     * @param other the reference object with which to compare
     * @return {@code true} if the other object is the same kind of person with
     *         the same identifier
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Person person = (Person) other;
        return this.id.equals(person.id);
    }

    /**
     * Returns a hash code value for this person based on the identifier.
     *
     * @return a hash code value for this object
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
