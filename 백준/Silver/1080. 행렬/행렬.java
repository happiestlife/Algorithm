import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n, m;
    static int[][] a, b;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stk = new StringTokenizer(br.readLine());
        n = Integer.parseInt(stk.nextToken());
        m = Integer.parseInt(stk.nextToken());

        a = new int[n][m];
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            for (int j = 0; j < m; j++) {
                a[i][j] = line.charAt(j) - '0';
            }
        }

        b = new int[n][m];
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            for (int j = 0; j < m; j++) {
                b[i][j] = line.charAt(j) - '0';
            }
        }


        int cnt = 0;
        for (int i = 0; i <= n-3; i++) {
            for (int j = 0; j <= m-3; j++) {
                int curA = a[i][j], curB = b[i][j];
                if(curA == curB) continue;

                cnt++;
                for (int x = 0; x < 3; x++) {
                    for (int y = 0; y < 3; y++) {
                        a[i+x][j+y] = a[i+x][j+y] == 0 ? 1 : 0;
                    }
                }
            }
        }

        boolean isSame = true;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(a[i][j] != b[i][j]) {
                    isSame = false;
                    break;
                }
            }
            if(!isSame) {
                break;
            }
        }

        if(!isSame) cnt = -1;

        System.out.println(cnt);

        br.close();
    }
}
