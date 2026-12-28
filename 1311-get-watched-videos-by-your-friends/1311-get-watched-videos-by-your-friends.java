class Solution {

    public List<String> watchedVideosByFriends(
        List<List<String>> watchedVideos,
        int[][] friends,
        int id,
        int level) {

        Queue<Integer> q = new LinkedList<>();

        boolean[] visited = new boolean[friends.length];

        q.add(id);
        visited[id] = true;

        // BFS to reach required level
        while (level > 0) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                int person = q.poll();

                for (int friend : friends[person]) {

                    if (!visited[friend]) {

                        visited[friend] = true;
                        q.add(friend);
                    }
                }
            }

            level--;
        }

        // Count video frequencies
        Map<String, Integer> map = new HashMap<>();

        while (!q.isEmpty()) {

            int person = q.poll();

            for (String video : watchedVideos.get(person)) {

                map.put(video, map.getOrDefault(video, 0) + 1);
            }
        }

        // Sort videos
        List<String> ans = new ArrayList<>(map.keySet());

        Collections.sort(ans, (a, b) -> {

            if (!map.get(a).equals(map.get(b))) {
                return map.get(a) - map.get(b);
            }

            return a.compareTo(b);
        });

        return ans;
    }
}