package fr.studi.app_springboot.controllers;
import fr.studi.app_springboot.repository.LivreRepository;
import fr.studi.app_springboot.pojo.Livre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping ("/livres") /** http://localhost:8080/livres **/
public class LivreController {
    @Autowired
    private LivreRepository livreRepository;

    @GetMapping
    public List<Livre> getAllLivres() {
        return livreRepository.findAll(); 
    }

    @GetMapping ("/{id}")
    public Livre getLivreById(@PathVariable Long id) {
        return livreRepository.findById(id).orElse(null);
    }

    @PostMapping()
    public Livre createLivre(@RequestBody Livre livre) {
        return livreRepository.save(livre);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivre(@PathVariable Long id) {
        livreRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
