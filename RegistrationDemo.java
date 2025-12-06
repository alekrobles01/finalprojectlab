import java.util.*;
import java.io.*;

/**
 * The RegistrationDemo class serves as the driver program, which helps load car 
 * registration records from a CSV file and helps process them writing them to an output file
 * 
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 12/5/2025
 */
public class RegistrationDemo
{
    public static void main(String[] args) throws IOException
    {
        RegistrationMethods dmv = new RegistrationMethods();

        dmv.setFileNames();

        int size = dmv.getArraySize();

        CarOwner[] ltState = new CarOwner[size];

        dmv.processTextToArray(ltState);

        dmv.printArrayToFile("List of Car Owners", ltState);

        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

        System.out.println();
        System.out.println("Output written to: " + dmv.getOutputFileName());

    }
}