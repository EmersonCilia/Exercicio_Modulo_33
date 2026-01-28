package br.com.emerson.dao.generics;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

public class GenericDao<T> implements IGenericDao<T> {

    private Class<T> clazz;

    public GenericDao(Class<T> clazz) {
        this.clazz = clazz;
    }

    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("Exercicio33");

    @Override
    public T cadastrar(T entity) {
        EntityManager em = EMF.createEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
            return entity;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public T buscarPorId(Long id) {
        EntityManager em = EMF.createEntityManager();

        try {
            return em.find(clazz, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<T> buscarTodos() {
        EntityManager em = EMF.createEntityManager();

        try {
            CriteriaBuilder builder = em.getCriteriaBuilder();
            CriteriaQuery<T> query = builder.createQuery(clazz);
            Root<T> root = query.from(clazz);
            query.select(root);

            return em.createQuery(query).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public void excluir(T entity) {
        EntityManager em = EMF.createEntityManager();

        try {
            em.getTransaction().begin();
            T merged = em.merge(entity);
            em.remove(merged);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}


