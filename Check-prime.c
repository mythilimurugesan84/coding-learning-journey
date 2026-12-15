#include <stdio.h>
int main()
{
    int num;
    int count=0;
    printf("Enter the number:");
    scanf("%d",&num);
    if(num<=1){
        printf("Not prime");
    }
    else{
        for(int i=2;i<num;i++){
            if(num%i==0){
                count++;
            }
            
        }
        if(count==0){
            printf(" Prime");
        }
        else{
             printf("Not prime");
        }
    }
    return 0;
}
