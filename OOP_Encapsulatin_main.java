//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Test Class Account");

        try {
            Account p1 = new Account("111", "Rand", 500);
            Account p2 = new Account("222", "Asrar", 600);

            System.out.println("\ncredit");
            System.out.println("before " + p1);
            p1.credit(200);
            System.out.println("after " + p1);

            System.out.println("\ndebit");
            System.out.println("before " + p2);
            p2.debit(250);
            System.out.println("after " + p2);

            System.out.println("\nTransfer to ");
            System.out.println("before " + p1);
            System.out.println("before " + p2);
            p1.transferTo(p2, 150);
            System.out.println("after " + p1);
            System.out.println("after " + p2);

        } catch (Exception e) {
            System.out.println( e.getMessage());
        } finally {
            System.out.println("\n Account class test finished ");
        }

        System.out.println("\n\nTest Class Employee");

        try {
            Employee employee = new Employee("123456789", "Razan", 3000);
            System.out.println(employee);

            System.out.println("Annual salary for employee " + employee.getName() + " is " + employee.AnnualSalary());
            System.out.println("Raised salary for employee " + employee.getName() + " by 40% is " + employee.raisedSalary(40));

        } catch (Exception e) {
            System.out.println( e.getMessage());
        } finally {
            System.out.println("Employee test finished");
        }

    }
}