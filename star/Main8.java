public class Main8 {
    public static void main(String args[]){
        int rows=5;
        for(int i=1;i<=rows;i++){
            for(int star=1;star<=i;star++){
                System.out.print("*");
            }
        System.out.println();
        }
    //decrease
    for(int i=rows-1;i>=1;i--){
        for(int star=1;star<=i;star++){
            System.out.print("*");
        }
    System.out.println();
    }
    }
}
