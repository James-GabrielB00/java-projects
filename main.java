public class main {
    public static void main (String[] args){
        Employee worker1 = new Employee (Employees.James, 20, "Manila", 200000);
        worker1.raiseSalary();
        worker1.Print();
        
        System.out.println(" ");
        Employee worker2 = new Employee (Employees.Alanis, 20, "Cainta" , 200000);
        worker2.Print();
        
    }
}
