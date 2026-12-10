package programmers.lv3.max_speed;

/*
 * 2차원 좌표 평면 위에 1 ~ n의 번호가 있는 도시가 있다.
 * 각 도시는 2차원 좌표 평면에서 점으로 나타낸다.
 * 도시 사이를 이동하기 위한 자동차 도로가 있다.
 * 각 도로는 2차원 좌표 평면에서 x축 혹은 y축에 평행한 선분으로 나타낸다.
 * 좌표 평면상에서 교차하거나 만나는 서로 다른 도로는 해당 지점에서 연결된다.
 * 도로가 연결된 지점을 활용해 여러 도로를 경유할 수 있다.
 */


import java.util.*;

/*
 * 인사이트
 *  다익스트라 알고리즘
 *  각 교차점, 카메라, 도시를 노드로 둔다.
 */
public class Solution {

    private int[] limit;
    private List<Node> nodes;
    private Map<Node, Integer> idMap;
    private List<List<Integer>> adjNodes;

    public int[] solution(int[][] city, int[][] road) {

        // 중복 제거
        Set<Node> nodeSet = new HashSet<>();

        // 도시 노드 추가
        addCities(nodeSet, city);

        // 길 끝, 카메라 노드 추가
        addEndOfRoadsAndCamera(nodeSet, road);

        // 교차점 노드 추가
        addCross(nodeSet, road);

        nodes = new ArrayList<>(nodeSet);

        idMap = idNodeMapping(nodes);

        limit = setLimit(nodes.size(), road);

        // 인접 노드 추가
        adjNodes = setAdjNodes(road);

        return dijkstra(city);
    }

    private int[] dijkstra(int[][] cities) {
        int startNode = idMap.get(new Node(cities[0][0], cities[0][1]));
        int[] maxSpeed = new int[nodes.size()];

        maxSpeed[startNode] = limit[startNode];

        Queue<State> queue = new PriorityQueue<>();
        queue.add(new State(startNode, maxSpeed[startNode]));

        while (!queue.isEmpty()) {
            State state = queue.poll();
            int cur = state.to();
            int curSpeed = state.speed();

            // 이미 한 번 갱신됐으면 스킵
            if (curSpeed < maxSpeed[cur]) continue;

            // 인접 노드 순회
            for (int adjNode : adjNodes.get(cur)) {
                int nextSpeed = Math.min(limit[adjNode], curSpeed);
                if (nextSpeed > maxSpeed[adjNode]) {
                    maxSpeed[adjNode] = nextSpeed;
                    queue.add(new State(adjNode, nextSpeed));
                }
            }
        }

        int[] answer = new int[cities.length - 1];
        for (int i = 1; i < cities.length; i++) {
            int targetId = idMap.get(new Node(cities[i][0], cities[i][1]));
            answer[i - 1] = (maxSpeed[targetId] == Integer.MAX_VALUE) ? 0 : maxSpeed[targetId];
        }

        return answer;
    }

    private List<List<Integer>> setAdjNodes(int[][] road) {
        List<List<Integer>> adjacentNodes = new ArrayList<>();

        for (int i = 0; i < nodes.size(); i++)
            adjacentNodes.add(new ArrayList<>());

        for (int[] r : road) {
            int x1 = Math.min(r[0], r[2]);
            int y1 = Math.min(r[1], r[3]);
            int x2 = Math.max(r[0], r[2]);
            int y2 = Math.max(r[1], r[3]);

            List<Node> onRoad = new ArrayList<>();

            for (Node p : nodes) {
                if (x1 <= p.x && p.x <= x2 && y1 <= p.y && p.y <= y2) {
                    onRoad.add(p);
                }
            }

            onRoad.sort(null);

            for (int i = 0; i < onRoad.size() - 1; i++) {
                int u = idMap.get(onRoad.get(i));
                int v = idMap.get(onRoad.get(i + 1));
                adjacentNodes.get(u).add(v);
                adjacentNodes.get(v).add(u);
            }
        }

        return adjacentNodes;
    }

    private int[] setLimit(int size, int[][] roads) {
        int[] limitSpeed = new int[size];
        Arrays.fill(limitSpeed, Integer.MAX_VALUE);

        for (int[] road : roads) {
            int x1 = road[0];
            int y1 = road[1];
            int x2 = road[2];
            int y2 = road[3];

            int cameraX = (x1 + x2) / 2;
            int cameraY = (y1 + y2) / 2;
            int index = idMap.get(new Node(cameraX, cameraY));
            limitSpeed[index] = Math.min(road[4], limitSpeed[index]);
        }

        return limitSpeed;
    }

    private Map<Node, Integer> idNodeMapping(List<Node> nodes) {
        int totalNodes = nodes.size();
        Map<Node, Integer> idMap = new HashMap<>();
        for (int i = 0; i < totalNodes; i++) {
            idMap.put(nodes.get(i), i);
        }
        return idMap;
    }

    private void addCities(Set<Node> nodes, int[][] cities) {
        for (int[] cityPoint : cities)
            nodes.add(new Node(cityPoint[0], cityPoint[1]));
    }

    private void addEndOfRoadsAndCamera(Set<Node> nodes, int[][] roads) {
        for (int[] endPoint : roads) {
            nodes.add(new Node(endPoint[0], endPoint[1]));
            nodes.add(new Node(endPoint[2], endPoint[3]));
            nodes.add(new Node((endPoint[0] + endPoint[2]) / 2, (endPoint[1] + endPoint[3]) / 2));
        }
    }

    private void addCross(Set<Node> nodes, int[][] roads) {
        int length = roads.length;

        for (int i = 0; i < length - 1; i++) {
            int[] road = roads[i];

            int x1 = Math.min(road[0], road[2]);
            int y1 = Math.min(road[1], road[3]);
            int x2 = Math.max(road[0], road[2]);
            int y2 = Math.max(road[1], road[3]);

            for (int j = i + 1; j < length; j++) {
                int[] otherRoad = roads[j];

                int ox1 = Math.min(otherRoad[0], otherRoad[2]);
                int oy1 = Math.min(otherRoad[1], otherRoad[3]);
                int ox2 = Math.max(otherRoad[0], otherRoad[2]);
                int oy2 = Math.max(otherRoad[1], otherRoad[3]);

                // i가 가로, j가 세로인 경우
                if (y1 == y2 && ox1 == ox2) {
                    if (x1 <= ox1 && ox1 <= x2 && oy1 <= y1 && y1 <= oy2)
                        nodes.add(new Node(ox1, y1));

                // i가 세로, j가 가로인 경우
                } else if (x1 == x2 && oy1 == oy2) {
                    if (ox1 <= x1 && x1 <= ox2 && y1 <= oy1 && oy1 <= y2)
                        nodes.add(new Node(x1, oy1));
                }
            }
        }
    }


    private record Node(int x, int y) implements Comparable<Node> {

        @Override
            public int compareTo(Node other) {
                if (this.x() != other.x()) return Integer.compare(this.x(), other.x());
                return Integer.compare(this.y(), other.y());
            }

    }

    private record State(int to, int speed) implements Comparable<State> {

        @Override
            public int compareTo(State other) {
                return Integer.compare(other.speed, this.speed);
            }
        }
}
