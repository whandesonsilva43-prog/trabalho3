public class Aluno {
    private String nome;
    private int matricula;
    private double notaAv1;
    private double notaAv2;

    public Aluno(String nome, int matricula, double notaAv1, double notaAv2){
        this.nome = nome;
        this.matricula = matricula;
        this.notaAv1 = notaAv1;
        this.notaAv2 = notaAv2;
    }    
        public void mostrarDados() {
            System.out.println("nome: " + nome);
            System.out.println("matricula: " + matricula);
            System.out.println("nota AV1: " + notaAv1);
            System.out.println("nota AV2: " + notaAv2);
        }    
            public double calculeMedia(){
                return (notaAv1 + notaAv2) /2;
        }
            public void verificarAprovacao(){
                double media = calculeMedia();
                if (media >=5) {
                System.out.println("situação: Aprovado!");
                } else {
                    System.out.println("situação: reprovado, estude mais!");
                }
            }
  
}
