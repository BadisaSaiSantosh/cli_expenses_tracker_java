import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;


class Expenses {

    static List<Expense> expenses = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("Welcome to Expense Tracker");
        System.out.println("Enter 'help' to see the list of commands");

        Scanner sc = new Scanner(System.in);

        String cli = sc.nextLine();
        String[] cliArgs = cli.split(" ");

        if (cliArgs.length == 0 || cliArgs[0].equals("help")) {

            Helper.ls();

        } else if (cliArgs[0].equals("expensesList")) {

            Helper.printAllExpenses();

        } else if (cliArgs[0].equals("CategoryWiseExpenses")) {

            Helper.sortExpensesByCategory();

        } else if (cliArgs[0].equals("TotalExpenses")) {

            System.out.println(Helper.calTotalExpenses());

        } else if (cliArgs[0].equals("add")) {

            if (cliArgs.length < 3) {
                System.out.println("Usage: add <category> <amount>");
                return;
            }

            Helper.addExpense(
                    cliArgs[1],
                    new BigDecimal(cliArgs[2])
            );

        } else if(cliArgs[0].equals("close")){
            System.out.println("cli closed for expenses tracker");
            sc.close();
        }else {
            System.out.println("Invalid command");
        }
    }
}


// Entity class for Expense
class Expense {

    private String category;
    private BigDecimal amount;

    public Expense(String category, BigDecimal amount) {
        this.category = category;
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}


// Helper additional methods
class Helper {

    public static BigDecimal calTotalExpenses() {

        BigDecimal total = BigDecimal.ZERO;

        for (Expense expense : Expenses.expenses) {

            total = total.add(expense.getAmount());
        }

        return total;
    }


    public static void sortExpensesByCategory() {

        Map<String, BigDecimal> categoryMap = new HashMap<>();

        for (Expense expense : Expenses.expenses) {

            categoryMap.put(
                    expense.getCategory(),
                    categoryMap.getOrDefault(
                            expense.getCategory(),
                            BigDecimal.ZERO
                    ).add(expense.getAmount())
            );
        }

        for (Map.Entry<String, BigDecimal> entry : categoryMap.entrySet()) {

            System.out.println(
                    entry.getKey() + " " + entry.getValue()
            );
        }
    }


    public static void printAllExpenses() {

        for (Expense expense : Expenses.expenses) {

            System.out.println(
                    expense.getCategory()
                    + " "
                    + expense.getAmount()
            );
        }
    }


    public static void addExpense(
            String category,
            BigDecimal amount) {

        Expenses.expenses.add(
                new Expense(category, amount)
        );
    }


    public static void ls() {

        System.out.println(
                "For A Expenses details enter : expensesList"
        );

        System.out.println(
                "For category-wise Expenses details enter : CategoryWiseExpenses"
        );

        System.out.println(
                "For total Expeses details enter : TotalExpenses"
        );

        System.out.println(
                "To add expense enter : add <category> <amount>"
        );

        System.out.println("");
    }
}