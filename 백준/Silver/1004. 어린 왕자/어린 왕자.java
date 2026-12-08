import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int t;
    static int x1, y1, x2, y2;
    static int n;
    static int[] cx, cy, r;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        t = Integer.parseInt(br.readLine());

        StringTokenizer stk;
        StringBuilder sb = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            stk = new StringTokenizer(br.readLine());
            x1 = Integer.parseInt(stk.nextToken());
            y1 = Integer.parseInt(stk.nextToken());
            x2 = Integer.parseInt(stk.nextToken());
            y2 = Integer.parseInt(stk.nextToken());

            n = Integer.parseInt(br.readLine());
            cx = new int[n];
            cy = new int[n];
            r = new int[n];
            int result = 0;
            for (int i = 0; i < n; i++) {
                stk = new StringTokenizer(br.readLine());
                cx[i] = Integer.parseInt(stk.nextToken());
                cy[i] = Integer.parseInt(stk.nextToken());
                r[i] = Integer.parseInt(stk.nextToken());

                boolean isPoint1InCircle = isInCircle(cx[i], cy[i], r[i], x1, y1);
                boolean isPoint2InCircle = isInCircle(cx[i], cy[i], r[i], x2, y2);

                // 1. 둘 다 같은 은하계에 포함된 경우 -> Pass
                // 2. 둘 다 해당 은하계에 포함되지 않은 경우 -> Pass
                if(
                        (isPoint1InCircle && isPoint2InCircle) ||
                        (!isPoint1InCircle && !isPoint2InCircle)
                ) continue;
                // 3. 한 개만 포함되는 경우 -> +1
                else if(
                        (isPoint1InCircle && !isPoint2InCircle) ||
                        (!isPoint1InCircle && isPoint2InCircle)
                ) result++;
            }

            sb.append(result);
            if(tc < t-1) sb.append("\n");
        }

        System.out.println(sb.toString());

        br.close();
    }

    private static boolean isInCircle(int cx, int cy, int r, int x, int y) {
        int dx = x - cx, dy = y - cy;
        return dx * dx + dy * dy <= r * r;
    }
}
