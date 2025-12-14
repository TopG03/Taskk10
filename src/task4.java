
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;

public class task4 {
    static void main(String[] args) {

        ArrayList<String> Employees = new ArrayList<>();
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

        Employees.sort(Collections.reverseOrder());
        System.out.println("Employees: " + Employees.size());

        for (int i = 0; i < Employees.size(); i++) {
            System.out.println(Employees.get(i));
        }
    }
}
