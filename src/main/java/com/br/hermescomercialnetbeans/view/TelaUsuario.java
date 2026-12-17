package com.br.hermescomercialnetbeans.view;

import com.br.hermescomercialnetbeans.model.Usuario;
import com.br.hermescomercialnetbeans.dao.UsuarioDao;
import com.br.hermescomercialnetbeans.utils.ViewUtils;
import org.apache.logging.log4j.LogManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Tela para gerenciamento de usuários do sistema PDV
 * Suporta Funcionários, Clientes e Fornecedores
 * 
 * @author marcos
 */
public class TelaUsuario extends JInternalFrame {

    public static final int ABA_DADOS_BASICOS = 0;
    public static final int ABA_FUNCIONARIO = 1;
    public static final int ABA_CLIENTE = 2;
    public static final int ABA_FORNECEDOR = 3;
    
    private static final org.apache.logging.log4j.Logger logger = LogManager.getLogger(TelaUsuario.class);
    
    // Cores dos botões
    private static final Color COR_PRIMARIA = new Color(52, 152, 219);
    private static final Color COR_SUCESSO = new Color(46, 204, 113);
    private static final Color COR_PERIGO = new Color(231, 76, 60);
    private static final Color COR_SECUNDARIA = new Color(155, 89, 182);
    
    // Componentes da interface
    private JPanel panelPrincipal;
    private JPanel panelFormulario;
    private JPanel panelBotoes;
    private JPanel panelFiltros;
    private JScrollPane scrollPaneTabela;
    private JTable tabelaUsuarios;
    
    // Campos do formulário básicos
    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private JTextField txtEmail;
    private JTextField txtCargo;
    private JComboBox<String> comboNivelAcesso;
    private JComboBox<String> comboTipoUsuario;
    private JCheckBox chkAtivo;
    
    // Campos específicos de Funcionário
    private JTextField txtMatricula;
    private JTextField txtDepartamento;
    private JTextField txtSalario;
    private JTextField txtDataAdmissao;
    private JTextField txtDataDemissao;
    
    // Campos específicos de Cliente
    private JTextField txtCpf;
    private JTextField txtDataNascimento;
    private JTextField txtTelefone;
    private JTextField txtEndereco;
    private JTextField txtBairro;
    private JTextField txtCidade;
    private JTextField txtEstado;
    private JTextField txtCep;
    private JTextField txtLimiteCredito;
    private JTextField txtPontosFidelidade;
    
    // Campos específicos de Fornecedor
    private JTextField txtCnpj;
    private JTextField txtRazaoSocial;
    private JTextField txtNomeFantasia;
    private JTextField txtInscricaoEstadual;
    private JTextField txtTelefoneContato;
    private JTextField txtEmailContato;
    private JTextField txtEnderecoFornecedor;
    private JTextField txtCondicoesPagamento;
    private JTextField txtPrazoEntrega;
    
    // Botões
    private JButton btNovo;
    private JButton btSalvar;
    private JButton btEditar;
    private JButton btExcluir;
    private JButton btCancelar;
    private JButton btLimpar;
    private JButton btBuscar;
    
    // Filtros
    private JTextField txtFiltroNome;
    private JTextField txtFiltroCpfCnpj;
    private JComboBox<String> comboFiltroTipo;
    private JCheckBox chkFiltroAtivos;
    
    // Outros componentes
    private JTabbedPane tabbedPaneCampos;
    private JPanel panelCamposBasicos;
    private JPanel panelCamposFuncionario;
    private JPanel panelCamposCliente;
    private JPanel panelCamposFornecedor;
    
    // DAO e modelo
    private UsuarioDao usuarioDao;
    private DefaultTableModel modeloTabela;
    private Usuario usuarioSelecionado;
    private final int abaInicial;
    
    public TelaUsuario() {
        this(-1);
    }

    public TelaUsuario(int abaInicial) {
        super(tituloTela(abaInicial));
        this.abaInicial = abaInicial;
        this.usuarioDao = new UsuarioDao();
        inicializarComponentes();
        configurarLayout();
        configurarEventos();
        carregarUsuarios();
    }

    private static String tituloTela(int abaInicial) {
        switch (abaInicial) {
            case ABA_DADOS_BASICOS:
                return "Usuários - Dados Básicos";
            case ABA_FUNCIONARIO:
                return "Usuários - Funcionário";
            case ABA_CLIENTE:
                return "Usuários - Cliente";
            case ABA_FORNECEDOR:
                return "Usuários - Fornecedor";
            default:
                return "Gerenciamento de Usuários";
        }
    }
    
    private void inicializarComponentes() {
        // Painéis principais
        panelPrincipal = new JPanel(new BorderLayout());
        panelFormulario = new JPanel(new BorderLayout());
        panelBotoes = new JPanel(new FlowLayout());
        panelFiltros = new JPanel(new GridBagLayout());
        
        // Campos básicos
        txtId = new JTextField(10);
        txtId.setEditable(false);
        txtNome = new JTextField(25);
        txtLogin = new JTextField(20);
        txtSenha = new JPasswordField(15);
        txtEmail = new JTextField(20);
        txtCargo = new JTextField(18);
        comboNivelAcesso = new JComboBox<>(new String[]{"ADMIN", "GERENTE", "OPERADOR", "VISUALIZADOR"});
        comboTipoUsuario = new JComboBox<>(new String[]{"FUNCIONARIO", "CLIENTE", "FORNECEDOR"});
        chkAtivo = new JCheckBox("Ativo");
        chkAtivo.setSelected(true);
        
        // Campos de Funcionário
        txtMatricula = new JTextField(15);
        txtDepartamento = new JTextField(20);
        txtSalario = new JTextField(15);
        txtDataAdmissao = new JTextField(15);
        txtDataAdmissao.setToolTipText("Formato: AAAA-MM-DD");
        txtDataDemissao = new JTextField(15);
        
        // Campos de Cliente
        txtCpf = new JTextField(15);
        txtDataNascimento = new JTextField(15);
        txtDataNascimento.setToolTipText("Formato: AAAA-MM-DD");
        txtTelefone = new JTextField(20);
        txtEndereco = new JTextField(40);
        txtBairro = new JTextField(20);
        txtCidade = new JTextField(20);
        txtEstado = new JTextField(10);
        txtCep = new JTextField(15);
        txtLimiteCredito = new JTextField(15);
        txtPontosFidelidade = new JTextField(10);
        
        // Campos de Fornecedor
        txtCnpj = new JTextField(15);
        txtRazaoSocial = new JTextField(30);
        txtNomeFantasia = new JTextField(30);
        txtInscricaoEstadual = new JTextField(20);
        txtTelefoneContato = new JTextField(20);
        txtEmailContato = new JTextField(30);
        txtEnderecoFornecedor = new JTextField(40);
        txtCondicoesPagamento = new JTextField(30);
        txtPrazoEntrega = new JTextField(10);
        
        // Botões coloridos
        btNovo = ViewUtils.criarBotao("Novo", COR_SUCESSO);
        btSalvar = ViewUtils.criarBotao("Salvar", COR_PRIMARIA);
        btEditar = ViewUtils.criarBotao("Editar", COR_SECUNDARIA);
        btExcluir = ViewUtils.criarBotao("Excluir", COR_PERIGO);
        btCancelar = ViewUtils.criarBotao("Cancelar", Color.GRAY);
        btLimpar = ViewUtils.criarBotao("Limpar", Color.ORANGE);
        btBuscar = ViewUtils.criarBotao("Buscar", COR_PRIMARIA);
        configurarTamanhoBotoes();
        
        // Filtros
        txtFiltroNome = new JTextField(20);
        txtFiltroCpfCnpj = new JTextField(18);
        comboFiltroTipo = new JComboBox<>(new String[]{"TODOS", "FUNCIONARIO", "CLIENTE", "FORNECEDOR"});
        chkFiltroAtivos = new JCheckBox("Apenas Ativos");
        chkFiltroAtivos.setSelected(true);
        
        // Tabela
        modeloTabela = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloTabela.addColumn("ID");
        modeloTabela.addColumn("Nome");
        modeloTabela.addColumn("Login");
        modeloTabela.addColumn("Tipo");
        modeloTabela.addColumn("Nível");
        modeloTabela.addColumn("Ativo");
        
        tabelaUsuarios = new JTable(modeloTabela);
        tabelaUsuarios.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabelaUsuarios.setRowHeight(24);
        tabelaUsuarios.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        scrollPaneTabela = new JScrollPane(tabelaUsuarios);
        
        // TabbedPane para campos específicos
        tabbedPaneCampos = new JTabbedPane();
        tabbedPaneCampos.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panelCamposBasicos = new JPanel(new GridLayout(0, 2, 5, 5));
        panelCamposFuncionario = new JPanel(new GridLayout(0, 2, 5, 5));
        panelCamposCliente = new JPanel(new GridLayout(0, 2, 5, 5));
        panelCamposFornecedor = new JPanel(new GridLayout(0, 2, 5, 5));
    }
    
    private void configurarLayout() {
        // Configurar painel de filtros
        panelFiltros.setBorder(BorderFactory.createTitledBorder("Filtros"));
        panelFiltros.setBackground(Color.WHITE);
        GridBagConstraints gbcFiltro = new GridBagConstraints();
        gbcFiltro.insets = new Insets(5, 8, 5, 8);
        gbcFiltro.fill = GridBagConstraints.HORIZONTAL;
        gbcFiltro.gridy = 0;

        gbcFiltro.gridx = 0;
        panelFiltros.add(new JLabel("Nome:"), gbcFiltro);
        gbcFiltro.gridx = 1;
        gbcFiltro.weightx = 1.0;
        panelFiltros.add(txtFiltroNome, gbcFiltro);
        gbcFiltro.gridx = 2;
        gbcFiltro.weightx = 0;
        panelFiltros.add(new JLabel("CPF/CNPJ:"), gbcFiltro);
        gbcFiltro.gridx = 3;
        gbcFiltro.weightx = 1.0;
        panelFiltros.add(txtFiltroCpfCnpj, gbcFiltro);
        gbcFiltro.gridx = 4;
        gbcFiltro.weightx = 0;
        panelFiltros.add(new JLabel("Tipo:"), gbcFiltro);
        gbcFiltro.gridx = 5;
        gbcFiltro.weightx = 1.0;
        panelFiltros.add(comboFiltroTipo, gbcFiltro);

        gbcFiltro.gridx = 0;
        gbcFiltro.gridy = 1;
        gbcFiltro.gridwidth = 2;
        gbcFiltro.weightx = 0;
        panelFiltros.add(chkFiltroAtivos, gbcFiltro);
        gbcFiltro.gridx = 5;
        gbcFiltro.gridwidth = 1;
        panelFiltros.add(btBuscar, gbcFiltro);
        
        // Configurar painel do formulário com GridBagLayout
        panelCamposBasicos.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Linha 1: ID e Nome
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.weightx = 0;
        panelCamposBasicos.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1;
        panelCamposBasicos.add(txtId, gbc);
        gbc.gridx = 2;
        panelCamposBasicos.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 1.0;
        panelCamposBasicos.add(txtNome, gbc);
        
        // Linha 2: Login e Senha
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.weightx = 0;
        panelCamposBasicos.add(new JLabel("Login:"), gbc);
        gbc.gridx = 1;
        panelCamposBasicos.add(txtLogin, gbc);
        gbc.gridx = 2;
        panelCamposBasicos.add(new JLabel("Senha:"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 1.0;
        panelCamposBasicos.add(txtSenha, gbc);
        
        // Linha 3: Email e Cargo
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.weightx = 0;
        panelCamposBasicos.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        panelCamposBasicos.add(txtEmail, gbc);
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 1;
        panelCamposBasicos.add(new JLabel("Cargo:"), gbc);
        gbc.gridx = 1;
        panelCamposBasicos.add(txtCargo, gbc);
        
        // Linha 4: Nível Acesso e Tipo Usuário
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.weightx = 0;
        panelCamposBasicos.add(new JLabel("Nível Acesso:"), gbc);
        gbc.gridx = 1;
        panelCamposBasicos.add(comboNivelAcesso, gbc);
        gbc.gridx = 2;
        panelCamposBasicos.add(new JLabel("Tipo Usuário:"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 1.0;
        panelCamposBasicos.add(comboTipoUsuario, gbc);
        
        // Linha 5: Checkbox Ativo
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 4;
        gbc.weightx = 0;
        panelCamposBasicos.add(chkAtivo, gbc);
        
        // Configurar campos de Funcionário com GridBagLayout
        panelCamposFuncionario.setLayout(new GridBagLayout());
        GridBagConstraints gbcFunc = new GridBagConstraints();
        gbcFunc.insets = new Insets(5, 5, 5, 5);
        gbcFunc.fill = GridBagConstraints.HORIZONTAL;
        
        gbcFunc.gridx = 0; gbcFunc.gridy = 0;
        gbcFunc.weightx = 0;
        panelCamposFuncionario.add(new JLabel("Matrícula:"), gbcFunc);
        gbcFunc.gridx = 1;
        panelCamposFuncionario.add(txtMatricula, gbcFunc);
        gbcFunc.gridx = 2;
        panelCamposFuncionario.add(new JLabel("Departamento:"), gbcFunc);
        gbcFunc.gridx = 3;
        gbcFunc.weightx = 1.0;
        panelCamposFuncionario.add(txtDepartamento, gbcFunc);
        
        gbcFunc.gridx = 0; gbcFunc.gridy = 1;
        gbcFunc.weightx = 0;
        panelCamposFuncionario.add(new JLabel("Salário:"), gbcFunc);
        gbcFunc.gridx = 1;
        panelCamposFuncionario.add(txtSalario, gbcFunc);
        gbcFunc.gridx = 2;
        panelCamposFuncionario.add(new JLabel("Data Admissão:"), gbcFunc);
        gbcFunc.gridx = 3;
        panelCamposFuncionario.add(txtDataAdmissao, gbcFunc);
        
        gbcFunc.gridx = 0; gbcFunc.gridy = 2;
        gbcFunc.gridwidth = 2;
        panelCamposFuncionario.add(new JLabel("Data Demissão:"), gbcFunc);
        gbcFunc.gridx = 2;
        gbcFunc.gridwidth = 2;
        panelCamposFuncionario.add(txtDataDemissao, gbcFunc);
        
        // Configurar campos de Cliente com GridBagLayout
        panelCamposCliente.setLayout(new GridBagLayout());
        GridBagConstraints gbcCli = new GridBagConstraints();
        gbcCli.insets = new Insets(5, 5, 5, 5);
        gbcCli.fill = GridBagConstraints.HORIZONTAL;
        
        gbcCli.gridx = 0; gbcCli.gridy = 0;
        gbcCli.weightx = 0;
        panelCamposCliente.add(new JLabel("CPF:"), gbcCli);
        gbcCli.gridx = 1;
        gbcCli.weightx = 1.0;
        panelCamposCliente.add(txtCpf, gbcCli);
        gbcCli.gridx = 2;
        gbcCli.weightx = 0;
        panelCamposCliente.add(new JLabel("Data Nascimento:"), gbcCli);
        gbcCli.gridx = 3;
        gbcCli.weightx = 1.0;
        panelCamposCliente.add(txtDataNascimento, gbcCli);
        
        gbcCli.gridx = 0; gbcCli.gridy = 1;
        gbcCli.weightx = 0;
        panelCamposCliente.add(new JLabel("Telefone:"), gbcCli);
        gbcCli.gridx = 1;
        gbcCli.weightx = 1.0;
        panelCamposCliente.add(txtTelefone, gbcCli);
        gbcCli.gridx = 2;
        gbcCli.weightx = 0;
        panelCamposCliente.add(new JLabel("CEP:"), gbcCli);
        gbcCli.gridx = 3;
        gbcCli.weightx = 1.0;
        panelCamposCliente.add(txtCep, gbcCli);
        
        gbcCli.gridx = 0; gbcCli.gridy = 2;
        gbcCli.gridwidth = 4;
        gbcCli.weightx = 1.0;
        panelCamposCliente.add(new JLabel("Endereço:"), gbcCli);
        
        gbcCli.gridy = 3;
        panelCamposCliente.add(txtEndereco, gbcCli);
        
        gbcCli.gridy = 4;
        gbcCli.gridwidth = 1;
        gbcCli.weightx = 0;
        panelCamposCliente.add(new JLabel("Bairro:"), gbcCli);
        gbcCli.gridx = 1;
        gbcCli.weightx = 1.0;
        panelCamposCliente.add(txtBairro, gbcCli);
        gbcCli.gridx = 2;
        gbcCli.weightx = 0;
        panelCamposCliente.add(new JLabel("Cidade:"), gbcCli);
        gbcCli.gridx = 3;
        gbcCli.weightx = 1.0;
        panelCamposCliente.add(txtCidade, gbcCli);
        
        gbcCli.gridx = 0; gbcCli.gridy = 5;
        gbcCli.weightx = 0;
        panelCamposCliente.add(new JLabel("Estado:"), gbcCli);
        gbcCli.gridx = 1;
        gbcCli.weightx = 1.0;
        panelCamposCliente.add(txtEstado, gbcCli);
        gbcCli.gridx = 2;
        gbcCli.weightx = 0;
        panelCamposCliente.add(new JLabel("Limite Crédito:"), gbcCli);
        gbcCli.gridx = 3;
        gbcCli.weightx = 1.0;
        panelCamposCliente.add(txtLimiteCredito, gbcCli);
        
        gbcCli.gridx = 0; gbcCli.gridy = 6;
        gbcCli.gridwidth = 2;
        gbcCli.weightx = 0;
        panelCamposCliente.add(new JLabel("Pontos Fidelidade:"), gbcCli);
        gbcCli.gridx = 2;
        gbcCli.gridwidth = 2;
        gbcCli.weightx = 1.0;
        panelCamposCliente.add(txtPontosFidelidade, gbcCli);
        
        gbcCli.gridwidth = 1;
        
        // Configurar campos de Fornecedor com GridBagLayout
        panelCamposFornecedor.setLayout(new GridBagLayout());
        GridBagConstraints gbcForn = new GridBagConstraints();
        gbcForn.insets = new Insets(5, 5, 5, 5);
        gbcForn.fill = GridBagConstraints.HORIZONTAL;
        
        gbcForn.gridx = 0; gbcForn.gridy = 0;
        gbcForn.weightx = 0;
        panelCamposFornecedor.add(new JLabel("CNPJ:"), gbcForn);
        gbcForn.gridx = 1;
        gbcForn.weightx = 1.0;
        panelCamposFornecedor.add(txtCnpj, gbcForn);
        gbcForn.gridx = 2;
        gbcForn.weightx = 0;
        panelCamposFornecedor.add(new JLabel("Razão Social:"), gbcForn);
        gbcForn.gridx = 3;
        gbcForn.weightx = 1.0;
        panelCamposFornecedor.add(txtRazaoSocial, gbcForn);
        
        gbcForn.gridx = 0; gbcForn.gridy = 1;
        gbcForn.weightx = 0;
        panelCamposFornecedor.add(new JLabel("Nome Fantasia:"), gbcForn);
        gbcForn.gridx = 1;
        gbcForn.gridwidth = 3;
        gbcForn.weightx = 1.0;
        panelCamposFornecedor.add(txtNomeFantasia, gbcForn);
        
        gbcForn.gridx = 0; gbcForn.gridy = 2;
        gbcForn.gridwidth = 1;
        gbcForn.weightx = 0;
        panelCamposFornecedor.add(new JLabel("Inscrição Estadual:"), gbcForn);
        gbcForn.gridx = 1;
        gbcForn.weightx = 1.0;
        panelCamposFornecedor.add(txtInscricaoEstadual, gbcForn);
        gbcForn.gridx = 2;
        gbcForn.weightx = 0;
        panelCamposFornecedor.add(new JLabel("Telefone Contato:"), gbcForn);
        gbcForn.gridx = 3;
        gbcForn.weightx = 1.0;
        panelCamposFornecedor.add(txtTelefoneContato, gbcForn);
        
        gbcForn.gridx = 0; gbcForn.gridy = 3;
        gbcForn.gridwidth = 4;
        gbcForn.weightx = 1.0;
        panelCamposFornecedor.add(new JLabel("Email Contato:"), gbcForn);
        
        gbcForn.gridy = 4;
        panelCamposFornecedor.add(txtEmailContato, gbcForn);
        
        gbcForn.gridy = 5;
        panelCamposFornecedor.add(new JLabel("Endereço:"), gbcForn);
        
        gbcForn.gridy = 6;
        panelCamposFornecedor.add(txtEnderecoFornecedor, gbcForn);
        
        gbcForn.gridy = 7;
        gbcForn.gridwidth = 2;
        gbcForn.weightx = 0;
        panelCamposFornecedor.add(new JLabel("Condições Pagamento:"), gbcForn);
        gbcForn.gridx = 2;
        gbcForn.gridwidth = 1;
        panelCamposFornecedor.add(new JLabel("Prazo Entrega (dias):"), gbcForn);
        gbcForn.gridx = 3;
        gbcForn.weightx = 1.0;
        panelCamposFornecedor.add(txtPrazoEntrega, gbcForn);
        
        gbcForn.gridx = 0; gbcForn.gridy = 8;
        gbcForn.gridwidth = 4;
        gbcForn.weightx = 1.0;
        panelCamposFornecedor.add(txtCondicoesPagamento, gbcForn);
        
        // Bordas internas para as abas do formulário
        configurarTituloSecao(panelCamposBasicos, "Dados Básicos");
        configurarTituloSecao(panelCamposFuncionario, "Dados do Funcionário");
        configurarTituloSecao(panelCamposCliente, "Dados do Cliente");
        configurarTituloSecao(panelCamposFornecedor, "Dados do Fornecedor");
        
        Component conteudoFormulario;
        if (abaInicial < 0) {
            tabbedPaneCampos.addTab("Dados Básicos", panelCamposBasicos);
            tabbedPaneCampos.addTab("Funcionário", panelCamposFuncionario);
            tabbedPaneCampos.addTab("Cliente", panelCamposCliente);
            tabbedPaneCampos.addTab("Fornecedor", panelCamposFornecedor);
            tabbedPaneCampos.setTabPlacement(JTabbedPane.TOP);
            tabbedPaneCampos.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
            tabbedPaneCampos.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            conteudoFormulario = tabbedPaneCampos;
        } else {
            JPanel painelFocado = new JPanel(new GridBagLayout());
            painelFocado.setBackground(Color.WHITE);
            painelFocado.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            GridBagConstraints gbcFocado = new GridBagConstraints();
            gbcFocado.gridx = 0;
            gbcFocado.gridy = 0;
            gbcFocado.weightx = 1.0;
            gbcFocado.weighty = 0;
            gbcFocado.fill = GridBagConstraints.HORIZONTAL;
            gbcFocado.anchor = GridBagConstraints.NORTHWEST;
            gbcFocado.insets = new Insets(0, 0, 10, 0);
            painelFocado.add(panelCamposBasicos, gbcFocado);

            if (abaInicial == ABA_FUNCIONARIO) {
                gbcFocado.gridy = 1;
                painelFocado.add(panelCamposFuncionario, gbcFocado);
                comboTipoUsuario.setSelectedItem(Usuario.TIPO_FUNCIONARIO);
            } else if (abaInicial == ABA_CLIENTE) {
                gbcFocado.gridy = 1;
                painelFocado.add(panelCamposCliente, gbcFocado);
                comboTipoUsuario.setSelectedItem(Usuario.TIPO_CLIENTE);
            } else if (abaInicial == ABA_FORNECEDOR) {
                gbcFocado.gridy = 1;
                painelFocado.add(panelCamposFornecedor, gbcFocado);
                comboTipoUsuario.setSelectedItem(Usuario.TIPO_FORNECEDOR);
            }

            comboTipoUsuario.setEnabled(abaInicial < 0 || abaInicial == ABA_DADOS_BASICOS);
            conteudoFormulario = painelFocado;
        }

        JScrollPane scrollForm = new JScrollPane(conteudoFormulario);
        scrollForm.setBorder(BorderFactory.createEmptyBorder());
        scrollForm.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollForm.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollForm.getViewport().setBackground(Color.WHITE);
        
        // Configurar painel de botões com estilo melhor
        panelBotoes.setBorder(BorderFactory.createTitledBorder("Ações"));
        panelBotoes.setBackground(Color.WHITE);
        panelBotoes.add(btNovo);
        panelBotoes.add(btSalvar);
        panelBotoes.add(btEditar);
        panelBotoes.add(btExcluir);
        panelBotoes.add(btCancelar);
        panelBotoes.add(btLimpar);
        
        // Configurar painel do formulário com borda
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Dados do Usuário"));
        panelFormulario.add(scrollForm, BorderLayout.CENTER);
        panelFormulario.add(panelBotoes, BorderLayout.SOUTH);
        
        // Configurar tabela com borda e tamanho preferencial
        scrollPaneTabela.setBorder(BorderFactory.createTitledBorder("Lista de Usuários"));
        scrollPaneTabela.setPreferredSize(new Dimension(850, 350));
        scrollPaneTabela.setMinimumSize(new Dimension(850, 200));
        scrollPaneTabela.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        
        // Configurar tamanho da tabela
        tabelaUsuarios.setPreferredScrollableViewportSize(new Dimension(830, 330));
        tabelaUsuarios.getTableHeader().setBackground(new Color(41, 128, 185));
        tabelaUsuarios.getTableHeader().setForeground(Color.WHITE);
        
        // Dividir a tela
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setTopComponent(panelFormulario);
        splitPane.setBottomComponent(scrollPaneTabela);
        splitPane.setResizeWeight(0.65);
        splitPane.setContinuousLayout(true);
        splitPane.setDividerLocation(0.65);
        
        // Adicionar tudo ao painel principal
        panelPrincipal.add(panelFiltros, BorderLayout.NORTH);
        panelPrincipal.add(splitPane, BorderLayout.CENTER);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        // Configurar o frame
        this.setContentPane(panelPrincipal);
        configurarEstiloComponentes();
        this.setMinimumSize(new Dimension(800, 560));
        this.setPreferredSize(new Dimension(900, 600));
        this.pack();
        this.setClosable(true);
        this.setMaximizable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        
        // Centralizar
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setLocation((screenSize.width - this.getWidth()) / 2, (screenSize.height - this.getHeight()) / 2);
    }

    private void configurarTituloSecao(JPanel painel, String titulo) {
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(titulo),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
    }

    private void configurarTamanhoBotoes() {
        JButton[] botoes = {
            btNovo, btSalvar, btEditar, btExcluir,
            btCancelar, btLimpar, btBuscar
        };

        for (JButton botao : botoes) {
            botao.setFont(new Font("Segoe UI", Font.BOLD, 12));
            FontMetrics metricas = botao.getFontMetrics(botao.getFont());
            int largura = Math.max(112, metricas.stringWidth(botao.getText()) + 32);
            int altura = Math.max(36, metricas.getHeight() + 12);
            Dimension tamanho = new Dimension(largura, altura);
            botao.setPreferredSize(tamanho);
            botao.setMinimumSize(tamanho);
        }
    }

    private void configurarEstiloComponentes() {
        JTextField[] campos = {
            txtId, txtNome, txtLogin, txtSenha, txtEmail, txtCargo,
            txtMatricula, txtDepartamento, txtSalario, txtDataAdmissao, txtDataDemissao,
            txtCpf, txtDataNascimento, txtTelefone, txtEndereco, txtBairro, txtCidade,
            txtEstado, txtCep, txtLimiteCredito, txtPontosFidelidade, txtCnpj,
            txtRazaoSocial, txtNomeFantasia, txtInscricaoEstadual, txtTelefoneContato,
            txtEmailContato, txtEnderecoFornecedor, txtCondicoesPagamento, txtPrazoEntrega,
            txtFiltroNome, txtFiltroCpfCnpj
        };

        for (JTextField campo : campos) {
            campo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            int largura = campo == txtEndereco || campo == txtEnderecoFornecedor
                || campo == txtEmail || campo == txtEmailContato
                || campo == txtCondicoesPagamento
                ? 220 : 150;
            Dimension tamanho = new Dimension(largura, 28);
            campo.setPreferredSize(tamanho);
            campo.setMinimumSize(new Dimension(100, 28));
        }

        JComboBox<?>[] combos = {
            comboNivelAcesso, comboTipoUsuario, comboFiltroTipo
        };

        for (JComboBox<?> combo : combos) {
            combo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            Dimension tamanho = new Dimension(combo.getPreferredSize().width, 28);
            combo.setPreferredSize(tamanho);
            combo.setMinimumSize(new Dimension(110, 28));
        }

        chkAtivo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        chkFiltroAtivos.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JPanel[] paineisCampos = {
            panelCamposBasicos, panelCamposFuncionario,
            panelCamposCliente, panelCamposFornecedor
        };
        int[] alturas = {240, 150, 300, 360};

        for (int i = 0; i < paineisCampos.length; i++) {
            JPanel painel = paineisCampos[i];
            painel.setPreferredSize(new Dimension(760, alturas[i]));
            painel.setMinimumSize(new Dimension(650, alturas[i]));
            painel.setMaximumSize(new Dimension(760, alturas[i]));

            for (Component componente : painel.getComponents()) {
                if (componente instanceof JLabel label) {
                    label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                    label.setPreferredSize(new Dimension(label.getPreferredSize().width, 24));
                }
            }
        }
    }
    
    private void configurarEventos() {
        // Evento do comboTipoUsuario para mostrar/ocultar abas
        comboTipoUsuario.addActionListener(e -> atualizarAbasPorTipo());
        
        // Eventos dos botões
        btNovo.addActionListener(e -> novoUsuario());
        btSalvar.addActionListener(e -> salvarUsuario());
        btEditar.addActionListener(e -> editarUsuario());
        btExcluir.addActionListener(e -> excluirUsuario());
        btCancelar.addActionListener(e -> cancelarEdicao());
        btLimpar.addActionListener(e -> limparFormulario());
        btBuscar.addActionListener(e -> buscarUsuarios());
        
        // Evento da tabela
        tabelaUsuarios.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    selecionarUsuarioDaTabela();
                }
            }
        });
        
        // Inicializar estado das abas
        atualizarAbasPorTipo();
    }
    
    private void atualizarAbasPorTipo() {
        if (abaInicial >= 0) {
            String tipoFocado = tipoUsuarioFocado();
            if (tipoFocado != null) {
                comboTipoUsuario.setSelectedItem(tipoFocado);
            }
            return;
        }

        String tipo = (String) comboTipoUsuario.getSelectedItem();
        
        // Limpar campos das abas que não correspondem ao tipo atual
        if (!Usuario.TIPO_FUNCIONARIO.equals(tipo)) {
            limparCamposFuncionario();
        }
        if (!Usuario.TIPO_CLIENTE.equals(tipo)) {
            limparCamposCliente();
        }
        if (!Usuario.TIPO_FORNECEDOR.equals(tipo)) {
            limparCamposFornecedor();
        }

        // Habilitar apenas as abas compatíveis com o tipo de usuário.
        boolean funcionario = Usuario.TIPO_FUNCIONARIO.equals(tipo);
        boolean cliente = Usuario.TIPO_CLIENTE.equals(tipo);
        boolean fornecedor = Usuario.TIPO_FORNECEDOR.equals(tipo);
        tabbedPaneCampos.setEnabledAt(0, true);
        tabbedPaneCampos.setEnabledAt(1, true);
        tabbedPaneCampos.setEnabledAt(2, true);
        tabbedPaneCampos.setEnabledAt(3, true);

        if (funcionario) {
            selecionarAba(1);
        } else if (cliente) {
            selecionarAba(2);
        } else if (fornecedor) {
            selecionarAba(3);
        } else {
            selecionarAba(0);
        }
    }
    
    private void novoUsuario() {
        limparFormulario();
        usuarioSelecionado = null;
        txtNome.requestFocus();
    }
    
    private void salvarUsuario() {
        try {
            if (!validarFormulario()) {
                return;
            }
            
            Usuario usuario = criarUsuarioDoFormulario();
            
            if (usuario.getId() == null || usuario.getId() == 0) {
                // Novo usuário
                usuarioDao.salvar(usuario);
                JOptionPane.showMessageDialog(this, "Usuário salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                // Atualização
                usuarioDao.atualizar(usuario);
                JOptionPane.showMessageDialog(this, "Usuário atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
            
            limparFormulario();
            carregarUsuarios();
            
        } catch (Exception e) {
            logger.error("Erro ao salvar usuário: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Erro ao salvar usuário: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void editarUsuario() {
        int linhaSelecionada = tabelaUsuarios.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Integer id = (Integer) modeloTabela.getValueAt(linhaSelecionada, 0);
            Usuario usuario = usuarioDao.buscarPorId(id);
            
            if (usuario != null) {
                preencherFormulario(usuario);
                usuarioSelecionado = usuario;
            }
            
        } catch (Exception e) {
            logger.error("Erro ao carregar usuário: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Erro ao carregar usuário: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void excluirUsuario() {
        int linhaSelecionada = tabelaUsuarios.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmacao = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja excluir este usuário?", 
            "Confirmar Exclusão", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                Integer id = (Integer) modeloTabela.getValueAt(linhaSelecionada, 0);
                usuarioDao.remover(id);
                
                JOptionPane.showMessageDialog(this, "Usuário excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                limparFormulario();
                carregarUsuarios();
                
            } catch (Exception e) {
                logger.error("Erro ao excluir usuário: " + e.getMessage(), e);
                JOptionPane.showMessageDialog(this, "Erro ao excluir usuário: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void cancelarEdicao() {
        limparFormulario();
        usuarioSelecionado = null;
    }
    
    private void limparFormulario() {
        txtId.setText("");
        txtNome.setText("");
        txtLogin.setText("");
        txtSenha.setText("");
        txtEmail.setText("");
        txtCargo.setText("");
        comboNivelAcesso.setSelectedIndex(0);
        comboTipoUsuario.setSelectedIndex(0);
        chkAtivo.setSelected(true);
        
        limparCamposFuncionario();
        limparCamposCliente();
        limparCamposFornecedor();
        
        atualizarAbasPorTipo();
    }
    
    private void limparCamposFuncionario() {
        txtMatricula.setText("");
        txtDepartamento.setText("");
        txtSalario.setText("");
        txtDataAdmissao.setText("");
        txtDataDemissao.setText("");
    }
    
    private void limparCamposCliente() {
        txtCpf.setText("");
        txtDataNascimento.setText("");
        txtTelefone.setText("");
        txtEndereco.setText("");
        txtBairro.setText("");
        txtCidade.setText("");
        txtEstado.setText("");
        txtCep.setText("");
        txtLimiteCredito.setText("");
        txtPontosFidelidade.setText("");
    }
    
    private void limparCamposFornecedor() {
        txtCnpj.setText("");
        txtRazaoSocial.setText("");
        txtNomeFantasia.setText("");
        txtInscricaoEstadual.setText("");
        txtTelefoneContato.setText("");
        txtEmailContato.setText("");
        txtEnderecoFornecedor.setText("");
        txtCondicoesPagamento.setText("");
        txtPrazoEntrega.setText("");
    }
    
    private void buscarUsuarios() {
        try {
            List<Usuario> usuarios;
            String filtroNome = txtFiltroNome.getText().trim();
            String filtroCpfCnpj = txtFiltroCpfCnpj.getText().trim();
            String filtroTipo = (String) comboFiltroTipo.getSelectedItem();
            boolean apenasAtivos = chkFiltroAtivos.isSelected();
            
            // Buscar por CPF/CNPJ se preenchido
            if (!filtroCpfCnpj.isEmpty()) {
                Usuario usuario = null;
                if ("CLIENTE".equals(filtroTipo)) {
                    usuario = usuarioDao.buscarClientePorCpf(filtroCpfCnpj);
                } else if ("FORNECEDOR".equals(filtroTipo)) {
                    usuario = usuarioDao.buscarFornecedorPorCnpj(filtroCpfCnpj);
                } else {
                    // Buscar em todos os tipos
                    usuario = usuarioDao.buscarClientePorCpf(filtroCpfCnpj);
                    if (usuario == null) {
                        usuario = usuarioDao.buscarFornecedorPorCnpj(filtroCpfCnpj);
                    }
                }
                
                if (usuario != null) {
                    usuarios = List.of(usuario);
                } else {
                    usuarios = List.of();
                }
            } else {
                // Buscar normal por tipo
                if ("TODOS".equals(filtroTipo)) {
                    usuarios = apenasAtivos ? usuarioDao.buscarAtivos() : usuarioDao.listar();
                } else {
                    usuarios = usuarioDao.buscarPorTipo(filtroTipo);
                }
                
                // Filtrar por nome se necessário
                if (!filtroNome.isEmpty()) {
                    usuarios = usuarios.stream()
                        .filter(u -> u.getNome().toLowerCase().contains(filtroNome.toLowerCase()))
                        .toList();
                }
            }
            
            atualizarTabela(filtrarPorTipoFocado(usuarios));
            
        } catch (Exception e) {
            logger.error("Erro ao buscar usuários: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Erro ao buscar usuários: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void selecionarUsuarioDaTabela() {
        editarUsuario();
    }
    
    private void carregarUsuarios() {
        try {
            String tipoFocado = tipoUsuarioFocado();
            List<Usuario> usuarios = tipoFocado != null
                ? usuarioDao.buscarPorTipo(tipoFocado)
                : usuarioDao.listar();
            atualizarTabela(usuarios);
        } catch (Exception e) {
            logger.error("Erro ao carregar usuários: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Erro ao carregar usuários: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String tipoUsuarioFocado() {
        if (abaInicial == ABA_FUNCIONARIO) {
            return Usuario.TIPO_FUNCIONARIO;
        }
        if (abaInicial == ABA_CLIENTE) {
            return Usuario.TIPO_CLIENTE;
        }
        if (abaInicial == ABA_FORNECEDOR) {
            return Usuario.TIPO_FORNECEDOR;
        }
        return null;
    }

    private List<Usuario> filtrarPorTipoFocado(List<Usuario> usuarios) {
        String tipoFocado = tipoUsuarioFocado();
        if (tipoFocado == null) {
            return usuarios;
        }

        return usuarios.stream()
            .filter(usuario -> tipoFocado.equals(usuario.getTipoUsuario()))
            .toList();
    }
    
    private void atualizarTabela(List<Usuario> usuarios) {
        modeloTabela.setRowCount(0);
        
        for (Usuario usuario : usuarios) {
            Object[] linha = {
                usuario.getId(),
                usuario.getNome(),
                usuario.getLogin(),
                usuario.getDescricaoTipoUsuario(),
                usuario.getDescricaoNivelAcesso(),
                usuario.getAtivo() ? "Sim" : "Não"
            };
            modeloTabela.addRow(linha);
        }
    }
    
    private boolean validarFormulario() {
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O nome é obrigatório.", "Validação", JOptionPane.WARNING_MESSAGE);
            txtNome.requestFocus();
            return false;
        }
        
        if (txtLogin.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O login é obrigatório.", "Validação", JOptionPane.WARNING_MESSAGE);
            txtLogin.requestFocus();
            return false;
        }
        
        String tipo = (String) comboTipoUsuario.getSelectedItem();
        
        if (Usuario.TIPO_FUNCIONARIO.equals(tipo)) {
            if (!validarDataIso(txtDataAdmissao, "Data de admissão")) {
                return false;
            }
            if (txtMatricula.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "A matrícula é obrigatória para funcionários.", "Validação", JOptionPane.WARNING_MESSAGE);
                selecionarAba(1);
                txtMatricula.requestFocus();
                return false;
            }
        } else if (Usuario.TIPO_CLIENTE.equals(tipo)) {
            if (!validarDataIso(txtDataNascimento, "Data de nascimento")) {
                return false;
            }
            if (txtCpf.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "O CPF é obrigatório para clientes.", "Validação", JOptionPane.WARNING_MESSAGE);
                selecionarAba(2);
                txtCpf.requestFocus();
                return false;
            }
        } else if (Usuario.TIPO_FORNECEDOR.equals(tipo)) {
            if (txtCnpj.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "O CNPJ é obrigatório para fornecedores.", "Validação", JOptionPane.WARNING_MESSAGE);
                selecionarAba(3);
                txtCnpj.requestFocus();
                return false;
            }
        }
        
        return true;
    }

    private boolean validarDataIso(JTextField campo, String nomeCampo) {
        String valor = campo.getText().trim();
        if (valor.isEmpty()) {
            return true;
        }

        try {
            LocalDate.parse(valor);
            return true;
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                nomeCampo + " inválida. Use o formato AAAA-MM-DD.",
                "Validação",
                JOptionPane.WARNING_MESSAGE);
            campo.requestFocus();
            return false;
        }
    }

    private void selecionarAba(int indice) {
        if (indice >= 0 && indice < tabbedPaneCampos.getTabCount()) {
            tabbedPaneCampos.setSelectedIndex(indice);
        }
    }
    
    private Usuario criarUsuarioDoFormulario() {
        Usuario usuario = new Usuario();
        
        // Se há um usuário selecionado, usamos seu ID para atualização
        if (usuarioSelecionado != null) {
            usuario.setId(usuarioSelecionado.getId());
        } else if (!txtId.getText().trim().isEmpty()) {
            try {
                usuario.setId(Integer.parseInt(txtId.getText()));
            } catch (NumberFormatException e) {
                // Ignorar erro, será tratado como novo usuário
            }
        }
        
        // Campos básicos
        usuario.setNome(txtNome.getText().trim());
        usuario.setLogin(txtLogin.getText().trim());
        usuario.setSenha(new String(txtSenha.getPassword()));
        usuario.setEmail(txtEmail.getText().trim());
        usuario.setCargo(txtCargo.getText().trim());
        usuario.setNivelAcesso((String) comboNivelAcesso.getSelectedItem());
        usuario.setTipoUsuario((String) comboTipoUsuario.getSelectedItem());
        usuario.setAtivo(chkAtivo.isSelected());
        
        // Campos específicos de Funcionário
        usuario.setMatricula(txtMatricula.getText().trim());
        usuario.setDepartamento(txtDepartamento.getText().trim());
        try {
            usuario.setSalario(txtSalario.getText().trim().isEmpty() ? null : Double.parseDouble(txtSalario.getText().replace(",", ".")));
        } catch (NumberFormatException e) {
            usuario.setSalario(null);
        }
        usuario.setDataAdmissao(txtDataAdmissao.getText().trim().isEmpty()
            ? null
            : LocalDate.parse(txtDataAdmissao.getText().trim()).atStartOfDay());
        usuario.setDataDemissao(txtDataDemissao.getText().trim().isEmpty() ? null : txtDataDemissao.getText().trim());
        
        // Campos específicos de Cliente
        usuario.setCpf(txtCpf.getText().trim());
        usuario.setDataNascimento(txtDataNascimento.getText().trim());
        usuario.setTelefone(txtTelefone.getText().trim());
        usuario.setEndereco(txtEndereco.getText().trim());
        usuario.setBairro(txtBairro.getText().trim());
        usuario.setCidade(txtCidade.getText().trim());
        usuario.setEstado(txtEstado.getText().trim());
        usuario.setCep(txtCep.getText().trim());
        usuario.setLimiteCredito(txtLimiteCredito.getText().trim());
        try {
            usuario.setPontosFidelidade(txtPontosFidelidade.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtPontosFidelidade.getText()));
        } catch (NumberFormatException e) {
            usuario.setPontosFidelidade(0);
        }
        
        // Campos específicos de Fornecedor
        usuario.setCnpj(txtCnpj.getText().trim());
        usuario.setRazaoSocial(txtRazaoSocial.getText().trim());
        usuario.setNomeFantasia(txtNomeFantasia.getText().trim());
        usuario.setInscricaoEstadual(txtInscricaoEstadual.getText().trim());
        usuario.setTelefoneContato(txtTelefoneContato.getText().trim());
        usuario.setEmailContato(txtEmailContato.getText().trim());
        usuario.setEnderecoFornecedor(txtEnderecoFornecedor.getText().trim());
        usuario.setCondicoesPagamento(txtCondicoesPagamento.getText().trim());
        try {
            usuario.setPrazoEntrega(txtPrazoEntrega.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtPrazoEntrega.getText()));
        } catch (NumberFormatException e) {
            usuario.setPrazoEntrega(0);
        }
        
        return usuario;
    }
    
    private void preencherFormulario(Usuario usuario) {
        // Campos básicos
        txtId.setText(usuario.getId() != null ? usuario.getId().toString() : "");
        txtNome.setText(usuario.getNome());
        txtLogin.setText(usuario.getLogin());
        txtSenha.setText(usuario.getSenha());
        txtEmail.setText(usuario.getEmail());
        txtCargo.setText(usuario.getCargo());
        comboNivelAcesso.setSelectedItem(usuario.getNivelAcesso());
        comboTipoUsuario.setSelectedItem(usuario.getTipoUsuario());
        chkAtivo.setSelected(usuario.getAtivo());
        
        // Campos específicos de Funcionário
        txtMatricula.setText(usuario.getMatricula());
        txtDepartamento.setText(usuario.getDepartamento());
        txtSalario.setText(usuario.getSalario() != null ? usuario.getSalario().toString() : "");
        txtDataAdmissao.setText(usuario.getDataAdmissao() != null ? usuario.getDataAdmissao().toLocalDate().toString() : "");
        txtDataDemissao.setText(usuario.getDataDemissao());
        
        // Campos específicos de Cliente
        txtCpf.setText(usuario.getCpf());
        txtDataNascimento.setText(usuario.getDataNascimento());
        txtTelefone.setText(usuario.getTelefone());
        txtEndereco.setText(usuario.getEndereco());
        txtBairro.setText(usuario.getBairro());
        txtCidade.setText(usuario.getCidade());
        txtEstado.setText(usuario.getEstado());
        txtCep.setText(usuario.getCep());
        txtLimiteCredito.setText(usuario.getLimiteCredito());
        txtPontosFidelidade.setText(usuario.getPontosFidelidade() != null ? usuario.getPontosFidelidade().toString() : "");
        
        // Campos específicos de Fornecedor
        txtCnpj.setText(usuario.getCnpj());
        txtRazaoSocial.setText(usuario.getRazaoSocial());
        txtNomeFantasia.setText(usuario.getNomeFantasia());
        txtInscricaoEstadual.setText(usuario.getInscricaoEstadual());
        txtTelefoneContato.setText(usuario.getTelefoneContato());
        txtEmailContato.setText(usuario.getEmailContato());
        txtEnderecoFornecedor.setText(usuario.getEnderecoFornecedor());
        txtCondicoesPagamento.setText(usuario.getCondicoesPagamento());
        txtPrazoEntrega.setText(usuario.getPrazoEntrega() != null ? usuario.getPrazoEntrega().toString() : "");
        
        atualizarAbasPorTipo();
    }
    
}
