package br.com.emerson.dao.generics;

import java.util.List;

public interface IGenericDao<T> {

    T cadastrar(T entity);

    T buscarPorId(Long id);

    List<T> buscarTodos();

    void excluir(T entity);
}
