package br.com.cupcake.repository;
import br.com.cupcake.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProdutoRepository extends JpaRepository<Produto,Long> { List<Produto> findByAtivoTrue(); }
