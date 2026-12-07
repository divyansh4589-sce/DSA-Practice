class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        char[] arr1 = ransomNote.toCharArray();
        char[] arr2 = magazine.toCharArray();
        
        Arrays.sort(arr1);
        Arrays.sort(arr2);
         for(int i = 0; i < arr1.length; i++) {
           
            boolean found = false;
            for(int j = 0; j < arr2.length; j++) {
                if(arr1[i] == arr2[j]) {
                    arr2[j] = '#';
                    found = true;
                    break;
                }
            }

            if(!found) {
                return false;
            }
        }

        return true;
    }
}