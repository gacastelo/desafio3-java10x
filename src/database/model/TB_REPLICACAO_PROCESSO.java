package database.model;

public class TB_REPLICACAO_PROCESSO {
    private Long id;
    private String processo;
    private String descricao;
    private boolean habilitado;

    public TB_REPLICACAO_PROCESSO(Long id, String processo, String descricao, boolean habilitado) {
        this.id = id;
        this.processo = processo;
        this.descricao = descricao;
        this.habilitado = habilitado;
    }

    public TB_REPLICACAO_PROCESSO() {
    }

    @Override
    public String toString() {
        return "TB_REPLICACAO_PROCESSO{" +
                "id=" + id +
                ", processo='" + processo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", habilitado=" + habilitado +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProcesso() {
        return processo;
    }

    public void setProcesso(String processo) {
        this.processo = processo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }
}
