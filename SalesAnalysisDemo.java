/**
 * Asks the user for a sales data file and displays its analysis.
 *
 * @author Luis Castillo
 * @since 12/13/26
 * @version 1.0
 */
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class SalesAnalysisDemo
{
    /**
     * Runs the sales analysis program.
     *
     * @param args command line arguments (not used)
     * @throws IOException if the file cannot be opened
     */
    public static void main(String[] args) throws IOException
    {
        Scanner keyboard = new Scanner(System.in);
        String fileName;
        File file;

        do
        {
            System.out.print("Enter the path to the SalesData.txt file: ");
            fileName = keyboard.nextLine();
            file = new File(fileName);

            if (!file.exists())
            {
                System.out.println("File not found. Please try again.");
            }
        } while (!file.exists());

        SalesAnalysis analysis = new SalesAnalysis(fileName);
        analysis.processFile();
        analysis.writeOutput();

        keyboard.close();
    }
}
