package programmers.lv3.treasure_hunt;

import java.util.function.Function;

public class TreasureHunt {

    static void main() {
        Solution solution = new Solution();
        int [] depth = new int[] {1, 1, 1, 1, 1};
        int money = 55;
        int answer = 5;

        Function<Integer, Integer> excavate = (col) -> {
            if (col == answer) return 0;
            else if (col > answer) return -1;
            else return 1;
        };

        int result = solution.solution(depth, money, excavate);

        System.out.println(result);
    }
}
