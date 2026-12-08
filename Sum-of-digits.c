#include <stdio.h>

int main()
{
    int num;
   int sum=0;
    printf("Enter the number");
    scanf("%d",&num);
    while(num!=0){
        int digit=num%10;
        sum= sum+digit;
        int q=num/10;
        num=q;
       
    }
      
     printf("total= %d ",sum);
    return 0;
}
