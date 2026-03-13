class Act9{
         public static void main(String[] args){

                /**        int n=234567;
                           while (n>0){
                                 int digit=n%10;
                                 System.out.println(digit);
                                 n=n/10;
                      }
                           int n=2345;
                           int sum=0;
                           while (n>0){
                                  int digit=n%10;
                                  sum=sum+digit;
                                  n=n/10;
                           }
                           System.out.println(sum); **/

                           int n=2345;
                           int prod=1;
                           while (n>0){
                                  int digit=n%10;
                                  prod=prod*digit;
                                  n=n/10;
                           }
                           System.out.println(prod);
}
}