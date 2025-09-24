class PowerTwo{
    public static void main(String args[]){
        int number =6;
        if(power(number)){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
    public static boolean power(int num){
        int n=num & num-1;
        if(n!=0){
            return false;
        }
        return true;
    }
}