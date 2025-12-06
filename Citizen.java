
/**
 * The citizen class represents a basic person with a first and last name.
 *
 * @author  Alek Robles Ibarra
 * @version V1.0
 * @since 12/5/2025
 */
public class Citizen
{
    private String firstName;
    private String lastName;
    /**
     * Defualt Constructor, initializes the citizen with placeholder names.
     */
    public Citizen()
    {
        firstName = "No Name";
        lastName = "No Name";

    }

    /**
     * Constructs a citizien with a specific first and last name.
     */
    public Citizen(String inFirst, String inLast)
    {
        this.firstName = inFirst;
        this.lastName = inLast;
    }

    /**
     * Sets the first name of the citizen.
     */
    public void setFirstName(String inFirst)
    {
        this.firstName = inFirst;
    }

    /**
     * Retrieves the citizens first name.
     */
    public String getFirstName()
    {
        return firstName;
    }

    /**
     * Sets the last name of the citizen.
     */
    public void setLastName(String inLast)
    {
        this.lastName = inLast;
    }

    /**
     * Retrives the citizens last name.
     * @return the last name
     */
    public String getLastName()
    {
        return lastName;
    }

    /**
     * Returns a string representation of the citizien
     * @return the full name in "first last" format
     */
    @Override
    public String toString()
    {
        return firstName + "  " + lastName;
    }
}