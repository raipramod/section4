public class OperatorDemo {
    public static void main(String[] args) {
        // 1. Arithmetic
        int salary = 5000;
        int bonus = 750;
        int total = salary + bonus;          // 5750
        int remainder = total % 1000;        // 750

        // 2. Increment & Decrement (pre vs. post)
        int retries = 1;
        int postRead = retries++;            // postRead = 1, retries becomes 2
        int preRead = --retries;             // retries becomes 1, preRead = 1

        // 3. Not equal
        int expectedCode = 200;
        int actualCode = 404;
        boolean isError = actualCode != expectedCode; // true

        // 4. Logical AND (&&) & OR (||) - short-circuiting
        boolean active = true;
        int dbChecks = 0;
        boolean canProceed = active && (++dbChecks > 0); // runs ++dbChecks -> true, dbChecks = 1
        boolean skipped = active || (++dbChecks > 0);    // short-circuits -> true, dbChecks stays 1

        // 5. Bitwise operators on flags (int bitmasks)
        int READ = 1;    // 0001
        int WRITE = 2;   // 0010
        int EXEC = 4;    // 0100

        int permissions = READ | WRITE;                  // 0011 (3)
        boolean canWrite = (permissions & WRITE) != 0;   // true
        int toggled = permissions ^ READ;                // 0010 (2) - flips READ bit
        int shiftedLeft = WRITE << 1;                    // 0100 (4) - same as * 2
        int shiftedRight = EXEC >> 1;                    // 0010 (2) - same as / 2
        int inverted = ~READ;                            // bitwise NOT (two's complement: -2)

        System.out.println("total=" + total + ", remainder=" + remainder);
        System.out.println("postRead=" + postRead + ", preRead=" + preRead);
        System.out.println("isError=" + isError + ", canProceed=" + canProceed + ", skipped=" + skipped);
        System.out.println("permissions=" + permissions + ", canWrite=" + canWrite + ", toggled=" + toggled);
        System.out.println("shiftedLeft=" + shiftedLeft + ", shiftedRight=" + shiftedRight + ", inverted=" + inverted);
    }
}
