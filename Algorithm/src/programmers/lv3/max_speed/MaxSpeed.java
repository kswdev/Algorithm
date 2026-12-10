package programmers.lv3.max_speed;

public class MaxSpeed {

    static void main() {
        Solution solution = new Solution();

        int[][] city = {
                {-1, 3},
                {7, 3},
                {1, -1},
                {-2, 6}
        };
        
        int[][] road = {
                {-1, 7, 7, 7, 80},
                {-3, 3, 9, 3, 45},
                {-2, -4, -2, 6, 60},
                {1, -4, 1, 8, 50},
                {5, 1, 5, 7, 70}
        };

        int[] result = solution.solution(city, road);

        System.out.println(result);
    }
}
