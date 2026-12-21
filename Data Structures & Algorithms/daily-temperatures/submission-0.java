class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res=new int[temperatures.length];
        Stack<int[]> pair=new Stack<>();
        for(int i=0;i<temperatures.length;i++){
            int t=temperatures[i];
            while(!pair.isEmpty() && t>pair.peek()[0]){
                int[] p=pair.pop();
                res[p[1]]=i-p[1];
            }
            pair.push(new int[]{t,i});
        }
        return res;
    }
}
