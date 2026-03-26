//estado caracterizado pelas variaveis
public class VetorDinamico{
    private int quantidade;
    private int capacidade;
    private int [] elementos;
    private static final int CAP_MINIMA = 4; //cria uma variavel estatica(não é modificada) por todo o codigo:

    public VetorDinamico(){
        quantidade=0;
        capacidade= CAP_MINIMA;
        elementos = new int[capacidade];       
    }

    public void adicionar(int e){
        if (estaCheio()) {
            redimensionar(2.0);
        }
        elementos[quantidade] = e;
        quantidade++;

    }

    public void remover(){
        if (!estaVazio()) {
            quantidade--;
            if (capacidade> CAP_MINIMA && quantidade == capacidade/4) {
                redimensionar(0.5);
            }
        }  
    }

    private void redimensionar(Double fator){
        var novo = new int[ (int) (capacidade*fator)];
        for (int i =0; i<quantidade; i++){
            novo[i] = elementos[i];
        }
        capacidade = novo.length;
        elementos = novo;
    }

    // private void reduzirCapacidade(){
    //     var novo = new int[capacidade/2];
    //     for (int i =0; i<quantidade; i++){
    //         novo[i] = elementos[i];
    //     }
    //     capacidade = novo.length;
    //     elementos = novo;
    // }

    // private void aumentarCapacidade(){
    //     var novo = new int [capacidade*2];
    //     for(int i = 0; i<quantidade; i++){
    //         novo[i] = elementos[i];
    //     }
    //     elementos = novo;
    //     capacidade = novo.length;
    // }

    public boolean estaVazio(){
        return quantidade == 0;              
    }

    public boolean estaCheio(){
        return quantidade == capacidade; // ternario é desnecessario se ternario qndo o valor resultante é booleano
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