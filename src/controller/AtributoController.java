package controller;

import dao.AtributoDAO;
import model.Atributo;
import java.util.List;

public class AtributoController {
    private AtributoDAO dao;

    public AtributoController() throws Exception {
        // Inicializa o DAO que já conecta ao banco
        dao = new AtributoDAO();
    }

    public void criar(Atributo a) throws Exception {
        dao.criar(a);
    }

    public void atualizar(Atributo a) throws Exception {
        dao.atualizar(a);
    }

    public List<Atributo> listarPorPersonagem(int personagemId) throws Exception {
        return dao.listarPorPersonagem(personagemId);
    }
}
