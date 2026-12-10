#include <stdio.h>

int main()
{
    int num;
    int reverse=0;
    printf("Enter the number: ");
    scanf("%d",&num);
    while(num!=0){
        int digit=num%10;
        reverse=reverse*10+digit;
        int q=num/10;
        num=q;
    }
    printf("Reverse of the number: %d",reverse);

    return 0;
}
