public class EmployeeMain {
    public static void main(String[] args) {
//        Employees employee = new Employees();

        Employees employee1 = new Employees("John", "Doe", (byte)30, 'M');
        Employees employees2 = new Employees("Max", "Steve", (byte)40, 'M');




       /* employee.firstName = "John";
        employee.lastName = "Doe";
        employee.age = 30;
        employee.gender = 'M';
        */


        //System.out.println("My Age is: " + employee.getAge());

        System.out.println(employee1.getAge());
        System.out.println(employee1.getGender());


    }
}
