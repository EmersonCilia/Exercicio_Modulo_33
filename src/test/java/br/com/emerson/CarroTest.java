package br.com.emerson;

import static org.junit.Assert.*;

import java.util.List;


import org.junit.After;
import org.junit.Test;

import br.com.emerson.dao.MarcaDao;
import br.com.emerson.dao.CarroDao;
import br.com.emerson.domain.Carro;
import br.com.emerson.domain.Marca;

public class CarroTest {

    private CarroDao carroDao;
    private MarcaDao marcaDao;

    public CarroTest() {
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
        Marca marca = criarMarca("Honda");

        Carro carro = new Carro();
        carro.setNome("Civic");
        carro.setAno(2026);
        carro.setMarca(marca);

        carro = carroDao.cadastrar(carro);

        assertNotNull(carro);
        assertNotNull(carro.getId());
    }

    @Test
    public void buscarPorIdTest() {
        Marca marca = criarMarca("Honda");

        Carro carro = new Carro();
        carro.setNome("Civic");
        carro.setAno(2026);
        carro.setMarca(marca);

        carro = carroDao.cadastrar(carro);

        Carro carroDB = carroDao.buscarPorId(carro.getId());

        assertNotNull(carroDB);
        assertEquals(carro.getId(), carroDB.getId());
        assertEquals("Civic", carroDB.getNome());
    }

    @Test
    public void buscarPorAnoTest() {
        Marca marca = criarMarca("Honda");

        Carro c1 = new Carro();
        c1.setNome("Civic");
        c1.setAno(2026);
        c1.setMarca(marca);
        carroDao.cadastrar(c1);

        Carro c2 = new Carro();
        c2.setNome("HRV");
        c2.setAno(2026);
        c2.setMarca(marca);
        carroDao.cadastrar(c2);

        Carro c3 = new Carro();
        c3.setNome("Fit");
        c3.setAno(2019);
        c3.setMarca(marca);
        carroDao.cadastrar(c3);

        List<Carro> carros2026 = carroDao.buscarPorAno(2026);

        assertNotNull(carros2026);
        assertEquals(2, carros2026.size());

        for (Carro carro : carros2026) {
            assertEquals(Integer.valueOf(2026), carro.getAno());
        }
    }


    @Test
    public void buscarTodosTest() {
        Marca marca = criarMarca("Honda");

        Carro carro = new Carro();
        carro.setNome("Civic");
        carro.setAno(2026);
        carro.setMarca(marca);
        carroDao.cadastrar(carro);

        Carro carro2 = new Carro();
        carro2.setNome("HRV");
        carro2.setAno(2023);
        carro2.setMarca(marca);
        carroDao.cadastrar(carro2);

        List<Carro> carros = carroDao.buscarTodos();

        assertNotNull(carros);
        assertTrue(carros.size() >= 2);
    }

    @Test
    public void excluirTest() {
        Marca marca = criarMarca("Honda");

        Carro carro = new Carro();
        carro.setNome("Civic");
        carro.setAno(2026);
        carro.setMarca(marca);

        carro = carroDao.cadastrar(carro);

        Long id = carro.getId();

        carroDao.excluir(carro);

        Carro carroDB = carroDao.buscarPorId(id);

        assertNull(carroDB);
    }

    private Marca criarMarca(String nome) {
        Marca marca = new Marca();
        marca.setNome(nome);
        return marcaDao.cadastrar(marca);
    }
}
