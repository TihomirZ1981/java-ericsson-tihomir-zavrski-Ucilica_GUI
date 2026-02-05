
package app;

import model.GeometrijskiLik;
import java.util.*;

public class Ucilica {
    private final List<GeometrijskiLik> likovi = new ArrayList<>();
    public void dodaj(GeometrijskiLik lik){ Objects.requireNonNull(lik, "Lik ne smije biti null"); likovi.add(lik);}    
    public boolean obrisiPoIndeksu(int i){ if(i<0||i>=likovi.size()) return false; likovi.remove(i); return true; }
    public void ispisiSve(){ if(likovi.isEmpty()){ System.out.println("Nema dodanih likova."); return;} for(int i=0;i<likovi.size();i++){ System.out.printf("%d) %s%n", i, likovi.get(i)); } }
    public void sortirajPoPovrsini(){ likovi.sort(Comparator.comparingDouble(GeometrijskiLik::povrsina)); }
    public List<GeometrijskiLik> getLikovi(){ return Collections.unmodifiableList(likovi);}    
}
