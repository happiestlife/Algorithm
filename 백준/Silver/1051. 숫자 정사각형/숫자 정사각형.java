import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n, m;
    static int[][] board;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stk = new StringTokenizer(br.readLine());
        n = Integer.parseInt(stk.nextToken());
        m = Integer.parseInt(stk.nextToken());

        board = new int[n][m];
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            for (int j = 0; j < m; j++) {
                board[i][j] = line.charAt(j) - '0';
            }
        }

        final int[] dx = {1, 0, 1};
        final int[] dy = {0, 1, 1};

        int result = 1;
        int maxCnt = Math.min(n, m);
        for (int i = 2; i <= maxCnt; i++) {
            for (int x = 0; x < n; x++) {
                for (int y = 0; y < m; y++) {
                    // 시작 지점에서 검사
                    int curNum = board[x][y];
                    boolean isSuccess = true;
                    for (int j = 0; j < dx.length; j++) {
                        int fx = x + dx[j] * (i - 1);
                        int fy = y + dy[j] * (i - 1);

                        if (
                                !(0 <= fx && fx < n) ||
                                !(0 <= fy && fy < m) ||
                                board[fx][fy] != curNum
                        ) {
                            isSuccess = false;
                            break;
                        }
                    }

                    if(isSuccess) {
                        result = Math.max(result, i * i);
                    }
                }
            }
        }

        System.out.println(result);


        br.close();
    }
}
