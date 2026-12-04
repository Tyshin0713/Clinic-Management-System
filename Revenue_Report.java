package Admin;

import java.io.*;
import java.util.*;
import javax.swing.*;

public class Revenue_Report extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Revenue_Report.class.getName());

    public Revenue_Report() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Exit_Button = new javax.swing.JButton();
        Annual_Revenue_Button = new javax.swing.JButton();
        Quarterly_Revenue_Button = new javax.swing.JButton();
        Daily_Revenue_Button = new javax.swing.JButton();
        Monthly_Revenue_Button = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Exit_Button.setText("Exit");
        Exit_Button.addActionListener(this::Exit_ButtonActionPerformed);

        Annual_Revenue_Button.setText("Annual Revenue");
        Annual_Revenue_Button.addActionListener(this::Annual_Revenue_ButtonActionPerformed);

        Quarterly_Revenue_Button.setText("Quarterly Revenue");
        Quarterly_Revenue_Button.addActionListener(this::Quarterly_Revenue_ButtonActionPerformed);

        Daily_Revenue_Button.setText("Daily Revenue");
        Daily_Revenue_Button.addActionListener(this::Daily_Revenue_ButtonActionPerformed);

        Monthly_Revenue_Button.setText("Monthly Revenue");
        Monthly_Revenue_Button.addActionListener(this::Monthly_Revenue_ButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Quarterly_Revenue_Button, javax.swing.GroupLayout.DEFAULT_SIZE, 737, Short.MAX_VALUE)
                    .addComponent(Monthly_Revenue_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Daily_Revenue_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Exit_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Annual_Revenue_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(116, Short.MAX_VALUE)
                .addComponent(Daily_Revenue_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Monthly_Revenue_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Quarterly_Revenue_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Annual_Revenue_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Exit_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(86, 86, 86))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Daily_Revenue_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Daily_Revenue_ButtonActionPerformed

    String targetDate = JOptionPane.showInputDialog(this,"Enter Date (dd/m/yyyy): ");
    
        if(targetDate==null||targetDate.isEmpty()){
            JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }

    double total = 0;
    double currentAmount = 0;

    try {
        File file = new File("Receipt.txt");
        Scanner reader = new Scanner(file);
    
        while (reader.hasNextLine()) {
            String line = reader.nextLine().trim();
        
            if (line.startsWith("Amount: RM")) {
                String cleanAmount = line.replaceAll("[^0-9.]", "");
            
                currentAmount = Double.parseDouble(cleanAmount);
        }
        
            if (line.startsWith("Date: ")) {
                String date = line.replace("Date: ", "").trim();
            
                if (date.equals(targetDate)) {
                    total += currentAmount;
                }
                currentAmount = 0; 
        }
    }
        reader.close();
    
        JOptionPane.showMessageDialog(this, "Daily Revenue RM " + total);
    
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error Reading File");
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Error parsing amount data");
}
    }//GEN-LAST:event_Daily_Revenue_ButtonActionPerformed

    private void Monthly_Revenue_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Monthly_Revenue_ButtonActionPerformed

        String targetMonth= JOptionPane.showInputDialog(this,"Enter Month & Year (m/yyyy)");
        
        if(targetMonth==null||targetMonth.isEmpty()){
            JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        double total=0;
        double currentAmount=0;
        
        try{
            File file=new File("Receipt.txt");
            Scanner reader= new Scanner(file);
            
            while(reader.hasNextLine()){
                String line=reader.nextLine().trim();
                
                if(line.startsWith("Amount: RM")){
                    String Amount=line.replaceAll("[^0-9.]", "");
                    currentAmount=Double.parseDouble(Amount);
                }
                if(line.startsWith("Date: ")){
                    String date=line.replace("Date: ","").trim();
                    
                    if(date.endsWith(targetMonth.trim())){
                        total+=currentAmount;
                        
                    }
                    currentAmount=0;
                }
            }
            reader.close();
            
            JOptionPane.showMessageDialog(this,"Monthly  Revenue for"+targetMonth+": RM"+total);
        }catch(IOException e){
            JOptionPane.showMessageDialog(this,"Error!");
        }catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this,"Error parsing amount data");
        }
    }//GEN-LAST:event_Monthly_Revenue_ButtonActionPerformed

    private void Quarterly_Revenue_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Quarterly_Revenue_ButtonActionPerformed

        String qInput= JOptionPane.showInputDialog(this,"Enter Quarter (1, 2, 3, or 4): ").trim();
        String yearInput= JOptionPane.showInputDialog(this,"Enter Year (yyyy): ").trim();
        
        if(qInput==null||yearInput.isEmpty()||qInput.isEmpty()||yearInput==null){
            JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        double total=0;
        double currentAmount=0;
        
        String m1="";
        String m2="";
        String m3="";
        
        if(qInput.equals("1")){
            m1="/1/"+yearInput;
            m2="/2/"+yearInput;
            m3="/3/"+yearInput;
        }else if(qInput.equals("2")){
            m1="/4/"+yearInput;
            m2="/5/"+yearInput;
            m3="/6/"+yearInput;
        }else if(qInput.equals("3")){
            m1="/7/"+yearInput;
            m2="/8/"+yearInput;
            m3="/9/"+yearInput;
        }else if(qInput.equals("4")){
            m1="/10/"+yearInput;
            m2="11/"+yearInput;
            m3="/12/"+yearInput;
        }else{
            JOptionPane.showMessageDialog(this,"Invalid Quarter Entered!");
            return;
        }
        
        try{
            File file=new File("Receipt.txt");
            Scanner reader=new Scanner(file);
            
            while(reader.hasNextLine()){
                String line=reader.nextLine().trim();
                
                if(line.startsWith("Amount: RM")){
                    String cleanAmount=line.replaceAll("[^0-9.]", "");
                    currentAmount=Double.parseDouble(cleanAmount);
                }
                if(line.startsWith("Date: ")){
                    String date=line.replace("Date: ","").trim();
                    
                    if (date.endsWith(m1)||date.endsWith(m2)||date.endsWith(m3)){
                        total+=currentAmount;
                    }
                    currentAmount=0;
                }
            }
            reader.close();
            
            JOptionPane.showMessageDialog(this, "Quarter " + qInput + " (" + yearInput + ") Revenue: RM " + total);
        }catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error Reading File");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error parsing amount data");
}
            
        
    }//GEN-LAST:event_Quarterly_Revenue_ButtonActionPerformed

    private void Annual_Revenue_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Annual_Revenue_ButtonActionPerformed
        String targetYear= JOptionPane.showInputDialog(this,"Enter Year (yyyy)");
        
        if(targetYear==null||targetYear.isEmpty()){
            JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        double total=0;
        double currentAmount=0;
        
        try{
            File file=new File("Receipt.txt");
            Scanner reader= new Scanner(file);
            
            while(reader.hasNextLine()){
                String line=reader.nextLine().trim();
                
                if(line.startsWith("Amount: RM")){
                    String Amount=line.replaceAll("[^0-9.]", "");
                    currentAmount=Double.parseDouble(Amount);
                }
                if(line.startsWith("Date: ")){
                    String date=line.replace("Date: ","").trim();
                    
                    if(date.endsWith(targetYear.trim())){
                        total+=currentAmount;
                        
                    }
                    currentAmount=0;
                }
            }
            reader.close();
            
            JOptionPane.showMessageDialog(this,"Anual Revenue for"+targetYear+": RM"+total);
        }catch(IOException e){
            JOptionPane.showMessageDialog(this,"Error!");
        }catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this,"Error parsing amount data");
        }
        
    }//GEN-LAST:event_Annual_Revenue_ButtonActionPerformed

    private void Exit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exit_ButtonActionPerformed

        Main_menu nextPage=new Main_menu();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Exit_ButtonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Revenue_Report().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Annual_Revenue_Button;
    private javax.swing.JButton Daily_Revenue_Button;
    private javax.swing.JButton Exit_Button;
    private javax.swing.JButton Monthly_Revenue_Button;
    private javax.swing.JButton Quarterly_Revenue_Button;
    // End of variables declaration//GEN-END:variables
}
