package view;

import controller.PersonagemController;
import model.Personagem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.PlainDocument;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.List;

public class MenuFrame extends JFrame{
    private JTable tabela;
    private DefaultTableModel modelo;
    private JComboBox<String> filtroClasse, filtroNivel, filtroRaca;
    private JTextField campoBusca;
    private final PersonagemController controller = new PersonagemController();

    public MenuFrame(){
        setTitle("Rpg Manager");
        setSize(900,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color corFundo = new Color(25,25,35);
        Color corTopo = new Color(35,35,50);
        Color corDestaque = new Color(100,130,255);
        Color corTexto = new Color(230,230,240);
        Color corBotao = new Color(45,45,60);

        getContentPane().setBackground(corFundo);
        setLayout(new BorderLayout(5,5));

        JPanel topo = new JPanel(new BorderLayout());
        JLabel title = new JLabel("⚔️ RPG SYSTEM");
        title.setFont(new Font("Serif", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(10,20,10,10));
        topo.add(title, BorderLayout.WEST);
        topo.setBackground(corTopo);
        title.setForeground(corDestaque);
        add(topo, BorderLayout.NORTH);

        String[] colunas = {"ID","Nome","Classe","Raça","Nivel","Ações"};
        modelo = new DefaultTableModel(colunas,0){ public boolean isCellEditable(int row, int column){return false;} };
        tabela = new JTable(modelo);
        tabela.setRowHeight(30);
        tabela.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tabela.setForeground(corTexto);
        tabela.setBackground(new Color(30, 30, 45));
        tabela.setSelectionBackground(corDestaque);
        tabela.setSelectionForeground(Color.BLACK);
        tabela.getTableHeader().setBackground(corTopo);
        tabela.getTableHeader().setForeground(corTexto);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.getViewport().setBackground(corFundo);
        add(scroll, BorderLayout.CENTER);

        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelAcoes.setBackground(corFundo);

        JButton btnNovoPer = new JButton("+ Novo Personagem ");
        estilizarBotao(btnNovoPer, corBotao, corTexto, corDestaque);
        painelAcoes.add(btnNovoPer);

        painelAcoes.add(new JLabel(" | Buscar: "));
        campoBusca = new JTextField(15);
        campoBusca.setBackground(new Color(40,40,55));
        campoBusca.setForeground(corTexto);
        campoBusca.setCaretColor(corDestaque);
        painelAcoes.add(campoBusca);

        JButton btnBuscar = new JButton("🔍");
        estilizarBotao(btnBuscar, corBotao, corTexto, corDestaque);
        painelAcoes.add(btnBuscar);

        painelAcoes.add(new JLabel(" | Filtros: "));
        painelAcoes.setForeground(corTexto);

        filtroClasse = new JComboBox<>(new String[]{"Todas", "Mago", "Guerreiro", "Arqueiro", "Paladino"});
        filtroNivel = new JComboBox<>(new String[]{"Todos", "1-5", "6-10", "11-20"});
        filtroRaca = new JComboBox<>(new String[]{"Todas", "Humano", "Elfo", "Anão"});
        estilizarCombo(filtroClasse, corBotao, corTexto);
        estilizarCombo(filtroNivel, corBotao, corTexto);
        estilizarCombo(filtroRaca, corBotao, corTexto);

        painelAcoes.add(filtroClasse);
        painelAcoes.add(filtroNivel);
        painelAcoes.add(filtroRaca);
        add(painelAcoes, BorderLayout.SOUTH);

        atualizarTabela();

        ActionListener filtroListener = e -> atualizarTabela();
        filtroClasse.addActionListener(filtroListener);
        filtroNivel.addActionListener(filtroListener);
        filtroRaca.addActionListener(filtroListener);
        btnBuscar.addActionListener(filtroListener);
        campoBusca.addKeyListener(new KeyAdapter() { public void keyReleased(KeyEvent e) { atualizarTabela(); } });

        btnNovoPer.addActionListener(e -> abrirFicha(null));

        tabela.addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent e) {
                int linha = tabela.rowAtPoint(e.getPoint());
                int coluna = tabela.columnAtPoint(e.getPoint());
                if (linha < 0) return;
                if(coluna == 5){ // Ações
                    int id = (int) modelo.getValueAt(linha,0);
                    try {
                        Personagem p = controller.buscarPorId(id);
                        new TelaPersonagem(p);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(MenuFrame.this, "Erro ao abrir ficha: " + ex.getMessage());
                    }
                }
            }
        });

        setVisible(true);
    }

    private void atualizarTabela(){
        modelo.setRowCount(0);
        try {
            List<Personagem> personagens = controller.carregarPersonagens();
            String classeSel  = filtroClasse.getSelectedItem() == null ? "Todas" : filtroClasse.getSelectedItem().toString();
            String racaSel = filtroRaca.getSelectedItem() == null ? "Todas" : filtroRaca.getSelectedItem().toString();
            String nivelSel = filtroNivel.getSelectedItem() == null ? "Todos" : filtroNivel.getSelectedItem().toString();
            String busca = campoBusca.getText().trim().toLowerCase();

            for(Personagem p : personagens) {
                boolean okNome = busca.isEmpty() || p.getNome().toLowerCase().contains(busca);
                boolean okClasse = classeSel.equals("Todas") || (p.getClasse() != null && p.getClasse().equals(classeSel));
                boolean okRaca = racaSel.equals("Todas") || (p.getRaca() != null && p.getRaca().equals(racaSel));
                boolean okNivel = switch (nivelSel) {
                    case "1-5" -> (p.getNivel() >= 1) && (p.getNivel() <= 5);
                    case "6-10" -> p.getNivel() >= 6 && p.getNivel() <= 10;
                    case "11-20" -> p.getNivel() >= 11 && p.getNivel() <= 20;
                    default -> true;
                };

                if (okNome && okClasse && okRaca && okNivel)
                    modelo.addRow(new Object[]{p.getId(), p.getNome(), p.getClasse(), p.getRaca(), p.getNivel(), "▶ Abrir"});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar personagens: " + e.getMessage());
        }
    }

    public void abrirFicha(Personagem existente){
        // ======== Cores ========
        Color fundo = new Color(25, 25, 35);
        Color painel = new Color(35, 35, 50);
        Color destaque = new Color(120, 150, 255);
        Color texto = new Color(230, 230, 240);

        JDialog dialog = new JDialog(this, existente == null ? "Novo Personagem" : "Editar Personagem", true);
        dialog.setSize(460, 460);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(fundo);

        // Painel central estilizado
        JPanel content = new JPanel(new GridLayout(9, 2, 8, 8));
        content.setBackground(painel);
        content.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        dialog.add(content);

        // ======== Componentes ========
        JTextField txtNome = new JTextField();
        JComboBox<String> cbClasse = new JComboBox<>(new String[]{"Guerreiro","Mago","Arqueiro","Paladino"});
        JComboBox<String> cbRaca = new JComboBox<>(new String[]{"Humano","Elfo","Anão"});
        JTextField txtNivel = new JTextField();
        JTextField txtIdade = new JTextField();
        JComboBox<String> cbGenero = new JComboBox<>(new String[]{"Masculino", "Feminino", "Outro"});
        ((PlainDocument) txtNivel.getDocument()).setDocumentFilter(new SomenteNumero());
        ((PlainDocument) txtIdade.getDocument()).setDocumentFilter(new SomenteNumero());

        JLabel lblImagem = new JLabel("Nenhuma imagem");
        JButton btnImagem = new JButton("Escolher Imagem");
        final String[] caminhoImagem = {null};

        // Estilizar Labels
        UIManager.put("Label.foreground", texto);

        // Estilizar caixas de texto e combos
        JTextField[] campos = {txtNome, txtNivel, txtIdade};
        for (JTextField c : campos) {
            c.setBackground(new Color(45, 45, 60));
            c.setForeground(texto);
            c.setCaretColor(texto);
            c.setBorder(BorderFactory.createLineBorder(destaque));
        }

        JComboBox[] combos = {cbClasse, cbRaca, cbGenero};
        for (JComboBox combo : combos){
            combo.setBackground(new Color(45, 45, 60));
            combo.setForeground(texto);
            combo.setBorder(BorderFactory.createLineBorder(destaque));
        }

        lblImagem.setForeground(texto);

        // Estilizar botões
        JButton btnSalvar = new JButton("Salvar");
        JButton btnDeletar = new JButton("Deletar");

        JButton[] botoes = {btnImagem, btnSalvar, btnDeletar};
        for (JButton b : botoes){
            b.setBackground(destaque);
            b.setForeground(Color.BLACK);
            b.setFocusPainted(false);
            b.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        }

        // Escolher imagem
        btnImagem.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(dialog) == JFileChooser.APPROVE_OPTION){
                File file = fc.getSelectedFile();
                caminhoImagem[0] = file.getAbsolutePath();
                lblImagem.setText(file.getName());
            }
        });

        // Preencher dados se estiver editando
        if (existente != null){
            txtNome.setText(existente.getNome());
            cbClasse.setSelectedItem(existente.getClasse());
            cbRaca.setSelectedItem(existente.getRaca());
            txtNivel.setText(String.valueOf(existente.getNivel()));
            txtIdade.setText(String.valueOf(existente.getIdade()));
            cbGenero.setSelectedItem(existente.getGenero());
            if (existente.getImagePath() != null) lblImagem.setText(existente.getImagePath());
            caminhoImagem[0] = existente.getImagePath();
        }

        // ======== Eventos ========
        btnSalvar.addActionListener(e -> {
            try {
                String nome = txtNome.getText();
                String classe = (String) cbClasse.getSelectedItem();
                String raca = (String) cbRaca.getSelectedItem();
                int nivel = Integer.parseInt(txtNivel.getText());
                int idade = Integer.parseInt(txtIdade.getText());
                String genero = (String) cbGenero.getSelectedItem();

                if (nome.isBlank()) throw new Exception("Nome vazio");

                if (existente == null){
                    Personagem p = new Personagem(nome, classe, raca, nivel, genero, idade, caminhoImagem[0], 50);
                    controller.criarPersonagem(p);
                } else {
                    existente.setNome(nome);
                    existente.setClasse(classe);
                    existente.setRaca(raca);
                    existente.setNivel(nivel);
                    existente.setIdade(idade);
                    existente.setGenero(genero);
                    existente.setImagePath(caminhoImagem[0]);
                    controller.atualizarPersonagem(existente);
                }

                atualizarTabela();
                dialog.dispose();
            } catch (Exception ex){
                JOptionPane.showMessageDialog(dialog,"Erro ao salvar: " + ex.getMessage());
            }
        });

        btnDeletar.addActionListener(e -> {
            if (existente == null) {
                JOptionPane.showMessageDialog(dialog, "Somente personagens salvos podem ser deletados.");
                return;
            }
            int opc = JOptionPane.showConfirmDialog(dialog, "Deletar este personagem?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (opc == JOptionPane.YES_OPTION) {
                try {
                    controller.deletarPersonagem(existente.getId());
                    atualizarTabela();
                    dialog.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "Erro ao deletar: " + ex.getMessage());
                }
            }
        });

        // Adicionar ao painel estilizado
        content.add(new JLabel("Nome:")); content.add(txtNome);
        content.add(new JLabel("Classe:")); content.add(cbClasse);
        content.add(new JLabel("Raça:")); content.add(cbRaca);
        content.add(new JLabel("Nível:")); content.add(txtNivel);
        content.add(new JLabel("Idade:")); content.add(txtIdade);
        content.add(new JLabel("Gênero:")); content.add(cbGenero);
        content.add(btnImagem); content.add(lblImagem);
        content.add(btnSalvar);

        dialog.setVisible(true);
    }

    private void estilizarBotao(JButton btn, Color fundo, Color texto, Color destaque) {
        btn.setBackground(fundo);
        btn.setForeground(texto);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(destaque, 1, true));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(destaque); btn.setForeground(Color.BLACK); }
            public void mouseExited(MouseEvent e) { btn.setBackground(fundo); btn.setForeground(texto); }
        });
    }

    private void estilizarCombo(JComboBox<?> combo, Color fundo, Color texto) {
        combo.setBackground(fundo);
        combo.setForeground(texto);
        combo.setFocusable(false);
    }

    class SomenteNumero extends javax.swing.text.DocumentFilter{
        @Override
        public void insertString(FilterBypass fb, int offset, String string, javax.swing.text.AttributeSet attr) throws javax.swing.text.BadLocationException{
            if (string.matches("\\d+")){
                super.insertString(fb,offset,string,attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, javax.swing.text.AttributeSet attrs) throws javax.swing.text.BadLocationException{
            if (text.matches("\\d*")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }
}
