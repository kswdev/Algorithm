package programmers.lv2.hidden_stage;

/*
 * 당신은 n개의 스테이지(1번 → n번)를 순서대로 모두 해결해야 한다.
 * 각 스테이지를 클리어 하기 위해서는 해결 비용이 들며, 힌트권을 많이 사용할수록 비용이 줄어든다.
 *  - 힌트권에는 1~n번까지의 번호가 붙어 있다.
 *  - i번 힌트권은 오직 i번 스테이지에서만 사용 가능하다.
 *  - 하나의 스테이지에서 사용할 수 있는 힌트권의 최대 개수는 n-1개다.
 *  - 초기에는 힌트권을 가지고 있지 않다.
 *
 * 마지막 스테이지를 제외한 각 스테이지에서는 해당 스테이지에서 판매하는 힌트 번들을 최대 1개 구매할 수 있다.
 * 힌트 번들은 이후 스테이지의 힌트권을 제공하며 비용을 주고 산다.
 *  - 스테이지마다 구매 가능한 힌트 번들의 종류와 판매 가격이 다를 수 있다.
 *  - 힌트 번들에는 힌트권이 총 k장 들어 있으며, 같은 번호의 힌트권이 여러 장 포함될 수도 있니다.
 *  - i번 스테이지에서 판매하는 힌트 번들에는 항상 i+1번 이상의 번호를 가진 힌트권만 들어 있다.
 *
 * 당신은 모든 스테이지를 해결하는데 필요한 최소 비용을 구해야 한다.
 *
 *  2 ≤ cost의 길이 = n ≤ 16
 *  cost[i]의 길이 = n
 *  hint의 길이 = n-1
 *  2 ≤ hint[i]의 길이 = k+1 ≤ 20
 */


class Solution {

    private int end;
    private int[][] costs;
    private int[][] hints;

    public int solution(int[][] cost, int[][] hint) {

        end = cost.length;
        costs = cost;
        hints = hint;

        return dfs(0, new int[end]);
    }

    private int dfs(int stage, int[] accumulatedHint) {
        int hintCount = Math.min(accumulatedHint[stage], end - 1);
        int stageCost = costs[stage][hintCount];

        if (stage == end - 1)
            return stageCost;

        int notBuyHintCost = dfs(stage + 1, accumulatedHint);

        int[] nextHints = accumulatedHint.clone();
        for (int i = 1; i < hints[0].length; i++) {
            nextHints[hints[stage][i]-1]++;
        }

        int buyHintCost = dfs(stage + 1, nextHints) + hints[stage][0];

        return stageCost + Math.min(notBuyHintCost, buyHintCost);
    }
}
