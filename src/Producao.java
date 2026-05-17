public class Producao implements Setor{
    private String status;
    private String responsavel;
    private int quantidadeEquipamentos;
    private int quantidadeColaborades;

    public Producao(String status, String responsavel, int quantidadeEquipamentos, int quantidadeColaborades) {
        this.status = status;
        this.responsavel = responsavel;
        this.quantidadeEquipamentos = quantidadeEquipamentos;
        this.quantidadeColaborades = quantidadeColaborades;
    }

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitarProducao(this);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public int getQuantidadeEquipamentos() {
        return quantidadeEquipamentos;
    }

    public void setQuantidadeEquipamentos(int quantidadeEquipamentos) {
        this.quantidadeEquipamentos = quantidadeEquipamentos;
    }

    public int getQuantidadeColaborades() {
        return quantidadeColaborades;
    }

    public void setQuantidadeColaborades(int quantidadeColaborades) {
        this.quantidadeColaborades = quantidadeColaborades;
    }
}
