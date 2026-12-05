public class Binary_to_Decimal{
public static void main(String[] args) {
    String a = "0011";
    System.out.println(fun(a));
}
public static int fun(String a){
    int ans = 0;
    for (int index = 0; index < a.length(); index++) {
        char digit = a.charAt(index);
        if (digit != '0' && digit != '1') {
            throw new IllegalArgumentException("Input must contain only 0 and 1");
        }
        ans = ans * 2 + (digit - '0');
    }
    return ans;
}
}