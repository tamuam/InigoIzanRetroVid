/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.retrovid.vista;

import es.izquierdofp.retrovid.modelo.Formato;
import es.izquierdofp.retrovid.modelo.Genero;
import es.izquierdofp.retrovid.modelo.Pelicula;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Image;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author Iñigo
 */
public class DialogoPelicula extends JDialog {

    private JTextField txtTitulo;
    private JTextField txtDirector;
    private JSpinner spnAnio;
    private JComboBox<Formato> cmbFormato;
    private JComboBox<Genero> cmbGenero;
    private JSpinner spnCopias;
    private JLabel lblCaratula;
    private String rutaCaratula;
    private JButton btnGuardar;
    private JButton btnCancelar;

    private Pelicula pelicula;
    private boolean guardado = false;

    public DialogoPelicula(Frame parent, Pelicula aEditar, List<Formato> formatos, List<Genero> generos) {
        super(parent, true);
        initUI(formatos, generos);
        setLocationRelativeTo(parent);
        if (aEditar != null) {
            this.pelicula = aEditar;
            setTitle("Editar pelicula");
            rellenarCampos();

        } else {
            this.pelicula = new Pelicula();
            setTitle("Nueva pelicula");
        }
    }

    private void initUI(List<Formato> formatos, List<Genero> generos) {
        JPanel pCampos = new JPanel(new GridLayout(7, 2, 8, 8));
        pCampos.setBorder(BorderFactory.createEmptyBorder(14, 16, 8, 8));

        txtTitulo = new JTextField(22);
        pCampos.add(new JLabel("Título:"));
        pCampos.add(txtTitulo);

        txtDirector = new JTextField(22);
        pCampos.add(new JLabel("Director:"));
        pCampos.add(txtDirector);

        spnAnio = new JSpinner(new SpinnerNumberModel(1990, 1950, 2010, 1));
        spnAnio.setEditor(new JSpinner.NumberEditor(spnAnio, "#"));
        pCampos.add(new JLabel("Año: "));
        pCampos.add(spnAnio);

        cmbFormato = new JComboBox<>(formatos.toArray(new Formato[0]));
        pCampos.add(new JLabel("Formato:"));
        pCampos.add(cmbFormato);

        cmbGenero = new JComboBox<>(generos.toArray(new Genero[0]));
        pCampos.add(new JLabel("Genero:"));
        pCampos.add(cmbGenero);

        spnCopias = new JSpinner(new SpinnerNumberModel(1, 0, 99, 1));
        pCampos.add(new JLabel("Copias:"));
        pCampos.add(spnCopias);

        JButton btnCaratula = new JButton("Elegir carátula...");
        btnCaratula.addActionListener(e -> elegirCaratula());
        pCampos.add(new JLabel("Caratula:"));
        pCampos.add(btnCaratula);

        lblCaratula = new JLabel("Sin caratula", JLabel.CENTER);
        lblCaratula.setPreferredSize(new Dimension(110, 150));
        lblCaratula.setBorder(BorderFactory.createEmptyBorder(14, 8, 8, 16));

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        JPanel pBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pBotones.add(btnCancelar);
        pBotones.add(btnGuardar);

        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());

        add(pCampos, BorderLayout.CENTER);
        add(lblCaratula, BorderLayout.EAST);
        add(pBotones, BorderLayout.SOUTH);
        pack();
    }

    private void elegirCaratula() {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("elegir carátula:");
        fc.setFileFilter(new FileNameExtensionFilter("Imagenes(jpg,png,gif)", "jpg", "jpeg", "png", "gif"));
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            rutaCaratula = fc.getSelectedFile().getAbsolutePath();
            mostrarCaratula(rutaCaratula);
        }
    }

    private void mostrarCaratula(String ruta) {
        if (ruta == null || ruta.isEmpty()) {
            lblCaratula.setIcon(null);
            lblCaratula.setText("sin caratula");
            return;
        }
        ImageIcon original = new ImageIcon(ruta);
        Image escalada = original.getImage().getScaledInstance(100, 140, Image.SCALE_SMOOTH);
        lblCaratula.setIcon(new ImageIcon(escalada));
        lblCaratula.setText(null);
    }

    private void guardar() {
        String titulo = txtTitulo.getText().trim();
        if (titulo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El título no puede estar vacío", "Error", JOptionPane.ERROR_MESSAGE);
            txtTitulo.requestFocus();
            return;
        }
        String director = txtDirector.getText().trim();
        if (director.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El director no puede estar vacío", "Error", JOptionPane.ERROR_MESSAGE);
            txtDirector.requestFocus();
            return;
        }
        Formato formato = (Formato) cmbFormato.getSelectedItem();
        Genero genero = (Genero) cmbGenero.getSelectedItem();
        if (formato == null || genero == null) {
            JOptionPane.showMessageDialog(this, "Elige un formato y un género.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        pelicula.setTitulo(titulo);
        pelicula.setDirector(director);
        pelicula.setAnio((Integer) spnAnio.getValue());
        pelicula.setFormatoId(formato.getId());
        pelicula.setGeneroId(genero.getId());
        pelicula.setCopias((Integer) spnCopias.getValue());
        pelicula.setCaratula(rutaCaratula);

        guardado = true;
        dispose();
    }

    private void rellenarCampos() {
        txtTitulo.setText(pelicula.getTitulo());
        txtDirector.setText(pelicula.getDirector());
        spnAnio.setValue(pelicula.getAnio());
        spnCopias.setValue(pelicula.getCopias());

        for (int i = 0; i < cmbFormato.getItemCount(); i++) {
            if (cmbFormato.getItemAt(i).getId() == pelicula.getFormatoId()) {
                cmbFormato.setSelectedIndex(i);
                break;
            }
        }
        for (int i = 0; i < cmbGenero.getItemCount(); i++) {
            if (cmbGenero.getItemAt(i).getId() == pelicula.getGeneroId()) {
                cmbGenero.setSelectedIndex(i);
                break;
            }
        }
        rutaCaratula = pelicula.getCaratula();
        mostrarCaratula(rutaCaratula);
    }

    public boolean isGuardado() {
        return guardado;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

}
