import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    static int t;
    static int m, n, k;
    static int[][] field;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        t = Integer.parseInt(br.readLine());

        StringTokenizer stk;
        StringBuilder sb = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            stk = new StringTokenizer(br.readLine());
            m = Integer.parseInt(stk.nextToken());
            n = Integer.parseInt(stk.nextToken());
            k = Integer.parseInt(stk.nextToken());

            // field[y][x] = 1 이면 배추가 심어진 칸 (세로 n, 가로 m)
            field = new int[n][m];
            for (int i = 0; i < k; i++) {
                stk = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(stk.nextToken());
                int y = Integer.parseInt(stk.nextToken());
                field[y][x] = 1;
            }


            int result = 0;
            Queue<int[]> q;
            int[] dx = {-1, 0, 1, 0};
            int[] dy = {0, 1, 0, -1};
            boolean[][] isVisited = new boolean[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if(isVisited[i][j] || field[i][j] == 0) continue;

                    result++;
                    q = new ArrayDeque<>();
                    q.add(new int[]{i, j});
                    isVisited[i][j] = true;

                    while(!q.isEmpty()) {
                        int[] cur = q.poll();

                        for (int l = 0; l < dx.length; l++) {
                            int fx = cur[0] + dx[l];
                            int fy = cur[1] + dy[l];

                            if(
                                !(
                                    (0 <= fx && fx < n) &&
                                    (0 <= fy && fy < m)
                                ) ||
                                field[fx][fy] == 0 ||
                                isVisited[fx][fy]
                            ) {
                                continue;
                            }
                            isVisited[fx][fy] = true;
                            q.add(new int[]{fx, fy});
                        }

                    }
                }
            }

            sb.append(result);
            if(tc < t-1) sb.append("\n");
        }
        System.out.println(sb.toString());

        br.close();
    }
}
