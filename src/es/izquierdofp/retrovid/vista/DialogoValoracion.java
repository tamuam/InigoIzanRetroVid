/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.vista;

import es.izquierdofp.retrovid.modelo.Socio;
import es.izquierdofp.retrovid.modelo.Valoracion;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextArea;

/**
 *
 * @author Iñigo
 */
public class DialogoValoracion extends JDialog {


private JComboBox<Socio>  cmbSocio;
private JSlider sldPuntuacion;
private JTextArea txtComentario;
private JButton btnGuardar;
private JButton btnCancelar;

private Valoracion valoracion;
private boolean guardado = false;

public DialogoValoracion(Frame parent, Valoracion aEditar, List<Socio> socios){
    super(parent,true);
    initUI(socios); 
    setLocationRelativeTo(parent);
    if (aEditar !=null){
        this.valoracion= aEditar;
        setTitle("Editar valoracion");
        rellenarCampos();
    }else{
        this.valoracion = new Valoracion();
        setTitle("Añadir valoracion");
    }
}
private void initUI(List<Socio> socios){
    JPanel pCampos = new JPanel(new GridLayout(3, 2, 8, 8));
    pCampos.setBorder(BorderFactory.createEmptyBorder(14,16,8,16));
    
    cmbSocio = new JComboBox<>(socios.toArray(new Socio[0]));
    pCampos.add(new JLabel("Socio:"));
    pCampos.add(cmbSocio);
    
    sldPuntuacion = new JSlider(1,5,3);
    sldPuntuacion.setMajorTickSpacing(1);
    sldPuntuacion.setPaintTicks(true);
    sldPuntuacion.setPaintLabels(true);
    sldPuntuacion.setSnapToTicks(true);
    pCampos.add(new JLabel("Puntuacion:"));
    pCampos.add(sldPuntuacion);
    
    txtComentario=new JTextArea(3, 20);
    
    txtComentario.setLineWrap(true);
    txtComentario.setWrapStyleWord(true);
    txtComentario.setLineWrap(true);
    pCampos.add(new JLabel("Comentario: "));
    pCampos.add(new JScrollPane(txtComentario));
    
    btnGuardar = new JButton("Guardar");
    btnCancelar = new JButton("Cancelar");
    JPanel pBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    pBotones.add(btnCancelar);
    pBotones.add(btnGuardar);
    
    btnGuardar.addActionListener(e-> guardar());
    btnCancelar.addActionListener(e -> dispose());
    
    add(pCampos,BorderLayout.CENTER);
    add(pBotones,BorderLayout.SOUTH);
    
    pack();
    
    
}
private void guardar(){
    Socio socio = (Socio) cmbSocio.getSelectedItem();
    if (socio==null) {
        JOptionPane.showMessageDialog(this, "Elige un socio","error",JOptionPane.ERROR_MESSAGE);
        return;
    }
    String comentario=txtComentario.getText().trim();
    if (comentario.isEmpty()) {
        JOptionPane.showMessageDialog(this, "El comentario no puede estar vacío","Error",JOptionPane.ERROR_MESSAGE);
        txtComentario.requestFocus();
        return;
                
    }
    valoracion.setSocioId(socio.getId());
    valoracion.setPuntuacion(sldPuntuacion.getValue());
    valoracion.setComentario(comentario);
    if (valoracion.getFecha()== null) {
        valoracion.setFecha(LocalDate.now().toString());
    }
    guardado= true;
    dispose();
}

private void rellenarCampos(){
    for (int i = 0; i < cmbSocio.getItemCount(); i++) {
        if (cmbSocio.getItemAt(i).getId()==valoracion.getSocioId()) {
            cmbSocio.setSelectedIndex(i);
            break;
        }
    }cmbSocio.setEnabled(false);
    sldPuntuacion.setValue(valoracion.getPuntuacion());
    txtComentario.setText(valoracion.getComentario());
}
public boolean isGuardado(){
    return guardado;
}
public Valoracion getValoracion(){
    return valoracion;
}
}
