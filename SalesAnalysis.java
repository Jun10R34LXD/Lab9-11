/**
 * Reads daily sales from a file, totals them by week, and reports
 * weekly and overall sales figures. Each line of the file holds one
 * week of comma-separated daily sales.
 *
 * @author Luis Castillo
 * @since 12/13/26
 * @version 1.0
 */
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class SalesAnalysis
{
    /** The number of weeks of sales data in the file. */
    public static final int WEEKS_IN_MONTH = 4;

    private double[] weeklyTotal;   // total sales for each week
    private String inputFile;       // path to the sales data file
    private int lineNumber = 0;     // index of the next week to fill

    /**
     * Creates a SalesAnalysis for the given sales data file.
     *
     * @param inputFile the name or path of the sales data file
     */
    public SalesAnalysis(String inputFile)
    {
        this.inputFile = inputFile;
        weeklyTotal = new double[WEEKS_IN_MONTH];
    }

    /**
     * Reads the sales data file line by line and stores the
     * total sales for each week.
     *
     * @throws IOException if the file cannot be opened
     */
    public void processFile() throws IOException
    {
        File file = new File(inputFile);
        Scanner input = new Scanner(file);

        while (input.hasNextLine())
        {
            String line = input.nextLine();
            String[] dailySales = line.split(",");
            setArrayElement(dailySales);
        }

        input.close();
    }

    /**
     * Totals one week of daily sales and stores the result in
     * the next open element of the weekly totals array.
     *
     * @param inArray the daily sales for one week, as Strings
     */
    private void setArrayElement(String[] inArray)
    {
        double total = 0;

        for (String value : inArray)
        {
            total += Double.parseDouble(value);
        }

        weeklyTotal[lineNumber] = total;
        lineNumber++;
    }

    /**
     * Prints the total and average daily sales for each week,
     * followed by a summary of all weeks.
     */
    public void writeOutput()
    {
        final int DAYS_IN_WEEK = 7;
        double totalSales = 0;
        double dailySales;
        double min = weeklyTotal[0];
        double max = weeklyTotal[0];
        int minWeek = 0;
        int maxWeek = 0;

        for (int i = 0; i < weeklyTotal.length; i++)
        {
            totalSales += weeklyTotal[i];

            if (weeklyTotal[i] < min)
            {
                min = weeklyTotal[i];
                minWeek = i;
            }

            if (weeklyTotal[i] > max)
            {
                max = weeklyTotal[i];
                maxWeek = i;
            }

            dailySales = weeklyTotal[i] / DAYS_IN_WEEK;

            System.out.println("Week" + (i + 1) + " Info");
            System.out.printf("Total Sales: $%,.2f%n", weeklyTotal[i]);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n", dailySales);
        }

        System.out.printf("Total Sales for all Weeks: $%,.2f%n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f%n", totalSales / WEEKS_IN_MONTH);
        System.out.println("Week" + (maxWeek + 1) + " had the highest amount of sales");
        System.out.println("Week" + (minWeek + 1) + " had the lowest amount of sales");
    }
}
