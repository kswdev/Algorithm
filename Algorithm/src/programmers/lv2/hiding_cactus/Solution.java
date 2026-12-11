package programmers.lv2.hiding_cactus;

/**
 * m개의 행과 n개의 열로 구성된 격자
 * 가로 w, 세로 h 크기의 선인장 구역을 조성
 * 선인장이 비를 맞지 않도록 선인장 구역의 위치를 정할 수 있다면 해당 위치가 가장 우선.
 * 가능한 늦게 비를 맞는 선인장 구역 후보가 여러 개라면 그중 가장 위쪽 행, 그래도 여러 개면 가장 왼쪽 열에 위치한 구역을 선택.
 */

class Solution {

    private boolean[][] map;

    public int[] solution(int m, int n, int h, int w, int[][] drops) {

        map = new boolean[m][n];

        int i = 0;
        int j = 0;

        for (int[] drop : drops) {
            map[drop[0]][drop[1]] = true;
            // 비가 영역 안에 내린다면
            if (isRainingInCactusArea(i, j, w, h, drop)) {
                // 다음 가능한 영역 찾아서 x, y 리턴하기
                int[] point = nextAvailablePoint2(i, j, w, h);

                // 되는 부분이 없다면 탈출
                if (point[0] == -1 && point[1] == -1)
                    break;

                i = point[0];
                j = point[1];
            }
        }

        return new int[] {i, j};
    }

    private int[] nextAvailablePoint2(int y, int x, int wide, int height) {

        int[] next;
        int cy = y;
        int cx = x;

        // 2 0  3  1
        while (true) {
            next = hasRainedInCactusArea2(cy, cx, wide, height);
            int ny = cy;
            int nx = next[1];
            if (nx == -1)
                return new int[] {cy, cx};

            if (ny + height > map.length)
                return new int[] {-1, -1};

            if (nx + wide < map[0].length) {
                cx = nx + 1;
                cy = ny;
            } else if (ny + height < map.length) {
                cx = 0;
                cy = ny + 1;
            } else {
                return new int[] {-1, -1};
            }
        }
    }

    private int[] hasRainedInCactusArea2(int y, int x, int wide, int height) {
        for (int i = y; i <= y + height - 1; i++) {
            for (int j = x; j <= x + wide - 1; j++) {
                if (map[i][j]) return new int[]{i, j};
            }
        }
        return new int[] {-1, -1};
    }

    private boolean isRainingInCactusArea(int y, int x, int wide, int height, int[] drop) {
        return y <= drop[0] &&
               drop[0] <= y + height - 1 &&
               x <= drop[1] &&
               drop[1] <= x + wide - 1;
    }
}
