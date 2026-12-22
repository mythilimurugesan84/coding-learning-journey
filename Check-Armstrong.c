#include <stdio.h>

int main()
{
    int num;
    scanf("%d",&num);
    int original=num;
    int sum=0;
    while(num!=0){
       int digit=num%10;
       int q=num/10;
       num=q;
        int cube=digit*digit*digit;
        sum=cube+sum;
    }
    if(sum==original){
        printf("Armstrong");
    }
    else{
        printf("Not an Armstrong");
    }

    return 0;
}
