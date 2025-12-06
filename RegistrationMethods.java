import java.io.*;
import java.util.*;
import java.util.Arrays;
/**
 * Registrationmethods manages file input and output and procsess an array of carowner
 * objects to determine registration status like overdue or almost due.
 *
 * @author Alek Robles Ibarra
 * @version V1.0
 * @since 12/5/2025
 */
public class RegistrationMethods 
{
    String inputFileName , outputFileName;
    final static int REG_MONTH = 4;
    final static int REG_YEAR = 2025;
    Scanner keyboard = new Scanner(System.in);
    /**
     * Prompts the user for input and output file paths and ensures the file
     * exists before accepting it.
     */
    public void setFileNames()
    {
        File inputFile;
        do{
            System.out.print("Enter a path to CSV input file: ");
            inputFileName = keyboard.nextLine();
            inputFile =  new File(inputFileName);
            if(!inputFile.exists()) {
                System.out.println("File Not found! Please try again.");
            }
        } while (!inputFile.exists());
        System.out.print("Enter path to output file : ");
        outputFileName = keyboard.nextLine();
    }

    /**
     * Counts how many CarOwner records appear within the CSV file.
     *
     * @throws IOException if the file cannot be read
     * @return the number of lines of data within the input file
     */
    public int getArraySize() throws IOException
    {
        File inputFile = new File(inputFileName);
        Scanner fileScan = new Scanner(inputFile);

        int count = 0;

        fileScan.nextLine();

        while (fileScan.hasNextLine()) {
            fileScan.nextLine();
            count++;
        }
        fileScan.close();
        return count;
    }

    /**
     * Reads the CSV file and fills in the given array with CarOwner objects.
     * @param inArray the array to fill with CarOwner objects
     * @throws IOException if the input file cannot be read
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException
    {
        File inputFile = new File(inputFileName);
        Scanner fileScan = new Scanner(inputFile);

        fileScan.nextLine();

        int index = 0;

        while (fileScan.hasNextLine()) {
            String line = fileScan.nextLine();
            String[] parts = line.split(",");
            String last = parts[0];
            String first = parts[1];
            String license = parts[2];
            int month = Integer.parseInt(parts[3]);
            int year = Integer.parseInt(parts[4]);

            inArray[index] = new CarOwner(first,last,license,month,year);
            index++;

        }
        fileScan.close();
    }

    /**
     * Appends a formatted report to the output file
     * @param inMsg a header message for the report
     * @param inArray the array of CarOwner objects to print
     * @throws IOException if writing to the file fails.
     * 
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException
    {
        PrintWriter out = new PrintWriter(new FileWriter(outputFileName,true));
        out.println(inMsg);
        for (CarOwner owner: inArray) {
            if (owner!=null){
                out.println(owner.toString());
            }
        }
        out.println();
        out.close();
    }

    /**
     * Returns an array of CarOwners whose registration has been expired for more than 12 months
     * @param inArray the full list of CarOwners
     * @return an array of overdue CarOwners
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
    {
        int count = 0;
        for (CarOwner owner : inArray){
            int monthsOld = ( REG_YEAR - owner.getYear()) * 12 + (REG_MONTH - owner.getMonth());
            if(monthsOld > 12) 
                count++;
        }
        CarOwner[] result = new CarOwner[count];
        int index =0;
        for (CarOwner owner : inArray) {
            int monthsOld = ( REG_YEAR - owner.getYear()) * 12 + (REG_MONTH - owner.getMonth());
            if(monthsOld > 12) {
                result[index] = owner;
                index++;
            }
        }
        return result;
    }

    /**
     * Returns CarOwners whose registration is 10-12 months old(Expiring within 3 months)
     * @param inArray the full list of CarOwners
     * @return an array of owners with soon to expire registration
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
    {
        int count = 0;
        for (CarOwner owner : inArray) {
            int monthsOld = ( REG_YEAR - owner.getYear()) * 12 + (REG_MONTH - owner.getMonth());
            if(monthsOld >= 10 && monthsOld <=12)
                count++;
        }
        CarOwner[] result = new CarOwner[count];
        int index = 0;
        for (CarOwner owner : inArray) {
            int monthsOld = ( REG_YEAR - owner.getYear()) * 12 + (REG_MONTH - owner.getMonth());
            if(monthsOld >= 10 && monthsOld <=12){
                result[index] = owner;
                index++;
            }
        }
        return result;
    }

    /**
     * Retrives the output file name selected by the user
     * @return the output file path as a String
     */
    public String getOutputFileName()
    {
        return outputFileName;

    }
}