import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;

public class Main {
    static int t;
    static int a, b, c;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        t = Integer.parseInt(br.readLine());

        StringTokenizer stk = new StringTokenizer(br.readLine());
        a = Integer.parseInt(stk.nextToken());
        b = Integer.parseInt(stk.nextToken());
        c = Integer.parseInt(stk.nextToken());

        int result = 0;
        int[] specialMonths = {1, 3, 5, 7, 8, 10, 12};
        int[] dayCntAtMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        for(int year = 2023; year <= a; year++) {
            int yearOneCnt = getOneCnt(year);

            int month = 1;
            while((year < a && month <= 12) || (year == a && month < b)) {
                int monthOneCnt = getOneCnt(month);
                int needOneCnt = t - (yearOneCnt + monthOneCnt);
                if(needOneCnt <= 0) {
                    result += getDayCntByMonth(dayCntAtMonth, year, month);
                    month++;
                    continue;
                }

                int dayCntOneOver = 12;
                if (isSpecialMonth(specialMonths, month)) dayCntOneOver++;

                if(needOneCnt == 1) result += dayCntOneOver;
                else if(needOneCnt == 2) result++;

                month++;
            }

            if(year == a) {
                int monthOneCnt = getOneCnt(b);
                for (int i = 1; i <= c; i++) {
                    int curOneCnt = yearOneCnt + monthOneCnt + getOneCnt(i);
                    if (curOneCnt >= t) {
                        result++;
                    }
                }
            }
        }

        System.out.println(result);

        br.close();
    }

    private static int getOneCnt(int num) {
        String numStr = String.valueOf(num);

        int result = 0;
        for (int i = 0; i < numStr.length(); i++) {
            if(numStr.charAt(i) == '1') result++;
        }

        return result;
    }

    private static boolean isSpecialMonth(int[] specialMonths, int month) {
        for (int i = 0; i < specialMonths.length; i++) {
            if(specialMonths[i] == month) return true;
        }

        return false;
    }

    private static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    private static int getDayCntByMonth(int[] dayCntByMonth, int year, int month) {
        int result = dayCntByMonth[month];
        if(isLeapYear(year) && month == 2) result++;

        return result;
    }
}
