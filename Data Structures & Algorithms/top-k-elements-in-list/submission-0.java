class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       Map<Integer, Integer> hm= new HashMap<>();

        for(int i: nums){
            hm.put(i, hm.getOrDefault(i, 0)+1);
        }
        PriorityQueue<Integer> pq= new PriorityQueue<>((a, b)-> Integer.compare(hm.get(a), hm.get(b)));

        for(int a: hm.keySet()){
            pq.offer(a);

            if(pq.size()>k){
                    pq.poll();
            }
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }
        return result;
      
    }
}
