
class Solution {

    public int getBitMask(String s) {
        int mask = 0;

        for (char c : s.toCharArray()) {
            mask |= (1 << (c - 'a'));
        }

        return mask;
    }

    public List<Integer> findNumOfValidWords(
        String[] words, String[] puzzles) {

        Map<Integer, Integer> map = new HashMap<>();

        // Store word mask frequencies
        for (String word : words) {

            int mask = getBitMask(word);

            if (Integer.bitCount(mask) <= 7) {
                map.put(mask, map.getOrDefault(mask, 0) + 1);
            }
        }

        List<Integer> res = new ArrayList<>();

        for (String p : puzzles) {

            int puzzleMask = getBitMask(p);

            int first = 1 << (p.charAt(0) - 'a');

            int remaining = puzzleMask ^ first;

            int count = 0;

            int sub = remaining;

            // Generate all subsets
            while (true) {

                int current = sub | first;

                count += map.getOrDefault(current, 0);

                if (sub == 0) {
                    break;
                }

                sub = (sub - 1) & remaining;
            }

            res.add(count);
        }

        return res;
    }
}
