package fr.studi.app_springboot.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import fr.studi.app_springboot.pojo.Livre;

public interface LivreRepository extends JpaRepository<Livre, Long> {
    
}
