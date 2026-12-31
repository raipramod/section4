public class CalApp {
    public static void main(String[] args) {

        Calculator cl = new Calculator();
        System.out.println("Addition of int: " + cl.add(3, 5));

        System.out.println(cl.add(4.3,6.4));
        System.out.println(cl.add(4,5,2));

    }
}

class Calculator{
    int add(int a, int b){
        return a + b;
    }

    double add(double a, double b){
        return a +b;
    }

    int add(int a, int b, int c){
        return a+b+c;
    }
}