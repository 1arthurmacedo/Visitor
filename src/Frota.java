public class Frota implements Setor{
    private String status;
    private String responsavel;
    private int quantidadeEquipamentos;
    private int quantidadeVeiculos;

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitarFrota(this);
    }

    public Frota(String status, String responsavel, int quantidadeEquipamentos, int quantidadeVeiculos) {
        this.status = status;
        this.responsavel = responsavel;
        this.quantidadeEquipamentos = quantidadeEquipamentos;
        this.quantidadeVeiculos = quantidadeVeiculos;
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

    public int getQuantidadeVeiculos() {
        return quantidadeVeiculos;
    }

    public void setQuantidadeVeiculos(int quantidadeVeiculos) {
        this.quantidadeVeiculos = quantidadeVeiculos;
    }
}
