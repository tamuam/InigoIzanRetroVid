/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package es.izquierdofp.retrovid.vista;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import es.izquierdofp.retrovid.datos.SocioDAO;
import es.izquierdofp.retrovid.datos.FormatoDAO;
import es.izquierdofp.retrovid.datos.GeneroDAO;
import es.izquierdofp.retrovid.datos.PeliculaDAO;
import es.izquierdofp.retrovid.modelo.Formato;
import es.izquierdofp.retrovid.modelo.Genero;
import java.util.HashMap;
import java.util.Map;
import es.izquierdofp.retrovid.datos.ValoracionDAO;
import es.izquierdofp.retrovid.modelo.Socio;
import es.izquierdofp.retrovid.datos.AlquilerDAO;
import es.izquierdofp.retrovid.datos.EstadisticasDAO;
import es.izquierdofp.retrovid.modelo.Alquiler;
import es.izquierdofp.retrovid.modelo.Pelicula;
import es.izquierdofp.retrovid.modelo.Valoracion;
import java.io.File;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.regex.Pattern;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author 2DAM
 */
public class VentanaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());
    private final SocioDAO socioDAO = new SocioDAO();
    private SociosTableModel modeloSocios;
    private final PeliculaDAO peliculaDAO = new PeliculaDAO();
    private final FormatoDAO formatoDAO = new FormatoDAO();
    private final GeneroDAO generoDAO = new GeneroDAO();
    private PeliculasTableModel modeloPeliculas;
    private TableRowSorter<SociosTableModel> sorterSocios;
    private TableRowSorter<PeliculasTableModel> sorterPeliculas;
    private final ValoracionDAO valoracionDAO = new ValoracionDAO();
    private ValoracionesTableModel modeloValoraciones;
    private AlquilerDAO alquilerDAO = new AlquilerDAO();
    private AlquileresTableModel modeloAlquileres;
    private final EstadisticasDAO estadisticasDAO = new EstadisticasDAO();
    
    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal() {
        initComponents();
        configurarTablas(); 
        configurarPopUp();
        conectarBuscador(txtBuscarSocios, sorterSocios, 0, 1);
        conectarBuscador(txtBuscarPeliculas, sorterPeliculas, 0, 1);
                configurarMaestroDetalle();
          cargarDatos(); 
          setSize(1000,700);
          setLocationRelativeTo(null);
          splitPeliculas.setResizeWeight(0.55);
          SwingUtilities.invokeLater(()->splitPeliculas.setDividerLocation(0.55));
          
    }

    private void configurarTablas(){
        modeloSocios = new SociosTableModel(new java.util.ArrayList<>());
        tablaSocios.setModel(modeloSocios);
       sorterSocios = new TableRowSorter<>(modeloSocios);
       tablaSocios.setRowSorter(sorterSocios);
        modeloPeliculas=new PeliculasTableModel(new java.util.ArrayList<>() );
        tablaPeliculas.setModel(modeloPeliculas);
        sorterPeliculas = new TableRowSorter<>(modeloPeliculas);
        tablaPeliculas.setRowSorter(sorterPeliculas);
        modeloValoraciones = new ValoracionesTableModel(new java.util.ArrayList<>());
        tablaValoraciones.setModel(modeloValoraciones);
        modeloAlquileres = new AlquileresTableModel(new java.util.ArrayList<>());
        tablaAlquileres.setModel(modeloAlquileres);
        tablaAlquileres.setAutoCreateRowSorter(true);
        AlquilerColorRenderer r = new AlquilerColorRenderer();
        for (int i = 0; i < tablaAlquileres.getColumnCount(); i++) {
            tablaAlquileres.getColumnModel().getColumn(i).setCellRenderer(r);
        }
          PeliculaColorRenderer p = new PeliculaColorRenderer();
        for (int i = 0; i < tablaPeliculas.getColumnCount(); i++) {
            tablaPeliculas.getColumnModel().getColumn(i).setCellRenderer(p);
        }
        
    }
    private void configurarPopUp(){
        JTable[]tablas ={tablaSocios,tablaPeliculas,tablaAlquileres};
        for(JTable t: tablas){
            t.setComponentPopupMenu(popupTabla);
            t.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mousePressed(java.awt.event.MouseEvent e){
                    int fila = t.rowAtPoint(e.getPoint());
                    if (fila>=0) {
                        t.setRowSelectionInterval(fila, fila);
                    }
                }
            });
        }
    }
    private void configurarMaestroDetalle(){
        tablaPeliculas.getSelectionModel().addListSelectionListener(e->{
            if (!e.getValueIsAdjusting()) {
                cargarDetalle();
            }
        });
    }
    
    
    private void cargarDatos(){
        modeloSocios.setSocios(socioDAO.listar());
        Map<Integer,String>mapaFormatos = new HashMap<>();
        for (Formato f : formatoDAO.listar()) {
            mapaFormatos.put(f.getId(),f.getNombre());
        }
        Map<Integer,String>mapaGeneros = new HashMap<>();
        for(Genero g: generoDAO.listar()){
            mapaGeneros.put(g.getId(),g.getNombre());
            
        }
        modeloPeliculas.setCatalogos(mapaFormatos, mapaGeneros);
        modeloPeliculas.setPeliculas(peliculaDAO.listar());
        Map<Integer,String>mapaSocios = new HashMap<>();
        for(Socio s: socioDAO.listar()){
            mapaSocios.put(s.getId(), s.getNombre());
        }
        modeloValoraciones.setSocios(mapaSocios);
          Map<Integer,String>mapaPeliculas = new HashMap<>();
          for(Pelicula p: peliculaDAO.listar()){
              mapaPeliculas.put(p.getId(), p.getTitulo());
          }
         modeloAlquileres.setNombres(mapaSocios, mapaPeliculas);
         modeloAlquileres.setAlquileres(alquilerDAO.listar());
         actualizarEstadisticas();
            cargarDetalle();

        
    }
    private void conectarBuscador(JTextField campo,TableRowSorter<?> sorter,int col1,int col2){
        campo.getDocument().addDocumentListener(new DocumentListener(){
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrar();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                  filtrar();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                  filtrar();
            }
            private void filtrar(){
                String texto = campo.getText().trim();
                if (texto.isEmpty()) {
                    sorter.setRowFilter(null);
                }else{
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)"+Pattern.quote( texto),col1,col2));
                }
            }
            
            
            
            
        });
    }
    private void actualizarEstadisticas(){
        int total = alquilerDAO.contar();
        int activos = estadisticasDAO.alquileresActivos();
        int retrasados = estadisticasDAO.retrasados(LocalDate.now().toString());
        lblTotal.setText("Alquileres: " + total );
        lblActivos.setText(" | Activos: " + activos);
        lblRetrasados.setText(" | Retrasados: " + retrasados);
   }
    private void cargarDetalle(){
        int filaVista = tablaPeliculas.getSelectedRow();
        if (filaVista<0) {
            modeloValoraciones.setValoraciones(new java.util.ArrayList<>());
            barMedia.setValue(0);
            barMedia.setString("selecciona pelicula:");
            return;
        }
        int fila=tablaPeliculas.convertRowIndexToModel(filaVista);
        Pelicula p = modeloPeliculas.getPelicula(fila);
        modeloValoraciones.setValoraciones(valoracionDAO.listarPorPelicula(p.getId()));
        double media = valoracionDAO.media(p.getId());
        barMedia.setValue((int) Math.round(media * 10));
        barMedia.setString(media == 0 ? "Sin valoraciones" : String.format("%.1f ★", media));
    }
    private void cambiarTema(boolean oscuro){
        try {
            if (oscuro) {
                UIManager.setLookAndFeel(new FlatDarkLaf());
            }else{
                 UIManager.setLookAndFeel(new FlatLightLaf());
            }
            SwingUtilities.updateComponentTreeUI(this);
            SwingUtilities.updateComponentTreeUI(popupTabla);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "no se pudo cambiar el tema: "+ e.getMessage());
        }
    }
    private JTable tablaActiva(){
        return switch(pestanas.getSelectedIndex()){
            case 0-> tablaSocios;
            case 1-> tablaPeliculas;
            default -> tablaAlquileres;
        };}
     private void eliminarSeleccionado(){
         JTable tabla = tablaActiva();
         int filaVista = tabla.getSelectedRow();
         if (filaVista<0) {
             JOptionPane.showMessageDialog(this, "selecciona una fila antes");
             return;
         }
         int fila = tabla.convertRowIndexToModel(filaVista);
         int r= JOptionPane.showConfirmDialog(this, "Seguro que quiere eliinar","confirmar eliminacion",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
         if (r !=JOptionPane.YES_OPTION) {
             return;
         }
         boolean ok=switch(pestanas.getSelectedIndex()){
             case 0->socioDAO.eliminar(modeloSocios.getSocio(fila).getId());
                  case 1->peliculaDAO.eliminar(modeloPeliculas.getPelicula(fila).getId());
             default-> alquilerDAO.eliminar(modeloAlquileres.getAlquiler(fila).getId());
                      
                 
         };
         if (!ok) {
             JOptionPane.showMessageDialog(this, "No se pudo eliminar.", "error",JOptionPane.ERROR_MESSAGE);
         }
         cargarDatos();
     }
     private void nuevoRegistro(){
         switch (pestanas.getSelectedIndex()) {
             case 1->nuevaPelicula();
                 
                 
             default -> JOptionPane.showMessageDialog(this, "Todavía no disponible en esta pestaña. " );
                     
               
         }
     }
     private void editarSeleccionado(){
         switch(pestanas.getSelectedIndex()){
             case 1 ->editarSeleccionado();
             default ->   JOptionPane.showMessageDialog(this, "Todavia no disponible en esta pestaña");
         }
     }
     private void nuevaPelicula(){
         DialogoPelicula dlg = new DialogoPelicula(this, null, formatoDAO.listar(), generoDAO.listar());
         dlg.setVisible(true);
         if (dlg.isGuardado()) {
             if (peliculaDAO.insertar(dlg.getPelicula())==-1) {
                 JOptionPane.showMessageDialog(this, "No se pudo guardar la película","error",JOptionPane.ERROR_MESSAGE);
             }
             cargarDatos();
         }
     }
     private void registrarDevolucion(){
         if (pestanas.getSelectedIndex()!=2) {
             JOptionPane.showMessageDialog(this, "Las devoluciones se registran en la pestaña Alquileres");
             return;
         }
         int filaVista =  tablaAlquileres.getSelectedRow();
         if (filaVista<0) {
             JOptionPane.showMessageDialog(this, "Seleccione antes un alquiler");
             return;
         }
         Alquiler a = modeloAlquileres.getAlquiler(tablaAlquileres.convertRowIndexToModel(filaVista));
         if (a.getFechaDevolucion()!=null) {
             JOptionPane.showMessageDialog(this, "Este alquiler ya ha sido devuelto");
             return;
         }
         LocalDate hoy = LocalDate.now(); 
         LocalDate previsto = LocalDate.parse(a.getFechaPrevista());
         long diasRetraso =Math.max(0, ChronoUnit.DAYS.between(previsto, hoy));
         Socio socio = socioDAO.obtener(a.getSocioId());
         double recargo = diasRetraso*0.50;
         if (socio.isVip()) {
            recargo= recargo/2;
         }
         if (!alquilerDAO.devolver(a.getId(), hoy.toString())) {
             JOptionPane.showMessageDialog(this, "No se pudo registar devolucion","error",JOptionPane.ERROR_MESSAGE);
             return;
         }
         
         String titulo = peliculaDAO.obtener(a.getPeliculaId()).getTitulo();
         String ticket = "====   RETROVID ·   TICKET DE DEVOLUCIÓN    ====\n"
                 +"Socio:           " + socio.getNombre()+(socio.isVip() ? " (VIP )" : "")+ "\n"
                 +"Película:        " + titulo + "\n" 
                 +"Fecha Alquiler:  " + a.getFechaAlquiler() + "\n"
                 +"Fecha Prevista:  " + a.getFechaPrevista() + "\n"
                 +"Fecha Devolución " + hoy + "\n"
                 +"Día de retraso   " + diasRetraso + "\n" 
                 +"Recargo          " + String.format("%.2f €", recargo)+ "\n"
                 +"==================================================";
         
         cargarDatos();
         
         Object[] opciones = {
             "Guardar .txt","Cerrar"
         };
         int r = JOptionPane.showOptionDialog(this, ticket, "Ticket devolcuión", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[1]);
         if (r==0) {
             guardarTickect(ticket);
         }
         
         
     }
     private void guardarTickect(String ticket){
         JFileChooser fc = new JFileChooser();
         fc.setDialogTitle("Guardar ticket");
         fc.setFileFilter(new FileNameExtensionFilter("archivos de texto (*.txt)","txt"));
         if (fc.showSaveDialog(this)!=JFileChooser.APPROVE_OPTION) {
             return;
         }
         File archivo = fc.getSelectedFile();
         if (!archivo.getName().toLowerCase().endsWith(".txt")) {
             archivo= new File(archivo.getParentFile(),archivo.getName()+".txt");
         }
         try (PrintWriter pw = new PrintWriter(archivo,StandardCharsets.UTF_8)){
             pw.print(ticket);
             JOptionPane.showMessageDialog(this, "Ticket guardado en " + archivo.getName());
         } catch (Exception e) {
             JOptionPane.showMessageDialog(this, "Error al guardar"+ e.getMessage(),"error",JOptionPane.ERROR_MESSAGE);
         }
     }
     private void exportarCSV(){
         JTable tabla = tablaActiva();
         JFileChooser fc = new JFileChooser();
         fc.setDialogTitle("Exportar a CSV");
         fc.setFileFilter(new FileNameExtensionFilter("Archivos CSV (*.csv)","csv"));
         if (fc.showSaveDialog(this)!=JFileChooser.APPROVE_OPTION) {
             return;
         }
         File archivo = fc.getSelectedFile();
         if (!archivo.getName().toLowerCase().endsWith(".csv")) {
             archivo = new File(archivo.getParentFile(), archivo.getName() + ".csv");
         }
         try (PrintWriter pw = new PrintWriter(archivo,StandardCharsets.UTF_8)){
             for (int i = 0; i < tabla.getColumnCount(); i++) {
                 if (i>0)pw.print(";");
                 pw.print(tabla.getColumnName(i));
             }
             pw.println();
             for (int i = 0; i < tabla.getRowCount(); i++) {
                 for (int j = 0; j < tabla.getColumnCount(); j++) {
                     if(j>0)pw.print(";");
                     Object valor = tabla.getValueAt(i, j);
                     pw.print(valor== null ? "": valor.toString().replace(";", ","));
                 }
                 
                 pw.println();
             }
             JOptionPane.showMessageDialog(this, "Exportado en " + archivo.getName());
         } catch (Exception e) {
              JOptionPane.showMessageDialog(this, "Error al exportar: " + e.getMessage(),
                     "Error", JOptionPane.ERROR_MESSAGE);
         }
         
     }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        popupTabla = new javax.swing.JPopupMenu();
        popNuevo = new javax.swing.JMenuItem();
        popEditar = new javax.swing.JMenuItem();
        jSeparator3 = new javax.swing.JPopupMenu.Separator();
        popEliminar = new javax.swing.JMenuItem();
        popDevolver = new javax.swing.JMenuItem();
        pestanas = new javax.swing.JTabbedPane();
        panelSocios = new javax.swing.JPanel();
        panelBuscarSocios = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtBuscarSocios = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaSocios = new javax.swing.JTable();
        panelPeliculas = new javax.swing.JPanel();
        panelBuscarPeliculas = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtBuscarPeliculas = new javax.swing.JTextField();
        splitPeliculas = new javax.swing.JSplitPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaPeliculas = new javax.swing.JTable();
        panelDetalle = new javax.swing.JPanel();
        barMedia = new javax.swing.JProgressBar();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaValoraciones = new javax.swing.JTable();
        panelBotonesValoracion = new javax.swing.JPanel();
        btnAnadirValoracion = new javax.swing.JButton();
        btnEditarValoracion = new javax.swing.JButton();
        btnQuitarValoracion = new javax.swing.JButton();
        panelAlquileres = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tablaAlquileres = new javax.swing.JTable();
        panelEstadisticas = new javax.swing.JPanel();
        lblTotal = new javax.swing.JLabel();
        lblActivos = new javax.swing.JLabel();
        lblRetrasados = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        mnArchivo = new javax.swing.JMenu();
        mniExportar = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        mniSalir = new javax.swing.JMenuItem();
        mnEdicion = new javax.swing.JMenu();
        mniNuevo = new javax.swing.JMenuItem();
        mniEditar = new javax.swing.JMenuItem();
        mniEliminar = new javax.swing.JMenuItem();
        jSeparator2 = new javax.swing.JPopupMenu.Separator();
        mniCatalogos = new javax.swing.JMenuItem();
        mnVer = new javax.swing.JMenu();
        mniTemaClaro = new javax.swing.JMenuItem();
        mniTemaOscuro = new javax.swing.JMenuItem();
        mnAyuda = new javax.swing.JMenu();
        mniAcercaDe = new javax.swing.JMenuItem();

        popNuevo.setText("Nuevo...");
        popNuevo.addActionListener(this::popNuevoActionPerformed);
        popupTabla.add(popNuevo);

        popEditar.setText("Editar...");
        popEditar.addActionListener(this::popEditarActionPerformed);
        popupTabla.add(popEditar);
        popupTabla.add(jSeparator3);

        popEliminar.setText("Eliminar");
        popEliminar.addActionListener(this::popEliminarActionPerformed);
        popupTabla.add(popEliminar);

        popDevolver.setText("Registrar devolución");
        popDevolver.addActionListener(this::popDevolverActionPerformed);
        popupTabla.add(popDevolver);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("RetroVid — Videoclub Retro");
        setMinimumSize(new java.awt.Dimension(900, 600));

        panelSocios.setLayout(new java.awt.BorderLayout());

        panelBuscarSocios.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        jLabel1.setText("Buscar:");
        panelBuscarSocios.add(jLabel1);

        txtBuscarSocios.setColumns(25);
        txtBuscarSocios.addActionListener(this::txtBuscarSociosActionPerformed);
        panelBuscarSocios.add(txtBuscarSocios);

        panelSocios.add(panelBuscarSocios, java.awt.BorderLayout.NORTH);

        tablaSocios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tablaSocios.setRowHeight(26);
        tablaSocios.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(tablaSocios);

        panelSocios.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pestanas.addTab("Socios", panelSocios);

        panelPeliculas.setLayout(new java.awt.BorderLayout());

        panelBuscarPeliculas.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        jLabel2.setText("Buscar:");
        panelBuscarPeliculas.add(jLabel2);

        txtBuscarPeliculas.setColumns(25);
        panelBuscarPeliculas.add(txtBuscarPeliculas);

        panelPeliculas.add(panelBuscarPeliculas, java.awt.BorderLayout.NORTH);

        splitPeliculas.setOrientation(javax.swing.JSplitPane.VERTICAL_SPLIT);

        tablaPeliculas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tablaPeliculas.setRowHeight(26);
        tablaPeliculas.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(tablaPeliculas);

        splitPeliculas.setLeftComponent(jScrollPane2);

        panelDetalle.setLayout(new java.awt.BorderLayout());

        barMedia.setMaximum(50);
        barMedia.setStringPainted(true);
        panelDetalle.add(barMedia, java.awt.BorderLayout.NORTH);

        tablaValoraciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tablaValoraciones.setRowHeight(26);
        tablaValoraciones.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane3.setViewportView(tablaValoraciones);

        panelDetalle.add(jScrollPane3, java.awt.BorderLayout.CENTER);

        panelBotonesValoracion.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        btnAnadirValoracion.setText("Añadir");
        btnAnadirValoracion.addActionListener(this::btnAnadirValoracionActionPerformed);
        panelBotonesValoracion.add(btnAnadirValoracion);

        btnEditarValoracion.setText("Editar");
        btnEditarValoracion.addActionListener(this::btnEditarValoracionActionPerformed);
        panelBotonesValoracion.add(btnEditarValoracion);

        btnQuitarValoracion.setText("Quitar");
        btnQuitarValoracion.addActionListener(this::btnQuitarValoracionActionPerformed);
        panelBotonesValoracion.add(btnQuitarValoracion);

        panelDetalle.add(panelBotonesValoracion, java.awt.BorderLayout.SOUTH);

        splitPeliculas.setRightComponent(panelDetalle);

        panelPeliculas.add(splitPeliculas, java.awt.BorderLayout.CENTER);

        pestanas.addTab("Películas", panelPeliculas);

        panelAlquileres.setLayout(new java.awt.BorderLayout());

        tablaAlquileres.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tablaAlquileres.setRowHeight(26);
        tablaAlquileres.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane4.setViewportView(tablaAlquileres);

        panelAlquileres.add(jScrollPane4, java.awt.BorderLayout.CENTER);

        pestanas.addTab("Alquileres", panelAlquileres);

        getContentPane().add(pestanas, java.awt.BorderLayout.CENTER);

        panelEstadisticas.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblTotal.setText(" Alquileres: 0");
        panelEstadisticas.add(lblTotal);

        lblActivos.setText(" | Activos: 0");
        panelEstadisticas.add(lblActivos);

        lblRetrasados.setText("| Retrasados: 0");
        panelEstadisticas.add(lblRetrasados);

        getContentPane().add(panelEstadisticas, java.awt.BorderLayout.SOUTH);

        mnArchivo.setText("Archivo");

        mniExportar.setText("Exportar CSV…");
        mniExportar.addActionListener(this::mniExportarActionPerformed);
        mnArchivo.add(mniExportar);
        mnArchivo.add(jSeparator1);

        mniSalir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mniSalir.setText("Salir");
        mniSalir.addActionListener(this::mniSalirActionPerformed);
        mnArchivo.add(mniSalir);

        jMenuBar1.add(mnArchivo);

        mnEdicion.setText("Edición");

        mniNuevo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mniNuevo.setText("Nuevo…");
        mniNuevo.addActionListener(this::mniNuevoActionPerformed);
        mnEdicion.add(mniNuevo);

        mniEditar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mniEditar.setText("Editar…");
        mniEditar.addActionListener(this::mniEditarActionPerformed);
        mnEdicion.add(mniEditar);

        mniEliminar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0));
        mniEliminar.setText("Eliminar");
        mniEliminar.addActionListener(this::mniEliminarActionPerformed);
        mnEdicion.add(mniEliminar);
        mnEdicion.add(jSeparator2);

        mniCatalogos.setText("Catálogos...");
        mnEdicion.add(mniCatalogos);

        jMenuBar1.add(mnEdicion);

        mnVer.setText("Ver");

        mniTemaClaro.setText("Tema claro");
        mniTemaClaro.addActionListener(this::mniTemaClaroActionPerformed);
        mnVer.add(mniTemaClaro);

        mniTemaOscuro.setText("Tema oscuro");
        mniTemaOscuro.addActionListener(this::mniTemaOscuroActionPerformed);
        mnVer.add(mniTemaOscuro);

        jMenuBar1.add(mnVer);

        mnAyuda.setText("Ayuda");

        mniAcercaDe.setText("Acerca de…");
        mniAcercaDe.addActionListener(this::mniAcercaDeActionPerformed);
        mnAyuda.add(mniAcercaDe);

        jMenuBar1.add(mnAyuda);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtBuscarSociosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarSociosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarSociosActionPerformed

    private void mniSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniSalirActionPerformed
       System.exit(0);
    }//GEN-LAST:event_mniSalirActionPerformed

    private void mniAcercaDeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniAcercaDeActionPerformed
       JOptionPane.showMessageDialog(this,"RetroVid-VideoClub Retro Desarrollo de Interfaces 2·DAM Izán e Iñigo ","Acerca de",JOptionPane.INFORMATION_MESSAGE); 
       
    }//GEN-LAST:event_mniAcercaDeActionPerformed

    private void mniTemaClaroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniTemaClaroActionPerformed
        cambiarTema(false);
    }//GEN-LAST:event_mniTemaClaroActionPerformed

    private void mniTemaOscuroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniTemaOscuroActionPerformed
        cambiarTema(true);
    }//GEN-LAST:event_mniTemaOscuroActionPerformed

    private void popEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_popEliminarActionPerformed
     eliminarSeleccionado();
    }//GEN-LAST:event_popEliminarActionPerformed

    private void mniEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniEliminarActionPerformed
   eliminarSeleccionado();
    }//GEN-LAST:event_mniEliminarActionPerformed

    private void mniExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportarActionPerformed
    exportarCSV();
    }//GEN-LAST:event_mniExportarActionPerformed

    private void btnQuitarValoracionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarValoracionActionPerformed
    int fila =tablaValoraciones.getSelectedRow();
        if (fila<0) {
            JOptionPane.showMessageDialog(this, "Selecciona antes una valoracion");
            return;
        }
        int r = JOptionPane.showConfirmDialog(this, "¿Quitar esta valoración?","Confrimar",JOptionPane.YES_NO_OPTION);
        if (r==JOptionPane.YES_OPTION) {
            valoracionDAO.eliminar(modeloValoraciones.getValoracion(fila).getId());
            cargarDetalle();
        }
    }//GEN-LAST:event_btnQuitarValoracionActionPerformed

    private void popDevolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_popDevolverActionPerformed
    registrarDevolucion();
    }//GEN-LAST:event_popDevolverActionPerformed

    private void btnAnadirValoracionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnadirValoracionActionPerformed
      int filaVista = tablaPeliculas.getSelectedRow();
        if (filaVista<0) {
            JOptionPane.showMessageDialog(this, "Selcciona una pelicula antes.");
            return;
       }
        Pelicula p = modeloPeliculas.getPelicula(tablaPeliculas.convertRowIndexToModel(filaVista));
        DialogoValoracion dlg = new DialogoValoracion(this, null, socioDAO.listar());
        dlg.setVisible(true);
        if (dlg.isGuardado()) {
            Valoracion v = dlg.getValoracion();
            v.setPeliculaId(p.getId());
            if (valoracionDAO.insertar(v)==-1) {
                JOptionPane.showMessageDialog(this, "No se pudo guardar", "Error", JOptionPane.ERROR_MESSAGE);
            }
            cargarDetalle();
        }
    }//GEN-LAST:event_btnAnadirValoracionActionPerformed

    private void btnEditarValoracionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarValoracionActionPerformed
    int fila = tablaValoraciones.getSelectedRow();
        if (fila<0) {
            JOptionPane.showMessageDialog(this, "Seleccione primero valoracion");
            return;
        }
        Valoracion v = modeloValoraciones.getValoracion(fila);
        DialogoValoracion dlg = new DialogoValoracion(this, v, socioDAO.listar());
        dlg.setVisible(true);
        if (dlg.isGuardado()) {
            valoracionDAO.actualizar(dlg.getValoracion());
            cargarDetalle();
        }
    }//GEN-LAST:event_btnEditarValoracionActionPerformed

    private void mniNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniNuevoActionPerformed
       nuevoRegistro();
    }//GEN-LAST:event_mniNuevoActionPerformed

    private void mniEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniEditarActionPerformed
     editarSeleccionado();
    }//GEN-LAST:event_mniEditarActionPerformed

    private void popNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_popNuevoActionPerformed
     nuevoRegistro();
    }//GEN-LAST:event_popNuevoActionPerformed

    private void popEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_popEditarActionPerformed
        editarSeleccionado();
    }//GEN-LAST:event_popEditarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar barMedia;
    private javax.swing.JButton btnAnadirValoracion;
    private javax.swing.JButton btnEditarValoracion;
    private javax.swing.JButton btnQuitarValoracion;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JPopupMenu.Separator jSeparator2;
    private javax.swing.JPopupMenu.Separator jSeparator3;
    private javax.swing.JLabel lblActivos;
    private javax.swing.JLabel lblRetrasados;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JMenu mnArchivo;
    private javax.swing.JMenu mnAyuda;
    private javax.swing.JMenu mnEdicion;
    private javax.swing.JMenu mnVer;
    private javax.swing.JMenuItem mniAcercaDe;
    private javax.swing.JMenuItem mniCatalogos;
    private javax.swing.JMenuItem mniEditar;
    private javax.swing.JMenuItem mniEliminar;
    private javax.swing.JMenuItem mniExportar;
    private javax.swing.JMenuItem mniNuevo;
    private javax.swing.JMenuItem mniSalir;
    private javax.swing.JMenuItem mniTemaClaro;
    private javax.swing.JMenuItem mniTemaOscuro;
    private javax.swing.JPanel panelAlquileres;
    private javax.swing.JPanel panelBotonesValoracion;
    private javax.swing.JPanel panelBuscarPeliculas;
    private javax.swing.JPanel panelBuscarSocios;
    private javax.swing.JPanel panelDetalle;
    private javax.swing.JPanel panelEstadisticas;
    private javax.swing.JPanel panelPeliculas;
    private javax.swing.JPanel panelSocios;
    private javax.swing.JTabbedPane pestanas;
    private javax.swing.JMenuItem popDevolver;
    private javax.swing.JMenuItem popEditar;
    private javax.swing.JMenuItem popEliminar;
    private javax.swing.JMenuItem popNuevo;
    private javax.swing.JPopupMenu popupTabla;
    private javax.swing.JSplitPane splitPeliculas;
    private javax.swing.JTable tablaAlquileres;
    private javax.swing.JTable tablaPeliculas;
    private javax.swing.JTable tablaSocios;
    private javax.swing.JTable tablaValoraciones;
    private javax.swing.JTextField txtBuscarPeliculas;
    private javax.swing.JTextField txtBuscarSocios;
    // End of variables declaration//GEN-END:variables
}
