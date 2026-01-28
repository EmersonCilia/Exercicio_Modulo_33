package br.com.emerson.dao;

import br.com.emerson.dao.generics.GenericDao;
import br.com.emerson.domain.Acessorios;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

public class AcessorioDao extends GenericDao<Acessorios> implements IAcessorioDao {

    public AcessorioDao() {
        super(Acessorios.class);
    }

    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("Exercicio33");

    public Acessorios buscarPorIdComCarros(Long id) {

        EntityManager em = EMF.createEntityManager();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT a FROM Acessorios a ");
            sb.append("LEFT JOIN FETCH a.carros ");
            sb.append("WHERE a.id = :id");

            TypedQuery<Acessorios> query =
                    em.createQuery(sb.toString(), Acessorios.class);

            query.setParameter("id", id);

            return query.getSingleResult();

        } finally {
            em.close();
        }
    }

}


