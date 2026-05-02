class FullTimeEmployee extends Employee {

    double baseSalary;
    double perfBonus;

    FullTimeEmployee(String name, String PANNo, String joiningDate, String designation,
                     int empId, double baseSalary, double perfBonus) {
        super(name, PANNo, joiningDate, designation, empId);
        this.baseSalary = baseSalary;
        this.perfBonus = perfBonus;
    }

    @Override
    double calcCTC() {
        if (designation.equalsIgnoreCase("HR")) {
            double hiringCommission = 5000;
            return baseSalary + hiringCommission;
        } else {
            return baseSalary + perfBonus;
        }
    }
}