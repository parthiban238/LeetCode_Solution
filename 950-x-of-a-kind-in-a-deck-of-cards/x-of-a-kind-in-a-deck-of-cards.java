class Solution {
    public boolean hasGroupsSizeX(int[] deck) {
        int[] arr = new int[10000];
        for (int i : deck)
            arr[i]++;
        int gcd;
        int i = 0;
        while (arr[i] == 0)
            i++;
        gcd = arr[i];
        for (; i < arr.length; i++) {
            if (arr[i] == 0)
                continue;
            if (arr[i] == 1)
                return false;
            gcd = gcd(gcd, arr[i]);
            if (gcd == 1)
                return false;
        }
        return true;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}