package view;

import database.dao.DirecaoDAO;
import database.dao.ReplicacaoProcessoDAO;
import database.model.TB_REPLICACAO_DIRECAO;
import database.model.TB_REPLICACAO_PROCESSO;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class TelaReplicacaoDirecaoView extends JFrame {

    private enum ModoTela{NENHUM, INSERT, UPDATE};
    private ModoTela modoTela = ModoTela.NENHUM;

    private JTextField txfId;
    private JComboBox<TB_REPLICACAO_PROCESSO> cbProcesso;

    private JTextField txfOrigem;
    private JTextField txfDestino;
    private JTextField txfUsuarioOrigem;
    private JTextField txfUsuarioDestino;
    private JTextField txfSenhaOrigem;
    private JTextField txfSenhaDestino;
    private JCheckBox chkHabilitado;

    private JButton btnSalvar;
    private JButton btnAdicionar;
    private JButton btnBuscar;
    private JButton btnExcluir;

    private Connection conn;
    private DirecaoDAO daoDirecao;
    private ReplicacaoProcessoDAO daoProcesso;

    public TelaReplicacaoDirecaoView(Connection conn) throws SQLException {

        this.conn = conn;
        this.daoDirecao = new DirecaoDAO(conn);
        this.daoProcesso = new ReplicacaoProcessoDAO(conn);

        setTitle("TB_REPLICACAO_DIRECAO");
        setSize(720, 500);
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

        cbProcesso.removeAllItems();
        ArrayList<TB_REPLICACAO_PROCESSO> processos = daoProcesso.selectAll();
        for (TB_REPLICACAO_PROCESSO processo : processos) {
            cbProcesso.addItem(processo);
        }

        JLabel lblHabilitado = new JLabel("HABILITADO:");
        lblHabilitado.setBounds(10, 140, 140, 25);
        getContentPane().add(lblHabilitado);

        chkHabilitado = new JCheckBox("Habilitado");
        chkHabilitado.setBounds(160, 140, 20, 20);
        getContentPane().add(chkHabilitado);

        JLabel lblOrigem = new JLabel("ORIGEM");
        lblOrigem.setBounds(10, 180, 140, 25);
        lblOrigem.setFont(lblOrigem.getFont().deriveFont(Font.BOLD));
        getContentPane().add(lblOrigem);


        JLabel lblDirecaoOrigem = new JLabel("DIREÇÃO_ORIGEM:");
        lblDirecaoOrigem.setBounds(20, 210, 120, 25);
        getContentPane().add(lblDirecaoOrigem);

        txfOrigem = new JTextField();
        txfOrigem.setBounds(160, 210, 220, 25);
        getContentPane().add(txfOrigem);

        JLabel lblUsuarioOrigem = new JLabel("USUÁRIO_ORIGEM:");
        lblUsuarioOrigem.setBounds(20, 245, 120, 25);
        getContentPane().add(lblUsuarioOrigem);

        txfUsuarioOrigem = new JTextField();
        txfUsuarioOrigem.setBounds(160, 245, 220, 25);
        getContentPane().add(txfUsuarioOrigem);

        JLabel lblSenhaOrigem = new JLabel("SENHA_ORIGEM:");
        lblSenhaOrigem.setBounds(20, 280, 120, 25);
        getContentPane().add(lblSenhaOrigem);

        txfSenhaOrigem = new JTextField();
        txfSenhaOrigem.setBounds(160, 280, 220, 25);
        getContentPane().add(txfSenhaOrigem);


        JLabel lblDestino = new JLabel("DESTINO");
        lblDestino.setBounds(10, 330, 140, 25);
        lblDestino.setFont(lblDestino.getFont().deriveFont(Font.BOLD));
        getContentPane().add(lblDestino);

        JLabel lblDirecaoDestino = new JLabel("DIREÇÃO_DESTINO:");
        lblDirecaoDestino.setBounds(20, 360, 120, 25);
        getContentPane().add(lblDirecaoDestino);

        txfDestino = new JTextField();
        txfDestino.setBounds(160, 360, 220, 25);
        getContentPane().add(txfDestino);

        JLabel lblUsuarioDestino = new JLabel("USUÁRIO_DESTINO:");
        lblUsuarioDestino.setBounds(20, 395, 120, 25);
        getContentPane().add(lblUsuarioDestino);

        txfUsuarioDestino = new JTextField();
        txfUsuarioDestino.setBounds(160, 395, 220, 25);
        getContentPane().add(txfUsuarioDestino);

        JLabel lblSenhaDestino = new JLabel("SENHA_DESTINO:");
        lblSenhaDestino.setBounds(20, 430, 120, 25);
        getContentPane().add(lblSenhaDestino);

        txfSenhaDestino = new JTextField();
        txfSenhaDestino.setBounds(160, 430, 220, 25);
        getContentPane().add(txfSenhaDestino);


        txfId.setEnabled(false);
        cbProcesso.setEnabled(false);
        txfOrigem.setEnabled(false);
        txfUsuarioOrigem.setEnabled(false);
        txfSenhaOrigem.setEnabled(false);
        txfDestino.setEnabled(false);
        txfUsuarioDestino.setEnabled(false);
        txfSenhaDestino.setEnabled(false);
        chkHabilitado.setEnabled(false);

        btnSalvar.setEnabled(false);
        btnExcluir.setEnabled(false);

        btnAdicionar.addActionListener(e -> {
            modoTela  = ModoTela.INSERT;

            txfId.setText("");
            if(cbProcesso.getItemCount() > 0){
                cbProcesso.setSelectedIndex(0);
            }
            chkHabilitado.setSelected(true);

            txfOrigem.setText("");
            txfUsuarioOrigem.setText("");
            txfSenhaOrigem.setText("");

            txfDestino.setText("");
            txfUsuarioDestino.setText("");
            txfSenhaDestino.setText("");

            cbProcesso.setEnabled(true);
            chkHabilitado.setEnabled(true);

            txfOrigem.setEnabled(true);
            txfUsuarioOrigem.setEnabled(true);
            txfSenhaOrigem.setEnabled(true);
            txfDestino.setEnabled(true);
            txfUsuarioDestino.setEnabled(true);
            txfSenhaDestino.setEnabled(true);

            btnSalvar.setEnabled(true);
            btnExcluir.setEnabled(true);
        });

        btnSalvar.addActionListener(e -> {
            try {

                if (cbProcesso.getSelectedItem() == null) {
                    JOptionPane.showMessageDialog(this, "Informe um PROCESSO");
                    return;
                }

                if (txfOrigem.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Informe uma ORIGEM");
                    return;
                }

                if (txfDestino.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Informe uma DESTINO");
                    return;
                }

                if (txfSenhaOrigem.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Informe uma SENHA-ORIGEM");
                    return;
                }

                if (txfSenhaDestino.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Informe uma SENHA-DESTINO");
                    return;
                }

                if (txfUsuarioOrigem.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Informe uma USUÁRIO-ORIGEM");
                    return;
                }

                if (txfUsuarioDestino.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Informe uma USUÁRIO-DESTINO");
                    return;
                }


                TB_REPLICACAO_PROCESSO pSel = (TB_REPLICACAO_PROCESSO) cbProcesso.getSelectedItem();

                TB_REPLICACAO_DIRECAO d = new TB_REPLICACAO_DIRECAO();
                d.setProcesso_id(pSel.getId());
                d.setHabiliado(chkHabilitado.isSelected());
                d.setDirecao_origem(txfOrigem.getText().trim());
                d.setUsuario_origem(txfUsuarioOrigem.getText().trim());
                d.setSenha_origem(txfSenhaOrigem.getText().trim());
                d.setDirecao_destino(txfDestino.getText().trim());
                d.setUsuario_destino(txfUsuarioDestino.getText().trim());
                d.setSenha_destino(txfSenhaDestino.getText().trim());

                if (modoTela == ModoTela.INSERT) {
                    daoDirecao.insert(d);
                    JOptionPane.showMessageDialog(this, "Direção Cadastrada");
                } else if (modoTela == ModoTela.UPDATE){
                    if (txfId.getText().trim().isEmpty()){
                        JOptionPane.showMessageDialog(this, "ID não carregado para update");
                    }
                    d.setId(Long.parseLong(txfId.getText().trim()));
                    daoDirecao.update(d);
                } else
                {
                    JOptionPane.showMessageDialog(this, "Clique em ADICIONAR ou BUSCAR antes de salvar");
                }

                modoTela = ModoTela.NENHUM;

                txfId.setEnabled(false);
                cbProcesso.setEnabled(false);
                txfOrigem.setEnabled(false);
                txfUsuarioOrigem.setEnabled(false);
                txfSenhaOrigem.setEnabled(false);
                txfDestino.setEnabled(false);
                txfUsuarioDestino.setEnabled(false);
                txfSenhaDestino.setEnabled(false);
                chkHabilitado.setEnabled(false);

                btnSalvar.setEnabled(false);
                btnExcluir.setEnabled(false);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao Salvar: " + ex.getMessage(), "ERRO", JOptionPane.ERROR_MESSAGE);
            }

        });

        btnExcluir.addActionListener(e -> {
            try {
                if (txfId.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "ID não carregado para exclusão!");
                    return;
                }

                int op = JOptionPane.showConfirmDialog(null, "Deseja excluir o processo?", "Exluir", JOptionPane.YES_NO_OPTION);
                if (op != JOptionPane.YES_OPTION) return;

                long id = Long.parseLong(txfId.getText().trim());
                daoDirecao.delete(id);
                JOptionPane.showMessageDialog(this, "Direcao Excluido");


                modoTela = ModoTela.NENHUM;

                txfId.setEnabled(false);
                cbProcesso.setEnabled(false);
                txfOrigem.setEnabled(false);
                txfUsuarioOrigem.setEnabled(false);
                txfSenhaOrigem.setEnabled(false);
                txfDestino.setEnabled(false);
                txfUsuarioDestino.setEnabled(false);
                txfSenhaDestino.setEnabled(false);
                chkHabilitado.setEnabled(false);

                btnSalvar.setEnabled(false);
                btnExcluir.setEnabled(false);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao excluir registro: " + ex.getMessage());
            }
        });

        btnBuscar.addActionListener(e -> {
            try {
                ConsultaDirecaoDialog dlg = new ConsultaDirecaoDialog(this, daoDirecao);
                dlg.setVisible(true);

                TB_REPLICACAO_DIRECAO sel = dlg.getSelecionado();

                if (sel == null) return;

                modoTela = ModoTela.UPDATE;

                txfId.setText(String.valueOf(sel.getId()));
                chkHabilitado.setSelected(sel.isHabiliado());


                txfOrigem.setText(sel.getDirecao_origem());
                txfUsuarioOrigem.setText(sel.getUsuario_origem());
                txfSenhaOrigem.setText(sel.getSenha_origem());

                txfDestino.setText(sel.getDirecao_destino());
                txfUsuarioDestino.setText(sel.getUsuario_destino());
                txfSenhaDestino.setText(sel.getSenha_destino());

                Long id = sel.getProcesso_id();

                for (int i = 0; i < cbProcesso.getItemCount(); i++) {
                    TB_REPLICACAO_PROCESSO item = cbProcesso.getItemAt(i);
                    if (item.getId().equals(id)) {
                        cbProcesso.setSelectedIndex(i);
                        break;
                    }
                }

                cbProcesso.setEnabled(true);
                chkHabilitado.setEnabled(true);
                txfId.setEnabled(true);
                txfOrigem.setEnabled(true);
                txfUsuarioOrigem.setEnabled(true);
                txfSenhaOrigem.setEnabled(true);
                txfDestino.setEnabled(true);
                txfUsuarioDestino.setEnabled(true);
                txfSenhaDestino.setEnabled(true);
                btnSalvar.setEnabled(true);
                btnExcluir.setEnabled(true);

            } catch (Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao buscar registro: " + ex.getMessage(), "ERRO", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
