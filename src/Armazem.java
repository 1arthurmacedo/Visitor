public class Armazem implements Setor{
    private String status;
    private String responsavel;
    private int quantidadeEquipamentos;
    private String nivelRisco;

    public Armazem(String status, String responsavel, int quantidadeEquipamentos, String nivelRisco) {
        this.status = status;
        this.responsavel = responsavel;
        this.quantidadeEquipamentos = quantidadeEquipamentos;
        this.nivelRisco = nivelRisco;
    }
    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitarArmazem(this);
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getQuantidadeEquipamentos() {
        return quantidadeEquipamentos;
    }

    public void setQuantidadeEquipamentos(int quantidadeEquipamentos) {
        this.quantidadeEquipamentos = quantidadeEquipamentos;
    }

    public String getNivelRisco() {
        return nivelRisco;
    }

    public void setNivelRisco(String nivelRisco) {
        this.nivelRisco = nivelRisco;
    }
}
