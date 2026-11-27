import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class picnicForTwo_2292A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            while (!st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }    
            long l = Long.parseLong(st.nextToken());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            
            long ga = gcd(l, a);
            long gb = gcd(l, b);
            long lcm = (ga / gcd(ga, gb)) * gb;
            
            out.append(l / lcm).append('\n');
        }   
        System.out.print(out);
    }
    private static long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
}