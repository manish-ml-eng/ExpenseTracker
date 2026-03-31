import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        while (true) {
            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter category: ");
                String category = sc.next();

                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();

                manager.addExpense(category, amount);
            } 
            else if (choice == 2) {
                manager.showExpenses();
            } 
            else {
                System.out.println("Bye!");
                break;
            }
        }
    }
}