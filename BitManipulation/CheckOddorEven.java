package BitManipulation;

public class CheckOddorEven {
    public static void OddorEven(int n){
        if((n & 1) == 0){ // & 1 is called BITMASK 
            System.out.println("number is even");
        }else{
            System.out.println("number is odd");
        }
    }
    public static void main(String[] args) {
        OddorEven(11);
        OddorEven(14);
        OddorEven(22);
    }
}
