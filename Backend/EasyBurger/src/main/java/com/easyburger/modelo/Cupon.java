/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.easyburger.modelo;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author user
 */
@Entity
@Table(name = "cupon")
@NamedQueries({
    @NamedQuery(name = "Cupon.findAll", query = "SELECT c FROM Cupon c"),
    @NamedQuery(name = "Cupon.findByIdCupon", query = "SELECT c FROM Cupon c WHERE c.idCupon = :idCupon"),
    @NamedQuery(name = "Cupon.findByCodigo", query = "SELECT c FROM Cupon c WHERE c.codigo = :codigo"),
    @NamedQuery(name = "Cupon.findByTipoDescuento", query = "SELECT c FROM Cupon c WHERE c.tipoDescuento = :tipoDescuento"),
    @NamedQuery(name = "Cupon.findByDescuento", query = "SELECT c FROM Cupon c WHERE c.descuento = :descuento"),
    @NamedQuery(name = "Cupon.findByVencimiento", query = "SELECT c FROM Cupon c WHERE c.vencimiento = :vencimiento"),
    @NamedQuery(name = "Cupon.findByEstado", query = "SELECT c FROM Cupon c WHERE c.estado = :estado")})
public class Cupon implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_cupon")
    private Integer idCupon;
    @Basic(optional = false)
    @Column(name = "codigo")
    private String codigo;
    @Basic(optional = false)
    @Column(name = "tipo_descuento")
    private String tipoDescuento;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "descuento")
    private BigDecimal descuento;
    @Basic(optional = false)
    @Column(name = "vencimiento")
    @Temporal(TemporalType.DATE)
    private Date vencimiento;
    @Basic(optional = false)
    @Column(name = "estado")
    private String estado;
    @OneToMany(mappedBy = "idCupon")
    private Collection<Factura> facturaCollection;

    public Cupon() {
    }

    public Cupon(Integer idCupon) {
        this.idCupon = idCupon;
    }

    public Cupon(Integer idCupon, String codigo, String tipoDescuento, BigDecimal descuento, Date vencimiento, String estado) {
        this.idCupon = idCupon;
        this.codigo = codigo;
        this.tipoDescuento = tipoDescuento;
        this.descuento = descuento;
        this.vencimiento = vencimiento;
        this.estado = estado;
    }

    public Integer getIdCupon() {
        return idCupon;
    }

    public void setIdCupon(Integer idCupon) {
        this.idCupon = idCupon;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipoDescuento() {
        return tipoDescuento;
    }

    public void setTipoDescuento(String tipoDescuento) {
        this.tipoDescuento = tipoDescuento;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public void setDescuento(BigDecimal descuento) {
        this.descuento = descuento;
    }

    public Date getVencimiento() {
        return vencimiento;
    }

    public void setVencimiento(Date vencimiento) {
        this.vencimiento = vencimiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Collection<Factura> getFacturaCollection() {
        return facturaCollection;
    }

    public void setFacturaCollection(Collection<Factura> facturaCollection) {
        this.facturaCollection = facturaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCupon != null ? idCupon.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Cupon)) {
            return false;
        }
        Cupon other = (Cupon) object;
        if ((this.idCupon == null && other.idCupon != null) || (this.idCupon != null && !this.idCupon.equals(other.idCupon))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.easyburger.modelo.Cupon[ idCupon=" + idCupon + " ]";
    }
    
}
