import java.io.*;
import java.util.*;

public class Main {
    static int[][] arr;
    static int size = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int cnt = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] == 1) {
                    dfs(i, j);
                    cnt++;
                    if (size > max) {
                        max = size;
                    }
                }
                size = 0;
            }
        }

        System.out.println(cnt);
        System.out.println(max);
    }

    static void dfs(int x, int y) {
        arr[x][y] = 0;
        size++;

        int[] dx = {0, 0, -1, 1};
        int[] dy = {-1, 1, 0, 0};

        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (nx < 0 || nx >= arr.length || ny < 0 || ny >= arr[0].length) {
                continue;
            }

            if (arr[nx][ny] == 1) {
                dfs(nx, ny);
            }
        }
    }
}
