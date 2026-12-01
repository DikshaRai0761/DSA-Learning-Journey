class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int total = 0;

        int lastM = 0, lastP = 0, lastG = 0;

       
        for (int i = 0; i < garbage.length; i++) {
            total += garbage[i].length();

            for (int j = 0; j < garbage[i].length(); j++) {
                char ch = garbage[i].charAt(j);

                if (ch == 'M') {
                    lastM = i;
                } 
                else if (ch == 'P') {
                    lastP = i;
                } 
                else if (ch == 'G') {
                    lastG = i;
                }
            }
        }

        
        for (int i = 0; i < lastM; i++) {
            total += travel[i];
        }

        for (int i = 0; i < lastP; i++) {
            total += travel[i];
        }

        for (int i = 0; i < lastG; i++) {
            total += travel[i];
        }

        return total;
    }
}