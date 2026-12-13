class MedianFinder {
    PriorityQueue<Integer> min;
    PriorityQueue<Integer> max;
    public MedianFinder() {
        min = new PriorityQueue<>();
        max = new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        if(max.isEmpty() || max.peek() > num){
            max.add(num);
        }else min.add(num);

        if(min.size() > max.size()){
            max.add(min.poll());

        }
        if(max.size() - min.size() > 1){
            min.add(max.poll());
        }
    }
    
    public double findMedian() {
        boolean even = (min.size() + max.size()) % 2 == 0;
        return even ? ((double)max.peek() + min.peek()) / 2.0 : (double)max.peek();
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */