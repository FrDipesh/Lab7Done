public class Task3 {
    public static void main(String[] args) {

        int die1;
        int die2;
        int die3;
        int rollNum = 0;

        System.out.printf("%-6s %-6s %-6s %-6s %-6s\n", "Roll", "Die1", "Die2", "Die3", "Sum");
        System.out.println("-------------------------------------------------------------");

        while (true) {
            rollNum++;

            die1 = (int)(Math.random() * 6) + 1;
            die2 = (int)(Math.random() * 6) + 1;
            die3 = (int)(Math.random() * 6) + 1;
            int sum = die1 + die2 + die3;

            System.out.printf("%-6d %-6d %-6d %-6d %-6d\n", rollNum, die1, die2, die3, sum);

            if (die1 == die2 && die2 == die3) {
                break;
            }
        }
    }
}