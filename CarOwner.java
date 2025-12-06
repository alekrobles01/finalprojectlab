
/**
 * The CarOwner class extends citizen and stores vehicle registration data
 * which includes licencse plate number, renewal month and renewal year.
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 12/5/2025
 */
public class CarOwner extends Citizen
{
    private String license;
    private int month;
    private int year;

    /**
     * Defualt Constructor, which initializes fields to placeholder values.
     */
    public CarOwner()
    {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Constructs a CarOwner with all fields fully specified.
     * @param inFirst the first name
     * @param inLast the last name
     * @param inLicense the vehicle license plate number
     * @param inMonth the geistration renewal month 
     * @param inYear the registration renewal year
     */
    public CarOwner(String inFirst , String inLast, String inLicense, int inMonth, int inYear)
    {
        super(inFirst , inLast);
        this.license = inLicense;
        this.month = inMonth;
        this.year = inYear;
        
    }

    /**
     * Sets the license plate number.
     */
    public void setLicense(String inLicense)
    {
        this.license = inLicense;
    }

    /**
     * Retrives the license plate numnber.
     * @return the license plate
     */
    public String getLicense()
    {
        return license;
    }

    /**
     * Sets the registration renewal month
     * @param inMonth the new month
     */
    public void setMonth(int inMonth)
    {
        this.month = inMonth;
    }

    /**
     * Retrives the registration renewal month
     * @return inMonth the new month
     */
    public int getMonth()
    {
        return month;
    }

    /**
     * Sets the registration renewal year
     * @param inYear the new year
     */
    public void setYear(int inYear)
    {
        this.year = inYear;
    }

    /**
     * Retrieves the registration renewal year
     * @return the year
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Returns a formmated string containing  all CarOwner information
     * @return formatted owner details
     */
    @Override
    public String toString()
    {
        return String.format("%-15s %-15s %-10s %02d/%d",
        getFirstName(),
        getLastName(),
        license,
        month,
        year);
    }
}