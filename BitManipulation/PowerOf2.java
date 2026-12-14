package BitManipulation;

public class PowerOf2 {
    public static boolean CheckPowerOf2(int n){
        return ((n & (n-1))==0);
    }
    public static void main(String[] args) {
        System.out.println(CheckPowerOf2(6));
        System.out.println(CheckPowerOf2(1024));
    }
}
