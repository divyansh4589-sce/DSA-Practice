class Solution {
    public String reverseStr(String s, int k) {
        char[] arr = s.toCharArray();

        
        int end = k - 1;

        if (end >= arr.length) {
            end = arr.length - 1;
        }

        for (int i = 0; i < end; i++) {
            char temp = arr[i];
            arr[i] = arr[end];
            arr[end] = temp;
            end--;
        }

        
        for (int i = 2 * k; i < arr.length; i += 2 * k) {

            end = i + k - 1;

            if (end >= arr.length) {
                end = arr.length - 1;
            }

            for (int j = i; j < end; j++) {
                char temp = arr[j];
                arr[j] = arr[end];
                arr[end] = temp;
                end--;
            }
        }

        return new String(arr);
    }
}