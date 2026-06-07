package view;

import database.dao.DirecaoDAO;
import database.model.TB_REPLICACAO_DIRECAO;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.util.ArrayList;

public class ConsultaDirecaoDialog extends JDialog {

    private JTable table;
    private JButton btnSelecionar;
    private JButton btnCancelar;

    private TB_REPLICACAO_DIRECAO selecionado;

    public ConsultaDirecaoDialog(JFrame parent, DirecaoDAO dao) throws SQLException {
        super(parent, "Consulta Processo-Tabela", ModalityType.APPLICATION_MODAL);
        setSize(900, 420);
        setLocationRelativeTo(parent);
        setResizable(false);
        setLayout(null);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("PROCESSO_ID");
        model.addColumn("DIRECAO_ORIGEM");
        model.addColumn("DIRECAO_DESTINO");
        model.addColumn("HABILIADO");

        ArrayList<TB_REPLICACAO_DIRECAO> lista = dao.selectAll();

        for (TB_REPLICACAO_DIRECAO p : lista) {
            model.addRow(new Object[]{p.getId(), p.getProcesso_id(), p.getDirecao_origem(), p.getDirecao_destino(), p.isHabiliado()});
        }

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 10, 680, 300);
        add(scrollPane);

        btnSelecionar = new JButton("Selecionar");
        btnSelecionar.setBounds(10, 320, 140, 30);
        add(btnSelecionar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(170, 320, 140, 30);
        add(btnCancelar);

        btnCancelar.addActionListener(e -> {
            selecionado = null;
            dispose();
        });

        btnSelecionar.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Selecione um processo-tabela");
                return;
            }

            TB_REPLICACAO_DIRECAO p;

            Long id = Long.valueOf(table.getValueAt(row, 0).toString());

            try {
                p = dao.selectById(id);
            }  catch (SQLException ex) {
                throw new RuntimeException(ex);
            }

            selecionado = p;
            dispose();

        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    btnSelecionar.doClick();
                }
            }
        });
    }

    public TB_REPLICACAO_DIRECAO getSelecionado() {
        return selecionado;
    }
}