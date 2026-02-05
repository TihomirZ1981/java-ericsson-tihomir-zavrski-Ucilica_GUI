
package app;

import model.*;
import javax.swing.*; 
import java.awt.*; 

public class AppSwing {
    private final Ucilica ucilica = new Ucilica();
    private final DefaultListModel<GeometrijskiLik> listModel = new DefaultListModel<>();
    private final JList<GeometrijskiLik> list = new JList<>(listModel);

    public static void main(String[] args){ SwingUtilities.invokeLater(() -> new AppSwing().initUI()); }

    private void initUI(){
        JFrame f=new JFrame("UČILICA – Geometrijski likovi");
        f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); f.setSize(720,480); f.setLocationRelativeTo(null);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll=new JScrollPane(list);
        JPanel control=new JPanel(new GridLayout(0,1,6,6)); control.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        // Krug
        JTextField tfR=new JTextField(); JButton btnKrug=new JButton("Dodaj krug"); btnKrug.addActionListener(e->{ try{ double r=parsePos(tfR.getText(),"radijus"); GeometrijskiLik k=new Krug(r); ucilica.dodaj(k); listModel.addElement(k);}catch(Exception ex){ showError(ex.getMessage()); }});
        // Pravokutnik
        JTextField tfA=new JTextField(); JTextField tfB=new JTextField(); JButton btnPravok=new JButton("Dodaj pravokutnik"); btnPravok.addActionListener(e->{ try{ double a=parsePos(tfA.getText(),"a"); double b=parsePos(tfB.getText(),"b"); GeometrijskiLik p=new Pravokutnik(a,b); ucilica.dodaj(p); listModel.addElement(p);}catch(Exception ex){ showError(ex.getMessage()); }});
        // Trokut
        JTextField tfTA=new JTextField(); JTextField tfTB=new JTextField(); JTextField tfTC=new JTextField(); JButton btnTrokut=new JButton("Dodaj trokut"); btnTrokut.addActionListener(e->{ try{ double a=parsePos(tfTA.getText(),"a"); double b=parsePos(tfTB.getText(),"b"); double c=parsePos(tfTC.getText(),"c"); GeometrijskiLik t=new Trokut(a,b,c); ucilica.dodaj(t); listModel.addElement(t);}catch(Exception ex){ showError(ex.getMessage()); }});
        JButton btnSort=new JButton("Sortiraj po površini"); btnSort.addActionListener(e->{ ucilica.sortirajPoPovrsini(); listModel.clear(); for(GeometrijskiLik g: ucilica.getLikovi()) listModel.addElement(g); });
        JButton btnDelete=new JButton("Obriši odabrani"); btnDelete.addActionListener(e->{ int idx=list.getSelectedIndex(); if(idx>=0){ if(ucilica.obrisiPoIndeksu(idx)) listModel.remove(idx);} else showError("Nije odabran nijedan lik."); });
        control.add(new JLabel("Krug – radijus r:")); control.add(tfR); control.add(btnKrug); control.add(new JSeparator());
        control.add(new JLabel("Pravokutnik – stranice a, b:")); control.add(tfA); control.add(tfB); control.add(btnPravok); control.add(new JSeparator());
        control.add(new JLabel("Trokut – stranice a, b, c:")); control.add(tfTA); control.add(tfTB); control.add(tfTC); control.add(btnTrokut); control.add(new JSeparator()); control.add(btnSort); control.add(btnDelete);
        f.setLayout(new BorderLayout(10,10)); f.add(scroll,BorderLayout.CENTER); f.add(control,BorderLayout.EAST); f.setVisible(true);
    }
    private static double parsePos(String s,String name){ try{ double v=Double.parseDouble(s.trim()); if(v<=0) throw new IllegalArgumentException("'"+name+"' mora biti > 0."); return v; }catch(Exception e){ throw new IllegalArgumentException("Neispravan unos za '"+name+"'."); } }
    private static void showError(String m){ JOptionPane.showMessageDialog(null,m,"Greška",JOptionPane.ERROR_MESSAGE);}    
}
