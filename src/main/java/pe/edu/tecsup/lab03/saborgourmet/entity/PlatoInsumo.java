package pe.edu.tecsup.lab03.saborgourmet.entity;

import jakarta.persistence.*;

@Entity
public class PlatoInsumo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPlatoInsumo;

    @ManyToOne
    private Plato plato;

    @ManyToOne
    private Insumo insumo;

    private Double cantidadUsada;

    // getters y setters

    public Long getIdPlatoInsumo() {
        return idPlatoInsumo;
    }

    public void setIdPlatoInsumo(Long idPlatoInsumo) {
        this.idPlatoInsumo = idPlatoInsumo;
    }

    public Plato getPlato() {
        return plato;
    }

    public void setPlato(Plato plato) {
        this.plato = plato;
    }

    public Insumo getInsumo() {
        return insumo;
    }

    public void setInsumo(Insumo insumo) {
        this.insumo = insumo;
    }

    public Double getCantidadUsada() {
        return cantidadUsada;
    }

    public void setCantidadUsada(Double cantidadUsada) {
        this.cantidadUsada = cantidadUsada;
    }
}
