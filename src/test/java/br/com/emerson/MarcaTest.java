package br.com.emerson;

import static org.junit.Assert.*;

import java.util.List;


import org.junit.After;
import org.junit.Test;

import br.com.emerson.dao.CarroDao;
import br.com.emerson.dao.MarcaDao;
import br.com.emerson.domain.Carro;
import br.com.emerson.domain.Marca;

public class MarcaTest {

    private CarroDao carroDao;
    private MarcaDao marcaDao;

    public MarcaTest() {
        carroDao = new CarroDao();
        marcaDao = new MarcaDao();
    }

    @After
    public void end() {
        List<Carro> carros = carroDao.buscarTodos();
        carros.forEach(c -> carroDao.excluir(c));

        List<Marca> marcas = marcaDao.buscarTodos();
        marcas.forEach(m -> marcaDao.excluir(m));
    }

    @Test
    public void cadastrarTest() {
        Marca marca = new Marca();
        marca.setNome("Honda");

        marca = marcaDao.cadastrar(marca);

        assertNotNull(marca);
        assertNotNull(marca.getId());
    }

    @Test
    public void buscarPorIdTest() {
        Marca marca = new Marca();
        marca.setNome("Honda");

        marca = marcaDao.cadastrar(marca);

        Marca marcaDB = marcaDao.buscarPorId(marca.getId());

        assertNotNull(marcaDB);
        assertEquals(marca.getId(), marcaDB.getId());
        assertEquals("Honda", marcaDB.getNome());
    }

    @Test
    public void buscarTodosTest() {
        Marca m1 = new Marca();
        m1.setNome("Honda");
        marcaDao.cadastrar(m1);

        Marca m2 = new Marca();
        m2.setNome("BMW");
        marcaDao.cadastrar(m2);

        List<Marca> marcas = marcaDao.buscarTodos();

        assertNotNull(marcas);
        assertTrue(marcas.size() >= 2);
    }

    @Test
    public void excluirTest() {
        Marca marca = new Marca();
        marca.setNome("Honda");

        marca = marcaDao.cadastrar(marca);

        Long id = marca.getId();

        marcaDao.excluir(marca);

        Marca marcaDB = marcaDao.buscarPorId(id);

        assertNull(marcaDB);
    }

    @Test
    public void buscarPorCarrosPorMarcaTest() {

        Marca m1 = new Marca();
        m1.setNome("Honda");
        marcaDao.cadastrar(m1);

        Marca m2 = new Marca();
        m2.setNome("BMW");
        marcaDao.cadastrar(m2);

        Carro c1 = new Carro();
        c1.setNome("Civic");
        c1.setAno(2026);
        c1.setMarca(m1);
        carroDao.cadastrar(c1);

        Carro c2 = new Carro();
        c2.setNome("HRV");
        c2.setAno(2026);
        c2.setMarca(m1);
        carroDao.cadastrar(c2);

        Carro c3 = new Carro();
        c3.setNome("X6");
        c3.setAno(2025);
        c3.setMarca(m2);
        carroDao.cadastrar(c3);

        List<Carro> carrosHonda = marcaDao.buscarCarrosPorMarca("Honda");

        assertEquals(2, carrosHonda.size());

    }

}
