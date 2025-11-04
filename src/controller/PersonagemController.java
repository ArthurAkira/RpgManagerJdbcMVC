package controller;
import dao.PersonagemDao;
import model.Personagem;
import java.util.List;


public class PersonagemController {
    private PersonagemDao dao = new PersonagemDao();

    public void criarPersonagem(Personagem p) throws Exception {
        dao.salvar(p);
    }
    public void atualizarPersonagem(Personagem p) throws Exception{
        dao.atualizar(p);
    }
    public void deletarPersonagem(int id) throws Exception{
        dao.deletar(id);
    }
    public Personagem buscarPorId(int id) throws Exception{
        return dao.buscarPorId(id);
    }
    public List<Personagem> carregarPersonagens() throws Exception {
        return dao.listar();
    }
}
