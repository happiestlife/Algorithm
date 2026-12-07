import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int[] r;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());

        r = new int[n + 1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((n1, n2) -> n2[1] - n1[1]);
        StringTokenizer stk = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++) {
            pq.add(new int[]{i, Integer.parseInt(stk.nextToken())});
        }

        long v = 0;
        boolean[] isRemoved = new boolean[n+1];
        for(int i = r.length - 1; i > 0; i--) {
            while(!pq.isEmpty() && isRemoved[pq.peek()[0]]) pq.poll();

            v += pq.peek()[1];
            isRemoved[i] = true;
        }

        System.out.println(v % 3 == 0 ? "Delicious!" : "Oh My God!");


        br.close();
    }
}
