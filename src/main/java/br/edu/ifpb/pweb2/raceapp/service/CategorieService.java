package br.edu.ifpb.pweb2.raceapp.service;

import br.edu.ifpb.pweb2.raceapp.model.Categorie;
import br.edu.ifpb.pweb2.raceapp.repository.CategorieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategorieService {

    private final CategorieRepository categorieRepository;

    public List<Categorie> findAll() {
        return categorieRepository.findAll(Sort.by(Sort.Direction.ASC, "name"));
    }

    public Categorie findById(Long id) {
        return categorieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria nao encontrada"));
    }

    public Categorie save(Categorie categorie) {
        return categorieRepository.save(categorie);
    }

    public boolean existsByNameIgnoreCase(String name) {
        return categorieRepository.existsByNameIgnoreCase(name);
    }

}
