package database.dao;

import database.model.TB_REPLICACAO_DIRECAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DirecaoDAO {

    private Connection conn;

    private static final String SQL_SELECT_ALL =
            "SELECT * FROM TB_REPLICACAO_DIRECAO";

    private static final String SQL_SELECT_BY_PROCESSO_HABILITADO =
            "SELECT * FROM TB_REPLICACAO_DIRECAO WHERE PROCESSO_ID = ? AND HABILITADO = TRUE";

    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM TB_REPLICACAO_DIRECAO WHERE ID = ?";

    private static final String SQL_INSERT =
            "INSERT INTO TB_REPLICACAO_DIRECAO (DIRECAO_ORIGEM, DIRECAO_DESTINO, USUARIO_ORIGEM, USUARIO_DESTINO, SENHA_ORIGEM, SENHA_DESTINO, HABILITADO, PROCESSO_ID) VALUES (?,?,?,?,?,?,?,?)";

    private static final String SQL_UPDATE =
            "UPDATE TB_REPLICACAO_DIRECAO SET DIRECAO_ORIGEM = ?, DIRECAO_DESTINO = ?, USUARIO_ORIGEM = ?, USUARIO_DESTINO = ?, SENHA_ORIGEM = ?, SENHA_DESTINO = ?, HABILITADO = ?, PROCESSO_ID = ? WHERE ID = ?";

    private static final String SQL_DELETE =
            "DELETE FROM TB_REPLICACAO_DIRECAO WHERE ID = ?";

    private PreparedStatement ptsSelectAll;
    private PreparedStatement ptsSelectByProcessoHabilitado;
    private PreparedStatement ptsSelectById;
    private PreparedStatement ptsInsert;
    private PreparedStatement ptsUpdate;
    private PreparedStatement ptsDelete;

    public DirecaoDAO(Connection conn) throws SQLException {
        this.conn = conn;
        this.ptsSelectAll = conn.prepareStatement(SQL_SELECT_ALL);
        this.ptsSelectByProcessoHabilitado = conn.prepareStatement(SQL_SELECT_BY_PROCESSO_HABILITADO);
        this.ptsSelectById = conn.prepareStatement(SQL_SELECT_BY_ID);
        this.ptsInsert = conn.prepareStatement(SQL_INSERT);
        this.ptsUpdate = conn.prepareStatement(SQL_UPDATE);
        this.ptsDelete = conn.prepareStatement(SQL_DELETE);
    }

    public ArrayList<TB_REPLICACAO_DIRECAO> selectAll() throws SQLException {
        ArrayList<TB_REPLICACAO_DIRECAO> list = new ArrayList<>();
        try (ResultSet rs = ptsSelectAll.executeQuery()){
            while (rs.next()){
                list.add(map(rs));
            }
        }
        return list;
    }

    public TB_REPLICACAO_DIRECAO selectById(Long id) throws SQLException{
        ptsSelectById.setLong(1, id);
        try (ResultSet rs = ptsSelectById.executeQuery()){
            return rs.next() ? map(rs) : null;
        }
    }

    public ArrayList<TB_REPLICACAO_DIRECAO> selectByProcessoHabilitado(Long processo_id) throws SQLException {
        ArrayList<TB_REPLICACAO_DIRECAO> list = new ArrayList<>();
        ptsSelectByProcessoHabilitado.setLong(1, processo_id);
        try (ResultSet rs = ptsSelectByProcessoHabilitado.executeQuery()){
            while (rs.next()){
                list.add(map(rs));
            }
        }
        return list;
    }

    public void insert(TB_REPLICACAO_DIRECAO tb) throws SQLException{
        insertValues(tb, ptsInsert);
        ptsInsert.executeUpdate();
    }

    public void update(TB_REPLICACAO_DIRECAO tb) throws SQLException{
        insertValues(tb, ptsUpdate);
        ptsUpdate.setLong(9, tb.getId());
        ptsUpdate.executeUpdate();
    }

    public void delete(TB_REPLICACAO_DIRECAO tb) throws SQLException {
        ptsDelete.setLong(1, tb.getId());
        ptsDelete.executeUpdate();
    }

    public void delete(Long id) throws SQLException {
        ptsDelete.setLong(1, id);
        ptsDelete.executeUpdate();
    }

    private TB_REPLICACAO_DIRECAO map(ResultSet rs) throws SQLException {
        return new TB_REPLICACAO_DIRECAO(
                rs.getLong("ID"),
                rs.getString("DIRECAO_ORIGEM"),
                rs.getString("DIRECAO_DESTINO"),
                rs.getString("USUARIO_ORIGEM"),
                rs.getString("USUARIO_DESTINO"),
                rs.getString("SENHA_ORIGEM"),
                rs.getString("SENHA_DESTINO"),
                rs.getBoolean("HABILITADO"),
                rs.getLong("PROCESSO_ID"));
    }

    private void insertValues(TB_REPLICACAO_DIRECAO tb, PreparedStatement pts) throws SQLException {
        pts.setString(1, tb.getDirecao_origem());
        pts.setString(2, tb.getDirecao_destino());
        pts.setString(3, tb.getUsuario_origem());
        pts.setString(4, tb.getUsuario_destino());
        pts.setString(5, tb.getSenha_origem());
        pts.setString(6, tb.getSenha_destino());
        pts.setBoolean(7, tb.isHabiliado());
        pts.setLong(8, tb.getProcesso_id());
    }
}
