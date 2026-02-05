
package model;

public abstract class GeometrijskiLik {
    public abstract double povrsina();
    @Override public String toString(){
        return getClass().getSimpleName()+" → površina: "+String.format("%.3f", povrsina());
    }
}
