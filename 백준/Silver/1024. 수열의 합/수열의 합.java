import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n, l;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stk = new StringTokenizer(br.readLine());
        n = Integer.parseInt(stk.nextToken());
        l = Integer.parseInt(stk.nextToken());

        long rsLeft = -1, rsRight = -1;
        long left = 0, right = 0;
        long sum = 0;
        while(right <= n) {
            // 길이가 l보다 작은 경우 -> 길이 늘리기 위한 right + 1
            if(right - left + 1 < l) {
                sum += ++right;
            }
            // 합이 타겟과 동일하면, 현재 결과와 비교하여 더 작은 길이의 left & right가 결과가 됨
            else if(sum == n) {
                long curResultLen = rsRight - rsLeft + 1;
                long curCompareLen = right - left + 1;

                if((rsLeft == -1 && rsRight == -1 ) || curCompareLen < curResultLen) {
                    rsLeft = left;
                    rsRight = right;
                }

                sum -= left++;
            }
            // 합이 타겟보다 작다면 right+1로 크기 증가
            else if(sum < n) {
                sum += ++right;
            }
            // 합이 타겟보다 크다면 left+1로 크기 감소
            else if(sum > n) {
                sum -= left++;
            }
        }

        StringBuilder sb = new StringBuilder();
        if(rsRight-rsLeft+1 > 100 || (rsRight == -1 && rsLeft == -1)) {
            sb.append("-1");
        } else {
            for (long i = rsLeft; i <= rsRight; i++) {
                sb.append(i);
                if(i < right) sb.append(" ");
            }
        }

        System.out.println(sb.toString());

        br.close();
    }
}
