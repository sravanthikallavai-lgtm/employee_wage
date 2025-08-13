public class Main {
    static final int WAGE_PER_HOUR = 20;
    static final int FULL_DAY_HOURS = 8;
    static final int PART_TIME_HOURS = 4;
    static final int IS_FULL_TIME = 2;
    static final int IS_PART_TIME = 1;

    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program");
        int employeeType = evaluateEmployeeType();
        int salary;
        switch (employeeType) {
            case IS_FULL_TIME -> {
                System.out.println("Full time Employee");
                salary = calculateDailyWage(FULL_DAY_HOURS, WAGE_PER_HOUR);
            }
            case IS_PART_TIME -> {
                System.out.println("Part time Employee");
                salary = calculateDailyWage(PART_TIME_HOURS, WAGE_PER_HOUR);
            }
            default -> {
                System.out.println("Employee is Absent");
                salary = 0;
            }
        }
        System.out.println("Salary : " + salary);
    }

    static int evaluateEmployeeType() {
        return (int) Math.floor((Math.random() * 10) % 3);
    }

    static int calculateDailyWage(int hours, int wagePerHr) {
        return hours * wagePerHr;
    }
}
