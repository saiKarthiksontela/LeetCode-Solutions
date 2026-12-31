class Solution {
    public double myPow(double x, int n) {
          
          long pow = n;

          if(pow < 0){
            return 1.0/func(x, -pow);
          }
          else

            return func(x, pow);
    }

    public double func(double x, long n){

        if(n == 0)
            return 1;

        if(n % 2 == 0)
            return func(x*x, n/2);

        else
            return x * func(x, n-1);
        
    }
}