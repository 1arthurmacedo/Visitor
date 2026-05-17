public class AvaliacaoLimpeza implements VisitanteSetor{
    @Override
    public void visitarAdministrativo(Administrativo administrativo) {
        System.out.println("-- Avaliação de limpeza do Administrativo --");
        System.out.println("Números de equipamentos para serem lavados: " + administrativo.getQuantidadeEquipamentos());
        System.out.println("Responsável: " + administrativo.getResponsavel());
        System.out.println("--------------------------------------------");
    }

    @Override
    public void visitarArmazem(Armazem armazem) {
        System.out.println("-- Avaliação de limpeza do Armazém --");
        System.out.println("Nível mínimo de cargo para fazer a limpeza: " + armazem.getNivelRisco());
        System.out.println("Responsável: " + armazem.getResponsavel());
        System.out.println("-------------------------------------");
    }

    @Override
    public void visitarFrota(Frota frota) {
        System.out.println("-- Avaliação de limpeza da Frota --");
        System.out.println("Quantidade de veículos no espaço: " + frota.getQuantidadeVeiculos());
        System.out.println("Quantidade de equipamentos para serem lavados: " + frota.getQuantidadeEquipamentos());
        System.out.println("Responsável: " + frota.getResponsavel());
        System.out.println("----------------------------------");
    }

    @Override
    public void visitarProducao(Producao producao) {
        System.out.println("-- Avaliação de limpeza da Produção --");
        System.out.println("Quantidade de colaboradores para ajudar: " + producao.getResponsavel());
        System.out.println("Responsável: " + producao.getResponsavel());
    }
}
