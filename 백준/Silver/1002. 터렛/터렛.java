import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int T;
    static int x1, y1, r1, x2, y2, r2;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        T = Integer.parseInt(br.readLine());

        StringTokenizer stk;
        StringBuilder sb = new StringBuilder();
        for (int tc = 0; tc < T; tc++) {
            stk = new StringTokenizer(br.readLine());
            x1 = Integer.parseInt(stk.nextToken());
            y1 = Integer.parseInt(stk.nextToken());
            r1 = Integer.parseInt(stk.nextToken());
            x2 = Integer.parseInt(stk.nextToken());
            y2 = Integer.parseInt(stk.nextToken());
            r2 = Integer.parseInt(stk.nextToken());

            int xPow = (x1-x2) * (x1-x2);
            int yPow = (y1-y2) * (y1-y2);

            int realDist = xPow + yPow;
            int twoCircleDistSum = (r1 + r2) * (r1 + r2);

            int curResult = -2;
            int smallCircleRound = r1 > r2 ? r2 : r1;
            int bigCircleRound = r1 > r2 ? r1 : r2;
            // 한 원이 다른 원 안에 포함된 경우
            int diffCircle = bigCircleRound - smallCircleRound;
            int diffInnerCircle = realDist - diffCircle * diffCircle;
            if(diffInnerCircle <= 0) {
                if(diffInnerCircle == 0) {
                    // 두 원이 동일한 원이라면
                    if(x1 == x2 && y1 == y2) curResult = -1;
                    // 한 점만 맏닿은 경우
                    else curResult = 1;
                } else {
                    curResult = 0;
                }
            } else {
                // 두 원이 맞닿아 있다면
                if(realDist == twoCircleDistSum) {
                    curResult = 1;
                }
                // 두 원이 겹치치 않는다면
                else if(realDist > twoCircleDistSum) {
                    curResult = 0;
                }
                // 두 원이 겹쳐있다면
                else {
                    curResult = 2;
                }

            }

            sb.append(curResult);
            if (tc < T - 1) {
                sb.append("\n");
            }
        }

        System.out.println(sb.toString());

        br.close();
    }
}
