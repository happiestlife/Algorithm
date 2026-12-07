import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 2 * n; i++) {
            for (int j = 0; j < 4 * n + 2; j++) {
                if(
                    isLeftStarPos(n, i, j)
                    || isRightStarPos(n, i, j)
                ) {
                    sb.append("*");
                } else {
                    sb.append(" ");
                }
            }
            if(i < 2 * n - 1) sb.append("\n");
        }
        System.out.println(sb.toString());

        br.close();
    }

    private static boolean isLeftStarPos(int n, int row, int col) {
        return col == 2 * n - row - 1;
    }

    private static boolean isRightStarPos(int n, int row, int col) {
        return
                // 상단
                (
                    row < n &&
                    (
                        // 좌측
                        (col == 2 * n + 1 + n - row - 1) ||
                        // 우측
                        (col == 2 * n + 1 + n + 1 + row)
                    )
                )
                ||
                // 하단
                (
                    row >= n &&
                    (
                        // 좌측
                        (col == 2 * n + 1 + row % n) ||
                        // 우측
                        (col == 2 * n + 1 + n + 1 + n - row % n - 1)
                    )
                );
    }
}
