#include <stdio.h>

int main()
{
    int num;
    printf("Enter num");
    scanf("%d",&num);
    printf("Multiplication tables: ");
    for(int i=1;i<=10;i++){
        int tables=i*num;
       
        printf("\n%d*%d=%d",i,num,tables);
    }

    return 0;
}
