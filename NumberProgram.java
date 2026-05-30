class NumberProgram{
    public static void main(String[] args){
        int num = 10;
        // factorial(num);
        // evenNNumbers(num);
        sumOfEvenAndOdd(num);
    }

    // Q.find Factorial of a number
    public static void factorial(int num){
        int fact =1;
        for(int i=1; i<=num; i++){
            fact*=i;
        }
        System.out.println(fact);
    }

    // Q. find even n numbers
    public static void evenNNumbers(int num){
        for(int i=1; i<=num; i++){
            if(i%2==0){
                System.out.print(i+" ");
            }
        }
    }

    //Q.find sum of Even and Odd numbers
    public static void sumOfEvenAndOdd(int num){
        int evenSum = 0;
        int oddSum = 0;
        for(int i =1; i<=num; i++){
            if(i%2==0){
                evenSum += i;
            }else{
                oddSum += i;
            }
        }
        System.out.println("Sum of Even Numbers : "+evenSum+
            "\n Sum of Odd Numbers : "+oddSum
        );
    }
}