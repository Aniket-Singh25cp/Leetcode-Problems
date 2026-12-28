class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int lightSpan[] = new int[n + 1];
        for(int i = 0; i < n; ++i){
            if(lights[i] > 0){
                int start = Math.max(0, i - lights[i]);
                int end = Math.min(n, i + lights[i] + 1);
                lightSpan[start]++;
                lightSpan[end]--;
            }
        }

        for(int i = 1; i < n; ++i){
            lightSpan[i] += lightSpan[i - 1];
        }
        int count = 0;
        int i = 0;
        while(i < n){
            if(lightSpan[i] > 0){
                i++;
            }else{
                count++;
                i = Math.min(n, i + 3);
            }
        }
        return count;
    }
}