class Solution {
    public int minDeletion(String s, int k) {
        Set<Character> chars=new HashSet<>();
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        for(char c:s.toCharArray()) chars.add(c);
            if(chars.size()<=k){
                return 0;
        }
        int len=chars.size();
        int del=0;
        List<Integer> list = new ArrayList<>(freq.values());
        Collections.sort(list);

        for (int i = 0; i < len - k; i++) {
            del += list.get(i);
        }
        return del;
    }
}