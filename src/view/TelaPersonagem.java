package view;

import dao.AtributoDAO;
import dao.InventarioDAO;
import dao.MissaoDAO;
import dao.PersonagemDao;
import model.Atributo;
import model.Inventario;
import model.Missao;
import model.Personagem;
import util.ButtonEditor;
import util.ButtonRenderer;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class TelaPersonagem extends JFrame {
    private Personagem personagem;
    private JTable tabelaInv, tabelaMis;
    private DefaultTableModel modeloInv, modeloMis;
    private JLabel lblDinheiro;
    private InventarioDAO inventarioDAO = new InventarioDAO();
    private MissaoDAO missaoDAO = new MissaoDAO();

    private final Color corFundo = new Color(25, 25, 35);
    private final Color corPainel = new Color(35, 35, 50);
    private final Color corDestaque = new Color(100, 130, 255);
    private final Color corTexto = new Color(230, 230, 240);

    public TelaPersonagem(Personagem p) throws IOException {
        this.personagem = p;

        setTitle("Ficha de " + p.getNome());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1200, 650);
        setLocationRelativeTo(null);
        getContentPane().setBackground(corFundo);
        setLayout(new GridLayout(1, 3, 10, 10));

        // ======== Esquerda: Aparência ========
        JPanel esquerda = new JPanel(new BorderLayout());
        esquerda.setBackground(corPainel);
        JLabel lblImagem;
        if (p.getImagePath() != null) {
            ImageIcon icone = new ImageIcon(p.getImagePath());
            int largura = 300;
            int altura = (icone.getIconHeight() * largura) / icone.getIconWidth();
            Image img = icone.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
            lblImagem = new JLabel(new ImageIcon(img));
        } else {
            lblImagem = new JLabel("[Sem imagem]", SwingConstants.CENTER);
        }
        lblImagem.setForeground(corTexto);
        lblImagem.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(corDestaque),
                "Aparencia", 0, 0, new Font("Segoe UI", Font.BOLD, 14), corDestaque
        ));
        esquerda.add(lblImagem, BorderLayout.CENTER);

        // ======== Centro: Detalhes e Atributos ========
        JPanel centro = new JPanel(new GridLayout(2, 1, 10, 10));
        centro.setBackground(corFundo);

        // Painel detalhes
        JPanel detalhes = new JPanel();
        detalhes.setLayout(new BoxLayout(detalhes, BoxLayout.Y_AXIS));
        detalhes.setBackground(corPainel);
        detalhes.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(corDestaque),
                "Detalhes do Personagem", 0, 0, new Font("Segoe UI", Font.BOLD, 14), corDestaque
        ));

        detalhes.add(criarLabel("Nome: " + p.getNome(), corTexto, 14f));
        detalhes.add(criarLabel("Classe: " + p.getClasse(), corTexto, 14f));
        detalhes.add(criarLabel("Raça: " + p.getRaca(), corTexto, 14f));
        detalhes.add(criarLabel("Nível: " + p.getNivel(), corTexto, 14f));
        detalhes.add(criarLabel("Gênero: " + p.getGenero(), corTexto, 14f));
        detalhes.add(criarLabel("Idade: " + p.getIdade(), corTexto, 14f));

        lblDinheiro = criarLabel("Dinheiro: " + p.getDinheiro() + " Ouro", corTexto, 14f);
        detalhes.add(lblDinheiro);
        centro.add(detalhes);

        // Painel atributos
        try {
            AtributoDAO atributoDAO = new AtributoDAO();
            List<Atributo> listaAtributos = atributoDAO.listarPorPersonagem(personagem.getId());

            Atributo atributosPersonagem;
            if (listaAtributos.isEmpty()) {
                atributosPersonagem = new Atributo();
                atributosPersonagem.setPersonagemId(personagem.getId());
                atributosPersonagem.setForca(0);
                atributosPersonagem.setDestreza(0);
                atributosPersonagem.setInteligencia(0);
                atributosPersonagem.setConstituicao(0);
                atributosPersonagem.setCarisma(0);
                atributoDAO.criar(atributosPersonagem);
            } else {
                atributosPersonagem = listaAtributos.get(0);
            }

            JPanel painelAtributos = criarPainelAtributos(corPainel, corDestaque, corTexto, atributosPersonagem, atributoDAO);
            centro.add(painelAtributos);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar atributos: " + e.getMessage());
        }

        // ======== Direita: Inventário e Missões ========
        JPanel direita = new JPanel(new GridLayout(2, 1, 10, 10));
        direita.setBackground(corFundo);

        // Inventário
        modeloInv = new DefaultTableModel(new String[]{"Nome", "Tipo", "Raridade", "Qtd"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return true; }
        };
        tabelaInv = new JTable(modeloInv);
        carregarInventario();

        JScrollPane scrollInv = new JScrollPane(tabelaInv);
        tabelaInv.setBackground(corPainel);
        tabelaInv.setForeground(corTexto);
        tabelaInv.setSelectionBackground(corDestaque);
        tabelaInv.setSelectionForeground(Color.BLACK);
        tabelaInv.getTableHeader().setBackground(corFundo);
        tabelaInv.getTableHeader().setForeground(corTexto);
        scrollInv.getViewport().setBackground(corPainel);
        scrollInv.setBackground(corPainel);
        // painel para inventário com botão em cima
        JPanel invPanel = new JPanel(new BorderLayout());
        invPanel.setBackground(corFundo);
        /*JButton btnAddItem = new JButton("+ Item");
        btnAddItem.setBackground(corDestaque);
        btnAddItem.setForeground(Color.BLACK);
        btnAddItem.setFocusPainted(false);
        btnAddItem.addActionListener(e -> abrirDialogItem());

         */
        JPanel topInv = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topInv.setBackground(corFundo);
        //topInv.add(btnAddItem);
        invPanel.add(topInv, BorderLayout.NORTH);
        invPanel.add(scrollInv, BorderLayout.CENTER);

        invPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(corDestaque),
                "Inventário", 0, 0, new Font("Segoe UI", Font.BOLD, 14), corDestaque
        ));

        direita.add(invPanel);

        // Missões (sem Status - apenas Título, Recompensa, Concluir)
        modeloMis = new DefaultTableModel(new String[]{"Título", "Recompensa", "Concluir"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return column == 2; }
        };
        tabelaMis = new JTable(modeloMis);
        carregarMissoes();

        tabelaMis.getColumn("Concluir").setCellRenderer(new ButtonRenderer());
        tabelaMis.getColumn("Concluir").setCellEditor(
                new ButtonEditor(new JCheckBox(), personagem, tabelaMis, lblDinheiro, missaoDAO, new PersonagemDao())
        );

        JScrollPane scrollMis = new JScrollPane(tabelaMis);
        tabelaMis.setBackground(corPainel);
        tabelaMis.setForeground(corTexto);
        tabelaMis.setSelectionBackground(corDestaque);
        tabelaMis.setSelectionForeground(Color.BLACK);
        tabelaMis.getTableHeader().setBackground(corFundo);
        tabelaMis.getTableHeader().setForeground(corTexto);
        scrollMis.getViewport().setBackground(corPainel);
        scrollMis.setBackground(corPainel);
        scrollMis.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(corDestaque),
                "Missões", 0, 0, new Font("Segoe UI", Font.BOLD, 14), corDestaque
        ));
        direita.add(scrollMis);

        add(esquerda);
        add(centro);
        add(direita);

        setVisible(true);
    }

    // ======== Criar painel de atributos ========
    private JPanel criarPainelAtributos(Color corPainel, Color corDestaque, Color corTexto, Atributo atributosPersonagem, AtributoDAO atributoDAO) {
        JPanel atributosPanel = new JPanel();
        atributosPanel.setLayout(new BoxLayout(atributosPanel, BoxLayout.Y_AXIS));
        atributosPanel.setBackground(corPainel);
        atributosPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(corDestaque),
                "Atributos", 0, 0, new Font("Segoe UI", Font.BOLD, 14), corDestaque
        ));

        // Total de pontos disponíveis
        int pontosTotais = personagem.getNivel() * 5;
        int pontosUsados = atributosPersonagem.getForca() + atributosPersonagem.getDestreza() +
                atributosPersonagem.getInteligencia() + atributosPersonagem.getConstituicao() +
                atributosPersonagem.getCarisma();
        int pontosRestantes = pontosTotais - pontosUsados;

        JLabel lblPontosRestantes = new JLabel("Pontos restantes: " + pontosRestantes);
        lblPontosRestantes.setForeground(corTexto);
        lblPontosRestantes.setFont(lblPontosRestantes.getFont().deriveFont(14f));
        atributosPanel.add(lblPontosRestantes);

        atributosPanel.add(criarLinhaAtributo("Força", atributosPersonagem, "forca", corTexto, lblPontosRestantes, atributoDAO, pontosTotais));
        atributosPanel.add(criarLinhaAtributo("Destreza", atributosPersonagem, "destreza", corTexto, lblPontosRestantes, atributoDAO, pontosTotais));
        atributosPanel.add(criarLinhaAtributo("Inteligência", atributosPersonagem, "inteligencia", corTexto, lblPontosRestantes, atributoDAO, pontosTotais));
        atributosPanel.add(criarLinhaAtributo("Constituição", atributosPersonagem, "constituicao", corTexto, lblPontosRestantes, atributoDAO, pontosTotais));
        atributosPanel.add(criarLinhaAtributo("Carisma", atributosPersonagem, "carisma", corTexto, lblPontosRestantes, atributoDAO, pontosTotais));

        return atributosPanel;
    }

    private JPanel criarLinhaAtributo(String nome, Atributo atributos, String campo, Color corTexto, JLabel lblPontosRestantes, AtributoDAO atributoDAO, int pontosTotais) {
        JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT));
        linha.setBackground(corPainel);

        final int[] valorAtual = { switch (campo) {
            case "forca" -> atributos.getForca();
            case "destreza" -> atributos.getDestreza();
            case "inteligencia" -> atributos.getInteligencia();
            case "constituicao" -> atributos.getConstituicao();
            case "carisma" -> atributos.getCarisma();
            default -> 0;
        }};

        JLabel lbl = new JLabel(nome + ": " + valorAtual[0]);
        lbl.setForeground(corTexto);
        lbl.setFont(lbl.getFont().deriveFont(14f));

        JButton btnMais = new JButton("[+1]");
        btnMais.setBackground(corFundo);
        btnMais.setForeground(corTexto);
        btnMais.setFocusPainted(false);
        btnMais.setBorder(BorderFactory.createLineBorder(corDestaque));

        btnMais.addActionListener(e -> {
            int pontosRestantes = Integer.parseInt(lblPontosRestantes.getText().replaceAll("\\D+", ""));
            if (pontosRestantes > 0) {
                valorAtual[0]++;
                lbl.setText(nome + ": " + valorAtual[0]);
                lblPontosRestantes.setText("Pontos restantes: " + (pontosRestantes - 1));

                switch (campo) {
                    case "forca" -> atributos.setForca(valorAtual[0]);
                    case "destreza" -> atributos.setDestreza(valorAtual[0]);
                    case "inteligencia" -> atributos.setInteligencia(valorAtual[0]);
                    case "constituicao" -> atributos.setConstituicao(valorAtual[0]);
                    case "carisma" -> atributos.setCarisma(valorAtual[0]);
                }

                try {
                    atributoDAO.atualizar(atributos);
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(linha, "Erro ao salvar atributo: " + ex.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(linha, "Você não possui mais pontos para gastar!");
            }
        });

        linha.add(lbl);
        linha.add(btnMais);
        return linha;
    }

    private JLabel criarLabel(String texto, Color cor, float tamanhoFonte) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(cor);
        lbl.setFont(lbl.getFont().deriveFont(tamanhoFonte));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private void carregarInventario() {
        try {
            modeloInv.setRowCount(0);
            List<Inventario> lista = inventarioDAO.listarPorPersonagem(personagem.getId());
            for (Inventario i : lista) {
                modeloInv.addRow(new Object[]{i.getNomeItem(), i.getTipo(), i.getRaridade(), i.getQuantidade()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar inventário: " + e.getMessage());
        }
    }

    private void carregarMissoes() {
        try {
            modeloMis.setRowCount(0);
            List<Missao> lista = missaoDAO.listarPorPersonagem(personagem.getId());
            for (Missao m : lista) {
                String recompensa = m.getRecompensa() == null ? "0" : m.getRecompensa();
                modeloMis.addRow(new Object[]{m.getNomeMissao(), recompensa, "Concluir"});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar missões: " + e.getMessage());
        }
    }

    // placeholder: abrir dialog para adicionar item (implemente conforme precisar)
    private void abrirDialogItem() {
        JOptionPane.showMessageDialog(this, "Funcionalidade de adicionar item ainda não implementada.");
    }
}
