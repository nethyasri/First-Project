class Person {

    void displayname() {
        System.out.println("NETHYASRI");
    }
}

class Employee extends Person {

    

    void displaysalary() {
        System.out.println(50000);
    }
}
 class main {

public static void main(String[] args) {

        Employee emp = new Employee();

        emp.displayname();
        emp.displaysalary();
    }
}