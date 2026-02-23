
public class elegirBando extends javax.swing.JFrame {
    
    public boolean esJedi;
    public elegirBando() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        botonJedi = new javax.swing.JButton();
        botonSith = new javax.swing.JButton();
        titulo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("ELIGE TU BANDO");
        setBackground(new java.awt.Color(204, 204, 204));
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setName("eleccion"); // NOI18N
        setResizable(false);

        botonJedi.setBackground(java.awt.Color.lightGray);
        botonJedi.setFont(new java.awt.Font("Virtual DJ", 0, 18)); // NOI18N
        botonJedi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/republic.jpg"))); // NOI18N
        botonJedi.setText("JEDI");
        botonJedi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                botonJediMouseClicked(evt);
            }
        });

        botonSith.setBackground(java.awt.Color.lightGray);
        botonSith.setFont(new java.awt.Font("Virtual DJ", 0, 18)); // NOI18N
        botonSith.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/sith_order.jpg"))); // NOI18N
        botonSith.setText("SITH");
        botonSith.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                botonSithMouseClicked(evt);
            }
        });

        titulo.setFont(new java.awt.Font("Virtual DJ", 1, 36)); // NOI18N
        titulo.setText("ELIGE TU BANDO");
        titulo.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        titulo.setName(""); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(botonJedi)
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addComponent(botonSith)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(titulo)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(titulo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(botonJedi)
                    .addComponent(botonSith, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonJediMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_botonJediMouseClicked
        esJedi=true;
        this.dispose();
        /*BattlefieldExt b = new BattlefieldExt("build/classes/resources/battleground.in"); 
        Frame f = new Frame (b,isJedi);
        f.show(); 
        while(true){f.render();}*/
    }//GEN-LAST:event_botonJediMouseClicked

    private void botonSithMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_botonSithMouseClicked
        esJedi=false;
        this.dispose();
        /*BattlefieldExt b = new BattlefieldExt("build/classes/resources/battleground.in"); 
        Frame f = new Frame (b,isJedi);
        f.show(); 
        while(true){f.render();}*/
    }//GEN-LAST:event_botonSithMouseClicked


    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new elegirBando().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonJedi;
    private javax.swing.JButton botonSith;
    private javax.swing.JLabel titulo;
    // End of variables declaration//GEN-END:variables
}
