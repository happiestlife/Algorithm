import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
    static int N, M;
    static int[] cards;
    static int[] queries;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        cards = new int[N];
        StringTokenizer stk = new StringTokenizer(br.readLine());
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < N; i++) {
            cards[i] = Integer.parseInt(stk.nextToken());
            if(map.containsKey(cards[i])) {
                map.put(cards[i], map.get(cards[i]) + 1);
            } else {
                map.put(cards[i], 1);
            }
        }

        M = Integer.parseInt(br.readLine());
        queries = new int[M];
        stk = new StringTokenizer(br.readLine());

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < M; i++) {
            queries[i] = Integer.parseInt(stk.nextToken());
            if(map.containsKey(queries[i])) {
                result.append(map.get(queries[i]));
            } else {
                result.append(0);
            }
            if(i < M-1) {
                result.append(" ");
            }
        }

        System.out.println(result);


        br.close();
    }
}
