package modelo;

import java.sql.Date;

public class Factura {
	private Integer id;
	private Integer cargoFijo;
	private Integer costoConsumo;
	private Integer total;
	private Date fecha;
	private Integer idusuario;
	private Lectura lectura;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getCargoFijo() {
		return cargoFijo;
	}
	public void setCargoFijo(Integer cargoFijo) {
		this.cargoFijo = cargoFijo;
	}
	public Integer getCostoConsumo() {
		return costoConsumo;
	}
	public void setCostoConsumo(Integer costoConsumo) {
		this.costoConsumo = costoConsumo;
	}
	
	public Integer getTotal() {
		return total;
	}
	public void setTotal(Integer total) {
		this.total = total;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public Integer getIdusuario() {
		return idusuario;
	}
	public void setIdusuario(Integer idusuario) {
		this.idusuario = idusuario;
	}
	public Lectura getLectura() {
		return lectura;
	}
	public void setLectura(Lectura lectura) {
		this.lectura = lectura;
	}
	
	
	
}
