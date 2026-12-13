package BitManipulation;

public class Operations {
    
    public static int GetIthBit(int n , int i){
        int bitMask = 1<<i ;
        if((n & bitMask) == 0){
            return 0;
        }else{
            return 1;
        }
    }

    public static int SetIthBit(int n , int i){
        int bitMask = 1<<i;
        return n | bitMask;
    }

    public static int ClearIthBit(int n , int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }

    public static void main(String[] args) {
        System.out.println(SetIthBit(10, 2));
        System.out.println(GetIthBit(10, 2));
        System.out.println(ClearIthBit(10, 1));
    }
}
