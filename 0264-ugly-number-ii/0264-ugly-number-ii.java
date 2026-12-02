class Solution {
  public int nthUglyNumber(int n) {
    ArrayList<Integer> uglyNumberList = new ArrayList<>(n);

    // Accepted values, used to skip duplicate candidates
    HashSet<Long> seen = new HashSet<>();

    // long: pushed candidates exceed Integer.MAX_VALUE
    PriorityQueue<Long> minHeap = new PriorityQueue<>();

    minHeap.offer(1L);

    // Collect ugly numbers in ascending order until n are found
    while (uglyNumberList.size() < n) {
      long number = minHeap.poll();

      // Duplicate path to an already accepted value
      if (!seen.add(number)) {
        continue;
      }

      minHeap.offer(number * 2);
      minHeap.offer(number * 3);
      minHeap.offer(number * 5);

      uglyNumberList.add((int) number);
    }

    // Last accepted value is the n-th ugly number (getLast needs Java 21)
    return uglyNumberList.getLast();
  }
}