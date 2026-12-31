class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> res= new ArrayList<>();
        for(int i=left; i<=right; i++){
            int x=i;
            while(x!=0){
                int rem=x%10;
                if(rem==0 || i%rem!=0) break;
                x/=10;
            }
            if(x==0){
                res.add(i);
            }
        }
        return res;
    }
}