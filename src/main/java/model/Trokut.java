
package model;

public class Trokut extends GeometrijskiLik {
    private final double a,b,c;
    public Trokut(double a,double b,double c){
        if(a<=0||b<=0||c<=0) throw new IllegalArgumentException("Sve stranice moraju biti > 0");
        if(!(a+b>c && a+c>b && b+c>a)) throw new IllegalArgumentException("Neispravan trokut: krši trokutnu nejednakost");
        this.a=a; this.b=b; this.c=c;
    }
    public double getA(){return a;} public double getB(){return b;} public double getC(){return c;}
    @Override public double povrsina(){double s=(a+b+c)/2.0; return Math.sqrt(s*(s-a)*(s-b)*(s-c));}
    @Override public String toString(){return "Trokut (a="+a+", b="+b+", c="+c+") → površina: "+String.format("%.3f", povrsina());}
}
