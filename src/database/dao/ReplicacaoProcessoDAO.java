package database.dao;

import database.model.TB_REPLICACAO_PROCESSO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ReplicacaoProcessoDAO {

    private Connection conn;

    private static final String SQL_SELECT_ALL =
            "SELECT * FROM TB_REPLICACAO_PROCESSO";


    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM TB_REPLICACAO_PROCESSO WHERE ID = ?";

    private static final String SQL_INSERT =
            "INSERT INTO TB_REPLICACAO_PROCESSO (PROCESSO, DESCRICAO, HABILITADO) VALUES (?,?,?)";

    private static final String SQL_UPDATE =
            "UPDATE TB_REPLICACAO_PROCESSO SET PROCESSO = ?, DESCRICAO = ?, HABILITADO = ? WHERE ID = ?";

    private static final String SQL_DELETE =
            "DELETE FROM TB_REPLICACAO_PROCESSO WHERE ID = ?";

    private PreparedStatement ptsSelectAll;
    private PreparedStatement ptsSelectById;
    private PreparedStatement ptsInsert;
    private PreparedStatement ptsUpdate;
    private PreparedStatement ptsDelete;

    public ReplicacaoProcessoDAO(Connection conn) throws SQLException {
        this.conn = conn;
        this.ptsSelectAll = conn.prepareStatement(SQL_SELECT_ALL);
        this.ptsSelectById = conn.prepareStatement(SQL_SELECT_BY_ID);
        this.ptsInsert = conn.prepareStatement(SQL_INSERT);
        this.ptsUpdate = conn.prepareStatement(SQL_UPDATE);
        this.ptsDelete = conn.prepareStatement(SQL_DELETE);
    }

    public ArrayList<TB_REPLICACAO_PROCESSO> selectAll() throws SQLException{
        ArrayList<TB_REPLICACAO_PROCESSO> list = new ArrayList<>();
        try (ResultSet rs = ptsSelectAll.executeQuery()){
            while (rs.next()){
                list.add(map(rs));
            }
        }
        return list;
    }

    public TB_REPLICACAO_PROCESSO selectById(Long id) throws SQLException{
        ptsSelectById.setLong(1, id);
        try (ResultSet rs = ptsSelectById.executeQuery()){
            return rs.next() ? map(rs) : null;
        }
    }

    public void insert(TB_REPLICACAO_PROCESSO tb) throws SQLException{
        ptsInsert.setString(1, tb.getProcesso());
        ptsInsert.setString(2, tb.getDescricao());
        ptsInsert.setBoolean(3, tb.isHabilitado());

        ptsInsert.executeUpdate();
    }

    public void update(TB_REPLICACAO_PROCESSO tb) throws SQLException {
        ptsUpdate.setString(1, tb.getProcesso());
        ptsUpdate.setString(2, tb.getDescricao());
        ptsUpdate.setBoolean(3, tb.isHabilitado());
        ptsUpdate.setLong(4, tb.getId());

        ptsUpdate.executeUpdate();
    }

    public void delete(Long id) throws SQLException {
        ptsDelete.setLong(1, id);
        ptsDelete.executeUpdate();
    }


    private TB_REPLICACAO_PROCESSO map(ResultSet rs) throws SQLException {
        return new TB_REPLICACAO_PROCESSO(
                rs.getLong("ID"),
                rs.getString("PROCESSO"),
                rs.getString("DESCRICAO"),
                rs.getBoolean("HABILITADO")
        );
    }

}
