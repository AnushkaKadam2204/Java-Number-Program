class NumberProgram{
    public static void main(String[] args){
        int num = 1124;
        // factorial(num);
        // evenNNumbers(num);
        // sumOfEvenAndOdd(num);
        // sumOfDigits(num);
        // sumOfEvenAndOddDigits(num);
        // zeroPresent(num);
        // countDigits(num);
        // averageOfDigits(num);

        // boolean toCheck = toCheckSumOfEvenAndOdd(num);
        // System.out.println("The sum of even and odd is equal : "+toCheck);

        // boolean a = spyNumber(num);
        // System.out.println("the "+num+" is a spy number : "+a);
    }

    //Q. print all the prime digit of given number
    // public static void primeDigit(int num){
    //     for(int i = num ; i!=0; i/=10){
    //         int last = i%10;
    //         if(last == 2 || last == 3 || last == 5 || last == 7){
    //             System
    //         }
    //     }
    // }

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

    //find  sum of digits in the number
    public static void sumOfDigits(int num){
        int sum = 0;
        for(int i =num ; i>0; i/=10){
            int last = i%10;
            sum+=last;
        }
        System.out.println(sum);
    }

    //Q. find the sum of even and odd digits from the number
    public static void sumOfEvenAndOddDigits(int num){
        int sumEven = 0 , sumOdd = 0;
        for(int i =num; i!=0 ; i/=10){
            int last = i%10;
            if(last%2 == 0){
                sumEven += last;
            }else{
                sumOdd += last;
            }
        }
        System.out.println("Sum of even digits :"+sumEven+
        "\n Sum of odd digits :"+sumOdd);
    }

    //Q. find the count of how many zero present in the number
    public static void zeroPresent(int num){
        int count = 0;
        for(int i = num; i!=0 ; i/=10){
            int last = i % 10;
            if(last == 0){
                count++ ;
            }
        }
        System.out.println("Count of zeros present in number : "+count);
    }

    //Q.find the count how many digit are present in the number
    public static void countDigits(int num){
        int count = 0;
        for(int i = num ; i != 0; i/=10){
            count++;
        }
        System.out.println("count of digits present inside the number : "+count);
    }

    //Q. find average of digit of number
    public static void averageOfDigits(int num){
        int sum = 0, avg = 0, count = 0;
        for(int i= num ; i!=0; i/=10){
            int last = i%10;
            sum+=last;
            count++;
        }
        avg = sum/count;
        System.out.println("the Average of digit of number : "+avg);
    }

    //Q.to check the sum of even digits and odd digits are same or not
    public static boolean toCheckSumOfEvenAndOdd(int num){
        int evenSum = 0, oddSum = 0;
        for(int i =num; i!=0 ; i/=10){
            int last = i%10;
            if(last%2==0){
                evenSum += last;
            }else{
                oddSum += last;
            }
        }
        if(evenSum == oddSum){
            return true;
        }
        return false;
    }

    //Q. find Spy number
    public static boolean spyNumber(int num){
        int sum = 0 ,  product = 1;
        for(int i = num; i!=0 ; i/=10){
            int last = i%10;
            sum += last;
            product *= last;
        }
        if(sum == product){
            return true;
        }
        return false;
    }
}