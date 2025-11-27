class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, int id, String dept) {
        super(name, id);
        this.department = dept;
    }

    void showManager() {
        display();
        System.out.println("Department: " + department);
    }
}

class Developer extends Employee {
    String language;

    Developer(String name, int id, String lang) {
        super(name, id);
        this.language = lang;
    }

    void showDeveloper() {
        display();
        System.out.println("Language: " + language);
    }
}

public class HierarchicalDemo {
    public static void main(String[] args) {
        Manager m = new Manager("John", 101, "HR");
        m.showManager();

        System.out.println();

        Developer d = new Developer("Pavi", 102, "Java");
        d.showDeveloper();
    }
}

