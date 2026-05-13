class SumLastDigit{
public static void main(String[] args){
int num = 532;
int sum = 0;

while(num>0)
{
int n = num%10;
sum += n ;
num = num/10;

}
System.out.print(sum  + " sum of last digit of the number given " );
}
}