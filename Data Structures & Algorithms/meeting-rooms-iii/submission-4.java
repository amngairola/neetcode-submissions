class Solution {
    public int mostBooked(int n, int[][] mtng) {
       long[] rooms = new long[n];
        int[] count = new int[n];
        Arrays.sort(mtng, (a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 0; i < mtng.length; i++) {
            int[] cur = mtng[i];

            int room = 0;

            // if not availble
           long minEnd = Long.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (rooms[j] <= cur[0]) {
                    room = j;
                    break;
                } else {
                    if (minEnd > rooms[j]) {
                        room = j;
                        minEnd = rooms[j];
                    }
                }
            }

            // if available

            int toteltime = cur[1] - cur[0];

            if (rooms[room] <= cur[0]) {
                rooms[room] = cur[1];
            } else {
                rooms[room] += toteltime;
            }

            count[room]++;
        }
        // find maxi count and retrn that

        int maxi = -1;
        int i = -1;

        for (int j = 0; j < n; j++) {
            if (count[j] > maxi) {
                maxi = count[j];
                i = j;
            }
        }

        return i;
    }
}