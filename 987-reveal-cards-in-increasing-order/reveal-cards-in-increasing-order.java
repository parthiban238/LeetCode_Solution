class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        int n=deck.length;
        int[]res=new int[n];
        Arrays.sort(deck);
        Queue<Integer> q=new LinkedList<>();
        for(int i=0; i<n; i++){
            q.add(i);
        }
        for(int c:deck){
            int index=q.poll();
            res[index]=c;
            if(!q.isEmpty()){
                q.add(q.poll());
            }
        }
        return res;
    }
}