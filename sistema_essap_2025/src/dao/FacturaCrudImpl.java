package dao;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import modelo.Medidor;
import modelo.Cliente;
import modelo.Factura;
import modelo.Lectura;
import vista.GUILogin;

public class FacturaCrudImpl implements crud <Factura>{
	
	Connection conec;
    PreparedStatement sentencia;
    //lo primero que se ejecuta cuando se crea un objeto
    public FacturaCrudImpl() {
        Conexion conectar = new Conexion();
        conec = conectar.conectarBD();
    }

	public void insertar(Factura obj) {
		try {
            String sql = "INSERT INTO facturas (cargo_fijo,costo_consumo,total,fecha,fkidusuario,fkidlectura) VALUES (?,?,?,CURRENT_DATE,?,?)";
            sentencia = conec.prepareStatement(sql);
            //Dar valor a los parametros "?"
            sentencia.setInt(1, obj.getCargoFijo());
            sentencia.setInt(2, obj.getCostoConsumo());
            sentencia.setInt(3, obj.getTotal());
            //sentencia.setDate(5, obj.getFecha());
            sentencia.setInt(4, obj.getIdusuario());
            sentencia.setInt(5, obj.getLectura().getId());

            sentencia.executeUpdate();//Ejecutar Sentencia
        } catch (SQLException e) {
            //Logger.getLogger(UsuarioCrudImpl.class.getName()).log(Level.SEVERE, null, e);
        	System.out.print("Error al crear Medidor: " + e);
        }
	}

	public void actualizar(Factura obj) {
		try {
			String sql = "UPDATE facturas SET cargo_fijo=?,costo_consumo=?,total=?,fkidusuario=?,fkidlectura=? WHERE id=?";
			sentencia = conec.prepareStatement(sql);
            //Dar valor a los parametros "?"
            sentencia.setInt(1, obj.getCargoFijo());
            sentencia.setInt(2, obj.getCostoConsumo());
            sentencia.setInt(3, obj.getTotal());
            //sentencia.setDate(5, obj.getFecha());
            sentencia.setInt(4, obj.getIdusuario());
            sentencia.setInt(5, obj.getLectura().getId());
            sentencia.setInt(6, obj.getId());
            
            sentencia.executeUpdate();//Ejecutar Sentencia
		} catch (SQLException e) {
			System.out.print("Error al editar Medidor " + e);
		}
	}

	public void eliminar(Factura obj) {
		try {
            String sql = "DELETE FROM facturas WHERE id=?";
            sentencia = conec.prepareStatement(sql);
            //Dar valor a los parametros "?"
            sentencia.setInt(1, obj.getId());
            
            sentencia.executeUpdate();//Ejecutar Sentencia
        } catch (SQLException e) {
        	System.out.print("Error al eliminar medidor: " + e);
        } 
	}
	

	public List<Factura> listar(String textoBuscado) {
		ArrayList<Factura> lista = new ArrayList<>();
		
		try {
            String sql = "select f.*, l.consumo as consumo from facturas f "
            		+ "inner join lecturas l.id = f.fkidfactura"
            		+ "order by f.id";
            sentencia = conec.prepareStatement(sql);
            //sentencia.setString(1, "%" + textoBuscado + "%");
            ResultSet rs = sentencia.executeQuery();

            //recorrer una lista
            while (rs.next()) {
                Factura factura = new Factura();
                Lectura lectura = new Lectura();
                
                factura.setId(rs.getInt("id"));
                factura.setCargoFijo(rs.getInt("cargo_fijo"));
                factura.setCostoConsumo(rs.getInt("costo_consumo"));
                factura.setFecha(rs.getDate("fecha"));
                factura.setIdusuario(rs.getInt("fkidusuario"));
                
                //Dar valor a lectura
                lectura.setId(rs.getInt("fkidlectura"));
                lectura.setConsumo(rs.getInt("consumo"));
                factura.setLectura(lectura);
                
                lista.add(factura);
            }

        } catch (SQLException ex) {
        	System.out.print("Error al listar lectura: " + ex);
        }
		
		return lista;
	}
	
	
	
	
}
