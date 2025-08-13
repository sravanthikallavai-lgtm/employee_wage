public class Main {
    static final int WAGE_PER_HOUR = 20;
    static final int FULL_DAY_HOURS = 8;
    static final int PART_TIME_HOURS = 4;
    static final int IS_FULL_TIME = 2;
    static final int IS_PART_TIME = 1;
    static final int WORKING_DAYS_PER_MONTH = 20;

    public static void main(String[] args) {
        int totalSalary = 0;
        for (int i = 1; i <= WORKING_DAYS_PER_MONTH; i++) {
            int employeeType = evaluateEmployeeType();
            switch (employeeType) {
                case IS_FULL_TIME -> {
                    totalSalary = totalSalary + calculateDailyWage(FULL_DAY_HOURS, WAGE_PER_HOUR);
                }
                case IS_PART_TIME -> {
                    totalSalary = totalSalary + calculateDailyWage(PART_TIME_HOURS, WAGE_PER_HOUR);
                }
                default -> {
                    System.out.println("Day " + i + " : Employee absent");
                }
            }
        }
        System.out.println("Total Salary for Month: " + totalSalary);
    }

    static int evaluateEmployeeType() {
        return (int) Math.floor((Math.random() * 10) % 3);
    }

    static int calculateDailyWage(int hours, int wagePerHr) {
        return hours * wagePerHr;
    }
}
