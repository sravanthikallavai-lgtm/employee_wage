
public class Company {

    int wagePerHr;
    int workingHrsPerMonth;
    int workingDaysPerMonth;

    static final int IS_FULL_TIME = 2;
    static final int IS_PART_TIME = 1;

    public Company(int wagePerHr, int workingDaysPerMonth, int workingHrsPerMonth) {
        this.wagePerHr = wagePerHr;
        this.workingDaysPerMonth = workingDaysPerMonth;
        this.workingHrsPerMonth = workingHrsPerMonth;
    }

    void calculateSalary() {
        int totalSalary = 0;
        int days = 1;
        int workingHrs = 0;
        while (days <= workingDaysPerMonth && workingHrs <= workingHrsPerMonth) {
            int employeeType = evaluateEmployeeType();
            switch (employeeType) {
                case IS_FULL_TIME -> {
                    EmploymentType eType = new EmploymentType(8, wagePerHr);
                    workingHrs = workingHrs + eType.workingHrs;
                    days++;
                    totalSalary = totalSalary + eType.salary();
                }
                case IS_PART_TIME -> {
                    EmploymentType eType = new EmploymentType(4, wagePerHr);
                    workingHrs = workingHrs + eType.workingHrs;
                    days++;
                    totalSalary = totalSalary + eType.salary();
                }
                default -> {
                }
            }
        }
        System.out.println("Total Salary for Month: " + totalSalary);
        System.out.println("Working Days Per Month: " + days);
        System.out.println("Working Hours Per Month: " + workingHrs);

    }

    static int evaluateEmployeeType() {
        return (int) Math.floor((Math.random() * 10) % 3);
    }
}
