#include <stdio.h>

int main()
{
    int num1,num2;
   
    printf("Enter the number1: ");
    scanf("%d",&num1);
    printf("Enter the number2: ");
    scanf("%d",&num2);
    if(num1>num2){
        printf("Number1 is greater");
    }
    else if(num2>num1){
        printf("Number2 is greater");
    }
    else{
        printf("Both are equal");
    }
    return 0;
}
