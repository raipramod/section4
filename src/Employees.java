public class Employees {

    String firstName;
    String lastName;
    byte age;
    char gender;

    public Employees (){

        this.firstName="John";
        this.lastName="Doe";
        this.age=30;
        this.gender='M';

        System.out.println("Object is created...");
    }

    public byte getAge(){
        return age;
    }

    public char getGender(){
        return gender;
    }


}
