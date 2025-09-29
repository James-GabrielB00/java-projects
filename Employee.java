public class Employee {
    String location;
    double salary;
    Employees name;
    int age;
    
    Employee(Employees name, int age, String location, double salary ){
        this.name = name;
        this.location = location;
        this.salary = salary;
        this.age = age;
    }
    
    void raiseSalary(){
        this.salary = this.salary + 10000;
    }
    
    void Print(){
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Location: " + this.location);
        System.out.println("Salary: " + this.salary);
    }
   
}

