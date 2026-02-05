
package model;

public class Krug extends GeometrijskiLik {
    private final double r;
    public Krug(double r){
        if(r<=0) throw new IllegalArgumentException("Radijus mora biti > 0");
        this.r=r;
    }
    public double getR(){return r;}
    @Override public double povrsina(){return Math.PI*r*r;}
    @Override public String toString(){return "Krug (r="+r+") → površina: "+String.format("%.3f", povrsina());}
}
