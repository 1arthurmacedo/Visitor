public class Administrativo implements Setor{
    private String status;
    private String responsavel;
    private int quantidadeEquipamentos;

    public Administrativo(String status, String responsavel, int quantidadeEquipamentos) {
        this.status = status;
        this.responsavel = responsavel;
        this.quantidadeEquipamentos = quantidadeEquipamentos;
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

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitarAdministrativo(this);
    }
}
