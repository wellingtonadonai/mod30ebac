/**
 * 
 */
package main.java.br.wellington.services;

import main.java.br.wellington.dao.IProdutoDAO;
import main.java.br.wellington.domain.Produto;
import main.java.br.wellington.services.generic.GenericService;

/**
 * @author rodrigo.pires
 *
 */
public class ProdutoService extends GenericService<Produto, String> implements IProdutoService {

	public ProdutoService(IProdutoDAO dao) {
		super(dao);
	}

}
