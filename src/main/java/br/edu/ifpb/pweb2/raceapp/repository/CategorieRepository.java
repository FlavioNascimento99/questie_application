package br.edu.ifpb.pweb2.raceapp.repository;

import br.edu.ifpb.pweb2.raceapp.model.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {

    Optional<Categorie> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

}
