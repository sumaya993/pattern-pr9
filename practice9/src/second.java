import java.util.ArrayList;
import java.util.List;

abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public abstract void display(int depth);
    public abstract double getBudget();
    public abstract int getEmployeeCount();
    public void add(OrganizationComponent c) {}
    public void remove(OrganizationComponent c) {}
    public OrganizationComponent find(String name) { return null; }
}

class Employee extends OrganizationComponent {
    private String position;
    private double salary;

    public Employee(String name, String position, double salary) {
        super(name);
        this.position = position;
        this.salary = salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public void display(int depth) {
        System.out.println(" ".repeat(depth) + "- " + position + ": " + name + " (" + salary + ")");
    }

    @Override
    public double getBudget() {
        return salary;
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }

    @Override
    public OrganizationComponent find(String n) {
        return name.equalsIgnoreCase(n) ? this : null;
    }
}

class Contractor extends Employee {
    public Contractor(String name, String position, double pay) {
        super(name, position, pay);
    }

    @Override
    public double getBudget() {
        return 0;
    }

    @Override
    public void display(int depth) {
        System.out.println(" ".repeat(depth) + "- Контрактор: " + name + " (" + getSalary() + ")");
    }
}

class Department extends OrganizationComponent {
    private List<OrganizationComponent> children = new ArrayList<>();

    public Department(String name) {
        super(name);
    }

    @Override
    public void add(OrganizationComponent c) {
        children.add(c);
    }

    @Override
    public void remove(OrganizationComponent c) {
        children.remove(c);
    }

    @Override
    public void display(int depth) {
        System.out.println(" ".repeat(depth) + "Отдел: " + name);
        for (OrganizationComponent c : children)
            c.display(depth + 2);
    }

    @Override
    public double getBudget() {
        double sum = 0;
        for (OrganizationComponent c : children)
            sum += c.getBudget();
        return sum;
    }

    @Override
    public int getEmployeeCount() {
        int count = 0;
        for (OrganizationComponent c : children)
            count += c.getEmployeeCount();
        return count;
    }

    @Override
    public OrganizationComponent find(String n) {
        for (OrganizationComponent c : children) {
            OrganizationComponent f = c.find(n);
            if (f != null) return f;
        }
        return null;
    }

    public void showAllEmployees() {
        System.out.println("\nСотрудники отдела " + name + ":");
        showRecursive(this);
    }

    private void showRecursive(OrganizationComponent comp) {
        if (comp instanceof Employee)
            System.out.println(" - " + comp.name);
        else if (comp instanceof Department dep)
            for (OrganizationComponent c : dep.children)
                showRecursive(c);
    }
}

public class second {
    public static void main(String[] args) {
        Department head = new Department("Главный офис");
        Department it = new Department("IT отдел");
        Department hr = new Department("HR отдел");
        Department subIt = new Department("Dev подразделение");

        Employee e1 = new Employee("Дильназ", "Team Lead", 400000);
        Employee e2 = new Employee("Сумая", "Разработчик", 300000);
        Employee e3 = new Employee("Мадияр", "HR менеджер", 250000);
        Contractor c1 = new Contractor("Жеңіс", "Фрилансер", 150000);

        subIt.add(e2);
        it.add(e1);
        it.add(subIt);
        it.add(c1);
        hr.add(e3);

        head.add(it);
        head.add(hr);

        System.out.println("Корпоративная структура:\n");
        head.display(1);

        System.out.println("\nОбщий бюджет: " + head.getBudget());
        System.out.println("Общее количество сотрудников: " + head.getEmployeeCount());

        OrganizationComponent found = head.find("Сумая");
        if (found != null) {
            System.out.println("\nНайден сотрудник: " + found.name);
        }

        it.showAllEmployees();
    }
}