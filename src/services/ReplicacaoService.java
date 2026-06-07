package services;

import database.dao.DirecaoDAO;
import database.dao.OrigemDAO;
import database.dao.ProcessoTabelaDAO;
import database.dao.ReplicacaoProcessoDAO;
import database.model.TB_REPLICACAO_DIRECAO;
import database.model.TB_REPLICACAO_PROCESSO;
import database.model.TB_REPLICACAO_PROCESSO_TABELA;

import java.sql.*;
import java.util.ArrayList;

public class ReplicacaoService {

    private Connection connControle;
    private Connection connOrigem;
    private Connection connDestino;

    public ReplicacaoService(Connection connControle) {
        this.connControle = connControle;
        System.out.println("Replicação Iniciada. Acompanhe pelo console ou log");
        ReplicacaoIniciar();
        System.out.println("Replicação Finalizada. Aguardando Inicio da próxima Replicação");

    }

    private void ReplicacaoIniciar() {
        ReplicacaoProcessoDAO processoDAO = null;

        try {
            processoDAO = new ReplicacaoProcessoDAO(connControle);

            ArrayList<TB_REPLICACAO_PROCESSO> arlProcessos = processoDAO.selectAll();
            if (arlProcessos != null && !arlProcessos.isEmpty()){
                for (TB_REPLICACAO_PROCESSO p: arlProcessos){
                    if (p != null && p.isHabilitado()){
                        DirecaoDAO direcaoDAO = new DirecaoDAO(connControle);
                        ArrayList<TB_REPLICACAO_DIRECAO> direcao = direcaoDAO.selectByProcessoHabilitado(p.getId());

                        for (TB_REPLICACAO_DIRECAO d: direcao){
                            if (d != null && d.isHabiliado()){
                                connOrigem = DriverManager.getConnection(d.getDirecao_origem(), d.getUsuario_origem(), d.getSenha_origem());
                                if (connOrigem == null) {
                                    System.out.println("Erro ao abrir o direcao origem");
                                    continue;
                                }

                                connDestino = DriverManager.getConnection(d.getDirecao_destino(), d.getUsuario_destino(), d.getSenha_destino());
                                if (connDestino == null) {
                                    System.out.println("Erro ao abrir o direcao destino");
                                    continue;
                                }

                                ProcessoTabelaDAO tabela = new ProcessoTabelaDAO(connControle);
                                OrigemDAO daoOrigem = new OrigemDAO(connOrigem);

                                ArrayList<TB_REPLICACAO_PROCESSO_TABELA> arlTabelas = tabela.selectByProcessoHabilitado(p.getId());

                                for (TB_REPLICACAO_PROCESSO_TABELA t: arlTabelas){
                                    if (t != null && t.isHabilitado()){
                                        System.out.println(
                                                "Origem: " + d.getDirecao_origem() +
                                                "\nDestino: " + d.getDirecao_destino() +
                                                "\nTabela: " + t.getTabela_origem()
                                        );

                                        ResultSet resutado = daoOrigem.selectComandoOrigem(t.getTabela_origem(), t.getDs_where());
                                        if (resutado != null){
                                            ResultSetMetaData metaData = resutado.getMetaData();
                                            int columnCount = metaData.getColumnCount();

                                            String insertSQL = insertGet(t.getTabela_destino(), metaData);

                                            connDestino.setAutoCommit(false);
                                            try(PreparedStatement pstInsert = connDestino.prepareStatement(insertSQL)){
                                                while (resutado.next()){
                                                    for (int i = 1; i <= columnCount; i++){
                                                        pstInsert.setObject(i,resutado.getObject(i));
                                                    }
                                                    pstInsert.addBatch();
                                                }
                                                pstInsert.executeBatch();
                                                connDestino.commit();
                                            } catch (Exception ex) {
                                                System.out.println("Erro ao inserir os dados, erro: " + ex.getMessage());
                                            }
                                            finally {
                                                connDestino.setAutoCommit(true);
                                                resutado.close();
                                            }
                                        }
                                    }
                                    else {
                                        System.out.println("Nenhuma tabela habilitada para replicar...");
                                    }
                                }


                            }
                            else {
                                System.out.println("Nenhuma direção para replicar");
                            }
                        }
                    }
                    else {
                        System.out.println("Nenhum processo habilitado.");
                    }
                }
            }
            else {
                System.out.println("Nenhum processo foi encontrado.");
            }


        } catch (Exception ex) {
            ex.printStackTrace();
            return;
        }

    }

    private String insertGet(String tabelaDestino, ResultSetMetaData metaData) throws SQLException {

        StringBuilder colunas = new StringBuilder();
        StringBuilder valores = new StringBuilder();

        for (int i = 1; i <= metaData.getColumnCount(); i++) {

            colunas.append(metaData.getColumnName(i));
            valores.append("?");

            if (i < metaData.getColumnCount()) {
                colunas.append(", ");
                valores.append(", ");
            }
        }

        return "INSERT INTO " + tabelaDestino +
                " (" + colunas + ")" +
                " VALUES (" + valores + ")";
    }

}
