package day10;

public class CatalanNumber {
    static int catalan(int n){
        if (n==0||n==1)return 1;
        int result=0;
        for (int i=0;i<n;i++){
            result+=catalan(i)*catalan(n-1-i);

        }
        return result;
    }

    static void main() {
        int terms=10;
        for (int i=0;i<terms;i++){
            System.out.print(catalan(i)+" ");
        }
    }
}
