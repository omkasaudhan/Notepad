import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
      class Notepad{
        public static void main(String arg[]){
        Frame f = new Frame("Notepad");
        f.setSize(1000,400);
        f.setVisible(true);
        TextArea ta = new TextArea();
        f.add(ta);
        ta.setBackground(Color.white);
        ta.setForeground(Color.black);
        f.addWindowListener(new WindowAdapter(){
        public void windowClosing(WindowEvent e){
         f.dispose();              
                                            }});
        ta.setFont(new Font("Aerebic",1,24));
        Color c = new Color(0,255,0);
        MenuBar mb = new MenuBar();
        Menu mi = new Menu("File");
        Menu mii= new Menu("Edit");
        Menu miii= new Menu("Format");
        Menu miv = new Menu("View");
        Menu mv = new Menu("Help");
        MenuItem m1 = new MenuItem("New");
        MenuItem m2 = new MenuItem("Save");
        m2.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
        try{
         JFileChooser fc = new JFileChooser();
        fc.showSaveDialog(f);
        File file = fc.getSelectedFile();
        PrintWriter pw = new PrintWriter(new FileWriter(file));
        pw.println(ta.getText());
        pw.close();}
        catch(Exception ex){
         JOptionPane.showMessageDialog(f,ex.getMessage());
                          }  }});
        MenuItem m3 = new MenuItem("Open");
        MenuItem m4 = new MenuItem("Print");
        MenuItem m5 = new MenuItem("-");
        MenuItem m6 = new MenuItem("Exit");
        MenuItem m7 = new MenuItem("Undo");
        MenuItem m8 = new MenuItem("Cut");
        MenuItem m9 = new MenuItem("Copy");
        MenuItem m10 = new MenuItem("Paste");
        MenuItem m11 = new MenuItem("Find");
        MenuItem m12 = new MenuItem("Word Wrap");
        MenuItem m13 = new MenuItem("Font");
        MenuItem m14 = new MenuItem("Zoom");          
        MenuItem m15 = new MenuItem("View Help");
        MenuItem m16 = new MenuItem("About Notepad");
        f.setMenuBar(mb); 
        mb.add(mi);
        mb.add(mii); 
        mb.add(miii); 
        mb.add(miv);
        mb.add(mv);
        mi.add(m1);  
        mi.add(m2);  
        mi.add(m3);  
	mi.add(m4);  
	mi.add(m5);  
        mi.add(m6);  
	mii.add(m7);
        mii.add(m8);
        mii.add(m9);
	mii.add(m10);
	mii.add(m11);
	miii.add(m12);
        miii.add(m13);
        miv.add(m14);
        mv.add(m15);
        mv.add(m16);
      // Button b = new Button("CLICK");
      // ta.add(b,BorderLayout.SOUTH); 
               
}
      }
                     