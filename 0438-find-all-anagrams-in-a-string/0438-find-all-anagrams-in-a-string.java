
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        if (m > n) return ans;

        int[] pCount = new int[26];
        int[] sCount = new int[26];

        for (int i = 0; i < m; i++) {
            pCount[p.charAt(i) - 'a']++;
            sCount[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i <= n - m; i++) {

            if (Arrays.equals(pCount, sCount)) {
                ans.add(i);
            }

            if (i + m < n) {
                sCount[s.charAt(i) - 'a']--;
                sCount[s.charAt(i + m) - 'a']++;
            }
        }

        return ans;
    }
}
