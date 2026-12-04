class MedianFinder {

    PriorityQueue<Integer  > min ;
    PriorityQueue<Integer  > max;

    public MedianFinder() {
        min = new PriorityQueue<>((a , b)-> b-a);
        max  = new PriorityQueue<>((a ,b) -> a - b);
    }
    
    public void addNum(int num) {
        max.offer(num);
        min.offer(max.poll());

        if(min.size() >  max.size() + 1 ){
         max.offer(min.poll());
        }

    
    }
    
    public double findMedian() {
        
        if(min.size() > max.size()) return min.peek();

        int a = min.peek();
        int b = max.peek();

        return ( double) (a + b) / 2;
    }
}
