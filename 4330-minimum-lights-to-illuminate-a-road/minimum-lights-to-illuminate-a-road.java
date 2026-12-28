class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int diff[] = new int[n + 1];

        // Mark ranges covered by existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int active = 0;
        boolean visible[] = new boolean[n];

        // Find already illuminated positions
        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active > 0) {
                visible[i] = true;
            }
        }

        // Install minimum additional bulbs
        for (int i = 0; i < n; i++) {
            if (!visible[i]) {
                count++;

                // Place bulb at i + 1
                int pos = Math.min(n - 1, i + 1);

                for (int j = Math.max(0, pos - 1);
                     j <= Math.min(n - 1, pos + 1); j++) {

                    visible[j] = true;
                }
            }
        }
        return count;
    }
}