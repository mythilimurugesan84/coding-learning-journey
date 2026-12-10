int main()
{
   int num;
   int reverse=0;
   printf("Enter the number:");
   scanf("%d",&num);
   int original=num;
   while(num!=0){
       int digit=num%10;
       reverse=reverse*10+digit;
       int q=num/10;
       num=q;
   }
   if(reverse==original){
       printf("The number is a palindrome number");
   }
   else{
       printf("The number is a not palindrome number");
   }
    return 0;
}
