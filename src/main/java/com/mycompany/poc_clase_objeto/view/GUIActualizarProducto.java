package com.mycompany.poc_clase_objeto.view;

import com.mycompany.poc_clase_objeto.model.Producto;
import com.mycompany.poc_clase_objeto.service.ServicioProductos;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

public class GUIActualizarProducto extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GUIActualizarProducto.class.getName());
    private ServicioProductos servicioProductos = ServicioProductos.getInstance();
    private Producto productoEncontrado = null;

    public GUIActualizarProducto() {
        initComponents();
        setLocationRelativeTo(null);
        deshabilitarCampos();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnActualizar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        Id = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Idtxt = new javax.swing.JTextPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        Nombretxt = new javax.swing.JTextPane();
        jScrollPane3 = new javax.swing.JScrollPane();
        Lotetxt = new javax.swing.JTextPane();
        jScrollPane4 = new javax.swing.JScrollPane();
        FechadeVencimientotxt = new javax.swing.JTextPane();
        jScrollPane5 = new javax.swing.JScrollPane();
        PreciodeVentatxt = new javax.swing.JTextPane();
        Buscarbtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("ActualizarProducto");

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        btnSalir.setText("Salir");

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        Id.setText("ID:");

        jLabel1.setText("Nombre");

        jLabel2.setText("Lote");

        jLabel3.setText("Fecha de Vencimiento");

        jLabel4.setText("Precio de Venta");

        jScrollPane1.setViewportView(Idtxt);

        jScrollPane2.setViewportView(Nombretxt);

        jScrollPane3.setViewportView(Lotetxt);

        jScrollPane4.setViewportView(FechadeVencimientotxt);

        jScrollPane5.setViewportView(PreciodeVentatxt);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(Id, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(59, 59, 59)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Id)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 59, Short.MAX_VALUE))
        );

        Buscarbtn.setText("Buscar");
        Buscarbtn.addActionListener(this::BuscarbtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnSalir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Buscarbtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnActualizar))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizar)
                    .addComponent(btnSalir)
                    .addComponent(Buscarbtn))
                .addGap(19, 19, 19))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
       if(productoEncontrado == null){
            JOptionPane.showMessageDialog(this, "Debe buscar un producto primero", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            String nombre = Nombretxt.getText().trim();
            String lote = Lotetxt.getText().trim();
            String fechaTexto = FechadeVencimientotxt.getText().trim();
            String precioTexto = PreciodeVentatxt.getText().trim();
            
            if(nombre.isEmpty()){
                throw new Exception("El nombre no puede estar vacío");
            }
            
            if(lote.isEmpty()){
                throw new Exception("El lote no puede estar vacío");
            }
            
            if(fechaTexto.isEmpty()){
                throw new Exception("La fecha no puede estar vacía");
            }
            
            if(precioTexto.isEmpty()){
                throw new Exception("El precio no puede estar vacío");
            }
            
            double precio;
            try {
                precio = Double.parseDouble(precioTexto);
            } catch (NumberFormatException e) {
                throw new Exception("El precio debe ser un número válido");
            }
            
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            
            productoEncontrado.setNombre(nombre);
            productoEncontrado.setLote(lote);
            productoEncontrado.setFechaVencimiento(LocalDate.parse(fechaTexto, formato).atStartOfDay());
            productoEncontrado.setPrecio(precio);
            
            servicioProductos.actualizarProducto(productoEncontrado);
            
            JOptionPane.showMessageDialog(this, "Producto actualizado correctamente");
            
            productoEncontrado = null;
            limpiarCampos();
            deshabilitarCampos();
            
        } catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
    }

    private void BuscarbtnActionPerformed(java.awt.event.ActionEvent evt) {
        String idTexto = Idtxt.getText().trim();
        
        if(idTexto.isEmpty()){
            JOptionPane.showMessageDialog(this, "Ingrese un ID para buscar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int id = Integer.parseInt(idTexto);
            
            productoEncontrado = servicioProductos.getProducto(id);
            
            if(productoEncontrado == null){
                JOptionPane.showMessageDialog(this, "Producto no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
                limpiarCampos();
                deshabilitarCampos();
                return;
            }
            
            Nombretxt.setText(productoEncontrado.getNombre());
            Lotetxt.setText(productoEncontrado.getLote());
            
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            FechadeVencimientotxt.setText(productoEncontrado.getFechaVencimiento().format(formato));
            
            PreciodeVentatxt.setText(String.valueOf(productoEncontrado.getPrecio()));
            
            habilitarCampos();
            
            JOptionPane.showMessageDialog(this, "Producto encontrado. Puede modificar los campos y presionar Actualizar");
            
        } catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
        

    private void deshabilitarCampos() {
        Nombretxt.setEnabled(false);
        Lotetxt.setEnabled(false);
        FechadeVencimientotxt.setEnabled(false);
        PreciodeVentatxt.setEnabled(false);
        btnActualizar.setEnabled(false);
    }

    private void habilitarCampos() {
        Nombretxt.setEnabled(true);
        Lotetxt.setEnabled(true);
        FechadeVencimientotxt.setEnabled(true);
        PreciodeVentatxt.setEnabled(true);
        btnActualizar.setEnabled(true);
    }

    private void limpiarCampos() {
        Idtxt.setText("");
        Nombretxt.setText("");
        Lotetxt.setText("");
        FechadeVencimientotxt.setText("");
        PreciodeVentatxt.setText("");
    }

    public static void main(String args[]) {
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

        java.awt.EventQueue.invokeLater(() -> new GUIActualizarProducto().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Buscarbtn;
    private javax.swing.JTextPane FechadeVencimientotxt;
    private javax.swing.JLabel Id;
    private javax.swing.JTextPane Idtxt;
    private javax.swing.JTextPane Lotetxt;
    private javax.swing.JTextPane Nombretxt;
    private javax.swing.JTextPane PreciodeVentatxt;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    // End of variables declaration//GEN-END:variables
}
