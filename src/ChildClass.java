public class ChildClass extends ParentClass {


    public static void main(String[] args) {
        ParentClass pc = new ChildClass("Rai", 49);

        System.out.println(pc.getAge());
        System.out.println(pc.getName());
    }


    private double salary =45.3;


    public ChildClass(String name, int age) {
        super(name, age);
    }
}
