class Solution {
    public int minLights(int[] lights) {
         int n = lights.length;
        int[] diff = new int[n];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                diff[l]++;
                if (r + 1 < n) {
                    diff[r + 1]--;
                }
            }
        }
        int sum = 0;
        int count = 0;
        int result = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];
            if (sum == 0) {
                count++;
            } else {
                result += (count + 2) / 3;
                count = 0;
            }
        }
        result += (count + 2) / 3;
        return result;
    }
}