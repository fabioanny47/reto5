package controller;

import model.Dao;
import model.conexionDb;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import view.consultar;
import view.agregar;
import view.editar;
import view.eliminar;
import model.Pelicula;
import java.awt.event.MouseEvent;

public class control implements ActionListener {

    private eliminar pagEliminar;
    private Dao consultas;
    private consultar pagConsultar;
    private agregar pagAgregar;
    private editar pagEditar;
    private Pelicula modPelicula;
    private conexionDb conexionDB = new conexionDb();
    private final MouseEvent evt;
    DefaultTableModel modeloTabla = new DefaultTableModel();

    public control(Dao consulta, consultar pagConsultar, Pelicula modPelicula, agregar pagAgregar, MouseEvent evt, editar pagEditar, eliminar eliminar) {
        this.pagEliminar = eliminar;
        this.evt = evt;
        this.consultas = consulta;
        this.pagConsultar = pagConsultar;
        this.pagAgregar = pagAgregar;
        this.modPelicula = modPelicula;
        this.pagEditar = pagEditar;
        this.pagEliminar.jButtonSi.addActionListener(this);
        this.pagConsultar.jButtonBorrarPelicula.setVisible(true);
        this.pagConsultar.jButtonAgregarPelicula.addActionListener(this);
        this.pagConsultar.jButtonBorrarPelicula.addActionListener(this);
        this.pagConsultar.jButtonConexionBaseDeDatos.addActionListener(this);
        this.pagConsultar.jButtonConsultar.addActionListener(this);
        this.pagConsultar.jButtonEditarPelicula.addActionListener(this);
        this.pagAgregar.Guardar.addActionListener(this);
        this.pagEditar.jButtonguardar.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == pagConsultar.jButtonAgregarPelicula) {
            pagAgregar.setVisible(true);

        }

        if (e.getSource() == pagAgregar.Guardar) {
            guardar();
            listar(pagConsultar.jTableTablaDatos);

        }
        if (e.getSource() == pagConsultar.jButtonConexionBaseDeDatos) {
            conexionDB.notificar();

        }

        if (e.getSource() == pagConsultar.jButtonConsultar) {
            limpiar();
            listar(pagConsultar.jTableTablaDatos);
            if (!"".equals(pagConsultar.jTextFieldBuscarPelicula.getText())) {
                limpiar();
                listar(pagConsultar.jTableTablaDatos, pagConsultar.jTextFieldBuscarPelicula.getText());
            }
        }

        if (e.getSource() == pagConsultar.jButtonBorrarPelicula) {
            if (pagConsultar.jTableTablaDatos.getSelectedRow() < 0) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un registro para eliminar ");
            } else {
                pagEliminar.setVisible(true);
                pagEliminar.titulopel.setText(modeloTabla.getValueAt(click(evt), 0) + "?");
            }
        }

        if (e.getSource() == pagEliminar.jButtonSi) {
            if (pagConsultar.jTableTablaDatos.getSelectedRow() < 0) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un registro para eliminar ");
            } else {
                borrar((String) modeloTabla.getValueAt(click(evt), 0));
                modeloTabla.removeRow(click(evt));
            }
        }

        if (e.getSource() == pagConsultar.jButtonEditarPelicula) {
            if (pagConsultar.jTableTablaDatos.getSelectedRow() < 0) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un registro para editar ");
            } else {

                pagEditar.jTextFieldtituloPelicula.setText((String) modeloTabla.getValueAt(click(evt), 0));
                pagEditar.jTextAResumen.setText((String) modeloTabla.getValueAt(click(evt), 1));
                pagEditar.jTextFieldNombreDirector.setText((String) modeloTabla.getValueAt(click(evt), 3));
                pagEditar.jTextFieldañopelicula.setText(modeloTabla.getValueAt(click(evt), 2) + "");
                pagEditar.setVisible(true);

            }
        }

        if (e.getSource() == pagEditar.jButtonguardar) {
            modeloTabla.getValueAt(click(evt), 0);
            editar(modPelicula, (String) modeloTabla.getValueAt(click(evt), 0));
            limpiar();
            listar(pagConsultar.jTableTablaDatos);
        }

    }

    public void iniciar() {

        pagConsultar.setTitle("ListaPeliculas");
        pagConsultar.setLocationRelativeTo(null);

    }

    public void listar(JTable tabla) {

        modeloTabla = (DefaultTableModel) tabla.getModel();
        List<Pelicula> lista = consultas.listar();
        Object[] objeto = new Object[4];
        if (lista.size() == 0) {
            JOptionPane.showMessageDialog(null, "No se encontraron registros");
        }
        for (int i = 0; i < lista.size(); i++) {
            objeto[0] = lista.get(i).getTitulo();
            objeto[1] = lista.get(i).getResumen();
            objeto[2] = lista.get(i).getAno();
            objeto[3] = lista.get(i).getNombredirector();
            modeloTabla.addRow(objeto);
        }

        pagConsultar.jTableTablaDatos.setModel(modeloTabla);
        pagConsultar.jButtonConsultar.setVisible(true);

    }

    public void listar(JTable tabla, String busqueda) {

        modPelicula.setTitulo(busqueda);
        modeloTabla = (DefaultTableModel) tabla.getModel();
        List<Pelicula> lista = consultas.buscar(busqueda);
        Object[] objeto = new Object[4];
        if (lista.size() == 0) {
            JOptionPane.showMessageDialog(null, "No se encontraron registros");
        }
        for (int i = 0; i < lista.size(); i++) {
            objeto[0] = lista.get(i).getTitulo();
            objeto[1] = lista.get(i).getResumen();
            objeto[2] = lista.get(i).getAno();
            objeto[3] = lista.get(i).getNombredirector();
            modeloTabla.addRow(objeto);
        }

        pagConsultar.jTableTablaDatos.setModel(modeloTabla);

    }

    public void limpiar() {
        DefaultTableModel tb = (DefaultTableModel) pagConsultar.jTableTablaDatos.getModel();
        int a = pagConsultar.jTableTablaDatos.getRowCount() - 1;
        for (int i = a; i >= 0; i--) {
            tb.removeRow(tb.getRowCount() - 1);
        }

    }

    public void guardar() {

        if ("".equals(pagAgregar.TituloPelicula.getText()) || "".equals(pagAgregar.Resumen.getText())
                || "".equals(pagAgregar.Año.getText()) || "".equals(pagAgregar.Director.getText())) {
            JOptionPane.showMessageDialog(null, "no puede haber campos vacios");
            limpiarDatosPagAgregar();
            limpiar();
        } else if (saberSiesEntero() == false) {
            JOptionPane.showMessageDialog(null, "El año de estreno debe ser numerico");
            limpiarDatosPagAgregar();
            limpiar();
        } else {
            modPelicula.setTitulo((pagAgregar.TituloPelicula.getText()));
            modPelicula.setResumen((pagAgregar.Resumen.getText()));
            modPelicula.setAno(Integer.parseInt(pagAgregar.Año.getText()));
            modPelicula.setNombreDirector((pagAgregar.Director.getText()));
            limpiarDatosPagAgregar();

            if (consultas.registrar(modPelicula)) {
                JOptionPane.showMessageDialog(null, "Registro Guardado");
                limpiar();
            } else {
                JOptionPane.showMessageDialog(null, "Error al Guardar");
            }

        }
    }

    private boolean saberSiesEntero() {
        try {
            Integer.parseInt(pagAgregar.Año.getText());
            return true;

        } catch (NumberFormatException e) {
            return false;
        }

    }

    private boolean saberSiesEntero2() {
        try {
            Integer.parseInt(pagEditar.jTextFieldañopelicula.getText());
            return true;

        } catch (NumberFormatException e) {
            return false;
        }

    }

    public void limpiarDatosPagAgregar() {
        pagAgregar.TituloPelicula.setText("");
        pagAgregar.Resumen.setText("");
        pagAgregar.Año.setText("");
        pagAgregar.Director.setText("");

    }

    public void limpiarDatosPagEditar() {
        pagEditar.jTextFieldtituloPelicula.setText("");
        pagEditar.jTextAResumen.setText("");
        pagEditar.jTextFieldañopelicula.setText("");
        pagEditar.jTextFieldNombreDirector.setText("");

    }

    private int click(java.awt.event.MouseEvent evt) {
        return pagConsultar.jTableTablaDatos.getSelectedRow();
    }

    public void borrar(String tituloPelicula) {
        modPelicula.setTitulo(tituloPelicula);
        if (consultas.eliminarPelicula(modPelicula)) {
            JOptionPane.showMessageDialog(null, "Registro eliminado exitosamente");
        } else {
            JOptionPane.showMessageDialog(null, "Hubo un error al eliminar el registro");
        }

    }

    public void editar(Pelicula modPelicula, String Editar) {

        if ("".equals(pagEditar.jTextFieldtituloPelicula.getText()) || "".equals(pagEditar.jTextAResumen.getText())
                || "".equals(pagEditar.jTextFieldañopelicula.getText()) || "".equals(pagEditar.jTextFieldNombreDirector.getText())) {
            JOptionPane.showMessageDialog(null, "no puede haber campos vacios");
            limpiarDatosPagEditar();

        }
        if (saberSiesEntero2() == false) {
            JOptionPane.showMessageDialog(null, "El año de estreno debe ser numerico");
            limpiarDatosPagEditar();

        } else {
            modPelicula.setTitulo(pagEditar.jTextFieldtituloPelicula.getText());
            modPelicula.setResumen(pagEditar.jTextAResumen.getText());
            modPelicula.setAno(Integer.parseInt(pagEditar.jTextFieldañopelicula.getText()));
            modPelicula.setNombreDirector(pagEditar.jTextFieldNombreDirector.getText());
        }
        if (consultas.actualizarDatos(modPelicula, (String) modeloTabla.getValueAt(click(evt), 0)) && saberSiesEntero2() == true
                && "" != (pagEditar.jTextFieldtituloPelicula.getText()) && "" != (pagEditar.jTextAResumen.getText())
                && "" != (pagEditar.jTextFieldañopelicula.getText()) && "" != (pagEditar.jTextFieldNombreDirector.getText())) {
            JOptionPane.showMessageDialog(null, "cambias realizados con exito");
        } else {
            JOptionPane.showMessageDialog(null, "error al editar datos");
        }

    }

}
