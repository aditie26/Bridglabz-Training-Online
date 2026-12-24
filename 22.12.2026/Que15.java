public class Que15{
    public static void main(String[] args){
        int[] arr={153,240,370,1634};
        for(int i=0;i<arr.length;i++){
            int num=arr[i];
            int temp=num;
            int sum=0;
            while(temp>0){
                int digit=temp%10;
                sum=sum+(digit*digit*digit);
                temp=temp/10;
            }
            if(sum==num){
                System.out.println(num+" -> Special Match");
            }
            else{
                System.out.println(num+" -> Regular");
            }
        }
    }
}
