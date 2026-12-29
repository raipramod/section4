public class Counter {


    static int totalInstance = 0;
    public Counter(){
        totalInstance++;
    }

    public static void main(String[] args) {

        new Counter();
        new Counter();
        System.out.println(Counter.totalInstance);
    }
}
