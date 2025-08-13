public class Main {
    static final int WAGE_PER_HOUR = 20;
    static final int FULL_DAY_HOURS = 8;
    static final int PART_TIME_HOURS = 4;
    static final int IS_FULL_TIME = 2;
    static final int IS_PART_TIME = 1;
    static final int WORKING_DAYS_PER_MONTH = 20;
    static final int TOTAL_HOURS = 100;
    static final int TOTAL_DAYS = 20;

    public static void main(String[] args) {
        int totalSalary = 0;
        int days = 1;
        int workingHrs = 0;
        while (days <= TOTAL_DAYS && workingHrs <= TOTAL_HOURS) {
            int employeeType = evaluateEmployeeType();
            switch (employeeType) {
                case IS_FULL_TIME -> {
                    workingHrs = workingHrs + FULL_DAY_HOURS;
                    days++;
                    totalSalary = totalSalary + calculateDailyWage(FULL_DAY_HOURS, WAGE_PER_HOUR);
                }
                case IS_PART_TIME -> {
                    workingHrs = workingHrs + PART_TIME_HOURS;
                    days++;
                    totalSalary = totalSalary + calculateDailyWage(PART_TIME_HOURS, WAGE_PER_HOUR);
                }
                default -> {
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
