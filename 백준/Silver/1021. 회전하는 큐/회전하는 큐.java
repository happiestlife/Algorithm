import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    static int N, M;
    static int[] targets;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stk = new StringTokenizer(br.readLine());
        N = Integer.parseInt(stk.nextToken());
        M = Integer.parseInt(stk.nextToken());

        targets = new int[M];
        stk = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) {
            targets[i] = Integer.parseInt(stk.nextToken());
        }

        int result = 0;
        int curPos = 1;
        int totalCnt = N;
        boolean[] isRemoved = new boolean[N+1];
        for (int i = 0; i < targets.length; i++) {
            int curTarget = targets[i];

            int leftCnt = 0, rightCnt = 0;
            while(curPos != curTarget) {
                if(!isRemoved[curPos]) leftCnt++;
                curPos = (curPos+1) % (N+1);
                if(curPos == 0) curPos = 1;
            }
            rightCnt = totalCnt - leftCnt;

            result += Math.min(leftCnt, rightCnt);

            isRemoved[curTarget] = true;
            totalCnt--;
        }
        System.out.println(result);

        br.close();
    }
}
