public class Solution {

    public static void main(String[] args) {

        int rows = 6;

        for (int i = 1; i <= rows; i++) {

            int temp;

            if (i % 2 == 1) {
                temp = 1;
            } else {
                temp = 0;
            }

            for (int j = 1; j <= i; j++) {

                System.out.print(temp);
                if (temp == 1) {
                    temp = 0;
                } else {
                    temp = 1;
                }
            }

            System.out.println();
        }
    }
}