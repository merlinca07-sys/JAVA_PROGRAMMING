import java.util.scanner;
class HighFrequency{
public static void main(string[]args)
{
int a = 12322, max=1,ans=-1;
int num[]=new int[10];
while(a>0){
   int r=a%10;
   num[r]++;
if(num[r]>max){
   max=num[r];
   ans=r;
}
a/=10;
}
if(ans!=-1)
{
system.out.println("number:"+ans+"freq"+max);
}
else{
system.out.println("number:"+ans+"freq"+max);
}
}
