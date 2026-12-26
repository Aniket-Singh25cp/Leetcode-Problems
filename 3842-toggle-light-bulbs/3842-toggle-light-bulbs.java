class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        BitSet b1 = new BitSet();
        for(int x : bulbs){
            b1.flip(x);
        }
        return b1.stream()
                     .boxed()
                     .collect(Collectors.toList());
    }
}