//estado caracterizado pelas variaveis
public class VetorDinamico{
    private int quantidade;
    private int capacidade;
    private int [] elementos; 

    public VetorDinamico(){
        quantidade=0;
        capacidade=4;
        elementos = new int[capacidade];       
    }

    public void adicionar(int e){
        if (estaCheio()) {
            aumentarCapacidade();
        }
        elementos[quantidade] = e;
        quantidade++;

    }
    public boolean estaVazio(){
        return quantidade == 0;              
    }
    public boolean estaCheio(){
        return quantidade == capacidade; // ternario é desnecessario se ternario qndo o valor resultante é booleano
    }
    public void aumentarCapacidade(){
        var novo = new int [capacidade*2];
        for(int i = 0; i<quantidade; i++){
            novo[i] = elementos[i];
        }
        elementos = novo;
        capacidade = novo.length;
    }
    @Override
    public String toString() {
        var sb = new StringBuilder("");//springbuilder constroi toString sem +
        sb.append("Qntde: ").append(quantidade);//concatena springbuilder
        sb.append("\n").append("Cap: ").append(capacidade);
        if(!estaVazio()){
            sb.append("\n");
            for(int i =0; i<quantidade-1;i++){
                sb.append(elementos[i]).append(" ");
            }
        }
        return sb.toString();//devolve representação textual de sb(pois ele é uma StringBuilder)
    }
}