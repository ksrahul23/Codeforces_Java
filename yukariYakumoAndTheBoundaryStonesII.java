import java.util.*;
public class yukariYakumoAndTheBoundaryStonesII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            if (n == -1) return;

            StringBuilder sb = new StringBuilder();
            sb.append("++");
            for (int i = 0; i < n; i++) {
                sb.append("--+");
            }

            System.out.println(sb.toString());
            System.out.flush();

            int k = sc.nextInt();
            if (k == -1) return;

            int y = (k - 2) / 3;
            System.out.println(n + y);
            System.out.flush();
        }
    }
}