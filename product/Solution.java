

public class Solution {

    public static void main(String[] args) {
        System.out.println(minNumberWithProductMod(10));
    }

    public static int minNumberWithProductMod(int phoneNumber) {
        for (int num = 1; num <= phoneNumber; num++) {
            int product = 1;
            int temp = num;
            while (temp > 0) {
                product *= (temp % 10);
                temp /= 10;
            }
            if (product % phoneNumber == num) {
                System.out.println("mod:"+ product % phoneNumber);
                return num;
            }
        }
        return -1;
    }
}