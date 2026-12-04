import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int N, kim, lim;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stk = new StringTokenizer(br.readLine());
        N = Integer.parseInt(stk.nextToken());
        kim = Integer.parseInt(stk.nextToken());
        lim = Integer.parseInt(stk.nextToken());

        int min = Math.min(kim, lim);
        int max = Math.max(kim, lim);

        int result = 1;
        while (!(min % 2 == 1 && max == min + 1)) {
           min = (min-1) / 2 + 1;
           max = (max-1) / 2 + 1;
           result++;
        }

        System.out.println(result);

        br.close();
    }
}
