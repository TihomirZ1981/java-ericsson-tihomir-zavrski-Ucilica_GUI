
package model;

public class Pravokutnik extends GeometrijskiLik {
    private final double a,b;
    public Pravokutnik(double a,double b){
        if(a<=0||b<=0) throw new IllegalArgumentException("Stranice moraju biti > 0");
        this.a=a; this.b=b;
    }
    public double getA(){return a;} public double getB(){return b;}
    @Override public double povrsina(){return a*b;}
    @Override public String toString(){return "Pravokutnik (a="+a+", b="+b+") → površina: "+String.format("%.3f", povrsina());}
}
