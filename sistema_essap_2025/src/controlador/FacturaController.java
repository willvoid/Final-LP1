package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
//import com.formdev.flatlaf.json.ParseException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.TableModel;

//import com.formdev.flatlaf.json.ParseException;

import dao.FacturaCrudImpl;
import dao.LecturaCrudImpl;
import dao.TarifaCrudImpl;
import dao.UsuarioCrudImpl;
import modelo.Cliente;
import modelo.Factura;
import modelo.Lectura;
import modelo.Tarifa;
import modelo.Lectura;
import tabla.MedidorTablaModel;
import vista.GUICalendario;
import vista.GUIFactura;

public class FacturaController implements ActionListener, KeyListener {
	
	private GUIFactura gui;
	
    private FacturaCrudImpl crud;
    private LecturaCrudImpl crudLectura = new LecturaCrudImpl();
    private char operacion;
    Factura factura = new Factura();
    
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    MedidorTablaModel modelo = new MedidorTablaModel();
    
    public FacturaController(GUIFactura gui, FacturaCrudImpl crud) {
        this.gui = gui;
        this.crud = crud;
        this.gui.btn_factura.addActionListener(this);
        this.gui.cbo_lectura.addActionListener(this);
        //AutoCompleteDecorator.decorate(guiv.cbo_cliente);

        operacion = 'N';
        gui.txt_consumo.setEnabled(false);
        Integer iduser = UsuarioCrudImpl.idusuario;
        gui.txt_idusuario.setText(iduser.toString());
        gui.txt_cargoFIjo.setEnabled(false);
        gui.txt_costoConsumo.setEnabled(false);
        gui.txt_idusuario.setEnabled(false);
        llenarComboLectura(gui.cbo_lectura);
        //listar("");
    }
    
    public void mostrarVentana() {
        gui.setLocationRelativeTo(gui);
        gui.setVisible(true);
    }

    /*public void listar(String valorBuscado) {
        List<Medidor> lista = crud.listar(valorBuscado);
        modelo.setLista(lista);
        gui.table.setModel(modelo);
        gui.table.updateUI();
    }*/
	
	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println("Evento click");

        if ( e.getSource()==gui.cbo_lectura) {
        	Lectura seleccionada = (Lectura) gui.cbo_lectura.getSelectedItem();
            if (seleccionada != null) {
                Integer consumo = seleccionada.getConsumo();
                System.out.println("Consumo: " + consumo);
                gui.txt_consumo.setText(consumo.toString());
            }
        }

        if (e.getSource() == gui.btn_factura) {
            boolean v_control = validarDatos();
            if (v_control == true) {
                JOptionPane.showMessageDialog(gui, "favor completar los datos");
                return;
            }
            Integer indexSeleccionado = gui.cbo_lectura.getSelectedIndex();
            
            if (indexSeleccionado==0) {
            	JOptionPane.showMessageDialog(gui, "Seleccione una lectura válida.");
                return;
            }
            
            System.out.println("Evento click de guardar");
            if (operacion == 'N') {
                
					try {
						crud.insertar(getFacturaForm());
						crudLectura.actualizarEstado(getLecturaForm());
						llenarComboLectura(gui.cbo_lectura);
					} catch (ParseException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					limpiar();

            }

        }
        System.out.println(operacion);
		
	}
	


    private void limpiar() {
    	gui.cbo_lectura.setSelectedIndex(0);

    	gui.txt_cargoFIjo.setText("");
    	gui.txt_consumo.setText("");
    	gui.txt_costoConsumo.setText("");
    	//gui.txt_idusuario.setText("");
    	gui.lbl_total.setText("0");
    }

    // funcion o metodo encargado de recuperrar los valores de los JTextField en un objeto
    private Factura getFacturaForm() throws ParseException {
        factura.setLectura((Lectura) gui.cbo_lectura.getSelectedItem());

        factura.setCargoFijo(Integer.valueOf(gui.txt_cargoFIjo.getText()));
        factura.setCostoConsumo(Integer.valueOf(gui.txt_costoConsumo.getText()));
        factura.setIdusuario(Integer.valueOf(gui.txt_idusuario.getText()));
        factura.setTotal(Integer.valueOf(gui.lbl_total.getText()));
        return factura;
    }
    
    private Lectura getLecturaForm() {
        Lectura seleccionada = (Lectura) gui.cbo_lectura.getSelectedItem();
        Lectura lectura = new Lectura();

        if (seleccionada != null) {
            lectura.setId(seleccionada.getId());
        }
        return lectura;
    }

    
    
    private boolean validarDatos() {
        boolean vacio = false;
        if (gui.cbo_lectura.getSelectedIndex() == 0) {
            vacio = true;
        }
        
        if (gui.txt_cargoFIjo.getText().isEmpty()) {
        	vacio = true;
        }
        if (gui.txt_consumo.getText().isEmpty()) {
        	vacio = true;
        }
        if (gui.txt_costoConsumo.getText().isEmpty()) {
        	vacio = true;
        }
        if (gui.txt_idusuario.getText().isEmpty()) {
        	vacio = true;
        }
        return vacio;
    }

    //Funcion o metodo encargado asignar valor los JTextField
    private void setLecturaForm(Factura item) {
        System.out.println(item);
        factura.setId(item.getId());
        gui.cbo_lectura.setSelectedItem(item.getLectura());

    }
    

    
    
    private void llenarComboLectura(JComboBox<Lectura> cbo) {
        DefaultComboBoxModel<Lectura> model = new DefaultComboBoxModel<>();

        // Item inicial "Seleccionar"
        Lectura seleccionar = new Lectura();
        seleccionar.setId(0);
        seleccionar.setConsumo(0);
        seleccionar.setFacturado(false);
        model.addElement(seleccionar);

        // Llenar con lecturas desde la BD
        List<Lectura> lista = crudLectura.Combolistar("");
        System.out.println("Lecturas encontradas: " + lista.size());
        for (Lectura l : lista) {
            System.out.println(l);
        }
        for (Lectura lectura : lista) {
            model.addElement(lectura);
        }
        cbo.setModel(model);

        // Listener para calcular el costo al seleccionar
        cbo.addActionListener(e -> {
            Lectura seleccionada = (Lectura) cbo.getSelectedItem();
            if (seleccionada != null && seleccionada.getId() != 0) {
                int consumo = seleccionada.getConsumo();

                TarifaCrudImpl tarifaDAO = new TarifaCrudImpl(); 
                List<Tarifa> tarifas = tarifaDAO.listar("");

                // Buscar la tarifa correspondiente
                Tarifa tarifa = obtenerTarifaPorConsumo(consumo, tarifas);

                if (tarifa != null) {
                    Integer cargoFijo = tarifa.getCargo_fijo();
                    Integer costo = (consumo * tarifa.getPrecio_m3());
                    Integer costoEx = ((consumo - tarifa.getRango_max())*tarifa.getPrecioEx());
                    if (costoEx<= 0) {
                    	costoEx = 0;
                    }
                    Integer total = cargoFijo + costo + costoEx;
                    // Mostrar valores en la GUI
                    gui.txt_cargoFIjo.setText(cargoFijo.toString()); 
                    gui.txt_costoConsumo.setText(costo.toString());
                    gui.txt_exedente.setText(costoEx.toString());
                    gui.lbl_total.setText(total.toString());
                } else {
                    gui.txt_cargoFIjo.setText("0");
                    gui.txt_costoConsumo.setText("0");
                    gui.lbl_total.setText("0");
                }
            } else {
                gui.txt_cargoFIjo.setText("0");
                gui.txt_costoConsumo.setText("0");
            }
        });
    }

    private Tarifa obtenerTarifaPorConsumo(int consumo, List<Tarifa> tarifas) {
        for (Tarifa t : tarifas) {
            if (consumo >= t.getRango_min() && consumo <= t.getRango_max()) {
                return t; // Devuelve la tarifa encontrada
            }else if (consumo > t.getRango_max()){
            	return t;
            }
        }
        return null; // Si no encuentra ninguna
    }



    
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		//this.listar(gui.txt_buscar.getText());
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
	
}
