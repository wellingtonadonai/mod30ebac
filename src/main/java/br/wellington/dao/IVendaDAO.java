/**
 * 
 */
package main.java.br.wellington.dao;

import main.java.br.wellington.dao.generic.IGenericDAO;
import main.java.br.wellington.domain.Venda;
import main.java.br.wellington.exceptions.DAOException;
import main.java.br.wellington.exceptions.TipoChaveNaoEncontradaException;

/**
 * @author FuturoDevMarcos
 *
 */
public interface IVendaDAO extends IGenericDAO<Venda, String> {

	public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException;
	
	public void cancelarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException;
}
