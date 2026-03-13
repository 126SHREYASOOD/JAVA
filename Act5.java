class Act5{
         public static void main(String[] args){
                  int sum=0;
                  for (int i=1;i<=20;i++){
                      if (i%2==0){
                          sum=sum+i;
                      }
                   }
                  System.out.println(sum);
                  
                   int prod=1;
                   for(int i=20;i<=30;i++){
                         if (i%2!=0){
                             prod=prod*i;
                           }
                    }
                   System.out.println(prod);

}
}