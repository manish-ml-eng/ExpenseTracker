import java.io.*;
import java.util.*;

public class ExpenseManager {
    ArrayList<Expense> expenses = new ArrayList<>();
    String fileName = "data.txt";

    public void addExpense(String category, double amount) {
        Expense e = new Expense(category, amount);
        expenses.add(e);
        saveToFile(e);
    }

    public void showExpenses() {
        loadFromFile();
        double total = 0;

        for (Expense e : expenses) {
            System.out.println("Category: " + e.category + " Amount: " + e.amount);
            total += e.amount;
        }

        System.out.println("Total: " + total);
    }

    void saveToFile(Expense e) {
        try {
            FileWriter fw = new FileWriter(fileName, true);
            fw.write(e.toString() + "\n");
            fw.close();
        } catch (Exception ex) {
            System.out.println("Error saving");
        }
    }

    void loadFromFile() {
        expenses.clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                expenses.add(new Expense(parts[0], Double.parseDouble(parts[1])));
            }
            br.close();
        } catch (Exception ex) {
            System.out.println("No data yet");
        }
    }
}