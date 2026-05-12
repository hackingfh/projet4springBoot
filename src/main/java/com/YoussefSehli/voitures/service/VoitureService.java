package com.YoussefSehli.voitures.service;

import java.util.List;

import com.YoussefSehli.voitures.entities.Marque;
import com.YoussefSehli.voitures.entities.Voiture;

public interface VoitureService {
	Voiture saveVoiture(Voiture p);
	Voiture updateVoiture(Voiture p);
	void deleteVoiture(Voiture p);
	void deleteVoitureById(Long id);
	Voiture getVoiture(Long id);
	List<Voiture> getAllVoitures();
	List<Voiture> findByModeleVoiture(String nom);
	List<Voiture> findByModeleVoitureContains(String nom);
	List<Voiture> findByNomPrix (String nom, Double prix);
	List<Voiture> findByMarque (Marque marque);
	List<Voiture> findByMarqueIdMarque(Long id);
	List<Voiture> findByOrderByModeleVoitureAsc();
	List<Voiture> trierVoituresNomsPrix();

}
