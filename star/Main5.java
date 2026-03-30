public class Main5{
    public static void main(String args[]){
        int rows=5;
        for(int i=rows;i>=1;i--){
            for(int s=1;s<=rows-i;s++){
                System.out.print(" ");
            }
            for(int star=1;star<=i;star++){
                System.out.print("* ");
            }
        System.out.println();
        }
    }
}
