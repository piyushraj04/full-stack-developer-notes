import java.util.*;
import java.util.function.Predicate;

class Employee{
    String name;
    String loc;
    String dept;
    Employee(String name,String loc,String dept){
        this.name= name;
        this.loc = loc;
        this.dept = dept;
    }

} 
public class PredicateJoinDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee("Piyush", "Hyd", "Developer");
         Employee e2 = new Employee("Ayushi", "Bng", "Tester");
          Employee e3 = new Employee("Anima", "Hyd", "DB");

          List<Employee> emps = new ArrayList<>(Arrays.asList(e1,e2,e3));
          
          Predicate<Employee> p1 = e -> e.loc.equals("Hyd");
          Predicate<Employee> p2 = e -> e.dept.equals("DB");
          Predicate<Employee> p3 = e -> e.name.toUpperCase().startsWith("A");

          Predicate<Employee> p = p1.and(p2).and(p3);

          for(Employee emp : emps){
            if(p.test(emp)){
                System.out.println(emp.name);
            }
          }

    }
    
}
