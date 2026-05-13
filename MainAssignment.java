import java.util.Scanner;

public class MainAssignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentQueueAssignment queue = new StudentQueueAssignment();
        int menu;

        do {
            System.out.println("\n=== STUDENT SERVICE SYSTEM ===");
            System.out.println("1. Add to Queue (Register)");
            System.out.println("2. Call Next Student (Dequeue)");
            System.out.println("3. Peek Front & Rear Student");
            System.out.println("4. Check Total Queue Size");
            System.out.println("5. Clear All Queue");
            System.out.println("6. Exit");
            System.out.print("Select menu: ");
            menu = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (menu) {
                case 1:
                    System.out.print("NIM: "); String nim = sc.nextLine();
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Class: "); String kls = sc.nextLine();
                    System.out.print("GPA: "); double gpa = sc.nextDouble();
                    queue.enqueue(new StudentAssignment(nim, name, kls, gpa));
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.peek();
                    break;
                case 4:
                    queue.displaySize();
                    break;
                case 5:
                    queue.clear();
                    break;
                case 6:
                    System.out.println("Exiting system. Thank you.");
                    break;
                default:
                    System.out.println("Invalid menu selection!");
            }
        } while (menu != 6);
    }
}