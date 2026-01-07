package dsa;

public class CodeComplexity {

    //time complexity : O(n)  space complexity: O(1)
    public static int SumToNOne(int num)
    {
        int sum = 0;
        for (int i = 0; i <= num; i++)
        {
            sum += i;
        }
        return sum;
    }

    //time complexity : O(n)  space complexity: O(1)
    public static int SumToNOneTwo(int num)
    {
        return num * (num + 1) / 2;
    }

    //time complexity : O(n+m)  space complexity: O(1)
    public static void  example3(){
        int a = 0, b = 0;
        int N=8;
        for (int i = 0; i <= N; i++){
            a = a + 5;
        }
        int M=6;
        for(int j = 0; j <= M; j++){
            b = b + 6;
        }
    }

    //time complexity : O(n^2)  space complexity: O(1)
    public static void  example4(){
        int a = 0, b = 0;
        int N=7;
        for(int i = 0; i <= N; i++){ //2N
            for(int j = 0; j <= N; j++){ //2N
                a = a + j;
            }
        }

        for(int k = 0; k < N; k++){
            b = b + k;
        }
    }

    //time complexity : O(logn)  space complexity: O(1)

    public static int Logarithm(int n)
    {
        int i = n;
        int count = 0;

        while (i > 1)
        {
            count = count + 1;
            i = i / 2;
        }

        return count;
    }

    //time complexity : O(n^2)  space complexity: O(1)
    public static void  example6(){
        int a = 0;
        int N=8;
        for (int i = 0; i < N; i++){
            for (int j  = N; j > i; j--){
                a = a + i + j;
            }
        }

    }
}
