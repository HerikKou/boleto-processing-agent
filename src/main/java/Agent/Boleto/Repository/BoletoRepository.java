package Agent.Boleto.Repository;



import Agent.Boleto.Model.Boleto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoletoRepository extends JpaRepository<Boleto, Long> {
}