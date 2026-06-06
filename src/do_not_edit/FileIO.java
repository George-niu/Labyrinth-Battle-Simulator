package do_not_edit;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

/**
 * Utility class responsible for reading data from an external file.
 * <p>
 * This class handles file input operations for loading labyrinth data from a
 * predefined text file. It reads the file line by line, trims whitespace, and
 * stores each line in a list for further processing by the application.
 * </p>
 *
 * @author FIT1051 Admin
 * @version 1.0 - created the class and {@link #readFile()} method
 */
public class FileIO
{

    private final String fileName;

    /**
     * Constructs a do_not_edit.FileIO object and sets the default file path for reading
     * labyrinth data.
     * <p>
     * The file path is fixed to "resources/labyrinths.txt".
     * </p>
     */
    public FileIO()
    {
        this.fileName = "resources/labyrinths.txt";
    }

    /**
     * Reads the contents of the labyrinth data file.
     * <p>
     * This method opens the file, reads it line by line, trims each line to
     * remove leading and trailing whitespace, and stores the result in an
     * ArrayList. If an error occurs during reading, an error message is
     * printed.
     * </p>
     *
     * @return a list of strings representing each line in the file
     */
    public ArrayList<String> readFile()
    {
        ArrayList<String> lines = new ArrayList<>();
        String thisLine;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName)))
        {
            while ((thisLine = br.readLine()) != null)
            {
                lines.add(thisLine.trim());
            }
        } catch (Exception e)
        {
            System.out.println("Error reading file: " + fileName);
        }


        return lines;
    }

}
