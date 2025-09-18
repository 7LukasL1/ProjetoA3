// Classe Principal - Main.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import java.text.SimpleDateFormat;

// Classe Main para iniciar o sistema
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SistemaGestao();
        });
    }
}

// Enum para Status do Projeto
enum StatusProjeto {
    PLANEJADO("Planejado"),
    EM_ANDAMENTO("Em Andamento"),
    CONCLUIDO("Concluído"),
    CANCELADO("Cancelado");

    private String descricao;

    StatusProjeto(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}

// Enum para Perfil do Usuário
enum PerfilUsuario {
    ADMINISTRADOR("Administrador"),
    GERENTE("Gerente"),
    COLABORADOR("Colaborador");

    private String descricao;

    PerfilUsuario(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}

// Classe Usuario
class Usuario {
    private String nomeCompleto;
    private String cpf;
    private String email;
    private String cargo;
    private String login;
    private String senha;
    private PerfilUsuario perfil;
    private int id;
    private static int proximoId = 1;

    public Usuario(String nomeCompleto, String cpf, String email, String cargo,
                   String login, String senha, PerfilUsuario perfil) {
        this.id = proximoId++;
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.email = email;
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
        this.perfil = perfil;
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public PerfilUsuario getPerfil() { return perfil; }
    public void setPerfil(PerfilUsuario perfil) { this.perfil = perfil; }

    @Override
    public String toString() {
        return nomeCompleto + " (" + perfil + ")";
    }
}

// Classe Projeto
class Projeto {
    private String nome;
    private String descricao;
    private Date dataInicio;
    private Date dataTerminoPrevista;
    private StatusProjeto status;
    private Usuario gerenteResponsavel;
    private int id;
    private static int proximoId = 1;

    public Projeto(String nome, String descricao, Date dataInicio,
                   Date dataTerminoPrevista, Usuario gerenteResponsavel) {
        this.id = proximoId++;
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataTerminoPrevista = dataTerminoPrevista;
        this.status = StatusProjeto.PLANEJADO;
        this.gerenteResponsavel = gerenteResponsavel;
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public Date getDataInicio() { return dataInicio; }
    public void setDataInicio(Date dataInicio) { this.dataInicio = dataInicio; }
    public Date getDataTerminoPrevista() { return dataTerminoPrevista; }
    public void setDataTerminoPrevista(Date dataTerminoPrevista) { this.dataTerminoPrevista = dataTerminoPrevista; }
    public StatusProjeto getStatus() { return status; }
    public void setStatus(StatusProjeto status) { this.status = status; }
    public Usuario getGerenteResponsavel() { return gerenteResponsavel; }
    public void setGerenteResponsavel(Usuario gerenteResponsavel) { this.gerenteResponsavel = gerenteResponsavel; }

    @Override
    public String toString() {
        return nome + " - " + status;
    }
}

// Classe Equipe
class Equipe {
    private String nome;
    private String descricao;
    private List<Usuario> membros;
    private List<Projeto> projetos;
    private int id;
    private static int proximoId = 1;

    public Equipe(String nome, String descricao) {
        this.id = proximoId++;
        this.nome = nome;
        this.descricao = descricao;
        this.membros = new ArrayList<>();
        this.projetos = new ArrayList<>();
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public List<Usuario> getMembros() { return membros; }
    public List<Projeto> getProjetos() { return projetos; }

    public void adicionarMembro(Usuario usuario) {
        if (!membros.contains(usuario)) {
            membros.add(usuario);
        }
    }

    public void removerMembro(Usuario usuario) {
        membros.remove(usuario);
    }

    public void adicionarProjeto(Projeto projeto) {
        if (!projetos.contains(projeto)) {
            projetos.add(projeto);
        }
    }

    public void removerProjeto(Projeto projeto) {
        projetos.remove(projeto);
    }

    @Override
    public String toString() {
        return nome + " (" + membros.size() + " membros)";
    }
}

// Classe principal do sistema
class SistemaGestao extends JFrame {
    private List<Usuario> usuarios;
    private List<Projeto> projetos;
    private List<Equipe> equipes;
    private Usuario usuarioLogado;

    private JPanel painelPrincipal;
    private CardLayout cardLayout;

    public SistemaGestao() {
        // Inicializar listas
        usuarios = new ArrayList<>();
        projetos = new ArrayList<>();
        equipes = new ArrayList<>();

        // Criar usuário administrador padrão
        usuarios.add(new Usuario("Administrador", "000.000.000-00", "admin@oracle.com",
                "Administrador do Sistema", "admin", "admin", PerfilUsuario.ADMINISTRADOR));

        // Configurar janela
        setTitle("Sistema de Gestão de Projetos e Equipes - Oracle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // Configurar layout
        cardLayout = new CardLayout();
        painelPrincipal = new JPanel(cardLayout);

        // Criar telas
        criarTelaLogin();
        criarTelaPrincipal();

        add(painelPrincipal);
        setVisible(true);

        // Mostrar tela de login
        cardLayout.show(painelPrincipal, "LOGIN");
    }

    private void criarTelaLogin() {
        JPanel painelLogin = new JPanel(new GridBagLayout());
        painelLogin.setBackground(new Color(240, 240, 240));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Título
        JLabel titulo = new JLabel("Sistema de Gestão - Oracle");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(255, 0, 0)); // Cor Oracle
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        painelLogin.add(titulo, gbc);

        // Campos de login
        gbc.gridwidth = 1;
        gbc.gridy++;
        painelLogin.add(new JLabel("Login:"), gbc);
        gbc.gridx = 1;
        JTextField campoLogin = new JTextField(15);
        painelLogin.add(campoLogin, gbc);

        gbc.gridx = 0; gbc.gridy++;
        painelLogin.add(new JLabel("Senha:"), gbc);
        gbc.gridx = 1;
        JPasswordField campoSenha = new JPasswordField(15);
        painelLogin.add(campoSenha, gbc);

        // Botão de login
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        JButton botaoLogin = new JButton("Entrar");
        botaoLogin.setBackground(new Color(255, 0, 0));
        botaoLogin.setForeground(Color.WHITE);
        botaoLogin.addActionListener(e -> {
            String login = campoLogin.getText();
            String senha = new String(campoSenha.getPassword());

            Usuario usuario = autenticar(login, senha);
            if (usuario != null) {
                usuarioLogado = usuario;
                cardLayout.show(painelPrincipal, "PRINCIPAL");
                atualizarTelaPrincipal();
            } else {
                JOptionPane.showMessageDialog(this, "Login ou senha inválidos!");
            }
        });
        painelLogin.add(botaoLogin, gbc);

        // Dica de login
        gbc.gridy++;
        JLabel dica = new JLabel("Usuário padrão: admin / Senha: admin");
        dica.setFont(new Font("Arial", Font.ITALIC, 12));
        dica.setForeground(Color.GRAY);
        painelLogin.add(dica, gbc);

        painelPrincipal.add(painelLogin, "LOGIN");
    }

    private void criarTelaPrincipal() {
        JPanel painelPrincipalContent = new JPanel(new BorderLayout());

        // Barra superior
        JPanel barraSuperior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        barraSuperior.setBackground(new Color(255, 0, 0));

        JLabel labelUsuario = new JLabel("Usuário: ");
        labelUsuario.setForeground(Color.WHITE);
        barraSuperior.add(labelUsuario);

        JButton botaoLogout = new JButton("Sair");
        botaoLogout.addActionListener(e -> {
            usuarioLogado = null;
            cardLayout.show(painelPrincipal, "LOGIN");
        });
        barraSuperior.add(botaoLogout);

        painelPrincipalContent.add(barraSuperior, BorderLayout.NORTH);

        // Painel central com abas
        JTabbedPane abas = new JTabbedPane();

        // Aba Usuários
        abas.addTab("Usuários", criarPainelUsuarios());

        // Aba Projetos
        abas.addTab("Projetos", criarPainelProjetos());

        // Aba Equipes
        abas.addTab("Equipes", criarPainelEquipes());

        // Aba Relatórios
        abas.addTab("Relatórios", criarPainelRelatorios());

        painelPrincipalContent.add(abas, BorderLayout.CENTER);

        painelPrincipal.add(painelPrincipalContent, "PRINCIPAL");
    }

    private JPanel criarPainelUsuarios() {
        JPanel painel = new JPanel(new BorderLayout());

        // Lista de usuários
        DefaultListModel<Usuario> modeloLista = new DefaultListModel<>();
        JList<Usuario> listaUsuarios = new JList<>(modeloLista);
        listaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(listaUsuarios);
        scrollPane.setPreferredSize(new Dimension(300, 400));

        // Painel de botões
        JPanel painelBotoes = new JPanel(new FlowLayout());

        JButton botaoNovo = new JButton("Novo Usuário");
        JButton botaoEditar = new JButton("Editar");
        JButton botaoExcluir = new JButton("Excluir");
        JButton botaoAtualizar = new JButton("Atualizar");

        painelBotoes.add(botaoNovo);
        painelBotoes.add(botaoEditar);
        painelBotoes.add(botaoExcluir);
        painelBotoes.add(botaoAtualizar);

        // Eventos dos botões
        botaoNovo.addActionListener(e -> abrirCadastroUsuario(null, modeloLista));
        botaoEditar.addActionListener(e -> {
            Usuario selecionado = listaUsuarios.getSelectedValue();
            if (selecionado != null) {
                abrirCadastroUsuario(selecionado, modeloLista);
            }
        });
        botaoExcluir.addActionListener(e -> {
            Usuario selecionado = listaUsuarios.getSelectedValue();
            if (selecionado != null) {
                int resposta = JOptionPane.showConfirmDialog(this,
                        "Deseja realmente excluir o usuário?", "Confirmar",
                        JOptionPane.YES_NO_OPTION);
                if (resposta == JOptionPane.YES_OPTION) {
                    usuarios.remove(selecionado);
                    atualizarListaUsuarios(modeloLista);
                }
            }
        });
        botaoAtualizar.addActionListener(e -> atualizarListaUsuarios(modeloLista));

        painel.add(scrollPane, BorderLayout.CENTER);
        painel.add(painelBotoes, BorderLayout.SOUTH);

        // Atualizar lista inicial
        atualizarListaUsuarios(modeloLista);

        return painel;
    }

    private JPanel criarPainelProjetos() {
        JPanel painel = new JPanel(new BorderLayout());

        // Lista de projetos
        DefaultListModel<Projeto> modeloLista = new DefaultListModel<>();
        JList<Projeto> listaProjetos = new JList<>(modeloLista);
        listaProjetos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(listaProjetos);
        scrollPane.setPreferredSize(new Dimension(400, 400));

        // Painel de botões
        JPanel painelBotoes = new JPanel(new FlowLayout());

        JButton botaoNovo = new JButton("Novo Projeto");
        JButton botaoEditar = new JButton("Editar");
        JButton botaoExcluir = new JButton("Excluir");
        JButton botaoAtualizar = new JButton("Atualizar");

        painelBotoes.add(botaoNovo);
        painelBotoes.add(botaoEditar);
        painelBotoes.add(botaoExcluir);
        painelBotoes.add(botaoAtualizar);

        // Eventos dos botões
        botaoNovo.addActionListener(e -> abrirCadastroProjeto(null, modeloLista));
        botaoEditar.addActionListener(e -> {
            Projeto selecionado = listaProjetos.getSelectedValue();
            if (selecionado != null) {
                abrirCadastroProjeto(selecionado, modeloLista);
            }
        });
        botaoExcluir.addActionListener(e -> {
            Projeto selecionado = listaProjetos.getSelectedValue();
            if (selecionado != null) {
                int resposta = JOptionPane.showConfirmDialog(this,
                        "Deseja realmente excluir o projeto?", "Confirmar",
                        JOptionPane.YES_NO_OPTION);
                if (resposta == JOptionPane.YES_OPTION) {
                    projetos.remove(selecionado);
                    atualizarListaProjetos(modeloLista);
                }
            }
        });
        botaoAtualizar.addActionListener(e -> atualizarListaProjetos(modeloLista));

        painel.add(scrollPane, BorderLayout.CENTER);
        painel.add(painelBotoes, BorderLayout.SOUTH);

        // Atualizar lista inicial
        atualizarListaProjetos(modeloLista);

        return painel;
    }

    private JPanel criarPainelEquipes() {
        JPanel painel = new JPanel(new BorderLayout());

        // Lista de equipes
        DefaultListModel<Equipe> modeloLista = new DefaultListModel<>();
        JList<Equipe> listaEquipes = new JList<>(modeloLista);
        listaEquipes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(listaEquipes);
        scrollPane.setPreferredSize(new Dimension(400, 400));

        // Painel de botões
        JPanel painelBotoes = new JPanel(new FlowLayout());

        JButton botaoNovo = new JButton("Nova Equipe");
        JButton botaoEditar = new JButton("Editar");
        JButton botaoExcluir = new JButton("Excluir");
        JButton botaoGerenciar = new JButton("Gerenciar Membros");
        JButton botaoAtualizar = new JButton("Atualizar");

        painelBotoes.add(botaoNovo);
        painelBotoes.add(botaoEditar);
        painelBotoes.add(botaoExcluir);
        painelBotoes.add(botaoGerenciar);
        painelBotoes.add(botaoAtualizar);

        // Eventos dos botões
        botaoNovo.addActionListener(e -> abrirCadastroEquipe(null, modeloLista));
        botaoEditar.addActionListener(e -> {
            Equipe selecionada = listaEquipes.getSelectedValue();
            if (selecionada != null) {
                abrirCadastroEquipe(selecionada, modeloLista);
            }
        });
        botaoExcluir.addActionListener(e -> {
            Equipe selecionada = listaEquipes.getSelectedValue();
            if (selecionada != null) {
                int resposta = JOptionPane.showConfirmDialog(this,
                        "Deseja realmente excluir a equipe?", "Confirmar",
                        JOptionPane.YES_NO_OPTION);
                if (resposta == JOptionPane.YES_OPTION) {
                    equipes.remove(selecionada);
                    atualizarListaEquipes(modeloLista);
                }
            }
        });
        botaoGerenciar.addActionListener(e -> {
            Equipe selecionada = listaEquipes.getSelectedValue();
            if (selecionada != null) {
                abrirGerenciamentoMembros(selecionada);
            }
        });
        botaoAtualizar.addActionListener(e -> atualizarListaEquipes(modeloLista));

        painel.add(scrollPane, BorderLayout.CENTER);
        painel.add(painelBotoes, BorderLayout.SOUTH);

        // Atualizar lista inicial
        atualizarListaEquipes(modeloLista);

        return painel;
    }

    private JPanel criarPainelRelatorios() {
        JPanel painel = new JPanel(new BorderLayout());

        JTextArea areaRelatorio = new JTextArea();
        areaRelatorio.setEditable(false);
        areaRelatorio.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(areaRelatorio);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        JButton botaoGerar = new JButton("Gerar Relatório de Desempenho");

        botaoGerar.addActionListener(e -> {
            StringBuilder relatorio = new StringBuilder();
            relatorio.append("=== RELATÓRIO DE DESEMPENHO DOS PROJETOS ===\n\n");
            relatorio.append("Data: ").append(new SimpleDateFormat("dd/MM/yyyy").format(new Date())).append("\n\n");

            relatorio.append("RESUMO GERAL:\n");
            relatorio.append("- Total de Projetos: ").append(projetos.size()).append("\n");
            relatorio.append("- Total de Equipes: ").append(equipes.size()).append("\n");
            relatorio.append("- Total de Usuários: ").append(usuarios.size()).append("\n\n");

            relatorio.append("PROJETOS POR STATUS:\n");
            Map<StatusProjeto, Integer> projetosPorStatus = new HashMap<>();
            for (Projeto projeto : projetos) {
                projetosPorStatus.put(projeto.getStatus(),
                        projetosPorStatus.getOrDefault(projeto.getStatus(), 0) + 1);
            }
            for (StatusProjeto status : StatusProjeto.values()) {
                int quantidade = projetosPorStatus.getOrDefault(status, 0);
                relatorio.append("- ").append(status).append(": ").append(quantidade).append("\n");
            }

            relatorio.append("\nDETALHES DOS PROJETOS:\n");
            for (Projeto projeto : projetos) {
                relatorio.append("\nProjeto: ").append(projeto.getNome()).append("\n");
                relatorio.append("  Status: ").append(projeto.getStatus()).append("\n");
                relatorio.append("  Gerente: ").append(projeto.getGerenteResponsavel().getNomeCompleto()).append("\n");
                relatorio.append("  Data Início: ").append(new SimpleDateFormat("dd/MM/yyyy").format(projeto.getDataInicio())).append("\n");
                relatorio.append("  Data Término Prevista: ").append(new SimpleDateFormat("dd/MM/yyyy").format(projeto.getDataTerminoPrevista())).append("\n");

                // Verificar equipes do projeto
                List<Equipe> equipesProj = new ArrayList<>();
                for (Equipe equipe : equipes) {
                    if (equipe.getProjetos().contains(projeto)) {
                        equipesProj.add(equipe);
                    }
                }
                if (!equipesProj.isEmpty()) {
                    relatorio.append("  Equipes: ");
                    for (int i = 0; i < equipesProj.size(); i++) {
                        relatorio.append(equipesProj.get(i).getNome());
                        if (i < equipesProj.size() - 1) relatorio.append(", ");
                    }
                    relatorio.append("\n");
                }
            }

            areaRelatorio.setText(relatorio.toString());
        });

        painelBotoes.add(botaoGerar);

        painel.add(scrollPane, BorderLayout.CENTER);
        painel.add(painelBotoes, BorderLayout.SOUTH);

        return painel;
    }

    private void abrirCadastroUsuario(Usuario usuario, DefaultListModel<Usuario> modelo) {
        JDialog dialog = new JDialog(this, "Cadastro de Usuário", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        JPanel painel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Campos
        JTextField campoNome = new JTextField(20);
        JTextField campoCpf = new JTextField(20);
        JTextField campoEmail = new JTextField(20);
        JTextField campoCargo = new JTextField(20);
        JTextField campoLogin = new JTextField(20);
        JPasswordField campoSenha = new JPasswordField(20);
        JComboBox<PerfilUsuario> comboPerfil = new JComboBox<>(PerfilUsuario.values());

        // Preencher campos se editando
        if (usuario != null) {
            campoNome.setText(usuario.getNomeCompleto());
            campoCpf.setText(usuario.getCpf());
            campoEmail.setText(usuario.getEmail());
            campoCargo.setText(usuario.getCargo());
            campoLogin.setText(usuario.getLogin());
            campoSenha.setText(usuario.getSenha());
            comboPerfil.setSelectedItem(usuario.getPerfil());
        }

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; painel.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1; painel.add(campoNome, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("CPF:"), gbc);
        gbc.gridx = 1; painel.add(campoCpf, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; painel.add(campoEmail, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Cargo:"), gbc);
        gbc.gridx = 1; painel.add(campoCargo, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Login:"), gbc);
        gbc.gridx = 1; painel.add(campoLogin, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Senha:"), gbc);
        gbc.gridx = 1; painel.add(campoSenha, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Perfil:"), gbc);
        gbc.gridx = 1; painel.add(comboPerfil, gbc);

        // Botões
        JPanel painelBotoes = new JPanel();
        JButton botaoSalvar = new JButton("Salvar");
        JButton botaoCancelar = new JButton("Cancelar");

        botaoSalvar.addActionListener(e -> {
            if (campoNome.getText().trim().isEmpty() || campoLogin.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Nome e Login são obrigatórios!");
                return;
            }

            if (usuario == null) {
                // Novo usuário
                Usuario novoUsuario = new Usuario(
                        campoNome.getText().trim(),
                        campoCpf.getText().trim(),
                        campoEmail.getText().trim(),
                        campoCargo.getText().trim(),
                        campoLogin.getText().trim(),
                        new String(campoSenha.getPassword()),
                        (PerfilUsuario) comboPerfil.getSelectedItem()
                );
                usuarios.add(novoUsuario);
            } else {
                // Editar usuário
                usuario.setNomeCompleto(campoNome.getText().trim());
                usuario.setCpf(campoCpf.getText().trim());
                usuario.setEmail(campoEmail.getText().trim());
                usuario.setCargo(campoCargo.getText().trim());
                usuario.setLogin(campoLogin.getText().trim());
                usuario.setSenha(new String(campoSenha.getPassword()));
                usuario.setPerfil((PerfilUsuario) comboPerfil.getSelectedItem());
            }

            atualizarListaUsuarios(modelo);
            dialog.dispose();
        });

        botaoCancelar.addActionListener(e -> dialog.dispose());

        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoCancelar);

        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);

        dialog.add(painel);
        dialog.setVisible(true);
    }

    private void abrirCadastroProjeto(Projeto projeto, DefaultListModel<Projeto> modelo) {
        JDialog dialog = new JDialog(this, "Cadastro de Projeto", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        JPanel painel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Campos
        JTextField campoNome = new JTextField(20);
        JTextArea campoDescricao = new JTextArea(3, 20);
        campoDescricao.setLineWrap(true);
        campoDescricao.setWrapStyleWord(true);
        JScrollPane scrollDescricao = new JScrollPane(campoDescricao);

        JSpinner spinnerDataInicio = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editorInicio = new JSpinner.DateEditor(spinnerDataInicio, "dd/MM/yyyy");
        spinnerDataInicio.setEditor(editorInicio);

        JSpinner spinnerDataTermino = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editorTermino = new JSpinner.DateEditor(spinnerDataTermino, "dd/MM/yyyy");
        spinnerDataTermino.setEditor(editorTermino);

        JComboBox<StatusProjeto> comboStatus = new JComboBox<>(StatusProjeto.values());

        // Combo de gerentes (apenas usuários com perfil gerente ou administrador)
        DefaultComboBoxModel<Usuario> modeloGerentes = new DefaultComboBoxModel<>();
        for (Usuario u : usuarios) {
            if (u.getPerfil() == PerfilUsuario.GERENTE || u.getPerfil() == PerfilUsuario.ADMINISTRADOR) {
                modeloGerentes.addElement(u);
            }
        }
        JComboBox<Usuario> comboGerente = new JComboBox<>(modeloGerentes);

        // Preencher campos se editando
        if (projeto != null) {
            campoNome.setText(projeto.getNome());
            campoDescricao.setText(projeto.getDescricao());
            spinnerDataInicio.setValue(projeto.getDataInicio());
            spinnerDataTermino.setValue(projeto.getDataTerminoPrevista());
            comboStatus.setSelectedItem(projeto.getStatus());
            comboGerente.setSelectedItem(projeto.getGerenteResponsavel());
        } else {
            // Valores padrão para novo projeto
            spinnerDataInicio.setValue(new Date());
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.MONTH, 1);
            spinnerDataTermino.setValue(cal.getTime());
        }

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; painel.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1; painel.add(campoNome, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Descrição:"), gbc);
        gbc.gridx = 1; painel.add(scrollDescricao, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Data Início:"), gbc);
        gbc.gridx = 1; painel.add(spinnerDataInicio, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Data Término:"), gbc);
        gbc.gridx = 1; painel.add(spinnerDataTermino, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1; painel.add(comboStatus, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Gerente:"), gbc);
        gbc.gridx = 1; painel.add(comboGerente, gbc);

        // Botões
        JPanel painelBotoes = new JPanel();
        JButton botaoSalvar = new JButton("Salvar");
        JButton botaoCancelar = new JButton("Cancelar");

        botaoSalvar.addActionListener(e -> {
            if (campoNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Nome é obrigatório!");
                return;
            }

            if (comboGerente.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(dialog, "Selecione um gerente!");
                return;
            }

            Date dataInicio = (Date) spinnerDataInicio.getValue();
            Date dataTermino = (Date) spinnerDataTermino.getValue();

            if (dataTermino.before(dataInicio)) {
                JOptionPane.showMessageDialog(dialog, "Data de término deve ser posterior à data de início!");
                return;
            }

            if (projeto == null) {
                // Novo projeto
                Projeto novoProjeto = new Projeto(
                        campoNome.getText().trim(),
                        campoDescricao.getText().trim(),
                        dataInicio,
                        dataTermino,
                        (Usuario) comboGerente.getSelectedItem()
                );
                novoProjeto.setStatus((StatusProjeto) comboStatus.getSelectedItem());
                projetos.add(novoProjeto);
            } else {
                // Editar projeto
                projeto.setNome(campoNome.getText().trim());
                projeto.setDescricao(campoDescricao.getText().trim());
                projeto.setDataInicio(dataInicio);
                projeto.setDataTerminoPrevista(dataTermino);
                projeto.setStatus((StatusProjeto) comboStatus.getSelectedItem());
                projeto.setGerenteResponsavel((Usuario) comboGerente.getSelectedItem());
            }

            atualizarListaProjetos(modelo);
            dialog.dispose();
        });

        botaoCancelar.addActionListener(e -> dialog.dispose());

        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoCancelar);

        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);

        dialog.add(painel);
        dialog.setVisible(true);
    }

    private void abrirCadastroEquipe(Equipe equipe, DefaultListModel<Equipe> modelo) {
        JDialog dialog = new JDialog(this, "Cadastro de Equipe", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);

        JPanel painel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Campos
        JTextField campoNome = new JTextField(20);
        JTextArea campoDescricao = new JTextArea(3, 20);
        campoDescricao.setLineWrap(true);
        campoDescricao.setWrapStyleWord(true);
        JScrollPane scrollDescricao = new JScrollPane(campoDescricao);

        // Preencher campos se editando
        if (equipe != null) {
            campoNome.setText(equipe.getNome());
            campoDescricao.setText(equipe.getDescricao());
        }

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; painel.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1; painel.add(campoNome, gbc);
        gbc.gridx = 0; gbc.gridy++; painel.add(new JLabel("Descrição:"), gbc);
        gbc.gridx = 1; painel.add(scrollDescricao, gbc);

        // Botões
        JPanel painelBotoes = new JPanel();
        JButton botaoSalvar = new JButton("Salvar");
        JButton botaoCancelar = new JButton("Cancelar");

        botaoSalvar.addActionListener(e -> {
            if (campoNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Nome é obrigatório!");
                return;
            }

            if (equipe == null) {
                // Nova equipe
                Equipe novaEquipe = new Equipe(
                        campoNome.getText().trim(),
                        campoDescricao.getText().trim()
                );
                equipes.add(novaEquipe);
            } else {
                // Editar equipe
                equipe.setNome(campoNome.getText().trim());
                equipe.setDescricao(campoDescricao.getText().trim());
            }

            atualizarListaEquipes(modelo);
            dialog.dispose();
        });

        botaoCancelar.addActionListener(e -> dialog.dispose());

        painelBotoes.add(botaoSalvar);
        painelBotoes.add(botaoCancelar);

        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);

        dialog.add(painel);
        dialog.setVisible(true);
    }

    private void abrirGerenciamentoMembros(Equipe equipe) {
        JDialog dialog = new JDialog(this, "Gerenciar Membros - " + equipe.getNome(), true);
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(this);

        JPanel painel = new JPanel(new BorderLayout());

        // Painel superior com listas
        JPanel painelListas = new JPanel(new GridLayout(1, 2, 10, 0));

        // Lista de usuários disponíveis
        DefaultListModel<Usuario> modeloDisponiveis = new DefaultListModel<>();
        JList<Usuario> listaDisponiveis = new JList<>(modeloDisponiveis);
        listaDisponiveis.setBorder(BorderFactory.createTitledBorder("Usuários Disponíveis"));

        // Lista de membros da equipe
        DefaultListModel<Usuario> modeloMembros = new DefaultListModel<>();
        JList<Usuario> listaMembros = new JList<>(modeloMembros);
        listaMembros.setBorder(BorderFactory.createTitledBorder("Membros da Equipe"));

        painelListas.add(new JScrollPane(listaDisponiveis));
        painelListas.add(new JScrollPane(listaMembros));

        // Atualizar listas
        atualizarListasMembros(modeloDisponiveis, modeloMembros, equipe);

        // Painel de botões centrais
        JPanel painelBotoesCentralis = new JPanel(new GridLayout(4, 1, 5, 5));
        JButton botaoAdicionar = new JButton("Adicionar >>");
        JButton botaoRemover = new JButton("<< Remover");
        JButton botaoAdicionarProjeto = new JButton("Vincular Projeto");
        JButton botaoRemoverProjeto = new JButton("Desvincular Projeto");

        painelBotoesCentralis.add(botaoAdicionar);
        painelBotoesCentralis.add(botaoRemover);
        painelBotoesCentralis.add(botaoAdicionarProjeto);
        painelBotoesCentralis.add(botaoRemoverProjeto);

        // Eventos
        botaoAdicionar.addActionListener(e -> {
            Usuario selecionado = listaDisponiveis.getSelectedValue();
            if (selecionado != null) {
                equipe.adicionarMembro(selecionado);
                atualizarListasMembros(modeloDisponiveis, modeloMembros, equipe);
            }
        });

        botaoRemover.addActionListener(e -> {
            Usuario selecionado = listaMembros.getSelectedValue();
            if (selecionado != null) {
                equipe.removerMembro(selecionado);
                atualizarListasMembros(modeloDisponiveis, modeloMembros, equipe);
            }
        });

        botaoAdicionarProjeto.addActionListener(e -> {
            if (projetos.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Não há projetos cadastrados!");
                return;
            }

            Projeto projeto = (Projeto) JOptionPane.showInputDialog(
                    dialog, "Selecione o projeto:", "Vincular Projeto",
                    JOptionPane.QUESTION_MESSAGE, null, projetos.toArray(), null
            );

            if (projeto != null) {
                equipe.adicionarProjeto(projeto);
                JOptionPane.showMessageDialog(dialog, "Projeto vinculado com sucesso!");
            }
        });

        botaoRemoverProjeto.addActionListener(e -> {
            if (equipe.getProjetos().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Esta equipe não possui projetos vinculados!");
                return;
            }

            Projeto projeto = (Projeto) JOptionPane.showInputDialog(
                    dialog, "Selecione o projeto para desvincular:", "Desvincular Projeto",
                    JOptionPane.QUESTION_MESSAGE, null, equipe.getProjetos().toArray(), null
            );

            if (projeto != null) {
                equipe.removerProjeto(projeto);
                JOptionPane.showMessageDialog(dialog, "Projeto desvinculado com sucesso!");
            }
        });

        // Layout principal
        painel.add(painelListas, BorderLayout.CENTER);
        painel.add(painelBotoesCentralis, BorderLayout.EAST);

        // Botão de fechar
        JButton botaoFechar = new JButton("Fechar");
        botaoFechar.addActionListener(e -> dialog.dispose());
        painel.add(botaoFechar, BorderLayout.SOUTH);

        dialog.add(painel);
        dialog.setVisible(true);
    }

    private void atualizarListasMembros(DefaultListModel<Usuario> modeloDisponiveis,
                                        DefaultListModel<Usuario> modeloMembros, Equipe equipe) {
        modeloDisponiveis.clear();
        modeloMembros.clear();

        // Adicionar usuários disponíveis (que não são membros da equipe)
        for (Usuario usuario : usuarios) {
            if (!equipe.getMembros().contains(usuario)) {
                modeloDisponiveis.addElement(usuario);
            }
        }

        // Adicionar membros da equipe
        for (Usuario membro : equipe.getMembros()) {
            modeloMembros.addElement(membro);
        }
    }

    private Usuario autenticar(String login, String senha) {
        for (Usuario usuario : usuarios) {
            if (usuario.getLogin().equals(login) && usuario.getSenha().equals(senha)) {
                return usuario;
            }
        }
        return null;
    }

    private void atualizarTelaPrincipal() {
        if (usuarioLogado != null) {
            setTitle("Sistema de Gestão - Oracle | Usuário: " + usuarioLogado.getNomeCompleto());
        }
    }

    private void atualizarListaUsuarios(DefaultListModel<Usuario> modelo) {
        modelo.clear();
        for (Usuario usuario : usuarios) {
            modelo.addElement(usuario);
        }
    }

    private void atualizarListaProjetos(DefaultListModel<Projeto> modelo) {
        modelo.clear();
        for (Projeto projeto : projetos) {
            modelo.addElement(projeto);
        }
    }

    private void atualizarListaEquipes(DefaultListModel<Equipe> modelo) {
        modelo.clear();
        for (Equipe equipe : equipes) {
            modelo.addElement(equipe);
        }
    }
}