class Solution {
    public List<String> getLongestSubsequence(String[] words, int[] grp) {
        List<Integer> list = new ArrayList<>();

        list.add(0);

        for(int i=1; i<grp.length; i++) {
            if(grp[list.getLast()]!=grp[i]) {
                list.add(i);
            }
        }

        List<String> op = new ArrayList<>();

        for(int ind : list) {
            op.add(words[ind]);
        }

        return op;

    }
}