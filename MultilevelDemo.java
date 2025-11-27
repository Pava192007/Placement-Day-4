class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void showPerson() {
        System.out.println("Name: " + name);
    }
}

class Student extends Person {
    int rollNo;

    Student(String name, int rollNo) {
        super(name);
        this.rollNo = rollNo;
    }

    void showStudent() {
        showPerson();
        System.out.println("Roll No: " + rollNo);
    }
}

class CollegeStudent extends Student {
    String branch;
    int semester;

    CollegeStudent(String name, int rollNo, String branch, int semester) {
        super(name, rollNo);
        this.branch = branch;
        this.semester = semester;
    }

    void showCollegeStudent() {
        showStudent();
        System.out.println("Branch: " + branch);
        System.out.println("Semester: " + semester);
    }
}

public class MultilevelDemo {
    public static void main(String[] args) {
        CollegeStudent cs = new CollegeStudent("Pavi", 25, "CSE", 3);
        cs.showCollegeStudent();
    }
}

