import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many students? ");
        int n = 0;
        if (sc.hasNextInt()) {
            n = sc.nextInt();
        }
        sc.nextLine();
        ArrayList<String> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            String name = sc.nextLine().trim();
            if (!name.isEmpty()) {
                students.add(name);
            } else {
                i--;
            }
        }

        Collections.sort(students, String.CASE_INSENSITIVE_ORDER);

        System.out.println("\nStudents sorted alphabetically:");
        for (String s : students) {
            System.out.println(s);
        }
        sc.close();
    }
}