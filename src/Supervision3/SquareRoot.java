package Supervision3;

public class SquareRoot {
    // a is the number beign square rooted
    // n is the number of times NR is applied
    public double FindNextTerm(double current,double a){
        double next = (current - (a/current))/2;
        return next;
    }

    public double EstimateSquareRoot(double a, double n){
        if (a<0) {throw new IllegalArgumentException();}
        else if (a==0) {return 0;}
        if (n<0) {throw new IllegalArgumentException();}
        else if (n==0) {return a;}
        double current = a;
        for (int i = 0; i < n; i++){
            current = FindNextTerm(current, a);
        }
        return current;
    }
}
