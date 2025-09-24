public class CountSetBit {
    public static void main(String[] args) {
        int c=count(255);
        System.err.println(c);
    }
    public static int count(int num){
        int cn=0;
        while(num!=0){
            if((num & 1)!=0){
                cn++;
            }
            num=num>>1;
        }
        return cn;
    }
}