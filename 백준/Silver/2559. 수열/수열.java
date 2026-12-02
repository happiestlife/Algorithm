import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int N, K;
    static int[] temps;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stk = new StringTokenizer(br.readLine());
        N = Integer.parseInt(stk.nextToken());
        K = Integer.parseInt(stk.nextToken());

        temps = new int[N];
        stk = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            temps[i] = Integer.parseInt(stk.nextToken());
        }
        
        int curSum = 0;
        for (int i = 0; i < K; i++) {
            curSum += temps[i];
        }
        
        int max = curSum;
        for (int i = 0; i < N-K; i++) {
            curSum = curSum - temps[i] + temps[i+K];
            max = Math.max(max, curSum);
        }

        System.out.println(max);

        br.close();
    }
}
