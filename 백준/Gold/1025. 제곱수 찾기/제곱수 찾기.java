import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {
    static int n, m;
    static int[][] table;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stk = new StringTokenizer(br.readLine());
        n = Integer.parseInt(stk.nextToken());
        m = Integer.parseInt(stk.nextToken());

        Set<Integer> powNum = new HashSet<>();
        int num = 0;
        while (num*num < 1000000000) {
            powNum.add(num * num);
            num++;
        }

        table = new int[n][m];
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            for (int j = 0; j < m; j++) {
                table[i][j] = line.charAt(j) - '0';
            }
        }

        int result = -1;
        for(int cnt = 1; cnt <= Math.max(n, m); cnt++) {
            for (int dx = -n + 1; dx <= n - 1 ; dx++) {
                for (int dy = -m + 1; dy <= m - 1 ; dy++) {
                    for (int x = 0; x < n; x++) {
                        for (int y = 0; y < m; y++) {
                            StringBuilder sb = new StringBuilder();
                            int fx = x;
                            int fy = y;
                            while(sb.length() < cnt) {
                                sb.append(table[fx][fy]);

                                // 값 칸으로 이동
                                fx += dx;
                                fy += dy;
                                if(!(0 <= fx && fx < n) || !(0 <= fy && fy < m)) break;
                            }

                            // 생성된 문자열이 완성되지 않았다면 Pass
                            if(sb.length() < cnt) continue;

                            int curNum = Integer.parseInt(sb.toString());
                            if(powNum.contains(curNum)) {
                                if(result == -1) result = curNum;
                                else result = Math.max(result, curNum);
                            }

                            sb.reverse();
                            int curReverseNum = Integer.parseInt(sb.toString());
                            if(powNum.contains(curReverseNum)) {
                                if(result == -1) result = curReverseNum;
                                else result = Math.max(result, curReverseNum);
                            }
//                        System.out.println(curNum + ", " + curReverseNum);
                        }
                    }

                }
            }
        }


        System.out.println(result);

        br.close();
    }
}
