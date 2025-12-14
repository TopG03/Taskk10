
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class task2 {
    static void main(String[] args) {

        Set<String> Employees = new HashSet<String>();
        File file = new File("employees.txt");

        try (Scanner myReader = new Scanner(file)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                Employees.add(data);
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error ! File not found!");
        }

        System.out.println("Employees: " + Employees.size());

        for (String data : Employees) {
            System.out.println(data);
        }
    }
}
