package view;

import database.dao.ProcessoTabelaDAO;
import database.dao.ReplicacaoProcessoDAO;
import database.model.TB_REPLICACAO_DIRECAO;
import database.model.TB_REPLICACAO_PROCESSO;
import database.model.TB_REPLICACAO_PROCESSO_TABELA;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class TelaReplicacaoProcessoTabelaView extends JFrame {

    private enum ModoTela {NENHUM, INSERT, UPDATE}
    private ModoTela modoTela = ModoTela.NENHUM;

    private JTextField txfId;
    private JComboBox<TB_REPLICACAO_PROCESSO> cbProcesso;
    private JTextField txfTabelaOrigem;
    private JTextField txfTabelaDestino;
    private JTextField txfOrdem;
    private JCheckBox chkHabilitado;
    private JTextArea txtWhere;


    private JButton btnSalvar;
    private JButton btnAdicionar;
    private JButton btnBuscar;
    private JButton btnExcluir;

    private Connection conn;
    private ProcessoTabelaDAO daoTabela;
    private ReplicacaoProcessoDAO daoProcesso;

    public TelaReplicacaoProcessoTabelaView(Connection conn) throws SQLException {

        this.conn = conn;
        this.daoTabela = new ProcessoTabelaDAO(conn);
        this.daoProcesso = new ReplicacaoProcessoDAO(conn);

        setTitle("TB_REPLICACAO_PROCESSO_TABELA");
        setSize(720, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        

        btnBuscar = new JButton("BUSCAR");
        btnBuscar.setBounds(10, 10, 160, 30);
        getContentPane().add(btnBuscar);

        btnAdicionar = new JButton("ADICIONAR");
        btnAdicionar.setBounds(180, 10, 160, 30);
        getContentPane().add(btnAdicionar);

        btnSalvar = new JButton("SALVAR");
        btnSalvar.setBounds(350, 10, 160, 30);
        getContentPane().add(btnSalvar);

        btnExcluir = new JButton("EXCLUIR");
        btnExcluir.setBounds(520, 10, 160, 30);
        getContentPane().add(btnExcluir);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(10, 70, 140, 25);
        getContentPane().add(lblId);

        txfId = new JTextField();
        txfId.setBounds(160, 70, 220, 25);
        getContentPane().add(txfId);

        JLabel lblProcesso = new JLabel("PROCESSO:");
        lblProcesso.setBounds(10, 105, 140, 25);
        getContentPane().add(lblProcesso);

        cbProcesso = new JComboBox<>();
        cbProcesso.setBounds(160, 105, 520, 25);
        getContentPane().add(cbProcesso);

        JLabel lblTabelaOrigem = new JLabel("TABELA_ORIGEM:");
        lblTabelaOrigem.setBounds(10, 140, 140, 25);
        getContentPane().add(lblTabelaOrigem);

        txfTabelaOrigem = new JTextField();
        txfTabelaOrigem.setBounds(160, 140, 520, 25);
        getContentPane().add(txfTabelaOrigem);

        JLabel lblTabelaDestino = new JLabel("TABELA_DESTINO:");
        lblTabelaDestino.setBounds(10, 175, 140, 25);
        getContentPane().add(lblTabelaDestino);

        txfTabelaDestino = new JTextField();
        txfTabelaDestino.setBounds(160, 175, 520, 25);
        getContentPane().add(txfTabelaDestino);

        JLabel lblOrdem = new JLabel("ORDEM:");
        lblOrdem.setBounds(10, 210, 140, 25);
        getContentPane().add(lblOrdem);

        txfOrdem = new JTextField();
        txfOrdem.setBounds(160, 210, 220, 25);
        getContentPane().add(txfOrdem);

        JLabel lblHabilitado = new JLabel("HABILITADO:");
        lblHabilitado.setBounds(10, 245, 140, 25);
        getContentPane().add(lblHabilitado);

        chkHabilitado = new JCheckBox("Sim");
        chkHabilitado.setBounds(160, 245, 20, 25);
        getContentPane().add(chkHabilitado);

        JLabel lblWhere = new JLabel("DS_WHERE:");
        lblWhere.setBounds(10, 280, 140, 25);
        getContentPane().add(lblWhere);

        txtWhere = new JTextArea();
        JScrollPane scrollWhere = new JScrollPane(txtWhere);
        scrollWhere.setBounds(160, 280, 520, 80);
        getContentPane().add(scrollWhere);


        cbProcesso.removeAllItems();
        ArrayList<TB_REPLICACAO_PROCESSO> processos = daoProcesso.selectAll();
        for (TB_REPLICACAO_PROCESSO processo : processos) {
            cbProcesso.addItem(processo);
        }

        txfId.setEnabled(false);
        cbProcesso.setEnabled(false);
        txfTabelaOrigem.setEnabled(false);
        txfTabelaDestino.setEnabled(false);
        txfOrdem.setEnabled(false);
        chkHabilitado.setEnabled(false);
        txtWhere.setEnabled(false);

        btnSalvar.setEnabled(false);
        btnExcluir.setEnabled(false);

        btnAdicionar.addActionListener(e -> {
            modoTela = ModoTela.INSERT;

            txfId.setText("");
            if (cbProcesso.getItemCount() > 0){
                cbProcesso.setSelectedIndex(0);
            }

            txfTabelaOrigem.setText("");
            txfTabelaDestino.setText("");
            txfOrdem.setText("");
            chkHabilitado.setSelected(true);
            txtWhere.setText("");

            cbProcesso.setEnabled(true);
            txfTabelaOrigem.setEnabled(true);
            txfTabelaDestino.setEnabled(true);
            txfOrdem.setEnabled(true);
            chkHabilitado.setEnabled(true);
            txtWhere.setEnabled(true);

            btnSalvar.setEnabled(true);
            btnExcluir.setEnabled(true);
        });

        btnSalvar.addActionListener(e -> {
            try {

                if (cbProcesso.getSelectedItem() == null){
                    JOptionPane.showMessageDialog(this, "Selecione um processo");
                    return;
                }

                if (txfTabelaOrigem.getText().trim().isEmpty() || txfTabelaDestino.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Informe TABELA_ORIGEM e TABELA_DESTINO");
                    return;
                }

                if (txfOrdem.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Informe a ORDEM");
                    return;
                }

                int ordem;

                try{
                    ordem = Integer.parseInt(txfOrdem.getText());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Ordem deve ser um número");
                    return;
                }

                TB_REPLICACAO_PROCESSO pSel = (TB_REPLICACAO_PROCESSO) cbProcesso.getSelectedItem();

                TB_REPLICACAO_PROCESSO_TABELA t = new TB_REPLICACAO_PROCESSO_TABELA();
                t.setProcesso_id(pSel.getId());
                t.setTabela_origem(txfTabelaOrigem.getText().trim());
                t.setTabela_destino(txfTabelaDestino.getText().trim());
                t.setOrdem(ordem);
                t.setHabilitado(chkHabilitado.isSelected());
                t.setDs_where(txtWhere.getText().trim());

                if (modoTela == ModoTela.INSERT){
                    daoTabela.insert(t);
                    JOptionPane.showMessageDialog(this, "Tabela inserida com sucesso");
                } else if (modoTela == ModoTela.UPDATE){
                    if (txfId.getText().trim().isEmpty()){
                        JOptionPane.showMessageDialog(this, "Informe o ID do processo");
                        return;
                    }
                    t.setId(Long.parseLong(txfId.getText().trim()));
                    daoTabela.update(t);
                    JOptionPane.showMessageDialog(this, "Tabela atualizada com sucesso");
                } else {
                    JOptionPane.showMessageDialog(this, "Clique em ADICIONAR ou BUSCAR antes de salvar");
                    return;
                }

                modoTela = ModoTela.NENHUM;

                txfId.setEnabled(false);
                cbProcesso.setEnabled(false);
                txfTabelaOrigem.setEnabled(false);
                txfTabelaDestino.setEnabled(false);
                txfOrdem.setEnabled(false);
                chkHabilitado.setEnabled(false);
                txtWhere.setEnabled(false);

                btnSalvar.setEnabled(false);
                btnExcluir.setEnabled(false);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao salvar: " + ex.getMessage(), "ERRO", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnExcluir.addActionListener(e -> {
            try {
                if (txfId.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Nenhum registro carregado para excluir.");
                    return;
                }

                int op = JOptionPane.showConfirmDialog(this, "Confirma exclusão?", "Excluir",
                        JOptionPane.YES_NO_OPTION);

                if (op != JOptionPane.YES_OPTION) return;

                long id = Long.parseLong(txfId.getText().trim());
                daoTabela.delete(id);

                JOptionPane.showMessageDialog(this, "Excluído com sucesso.");

                modoTela = ModoTela.NENHUM;

                txfId.setText("");
                if (cbProcesso.getItemCount() > 0) cbProcesso.setSelectedIndex(0);

                txfTabelaOrigem.setText("");
                txfTabelaDestino.setText("");
                txfOrdem.setText("");
                chkHabilitado.setSelected(false);
                txtWhere.setText("");

                cbProcesso.setEnabled(false);
                txfTabelaOrigem.setEnabled(false);
                txfTabelaDestino.setEnabled(false);
                txfOrdem.setEnabled(false);
                chkHabilitado.setEnabled(false);
                txtWhere.setEnabled(false);

                btnSalvar.setEnabled(false);
                btnExcluir.setEnabled(false);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage());
            }
        });

        btnBuscar.addActionListener(e -> {
            try {
                ConsultaProcessoTabelaDialog dlg = new ConsultaProcessoTabelaDialog(this, daoTabela);
                dlg.setVisible(true);

                TB_REPLICACAO_PROCESSO_TABELA sel = dlg.getSelecionado();
                if (sel == null) return;

                modoTela = ModoTela.UPDATE;

                txfId.setText(String.valueOf(sel.getId()));
                txfTabelaOrigem.setText(sel.getTabela_origem());
                txfTabelaDestino.setText(sel.getTabela_destino());
                txfOrdem.setText(String.valueOf(sel.getOrdem()));
                chkHabilitado.setSelected(sel.isHabilitado());
                txtWhere.setText(sel.getDs_where());

                long pid = sel.getProcesso_id();
                for (int i = 0; i < cbProcesso.getItemCount(); i++) {
                    TB_REPLICACAO_PROCESSO item = cbProcesso.getItemAt(i);
                    if (item != null && item.getId() == pid) {
                        cbProcesso.setSelectedIndex(i);
                        break;
                    }
                }

                cbProcesso.setEnabled(true);
                txfTabelaOrigem.setEnabled(true);
                txfTabelaDestino.setEnabled(true);
                txfOrdem.setEnabled(true);
                chkHabilitado.setEnabled(true);
                txtWhere.setEnabled(true);

                btnSalvar.setEnabled(true);
                btnExcluir.setEnabled(true);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao buscar: " + ex.getMessage());
            }
        });
    }

}
