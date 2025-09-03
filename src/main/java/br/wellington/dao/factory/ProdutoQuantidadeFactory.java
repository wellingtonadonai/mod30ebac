/**
 * 
 */
package main.java.br.wellington.dao.factory;

import java.sql.ResultSet;
import java.sql.SQLException;

import main.java.br.wellington.domain.Produto;
import main.java.br.wellington.domain.ProdutoQuantidade;

/**
 * @author FuturoDevMarcos
 *
 */
public class ProdutoQuantidadeFactory {

	public static ProdutoQuantidade convert(ResultSet rs) throws SQLException {
		Produto prod = ProdutoFactory.convert(rs);
		ProdutoQuantidade prodQ = new ProdutoQuantidade();
		prodQ.setProduto(prod);
		prodQ.setId(rs.getLong("ID"));
		prodQ.setQuantidade(rs.getInt("QUANTIDADE"));
		prodQ.setValorTotal(rs.getBigDecimal("VALOR_TOTAL"));
		return prodQ;
	}
}
