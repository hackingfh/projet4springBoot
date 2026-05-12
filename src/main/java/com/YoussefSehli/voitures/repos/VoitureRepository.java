package com.YoussefSehli.voitures.repos;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import com.YoussefSehli.voitures.entities.Marque;
import com.YoussefSehli.voitures.entities.Voiture;

@RepositoryRestResource(path = "rest")
public interface VoitureRepository extends JpaRepository<Voiture, Long> {
	
	List<Voiture> findByModeleVoiture(String nom);
	List<Voiture> findByModeleVoitureContains(String nom);
	
	/*@Query("select p from Voiture p where p.modeleVoiture like %?1 and p.prixVoiture > ?2")
	List<Voiture> findByNomPrix (String nom, Double prix);*/
	
	@Query("select p from Voiture p where p.modeleVoiture like %:nom and p.prixVoiture > :prix")
	List<Voiture> findByNomPrix (@Param("nom") String nom,@Param("prix") Double prix);

	@Query("select p from Voiture p where p.marque = ?1")
	List<Voiture> findByMarque (Marque marque);
	
	List<Voiture> findByMarqueIdMarque(Long id);
	
	List<Voiture> findByOrderByModeleVoitureAsc();
	
	@Query("select p from Voiture p order by p.modeleVoiture ASC, p.prixVoiture DESC")
	List<Voiture> trierVoituresNomsPrix ();

}
