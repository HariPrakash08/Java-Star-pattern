public class Main10{
    public static void main(String args[]){
        int rows=5;
        for(int i=rows;i>=1;i--){
            for(int space=0;space<rows-i;space++){
                System.out.print(" ");
            }
            for(int stars=1;stars<=i;stars++){
                System.out.print("* ");
            }
        
            System.out.println();
        }
    
                for(int i=1;i<=rows;i++){
            for(int space=0;space<rows-i;space++){
                System.out.print(" ");
            }
            for(int stars=1;stars<=i;stars++){
                System.out.print("* ");
            }
        
            System.out.println();
        }
    }
}