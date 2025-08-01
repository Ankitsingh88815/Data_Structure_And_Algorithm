public class numberOfBit {
    public static void main(String[] args) {
        int number = 5;
        int count =0;
        while(number>0){
            number = number & (number-1);
            count++;
        }
        System.out.println(count);
    }
}
