class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int num : nums) {
            frequencies.merge(num, 1, Integer::sum);
        }

        List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
        for (int frequency = 0; frequency <= nums.length; frequency++) {
            buckets.add(new ArrayList<>());
        }
        for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
            buckets.get(entry.getValue()).add(entry.getKey());
        }

        int[] result = new int[k];
        int index = 0;
        for (int frequency = nums.length; frequency > 0; frequency--) {
            for (int num : buckets.get(frequency)) {
                result[index++] = num;
                if (index == k) {
                    return result;
                }
            }
        }
        return new int[]{};
    }
}
