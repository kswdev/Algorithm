package programmers.lv2.hiding_cactus;

public class HidingCactus {

    static void main() {
        Solution solution = new Solution();
        int[] answer = solution.solution(4, 5, 2, 2, new int[][] {
                {0, 0},
                {3, 1},
                {1, 3},
                {2, 4},
                {1, 1},
                {2, 2},
                {2, 3},
                {0, 4},
        });

        System.out.println(answer[0] + " " + answer[1]);
    }
}
