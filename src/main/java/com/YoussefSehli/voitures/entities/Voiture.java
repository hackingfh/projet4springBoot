package com.YoussefSehli.voitures.entities;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Voiture {	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private Long idVoiture;
	private String modeleVoiture;
	private Double prixVoiture;
	private Date dateMiseEnCirculation;
	
	@ManyToOne
	private Marque marque;

	public Voiture() {
		super();
	}
	
	
	public Voiture(String modeleVoiture, Double prixVoiture, Date dateMiseEnCirculation) {
		super();
		this.modeleVoiture = modeleVoiture;
		this.prixVoiture = prixVoiture;
		this.dateMiseEnCirculation = dateMiseEnCirculation;
	}


	public Long getIdVoiture() {
		return idVoiture;
	}
	public void setIdVoiture(Long idVoiture) {
		this.idVoiture = idVoiture;
	}
	public String getModeleVoiture() {
		return modeleVoiture;
	}
	public void setModeleVoiture(String modeleVoiture) {
		this.modeleVoiture = modeleVoiture;
	}
	public Double getPrixVoiture() {
		return prixVoiture;
	}
	public void setPrixVoiture(Double prixVoiture) {
		this.prixVoiture = prixVoiture;
	}
	public Date getDateMiseEnCirculation() {
		return dateMiseEnCirculation;
	}
	public void setDateMiseEnCirculation(Date dateMiseEnCirculation) {
		this.dateMiseEnCirculation = dateMiseEnCirculation;
	}


	@Override
	public String toString() {
		return "Voiture [idVoiture=" + idVoiture + ", modeleVoiture=" + modeleVoiture + ", prixVoiture=" + prixVoiture
				+ ", dateMiseEnCirculation=" + dateMiseEnCirculation + "]";
	}


	public Marque getMarque() {
		return marque;
	}


	public void setMarque(Marque marque) {
		this.marque = marque;
	}
	
	

}
