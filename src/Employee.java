public class Employee {
    String name;
    double salary;
    double AllSalary;

    Employee(String name,double salary ){
        this.name=name;
        this.salary=salary;
    }

    double annualSalary(double salary){
    AllSalary=salary*12;
    return AllSalary;
    }

    void display(){
        System.out.println("Monsieur "+name+" a pour salaire annuel: "+AllSalary);
    }
//public static void main(String[] args){
//        Employee employee1 = new Employee("Anas Berkaoui", 23500.5);
//
//        employee1.annualSalary(employee1.salary);
//        employee1.display();
//}
}
