import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n, m;
    static int[] packagePrices, singlePrices;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer stk = new StringTokenizer(br.readLine());
        n = Integer.parseInt(stk.nextToken());
        m = Integer.parseInt(stk.nextToken());

        int minPackageIdx = 0, minUnitIdx = 0;
        packagePrices = new int[m];
        singlePrices = new int[m];
        for (int i = 0; i < m; i++) {
            stk = new StringTokenizer(br.readLine());
            packagePrices[i] = Integer.parseInt(stk.nextToken());
            singlePrices[i] = Integer.parseInt(stk.nextToken());

            if(packagePrices[minPackageIdx] > packagePrices[i]) {
                minPackageIdx = i;
            }

            if (singlePrices[minUnitIdx] > singlePrices[i]) {
                minUnitIdx = i;
            }
        }

        int packageCnt = n / 6;
        int restCnt = n % 6;

        int result = 0;

        int minPackagePrice = packagePrices[minPackageIdx];
        int minSingePrice = singlePrices[minUnitIdx];
        if(minSingePrice * 6 < minPackagePrice) {
            result = n * minSingePrice;
        } else {
            result =
                    // 패키지 가격
                    minPackagePrice * packageCnt +
                    // 나머지 개수에 대한 가격
                    Math.min(minSingePrice * restCnt, minPackagePrice);
        }

        System.out.println(result);

        br.close();
    }
}
