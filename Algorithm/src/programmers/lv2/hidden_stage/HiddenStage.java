package programmers.lv2.hidden_stage;

public class HiddenStage {

    static void main() {
        int[][] cost = new int[][] {
                {160, 140, 120, 110, 60},
                {290, 270, 260, 120, 10},
                {160, 130, 120, 60, 20},
                {160, 120, 80, 70, 20},
                {110, 70, 60, 30, 20}
        };

        int[][] hint = new int[][] {
                {40, 2, 3},
                {40, 5, 3},
                {20, 5, 4},
                {50, 5, 5}
        };

        Solution solution = new Solution();
        solution.solution(cost, hint);
    }
}
