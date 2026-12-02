import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int n, x;
    static int[] arr;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());
        arr = new int[n];
        StringTokenizer stk = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(stk.nextToken());
        }

        x = Integer.parseInt(br.readLine());

        Arrays.sort(arr);
        int result = 0, prevResult = 0;
        int right = arr.length - 1;
        for (int i = 0; i < arr.length-1; i++) {
            int cur = arr[i];
            // 이전과 현재 값이 같다면 Pass
            if(i > 0 && arr[i-1] == cur) {
                result += prevResult;
                continue;
            }

            prevResult = 0;
            while(right > i && cur + arr[right] >= x) {
                if(cur + arr[right] == x) prevResult++;

                right--;
            }

            result += prevResult;
        }
        System.out.println(result);

        br.close();
    }
}
