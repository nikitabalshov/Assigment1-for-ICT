package assigment.ecommerce;

public class Employee extends User {
    public Employee(String name, String email, String password) {
        super(name, email, password);
        this.role = "Employee";
    }
}