public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program");
        boolean isPresent = isEmployeePresent();
        if (isPresent) {
            System.out.println("Employee is Present");
        } else {
            System.out.println("Employee is Absent");
        }
    }

    static boolean isEmployeePresent() {
        int randomNumber = (int) (Math.random() * ((1) + 1));
        return randomNumber == 1;
    }
}
