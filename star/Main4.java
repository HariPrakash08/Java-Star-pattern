public class Main4 {
    public static void main(String args[]){
        int rows=5;
        for(int i=1;i<=rows;i++){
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
