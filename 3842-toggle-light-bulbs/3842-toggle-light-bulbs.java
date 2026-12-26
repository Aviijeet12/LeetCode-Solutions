class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] b = new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            int k = bulbs.get(i);
            b[k] = !b[k];
        }
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<=100;i++){
            if(b[i]){
                res.add(i);
            }
        }
        //Collections.sort(res);
        return res;
    }
}