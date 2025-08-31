import java.util.Scanner;

public class SignalProcessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] inputs = sc.nextLine().split(" ");
        int sum = 0;
        int corruptCount = 0;

        for (String s : inputs) {
            try {
                int val = Integer.parseInt(s);
                if (val < 1 || val > 1000) {
                    throw new IllegalArgumentException();
                }
                sum += val;
            } catch (NumberFormatException e) {
                corruptCount++;
            } catch (IllegalArgumentException e) {
                corruptCount++;
            }
        }

        System.out.println(sum);
        System.out.println(corruptCount);
        sc.close();
    }
}
