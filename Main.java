import service.ResultService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ResultService service = new ResultService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Student");
            System.out.println("2.View Result");
            System.out.println("3.Delete Student");
            System.out.println("4.Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Roll No: ");
                    String roll = sc.nextLine();
                    System.out.print("Marks: ");
                    int marks = sc.nextInt();
                    service.addStudent(name, roll, marks);
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Roll No: ");
                    service.viewResult(sc.nextLine());
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Roll No: ");
                    service.deleteStudent(sc.nextLine());
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}
