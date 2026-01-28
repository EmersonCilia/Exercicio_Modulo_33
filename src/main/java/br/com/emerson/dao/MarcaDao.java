package br.com.emerson.dao;

import br.com.emerson.dao.generics.GenericDao;
import br.com.emerson.domain.Carro;
import br.com.emerson.domain.Marca;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class MarcaDao extends GenericDao<Marca> implements IMarcaDao{
    public MarcaDao() {
        super(Marca.class);
    }

    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("Exercicio33");

    public List<Carro> buscarCarrosPorMarca(String nomeMarca) {

        EntityManager em = EMF.createEntityManager();

        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT c FROM Carro c ");
            sb.append("WHERE c.marca.nome = :nomeMarca");

            TypedQuery<Carro> query =
                    em.createQuery(sb.toString(), Carro.class);

            query.setParameter("nomeMarca", nomeMarca);

            return query.getResultList();

        } finally {
            em.close();
        }
    }
}