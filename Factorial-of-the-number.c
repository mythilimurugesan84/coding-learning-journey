#include <stdio.h>

int main()
{
    int num;
    int factorial=1;

    printf("Enter the number:");
    scanf("%d",&num);
    if(num<0){
        printf("factorial is not defined");
    }
    else{
        while(num>1){
        
        factorial=num*factorial;
        num=num-1;
    }
    printf("Factorial of the number is %d",factorial);
    }
    return 0;
}
