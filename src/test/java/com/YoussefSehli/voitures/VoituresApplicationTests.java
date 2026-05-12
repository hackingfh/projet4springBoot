package com.YoussefSehli.voitures;



import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.YoussefSehli.voitures.entities.Marque;
import com.YoussefSehli.voitures.entities.Voiture;
import com.YoussefSehli.voitures.repos.VoitureRepository;


@SpringBootTest
class VoituresApplicationTests {

	@Autowired
	private VoitureRepository voitureRepository;
	
	@Test
	public void testCreateVoiture() {
	Voiture prod = new Voiture("PC Asus",1500.500,new Date());
	voitureRepository.save(prod);
	}
	
	@Test
	public void testFindVoiture()
	{
		java.util.Optional<Voiture> p = voitureRepository.findById(1L);
		if (p.isPresent()) {
			System.out.println(p.get());
		}
	}
	
	@Test
	public void testUpdateVoiture()
	{
		java.util.Optional<Voiture> pOpt = voitureRepository.findById(1L);
		if (pOpt.isPresent()) {
			Voiture p = pOpt.get();
			p.setPrixVoiture(2000.0);
			voitureRepository.save(p);
			System.out.println(p);
		}
	}
	
	@Test
	public void testDeleteVoiture()
	{
		try {
			voitureRepository.deleteById(1L);
		} catch (Exception e) {
			// ignore if not exists
		}
	}
	
	@Test
	public void testFindAllVoitures()
	{
		List<Voiture> prods = voitureRepository.findAll();
		
		for (Voiture p:prods)
			 System.out.println(p);
		
	}
	
	
	@Test
	public void testFindVoitureByNom()
	{
	List<Voiture> prods = voitureRepository.findByModeleVoiture("PS 4");
	
	for (Voiture p:prods)
		 System.out.println(p);
	
	}
	
	@Test
	public void testFindVoitureByNomContains()
	{
	List<Voiture> prods = voitureRepository.findByModeleVoitureContains("P");
	
	for (Voiture p:prods)
		 System.out.println(p);
	
	}
	
	@Test
	public void testfindByNomPrix()
	{
	List<Voiture> prods = voitureRepository.findByNomPrix("PS 4", 1000.0);
		for (Voiture p : prods)
			{
				System.out.println(p);
			}
	}
	
	
	@Test
	public void testfindByMarque()
	{
	Marque cat = new Marque();
	cat.setIdMarque(1L);
	
	List<Voiture> prods = voitureRepository.findByMarque(cat);
	for (Voiture p : prods)
	{
		System.out.println(p);
	}
	}
	
	@Test
	public void findByMarqueIdMarque()
	{
	List<Voiture> prods = voitureRepository.findByMarqueIdMarque(1L);
	for (Voiture p : prods)
	{
		System.out.println(p);
	}
	}
	
	
	@Test
	public void testfindByOrderByModeleVoitureAsc()
	{
	List<Voiture> prods =  voitureRepository.findByOrderByModeleVoitureAsc();
	for (Voiture p : prods)
		{
			System.out.println(p);
		}
	}
	
	@Test
	public void testTrierVoituresNomsPrix()
	{
	List<Voiture> prods = voitureRepository.trierVoituresNomsPrix();
	for (Voiture p : prods)
	{
	System.out.println(p);
	}
	}
	
	
}
