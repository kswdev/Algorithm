package programmers.lv2.hiding_cactus;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * m개의 행과 n개의 열로 구성된 격자
 * 가로 w, 세로 h 크기의 선인장 구역을 조성
 * 선인장이 비를 맞지 않도록 선인장 구역의 위치를 정할 수 있다면 해당 위치가 가장 우선.
 * 가능한 늦게 비를 맞는 선인장 구역 후보가 여러 개라면 그중 가장 위쪽 행, 그래도 여러 개면 가장 왼쪽 열에 위치한 구역을 선택.
 */

class Solution {

    private int[][] map;
    private int[][] rowMin;
    private int[][] compressedMin;
    public int[] solution(int m, int n, int h, int w, int[][] drops) {

        // 맵에 비가 온 순서 기재
        setTimeInMap(drops, m, n);

        // 좌우 압축
        rowMin = setRowMin(map, w);
        // 상하 압축
        compressedMin = setColMin(rowMin, h);


        int max = 0;
        int x = 0;
        int y = 0;
        for (int i = 0; i + h <= m; i++) {
            for (int j = 0; j + w <= n; j++) {
                int current = compressedMin[i][j];
                if (current == Integer.MAX_VALUE) return new int[] {i, j};
                if (current > max) {
                    max = current;
                    x = i;
                    y = j;
                }
            }
        }

        return new int[] {x, y};
    }

    private int[][] setColMin(int[][] rowMin, int h) {

        int[][] result = new int[rowMin.length - h + 1][rowMin[0].length];

        for (int col = 0; col < rowMin[0].length; col++) {
            Deque<Integer> deque = new ArrayDeque<>();

            for (int row = 0; row < rowMin.length; row++) {
                // 큐 안의 인덱스 중 새로 들어올(미래) 인덱스의 값보다 큰 값은 제거
                while (!deque.isEmpty() && rowMin[deque.peekLast()][col] >= rowMin[row][col]) {
                    deque.pollLast();
                }

                // 새 인덱스 추가
                deque.offerLast(row);

                // 큐 안의 인덱스 중 윈도우 범위 밖 인덱스 제거
                if (deque.peekFirst() <= row - h) {
                    deque.pollFirst();
                }

                // 윈도우 갯수만큼 일단 큐에 인덱스 값을 넣은 후에 첫 번째 인덱스의 값(최솟값) 추가
                if (row - h + 1 >= 0) {
                    result[row - h + 1][col] = rowMin[deque.peekFirst()][col];
                }
            }
        }
        return result;
    }

    // i 행을 정점으로 하는 길이 w의 합
    private int[][] setRowMin(int[][] map, int w) {

        int[][] result = new int[map.length][map[0].length - w + 1];

        for (int row = 0; row < map.length; row++) {
            Deque<Integer> deque = new ArrayDeque<>();

            for (int col = 0; col < map[0].length; col++) {
                // 큐 안의 인덱스 중 새로 들어올(미래) 인덱스의 값보다 큰 값은 제거
                while (!deque.isEmpty() && map[row][deque.peekLast()] >= map[row][col]) {
                    deque.pollLast();
                }

                // 새 인덱스 추가
                deque.offerLast(col);

                // 큐 안의 인덱스 중 윈도우 범위 밖 인덱스 제거
                if (deque.peekFirst() <= col - w) {
                    deque.pollFirst();
                }

                // 윈도우 갯수만큼 일단 큐에 인덱스 값을 넣은 후에 첫 번째 인덱스의 값(최솟값) 추가
                if (col - w + 1 >= 0) {
                    result[row][col - w + 1] = map[row][deque.peekFirst()];
                }
            }
        }
        return result;
    }


    private void setTimeInMap(int[][] drops, int m, int n) {
        map = new int[m][n];

        for (int[] row : map)
            Arrays.fill(row, Integer.MAX_VALUE);

        for (int i = 0; i < drops.length; i++) {
            map[drops[i][0]][drops[i][1]] = i + 1;
        }
    }
}
