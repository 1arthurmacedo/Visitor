public class InspecaoSeguranca implements VisitanteSetor {
    @Override
    public void visitarAdministrativo(Administrativo administrativo) {
        System.out.println("-- Inspeção de segurança do Administrativo --");
        System.out.println("Status atual: " + administrativo.getStatus());
        System.out.println("Responsável: "+ administrativo.getResponsavel());
        System.out.println("---------------------------------------------");
    }

    @Override
    public void visitarArmazem(Armazem armazem) {
        System.out.println("-- Inspeção de segurança do Armazém --");
        System.out.println("Nível de risco: " + armazem.getNivelRisco());
        System.out.println("Responsável: " + armazem.getResponsavel());
        System.out.println("--------------------------------------");
    }

    @Override
    public void visitarFrota(Frota frota) {
        System.out.println("-- Inspeção de segurança do Frota --");
        System.out.println("Quantidade de veículos: " + frota.getQuantidadeVeiculos());
        System.out.println("Status: " + frota.getStatus());
        System.out.println("-------------------------------------");
    }

    @Override
    public void visitarProducao(Producao producao) {
        System.out.println("-- Inspeção de segurança da Produção --");
        System.out.println("Quantidade de equipamentos: " + producao.getQuantidadeEquipamentos());
        System.out.println("Responsável: " + producao.getResponsavel());
        System.out.println("----------------------------------------");
    }

}
