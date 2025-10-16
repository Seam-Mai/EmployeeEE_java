import java.util.HashSet;
import java.util.Iterator;

public class EmployeeImpl {

  HashSet<Employee> employees = new HashSet<>();

  public EmployeeImpl() {
    employees.add(new Employee(101, "Marin", 24, "Developer", 25000));
    employees.add(new Employee(102, "Costel", 26, "Tester", 57000));
    employees.add(new Employee(111, "Seam Mai", 22, "IT", 500));
    employees.add(new Employee(103, "Bob", 20, "DevOps Eng", 5000));
    employees.add(new Employee(104, "Dan", 27, "System Eng", 70000));
  }

  public void addEmployee(
    int id,
    String name,
    int age,
    String department,
    double salary
  ) {
    employees.add(new Employee(id, name, age, department, salary));
  }

  public String viewEmployee(int id) {
    for (Employee emp : employees) {
      if (emp.getId() == id) {
        return emp.toString();
      }
    }
    return null;
  }

  public boolean deleteEmployee(int id) {
    Iterator<Employee> iterator = employees.iterator();
    while (iterator.hasNext()) {
      if (iterator.next().getId() == id) {
        iterator.remove();
        return true;
      }
    }
    return false;
  }

  public Object[][] getAllEmployees() {
    Object[][] data = new Object[employees.size()][5];
    int i = 0;
    for (Employee emp : employees) {
      data[i][0] = emp.getId();
      data[i][1] = emp.getName();
      data[i][2] = emp.getAge();
      data[i][3] = emp.getDepartment();
      data[i][4] = emp.getSalary();
      i++;
    }
    return data;
  }
}
