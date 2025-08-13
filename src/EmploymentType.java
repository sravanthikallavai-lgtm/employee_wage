public class EmploymentType {
    int workingHrs;
    int wagePerHrs;

    EmploymentType(int workingHrs, int wagePerHrs){
        this.wagePerHrs = wagePerHrs;
        this.workingHrs = workingHrs;
    }

    int salary(){
        return workingHrs * wagePerHrs;
    }
}
