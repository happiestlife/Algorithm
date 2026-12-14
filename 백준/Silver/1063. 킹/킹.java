import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Point{
    int dx;
    int dy;

    public Point(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }
}

public class Main {
    static String king, stone;
    static int n;
    static String[] moves;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stk = new StringTokenizer(br.readLine());
        king = stk.nextToken();
        stone = stk.nextToken();
        n = Integer.parseInt(stk.nextToken());

        final Map<Character, Point> moveMap = new HashMap<>(){{
            put('R', new Point(0, 1));
            put('L', new Point(0, -1));
            put('B', new Point(-1, 0));
            put('T', new Point(1, 0));
        }};

        Point kingPoint = new Point(king.charAt(1) - '1', king.charAt(0) - 'A');
        Point stonePoint = new Point(stone.charAt(1) - '1', stone.charAt(0) - 'A');

        moves = new String[n];
        for (int i = 0; i < n; i++) {
            moves[i] = br.readLine().trim();

            Point move = new Point(0, 0);
            for (int j = 0; j < moves[i].length(); j++) {
                char curMove = moves[i].charAt(j);

                Point point = moveMap.get(curMove);
                move.dx += point.dx;
                move.dy += point.dy;
            }

            if(isOutOfMap(kingPoint, move)) continue;
            Point newkingPoint = new Point(kingPoint.dx + move.dx, kingPoint.dy + move.dy);

            // 돌을 움직여야 할 경우
            if(newkingPoint.dx == stonePoint.dx && newkingPoint.dy == stonePoint.dy) {
                // 돌이 맵 바깥으로 나가면 초기화
                if(isOutOfMap(stonePoint, move)) {
                    continue;
                }

                stonePoint = new Point(stonePoint.dx + move.dx, stonePoint.dy + move.dy);
            }
            kingPoint = newkingPoint;
        }

        StringBuilder sb = new StringBuilder();
        sb.append((char)('A' + kingPoint.dy)).append(1 + kingPoint.dx).append("\n");
        sb.append((char)('A' + stonePoint.dy)).append(1 + stonePoint.dx);

        System.out.println(sb.toString());

        br.close();
    }

    private static boolean isOutOfMap(Point curPoint, Point move) {
        int fx = curPoint.dx + move.dx;
        int fy = curPoint.dy + move.dy;

        return !(
            (0 <= fx && fx < 8) &&
            (0 <= fy && fy < 8)
        );
    }

}
