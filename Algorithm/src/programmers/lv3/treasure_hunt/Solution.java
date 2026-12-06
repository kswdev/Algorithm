package programmers.lv3.treasure_hunt;

import java.util.Arrays;
import java.util.function.Function;

/**
 *
 * w × h 크기의 직사각형 격자 모양의 땅 속에 보물이 있다.
 * 보물은 단 하나 존재하며, 격자 칸 중 한 곳에 있다.
 * 당신은 굴착 로봇으로 보물을 찾아내 발굴하려 한다.

 * 굴착 로봇에 명령을 보내면 격자에서 원하는 열을 세로로 파낼 수 있다.

 * 격자의 각 열은 굴착 가능한 최대 깊이가 각각 다를 수 있다.
 * 굴착 로봇
 *  1. 굴착 로봇이 col열을 파도록 명령을 보내면 가능한 최대 깊이만큼 땅을 판 뒤 돌아온다.
 *  2. 만약 col열에 보물이 있었다면 보물을 가지고 돌아오며,
 *  3. 보물이 없었더라도 col열을 기준으로 왼쪽 방향에 보물이 있는지 오른쪽 방향에 보물이 있는지에 대한 정보를 가지고 돌아온다.

 * 이때 땅을 팔 때마다 굴착 가능한 깊이만큼 비용이 발생한다.

 * 각 열의 최대 깊이를 담은 1차원 정수 배열 depth
 * 사용 가능한 총비용을 나타내는 정수 money가 매개변수로 주어진다.
 * 또한 굴착 로봇이 특정 열을 파도록 하는 excavate 함수가 주어집니다.

 * 이때, excavate 함수를 호출해 보물을 찾아 발굴하고,
 * 보물이 있었던 열을 return 하도록 solution 함수를 완성하라.

 * 정답 판정을 받으려면 총비용이 money를 초과하지 않아야 하며,
 * excavate 함수를 호출해 한 번 이상 0을 return 받고,
 * 보물이 있었던 열을 return 해야 한다.
 * money보다 적은 비용으로 보물을 찾더라도 추가 점수가 주어지지는 않는다.
 * 따라서 각 채점 테스트 케이스에서 총비용이 money를 초과하지 않고 보물을 찾아냈다면,
 * 사용한 총비용과 관계없이 동일한 점수를 받는다.

 * 제한.
 *  2 ≤ depth의 길이 = w ≤ 200
 *      depth[i]는 i+1열의 굴착 가능한 최대 깊이를 나타냅니다.
 *      1 ≤ depth[i] ≤ 100,000

 * 1 ≤ money ≤ depth의 원소의 합
 *      운에 맡기지 않고 100% 확률로 보물을 찾기 위한 최소 비용 ≤ money

 * excavate 함수는 굴착할 열의 위치(1 이상 w 이하의 정수)를 전달받고, 굴착 결과에 따라 -1, 0, 1 중 하나를 return 합니다.
 *      1 ~ w 사이의 정수가 아닌 값을 전달하는 경우 오답으로 판정합니다.
 *      보물을 찾은 경우 0, 보물이 왼쪽 방향에 있다면 -1, 오른쪽 방향에 있다면 1을 return 합니다.
 *      excavate 함수를 호출할 때마다 굴착할 열의 최대 깊이만큼 비용이 발생합니다.
 *      주어진 비용을 초과하지 않는 범위 내에서 excavate 함수를 원하는 만큼 호출해도 됩니다.
 *      excavate 함수 사용 예시가 초기 코드로 주어집니다. 해당 코드는 1열 ~ w열을 순서대로 굴착해, 보물을 찾은 경우 해당 열을 return 하는 코드입니다.
 */

/*
 * cost[l][r] = l ~ r 중 가장 최소비용
 * pick[l][r] = 최소 비용 나게 하는 열
 */
public class Solution {

    private int[] depth;
    private int[][] cost;
    private int[][] pick;

    public int solution(int[] depth, int money, Function<Integer, Integer> excavate) {
        int n = depth.length;
        this.depth = depth;
        cost = new int[n + 2][n + 2];
        pick = new int[n + 2][n + 2];
        for (int[] row : cost) Arrays.fill(row, -1);

        solve(1, n);

        int left = 1, right = n;
        while (true) {
            int axis = pick[left][right];
            int result = excavate.apply(axis);
            if (result == 0) return axis;
            else if (result == -1) right = axis - 1;
            else left = axis + 1;
        }
    }

    private int solve(int left, int right) {
        // 빈 구간
        if (left > right) return 0;

        if (cost[left][right] != -1) return cost[left][right];

        int best = Integer.MAX_VALUE;

        for (int k = left; k <= right; k++) {
            int newCost = depth[k - 1] + Math.max(solve(left, k - 1), solve(k + 1, right));
            if (newCost < best) {
                best = newCost;
                pick[left][right] = k;
            }
        }
        return cost[left][right] = best;
    }
}
