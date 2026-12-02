import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    static int n, m;
    static int board[][];
    static int dp[][];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stk = new StringTokenizer(br.readLine());
        n = Integer.parseInt(stk.nextToken());
        m = Integer.parseInt(stk.nextToken());

        board = new int[n + 1][n + 1];
        dp = new int[n + 1][n + 1];

        for (int i = 1; i < board.length; i++) {
            int sum = 0;
            stk = new StringTokenizer(br.readLine());
            for (int j = 1; j < board[i].length; j++) {
                int x = Integer.parseInt(stk.nextToken());
                board[i][j] = x;
                sum += x;

                dp[i][j] = dp[i - 1][j] + sum;
            }
        }


        int sx, sy, ex, ey;
        StringBuilder sb = new StringBuilder();
        while (m-- > 0) {
            stk = new StringTokenizer(br.readLine());
            sx = Integer.parseInt(stk.nextToken());
            sy = Integer.parseInt(stk.nextToken());
            ex = Integer.parseInt(stk.nextToken());
            ey = Integer.parseInt(stk.nextToken());

            sb.append(dp[ex][ey]
                    - dp[sx-1][ey] - dp[ex][sy-1]
                    + dp[sx-1][sy-1] + "\n");
        }


        System.out.println(sb);
        br.close();
    }
}
