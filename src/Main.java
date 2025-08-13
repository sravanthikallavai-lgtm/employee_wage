public class Main {
    static final int WAGE_PER_HOUR = 20;
    static final int FULL_DAY_HOURS = 8;

    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program");
        boolean isPresent = isEmployeePresent();
        int salary;
        if (isPresent) {
            System.out.println("Employee is Present");
            salary = calculateDailyWage(FULL_DAY_HOURS, WAGE_PER_HOUR);
        } else {
            System.out.println("Employee is Absent");
            salary = 0;
        }
        System.out.println("Salary : " + salary);
    }

    static boolean isEmployeePresent() {
        int randomNumber = (int) (Math.random() * ((1) + 1));
        return randomNumber == 1;
    }

    static int calculateDailyWage(int hours, int wagePerHr) {
        return hours * wagePerHr;
    }
}
