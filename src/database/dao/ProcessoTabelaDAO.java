package database.dao;

import database.model.TB_REPLICACAO_PROCESSO_TABELA;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProcessoTabelaDAO {

    private Connection conn;

    private static final String SQL_SELECT_ALL =
            "SELECT * FROM TB_REPLICACAO_PROCESSO_TABELA";

    private static final String SQL_SELECT_BY_PROCESSO_HABILITADO =
            "SELECT * FROM TB_REPLICACAO_PROCESSO_TABELA WHERE PROCESSO_ID = ? AND HABILITADO = TRUE";

    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM TB_REPLICACAO_PROCESSO_TABELA WHERE ID = ?";

    private static final String SQL_INSERT =
            "INSERT INTO TB_REPLICACAO_PROCESSO_TABELA (PROCESSO_ID, TABELA_ORIGEM, TABELA_DESTINO, ORDEM, HABILITADO, DS_WHERE) VALUES (?,?,?,?,?,?)";

    private static final String SQL_UPDATE =
            "UPDATE TB_REPLICACAO_PROCESSO_TABELA SET PROCESSO_ID = ?, TABELA_ORIGEM = ?, TABELA_DESTINO = ?, ORDEM = ?, HABILITADO = ?, DS_WHERE = ?  WHERE ID = ?";

    private static final String SQL_DELETE =
            "DELETE FROM TB_REPLICACAO_PROCESSO_TABELA WHERE ID = ?";

    private PreparedStatement ptsSelectAll;
    private PreparedStatement ptsSelectByProcessoHabilitado;
    private PreparedStatement ptsSelectById;
    private PreparedStatement ptsInsert;
    private PreparedStatement ptsUpdate;
    private PreparedStatement ptsDelete;

    public ProcessoTabelaDAO(Connection conn) throws SQLException {
        this.conn = conn;
        this.ptsSelectAll = conn.prepareStatement(SQL_SELECT_ALL);
        this.ptsSelectByProcessoHabilitado = conn.prepareStatement(SQL_SELECT_BY_PROCESSO_HABILITADO);
        this.ptsSelectById = conn.prepareStatement(SQL_SELECT_BY_ID);
        this.ptsInsert = conn.prepareStatement(SQL_INSERT);
        this.ptsUpdate = conn.prepareStatement(SQL_UPDATE);
        this.ptsDelete = conn.prepareStatement(SQL_DELETE);
    }

    public ArrayList<TB_REPLICACAO_PROCESSO_TABELA> selectAll() throws SQLException {
        ArrayList<TB_REPLICACAO_PROCESSO_TABELA> list = new ArrayList<>();
        try (ResultSet rs = ptsSelectAll.executeQuery()){
            while (rs.next()){
                list.add(map(rs));
            }
        }
        return list;
    }

    public TB_REPLICACAO_PROCESSO_TABELA selectById(Long id) throws SQLException{
        ptsSelectById.setLong(1, id);
        try (ResultSet rs = ptsSelectById.executeQuery()){
            return rs.next() ? map(rs) : null;
        }
    }

    public ArrayList<TB_REPLICACAO_PROCESSO_TABELA> selectByProcessoHabilitado(Long processo_id) throws SQLException {
        ArrayList<TB_REPLICACAO_PROCESSO_TABELA> list = new ArrayList<>();
        ptsSelectByProcessoHabilitado.setLong(1, processo_id);
        try (ResultSet rs = ptsSelectByProcessoHabilitado.executeQuery()){
            while (rs.next()){
                list.add(map(rs));
            }
        }
        return list;
    }

    public void insert(TB_REPLICACAO_PROCESSO_TABELA tb) throws SQLException{
        insertValues(tb, ptsInsert);
        ptsInsert.executeUpdate();
    }

    public void update(TB_REPLICACAO_PROCESSO_TABELA tb) throws SQLException{
        insertValues(tb, ptsUpdate);
        ptsUpdate.setLong(7, tb.getId());
        ptsUpdate.executeUpdate();
    }

    public void delete(TB_REPLICACAO_PROCESSO_TABELA tb) throws SQLException {
        ptsDelete.setLong(1, tb.getId());
        ptsDelete.executeUpdate();
    }

    public void delete(Long id) throws SQLException {
        ptsDelete.setLong(1, id);
        ptsDelete.executeUpdate();
    }


    private TB_REPLICACAO_PROCESSO_TABELA map(ResultSet rs) throws SQLException {
        return new TB_REPLICACAO_PROCESSO_TABELA(
                rs.getLong("ID"),
                rs.getLong("PROCESSO_ID"),
                rs.getString("TABELA_ORIGEM"),
                rs.getString("TABELA_DESTINO"),
                rs.getInt("ORDEM"),
                rs.getBoolean("HABILITADO"),
                rs.getString("DS_WHERE"));
    }

    private void insertValues(TB_REPLICACAO_PROCESSO_TABELA tb, PreparedStatement pts) throws SQLException {
        pts.setLong(1, tb.getProcesso_id());
        pts.setString(2, tb.getTabela_origem());
        pts.setString(3, tb.getTabela_destino());
        pts.setInt(4, tb.getOrdem());
        pts.setBoolean(5, tb.isHabilitado());
        pts.setString(6, tb.getDs_where());
    }
}
