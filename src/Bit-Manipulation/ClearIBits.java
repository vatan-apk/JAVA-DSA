

public class ClearIBits{
    public static void main(String[] args) {
        System.err.println(clearI(15,2));
    }
    public static int clearI(int n, int i){          
// 15      = 00001111
// bitmask = 11111100
// AND     = 00001100 = 12
        int bitmask=(~0)<<i;
        return n & bitmask; 
    }
}