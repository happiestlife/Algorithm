import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    static int n;
    static char[][] friends;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());

        int[] rowFriendCnt = new int[n];
        friends = new char[n][n];
        for (int i = 0; i < n; i++) {
            friends[i] = br.readLine().toCharArray();
            for (int j = 0; j < n; j++) {
                if(friends[i][j] == 'Y') rowFriendCnt[i]++;
            }
        }

        int result = 0;
        boolean[][] isCrossFriend = new boolean[n][n];
        for (int x = 0; x < n; x++) {
            if(rowFriendCnt[x] < 2) continue;

            for (int y = 0; y < n; y++) {
                if(friends[x][y] == 'N') continue;

                for (int y2 = y + 1; y2 < n; y2++) {
                    if(friends[x][y2] == 'N' || friends[y][y2] == 'Y' || isCrossFriend[y][y2]) continue;

                    rowFriendCnt[y]++;
                    rowFriendCnt[y2]++;

                    isCrossFriend[y][y2] = true;
                    isCrossFriend[y2][y] = true;
                }
            }
        }

        for (int i = 0; i < rowFriendCnt.length; i++) {
            result = Math.max(result, rowFriendCnt[i]);
        }

        System.out.println(result);

        br.close();
    }
}
