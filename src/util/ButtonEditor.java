package util;

import dao.MissaoDAO;
import dao.PersonagemDao;
import model.Missao;
import model.Personagem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ButtonEditor extends DefaultCellEditor {

    private JButton button;
    private String nomeMissao; // nome da missão na linha
    private boolean clicked;

    private Personagem personagem;
    private JTable tabela;
    private JLabel lblDinheiro;
    private MissaoDAO missaoDAO;
    private PersonagemDao personagemDao;

    public ButtonEditor(JCheckBox checkBox, Personagem personagem,
                        JTable tabela, JLabel lblDinheiro,
                        MissaoDAO missaoDAO, PersonagemDao personagemDao) {

        super(checkBox);
        this.personagem = personagem;
        this.tabela = tabela;
        this.lblDinheiro = lblDinheiro;
        this.missaoDAO = missaoDAO;
        this.personagemDao = personagemDao;

        button = new JButton("Concluir");
        button.addActionListener(this::botaoClicado);
    }

    private void botaoClicado(ActionEvent e) {
        try {
            // ✅ Recupera o nome da missão pela linha
            int row = tabela.getSelectedRow();
            nomeMissao = tabela.getValueAt(row, 0).toString();

            // ✅ Busca a missão real no banco
            Missao m = missaoDAO.buscarPorNomeEPersonagem(nomeMissao, personagem.getId());
            if (m == null) {
                JOptionPane.showMessageDialog(null, "Missão não encontrada.");
                return;
            }

            // ✅ Extrai recompensa (já que você salvou como String)
            int recompensa = Integer.parseInt(m.getRecompensa());

            // ✅ Atualiza dinheiro do personagem
            personagem.setDinheiro(personagem.getDinheiro() + recompensa);
            personagemDao.atualizar(personagem);

            lblDinheiro.setText("Dinheiro: " + personagem.getDinheiro());

            // ✅ Remove missão do banco
            missaoDAO.deletar(m.getIdMissao());

            // ✅ Remove linha da tabela
            ((DefaultTableModel) tabela.getModel()).removeRow(row);

            JOptionPane.showMessageDialog(null,
                    "Missão concluída!\n+" + recompensa + " de dinheiro");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao concluir missão: " + ex.getMessage());
        }
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
                                                 boolean isSelected, int row, int col) {
        nomeMissao = table.getValueAt(row, 0).toString();
        clicked = true;
        return button;
    }

    @Override
    public Object getCellEditorValue() {
        return "Concluir";
    }
}
