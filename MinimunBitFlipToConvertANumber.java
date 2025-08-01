public class MinimunBitFlipToConvertANumber {
    public static void main(String[] args) {
        int a = 10; // 1010
        int b = 7; //  0111
        int count = 0;
        int xor = a ^ b; // XOR to find differing bits, 1010 ^ 0111 = 1101
        while(xor>0){
            xor=xor & (xor-1);
            count++; // Count the number of bits that differ
        }
        System.out.println(count);
    }
}
