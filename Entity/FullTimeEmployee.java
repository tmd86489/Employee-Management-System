package Entity;

public class FullTimeEmployee extends Employee {

    private String type;

    public FullTimeEmployee(String id, String name, String department, double salary, String type) {
        super(id, name, department, salary);
        this.type = type;
    }

    @Override
    public String getType() {
        return "Full Time";
    }

    @Override
    public String toString() {
        return "ID: " + getId() + " | Name: " + getName() + " | Type: " + type + " | Department: " + getDepartment() + " | Salary: BDT " + getSalary();
    }
}