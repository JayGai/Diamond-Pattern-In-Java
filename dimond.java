public class Main {
    public static void jay(int a){
                for(int i = 1 ; i<=a;i++){
            for(int j = 1;j<=a-i;j++){
                System.out.print(" ");
        }
       for(int k = 1;k<=(2*i)-1 ;k++){
        System.out.print("*");
            }
     System.out.println();
        }
        for(int i = a-1 ; i>=1;i--){
            for(int j = 1;j<=a-i;j++){
                System.out.print(" ");
        }
       for(int k = 1;k<=(2*i)-1 ;k++){
        System.out.print("*");
            }
     System.out.println();
        }
    }
    public static void main(String [] args){
        jay(5);
    }
}