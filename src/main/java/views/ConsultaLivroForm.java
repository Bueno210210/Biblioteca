package views;

import controllers.LivroController;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import models.Livro;

/**
 *
 * @author pedro
 */
public class ConsultaLivroForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ConsultaLivroForm.class.getName());
    private int idLivro = 0;
    private ArrayList<Livro> livro;
    private LivroController controller;
    private ConsultaLivroForm telaConsulta;

    public ConsultaLivroForm(){
        initComponents();
        controller = new LivroController();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table_Livros = new javax.swing.JTable();
        btn_consulta = new javax.swing.JButton();
        btn_gerenciar = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Palatino Linotype", 0, 24)); // NOI18N
        jLabel1.setText("CONSULTA LIVROS");

        table_Livros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Título", "Autor", "Lançamento", "Páginas"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_Livros.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                table_LivrosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table_Livros);

        btn_consulta.setText("Consultar");
        btn_consulta.addActionListener(this::btn_consultaActionPerformed);

        btn_gerenciar.setText("Gerenciar");
        btn_gerenciar.addActionListener(this::btn_gerenciarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(128, 128, 128)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(238, 238, 238))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btn_gerenciar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btn_consulta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 495, Short.MAX_VALUE))
                        .addGap(100, 100, 100))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_consulta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_gerenciar)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_consultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_consultaActionPerformed
        try {
            this.livro = controller.buscarLivro();
        } 
        catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage());
        Logger.getLogger(ConsultaLivroForm.class.getName()).log(Level.SEVERE, null, ex);
        return;
        }
        
        DefaultTableModel model = (DefaultTableModel) table_Livros.getModel();
        model.setRowCount(0);
        
        if (this.livro != null) {
        for (Livro liv : this.livro) {
            
            model.addRow(new Object[]{
                liv.getId(),
                liv.getTitulo(),
                liv.getAutor(),
                liv.getLancamento(),
            });}
        }
    }//GEN-LAST:event_btn_consultaActionPerformed

    private void btn_gerenciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_gerenciarActionPerformed
    if (idLivro != 0 || this.livro != null) {
        for (Livro liv : this.livro) {
            if (liv.getId() == idLivro) {
                GerenciarLivrosForm gcf = new GerenciarLivrosForm(liv);
                gcf.setVisible(true);
                gcf.setLocationRelativeTo(null);
                this.setVisible(false);
                break;
            }
        }
    }
    }//GEN-LAST:event_btn_gerenciarActionPerformed

    private void table_LivrosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_LivrosMouseClicked
        int linha = table_Livros.getSelectedRow();
        if(linha != -1)
        {
            idLivro = (int)table_Livros.getValueAt(linha, 0);
        }
    }//GEN-LAST:event_table_LivrosMouseClicked

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        HomeForm hf = new HomeForm();
        hf.setVisible(true);
        hf.setLocationRelativeTo(null);
    }//GEN-LAST:event_formWindowClosed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ConsultaLivroForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_consulta;
    private javax.swing.JToggleButton btn_gerenciar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable table_Livros;
    // End of variables declaration//GEN-END:variables
}
