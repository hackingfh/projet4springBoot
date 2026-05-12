package com.YoussefSehli.voitures.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.YoussefSehli.voitures.entities.Marque;
import com.YoussefSehli.voitures.entities.Voiture;
import com.YoussefSehli.voitures.repos.VoitureRepository;


@Service
public class VoitureServiceImpl implements VoitureService{

	@Autowired
	VoitureRepository voitureRepository;
	
	@Override
	public Voiture saveVoiture(Voiture p) {
		return voitureRepository.save(p);
	}

	@Override
	public Voiture updateVoiture(Voiture p) {
		return voitureRepository.save(p);
	}

	@Override
	public void deleteVoiture(Voiture p) {
		voitureRepository.delete(p);
		
	}

	@Override
	public void deleteVoitureById(Long id) {
		voitureRepository.deleteById(id);
		
	}

	@Override
	public Voiture getVoiture(Long id) {
		return voitureRepository.findById(id).get();
	}

	@Override
	public List<Voiture> getAllVoitures() {
		
		return voitureRepository.findAll();
	}

	@Override
	public List<Voiture> findByModeleVoiture(String nom) {
		
		return voitureRepository.findByModeleVoiture(nom);
	}

	@Override
	public List<Voiture> findByModeleVoitureContains(String nom) {
		
		return voitureRepository.findByModeleVoitureContains(nom);
	}

	@Override
	public List<Voiture> findByNomPrix(String nom, Double prix) {
		return voitureRepository.findByNomPrix(nom, prix);
	}

	@Override
	public List<Voiture> findByMarque(Marque marque) {
		
		return voitureRepository.findByMarque(marque);
	}

	@Override
	public List<Voiture> findByMarqueIdMarque(Long id) {
	
		return voitureRepository.findByMarqueIdMarque(id);
	}

	@Override
	public List<Voiture> findByOrderByModeleVoitureAsc() {
		
		return voitureRepository.findByOrderByModeleVoitureAsc();
	}

	@Override
	public List<Voiture> trierVoituresNomsPrix() {
	
		return voitureRepository.trierVoituresNomsPrix();
	}
	
	

}
