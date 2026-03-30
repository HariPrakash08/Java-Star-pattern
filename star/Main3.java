public class Main3 {
    public static void main(String args[]){
        int rows=4;
        for(int i=1;i<=rows;i++){
            int s=i-1;
            for(int space=1;space<=s;space++){
                System.out.print(" ");
            }
            int stars=2*(rows-i);
            if(stars<1)
                stars=1;
            for(int star=1;star<=stars;star++){
                System.out.print("*");
            }
       System.out.println();
        }
    }
}
