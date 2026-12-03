import java.io.*;
import java.util.*;

public class Main {
    static int[][] arr;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        StringTokenizer st;

        for (int i = 0; i < T; i++) {
            st = new StringTokenizer(br.readLine());
            int M = Integer.parseInt(st.nextToken());   // 가로 길이
            int N = Integer.parseInt(st.nextToken());   // 세로 길이
            int K = Integer.parseInt(st.nextToken());   // 심어진 배추 위치 개수

            arr = new int[N][M];

            for (int j = 0; j < K; j++) {
                st = new StringTokenizer(br.readLine());

                int y = Integer.parseInt(st.nextToken());
                int x = Integer.parseInt(st.nextToken());

                arr[x][y] = 1;
            }

            int cnt = 0;
            for (int j = 0; j < N; j++) {
                for (int k = 0; k < M; k++) {
                    if (arr[j][k] == 1) {
                        cnt++;
                        dfs(j, k);
                    }
                }
            }

            System.out.println(cnt);
        }


    }

    static void dfs(int x, int y) {
        arr[x][y] = 0;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int d = 0; d < 4; d++) {
            int nx = x + dx[d];
            int ny = y + dy[d];

            if (nx < 0 || ny < 0 || nx >= arr.length || ny >= arr[0].length) {
                continue;
            }

            if (arr[nx][ny] == 1) {
                dfs(nx, ny);
            }
        }
    }
}
