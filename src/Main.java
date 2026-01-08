//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Department engineering = new Department("Engineering");
        Department hr = new Department("Human Resources");

        Employee emp1 = new Employee("John Doe", "Software Engineer");
        Employee emp2 = new Employee("Jane Smith", "HR Manager");

        Team devTeam = new Team("Development Team");
        devTeam.addComponent(emp1);

        engineering.addComponent(devTeam);
        hr.addComponent(emp2);

        engineering.printDetails("");
        hr.printDetails("");
    }
}