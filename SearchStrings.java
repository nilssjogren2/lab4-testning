import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SearchStrings {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter command: ");
        
        String command = input.next(); // search
        String pattern = input.next(); // word to search for
        String fileName = input.next(); // the file to search

        if (command.equals("search")) {
            try{
                Scanner fileScanner = new Scanner(new File(fileName));
                
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    if (line.contains(pattern)) {
                        System.out.println(line);
                    }
                }

                fileScanner.close();
            } catch (FileNotFoundException e) {
                System.out.print("Error reading file");
                e.printStackTrace();
            }
            
        }
        
        input.close();
    }
}