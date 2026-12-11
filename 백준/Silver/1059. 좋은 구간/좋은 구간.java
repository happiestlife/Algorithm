import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int l, n;
    static int[] s;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        l = Integer.parseInt(br.readLine());

        s = new int[l+1];
        StringTokenizer stk = new StringTokenizer(br.readLine());
        for (int i = 1; i < l+1; i++) {
            s[i] = Integer.parseInt(stk.nextToken());
        }

        n = Integer.parseInt(br.readLine());

        Arrays.sort(s);

        long result = 0;
        for (int i = 1; i < s.length; i++) {
            int leftNum = s[i-1], rightNum = s[i];

            if(leftNum < n && n < rightNum) {
                int leftMin = leftNum + 1;
                int rightMax = rightNum - 1;

                for (int j = leftMin; j <= n; j++) {
                    result += rightMax - n + 1;
                }
                result--;

                break;
            }
        }

        System.out.println(result);

        br.close();
    }
}
