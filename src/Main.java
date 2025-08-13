public class Main {
    static final int IS_FULL_TIME = 2;
    static final int IS_PART_TIME = 1;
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
                    EmploymentType eType = new EmploymentType(8, 20);
                    workingHrs = workingHrs + eType.workingHrs;
                    days++;
                    totalSalary = totalSalary + eType.salary();
                }
                case IS_PART_TIME -> {
                    EmploymentType eType = new EmploymentType(4, 20);
                    workingHrs = workingHrs + eType.workingHrs;
                    days++;
                    totalSalary = totalSalary + eType.salary();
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
}
