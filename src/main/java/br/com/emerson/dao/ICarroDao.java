package br.com.emerson.dao;

import br.com.emerson.dao.generics.IGenericDao;
import br.com.emerson.domain.Carro;

import java.util.List;

public interface ICarroDao extends IGenericDao<Carro> {

    List<Carro> buscarPorAno(Integer ano);
}
