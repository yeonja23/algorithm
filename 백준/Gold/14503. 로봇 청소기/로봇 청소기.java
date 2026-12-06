import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] arr = new int[n][m];
        boolean[][] visited = new boolean[n][m];

        st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 북, 동, 남, 서
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int cnt = 0;
        boolean tmp1 = false;
        while(true) {
            if(!visited[r][c]) {
                visited[r][c] = true;
                cnt++;
            }

            // 주변 4칸 중 청소되지 않은 빈칸이 있는지 없는지
            for (int i = 0; i < 4; i++) {
                d = (d + 3) % 4;
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (arr[nr][nc] == 0 && !visited[nr][nc]) {
                    r = nr;
                    c = nc;
                    tmp1 = true;

                    break;
                }
            }

            // 주변 4칸 중 청소되지 않은 빈칸이 존재
            if (tmp1) {
                tmp1 = false;
                continue;
            }

            // 주변 4칸 중 청소되지 않은 빈칸 없음, 후진 되는지
            int nr = r - dr[d];
            int nc = c - dc[d];

            if (arr[nr][nc] == 1) {
                break;
            }

            r = nr;
            c = nc;
        }

        System.out.println(cnt);
    }
}
