import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());

        int[] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int size = n - x + 1;
        int[] tmpArr = new int[size];
        int tmp = 0;
        for (int i = 0; i < x; i++) {
            tmp += arr[i];
        }
        tmpArr[0] = tmp;
        for (int i = 1; i < size; i++) {
            tmp -= arr[i - 1];
            tmp += arr[i + x - 1];
            tmpArr[i] = tmp;
        }

        int max = 0;
        int cnt = 1;

        for (int i = 0; i < size; i++) {
            if (tmpArr[i] > max) {
                max = tmpArr[i];
                cnt = 1;
            } else if (tmpArr[i] == max) {
                cnt++;
            }
        }

        if (max == 0) {
            System.out.println("SAD");
        } else {
            System.out.println(max);
            System.out.println(cnt);
        }
    }

}
