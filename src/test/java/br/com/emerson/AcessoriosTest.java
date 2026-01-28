package br.com.emerson;

import static org.junit.Assert.*;

import java.util.List;


import org.junit.After;
import org.junit.Test;

import br.com.emerson.dao.AcessorioDao;
import br.com.emerson.dao.CarroDao;
import br.com.emerson.dao.MarcaDao;
import br.com.emerson.domain.Acessorios;
import br.com.emerson.domain.Carro;
import br.com.emerson.domain.Marca;

public class AcessoriosTest {

    private AcessorioDao acessorioDao;
    private CarroDao carroDao;
    private MarcaDao marcaDao;

    public AcessoriosTest() {
        acessorioDao = new AcessorioDao();
        carroDao = new CarroDao();
        marcaDao = new MarcaDao();
    }

    @After
    public void end() {

        List<Acessorios> acessorios = acessorioDao.buscarTodos();
        acessorios.forEach(a -> acessorioDao.excluir(a));

        List<Carro> carros = carroDao.buscarTodos();
        carros.forEach(c -> carroDao.excluir(c));

        List<Marca> marcas = marcaDao.buscarTodos();
        marcas.forEach(m -> marcaDao.excluir(m));
    }


    @Test
    public void cadastrarTest() {
        Acessorios acessorio = new Acessorios();
        acessorio.setNome("Ar Condicionado");

        acessorio = acessorioDao.cadastrar(acessorio);

        assertNotNull(acessorio);
        assertNotNull(acessorio.getId());
    }

    @Test
    public void buscarPorIdTest() {
        Acessorios acessorio = new Acessorios();
        acessorio.setNome("Ar Condicionado");

        acessorio = acessorioDao.cadastrar(acessorio);

        Acessorios acessorioDB =
                acessorioDao.buscarPorId(acessorio.getId());

        assertNotNull(acessorioDB);
        assertEquals("Ar Condicionado", acessorioDB.getNome());
    }

    @Test
    public void buscarTodosTest() {
        Acessorios a1 = new Acessorios();
        a1.setNome("Ar Condicionado");
        acessorioDao.cadastrar(a1);

        Acessorios a2 = new Acessorios();
        a2.setNome("Airbag");
        acessorioDao.cadastrar(a2);

        List<Acessorios> lista = acessorioDao.buscarTodos();

        assertNotNull(lista);
        assertTrue(lista.size() >= 2);
    }

    @Test
    public void excluirTest() {
        Acessorios acessorio = new Acessorios();
        acessorio.setNome("Ar Condicionado");

        acessorio = acessorioDao.cadastrar(acessorio);

        Long id = acessorio.getId();

        acessorioDao.excluir(acessorio);

        Acessorios acessorioDB =
                acessorioDao.buscarPorId(id);

        assertNull(acessorioDB);
    }

    @Test
    public void associarCarroComAcessorioTest() {

        Marca marca = new Marca();
        marca.setNome("Honda");
        marca = marcaDao.cadastrar(marca);

        Carro carro = new Carro();
        carro.setNome("Civic");
        carro.setAno(2026);
        carro.setMarca(marca);
        carro = carroDao.cadastrar(carro);

        Acessorios acessorio = new Acessorios();
        acessorio.setNome("Ar Condicionado");
        acessorio.setCarros(List.of(carro));
        acessorio = acessorioDao.cadastrar(acessorio);

        Acessorios acessorioDB =
                acessorioDao.buscarPorIdComCarros(acessorio.getId());


        assertNotNull(acessorioDB.getCarros());
        assertEquals(1, acessorioDB.getCarros().size());
    }

}
