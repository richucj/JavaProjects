
/*
 * {0,1,1,2,3,5,8}
 */
public class Fibinocci {
    public static void main(String[] args) {
        System.out.println(findNthFibinocciNumber(7));
    }

    public static int findNthFibinocciNumber(int n){

        if(n <= 0) return -1;
        if(n == 1) return 0;
        if(n == 2) return 1;
        
        int fib = findNthFibinocciNumber(n-1)+ findNthFibinocciNumber(n-2);

        return fib;
    }
}
