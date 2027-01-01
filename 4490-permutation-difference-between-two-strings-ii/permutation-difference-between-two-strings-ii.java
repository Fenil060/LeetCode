class Solution {
    public long findPermutationDifference(String s, String t) {
        Map<Character, List<Integer>> map1 = new HashMap<>();
        Map<Character, List<Integer>> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            map1.putIfAbsent(c1, new ArrayList<>());
            map1.get(c1).add(i);

            map2.putIfAbsent(c2, new ArrayList<>());
            map2.get(c2).add(i);
        }

        long sum = 0;

        for (char key : map1.keySet()) {
            List<Integer> l1 = map1.get(key);
            List<Integer> l2 = map2.get(key);

            for (int i = 0; i < l1.size(); i++) {
                sum += Math.abs(l1.get(i) - l2.get(i));
            }
        }
        return sum;
    }
}