public class MathDemo {

    public static int min(int a, int b){
        if(a<b){
            return a;
        }else{
            return b;
        }
    }
    public static int max(int a,int b){
        if (a<b){
            return b;
        }else{
            return a;
        }
    }

    public static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    public static float mean(int... numbers){
        if (numbers.length ==0){
            return 0.0f;
        }
        int total = sum(numbers);
        return (float) total / numbers.length;
    }

    public static int factorial(int n){
        if (n<0){
            return -1;
        }
        if (n == 0 || n ==1){
            return 1;
        }
        int result =1;
        for (int i =2; i <= n; i++){
            result *=i;
        }
        return result;
    }
    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("Min: " + min(3, 7));
        System.out.println("Max: " + max(3, 7));
        System.out.println("Sum: " + sum(numbers));
        System.out.println("Mean: " + mean(numbers));
        System.out.println("Factorial: " + factorial(5));
    }
}
