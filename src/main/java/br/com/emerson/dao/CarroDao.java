package br.com.emerson.dao;

import br.com.emerson.dao.generics.GenericDao;
import br.com.emerson.domain.Carro;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class CarroDao extends GenericDao<Carro> implements ICarroDao {

    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("Exercicio33");

    public CarroDao() {
        super(Carro.class);
    }

    @Override
    public List<Carro> buscarPorAno(Integer ano) {

        EntityManager em = EMF.createEntityManager();

        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT c FROM Carro c ");
            sb.append("WHERE c.ano = :ano");

            TypedQuery<Carro> query =
                    em.createQuery(sb.toString(), Carro.class);

            query.setParameter("ano", ano);

            return query.getResultList();
        } finally {
            em.close();
        }
    }

}