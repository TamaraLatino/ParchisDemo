/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view;

import javax.swing.JButton;
import javax.swing.JLabel;

/**
 *
 * @author tamar
 */
public class PanelControl extends javax.swing.JPanel {

    /**
     * Creates new form PanelControl
     */
    public PanelControl() {
        initComponents();
    }
    public JButton getBtnDado() {
        return btnDado;
    }

    public JButton getBtnReinicio() {
        return btnReinicio;
    }
    
    public void setNumeroDado(int valor)
    {
        lblNumeroDado.setText("Numero dado: " + valor);
    }
    
    public void setTextoTurno(String texto)
    {
        lblFichaTurno.setText("Ficha turno: " + texto);
    }

    public JLabel getTxtTiempo() {
        return txtTiempo;
    }

    public void setTxtTiempo(int valor) {
        txtTiempo.setText("Tiempo:" + valor);
    }

    public void setTxtPuntosJugador(int valor) {
//        this.txtPuntosJugador = txtPuntosJugador;
         txtPuntosJugador.setText("Tiempo:" + valor);
    }

    public void setTxtPuntosOponente( int valor) {
//        this.txtPuntosOponente = txtPuntosOponente;
          txtPuntosOponente.setText("Tiempo:" + valor);
    }

    public JLabel getTxtPuntosJugador() {
        return txtPuntosJugador;
    }

    public JLabel getTxtPuntosOponente() {
        return txtPuntosOponente;
    }
   
    
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnDado = new javax.swing.JButton();
        btnReinicio = new javax.swing.JButton();
        btnMenu = new javax.swing.JButton();
        lblFichaTurno = new javax.swing.JLabel();
        lblNumeroDado = new javax.swing.JLabel();
        txtTiempo = new javax.swing.JLabel();
        txtPuntosJugador = new javax.swing.JLabel();
        txtPuntosOponente = new javax.swing.JLabel();

        btnDado.setText("Dado");

        btnReinicio.setText("Reinicio");

        btnMenu.setText("Menu");

        lblFichaTurno.setText("Numero Dado");

        lblNumeroDado.setText("Ficha Turno ");

        txtTiempo.setText("Tiempo: ");

        txtPuntosJugador.setText("Puntos J:");
        txtPuntosJugador.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                txtPuntosJugadorAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });

        txtPuntosOponente.setText("Puntos o: ");
        txtPuntosOponente.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                txtPuntosOponenteAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(138, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblNumeroDado)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblFichaTurno)
                                    .addComponent(btnDado)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnReinicio)
                                .addGap(12, 12, 12)))
                        .addGap(174, 174, 174))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnMenu)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtPuntosOponente)
                            .addComponent(txtPuntosJugador))
                        .addGap(48, 48, 48))))
            .addGroup(layout.createSequentialGroup()
                .addGap(154, 154, 154)
                .addComponent(txtTiempo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(btnDado)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblFichaTurno)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNumeroDado)
                .addGap(18, 18, 18)
                .addComponent(btnReinicio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMenu)
                    .addComponent(txtPuntosJugador))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPuntosOponente)
                .addGap(19, 19, 19)
                .addComponent(txtTiempo)
                .addContainerGap(68, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtPuntosJugadorAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_txtPuntosJugadorAncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPuntosJugadorAncestorAdded

    private void txtPuntosOponenteAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_txtPuntosOponenteAncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPuntosOponenteAncestorAdded


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDado;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnReinicio;
    private javax.swing.JLabel lblFichaTurno;
    private javax.swing.JLabel lblNumeroDado;
    private javax.swing.JLabel txtPuntosJugador;
    private javax.swing.JLabel txtPuntosOponente;
    private javax.swing.JLabel txtTiempo;
    // End of variables declaration//GEN-END:variables
}
