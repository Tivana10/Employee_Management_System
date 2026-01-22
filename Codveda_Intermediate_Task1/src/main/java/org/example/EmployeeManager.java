package org.example;
import java.util.ArrayList;

public class EmployeeManager {

    private ArrayList<Employee> employees = new ArrayList<>();

    // creates
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    // reads
    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    // searches
    public Employee findEmployee(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    // deletes
    public boolean deleteEmployee(int id) {
        Employee e = findEmployee(id);
        if (e != null) {
            employees.remove(e);
            return true;
        }
        return false;
    }
}
