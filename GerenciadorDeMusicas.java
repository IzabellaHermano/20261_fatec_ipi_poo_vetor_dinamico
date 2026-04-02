import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.swing.JOptionPane;

public class GerenciadorDeMusicas {
    public static void main(String[] args) {
        //tipo base e tipo paramétrico
        //generics java
        List <Musica>  musicas = new ArrayList<>();
        int opcao;
        String menu="""
                0 - Sair\n
                1 - Cadatrar\n
                2 - Avaliar\n
                3 - Ver lista de músicas\n
                4 - Ordenar por avaliação\n
                """;
        do{
            opcao = Integer.parseInt(JOptionPane.showInputDialog(menu)); //aparece caixa de texto para o usuario interagir
            switch (opcao) {
                case 1:{
                    var titulo = JOptionPane.showInputDialog("Titulo: ");
                    var musica = new Musica(titulo);
                    musicas.add(musica);
                    break;

                }
                case 2:{
                    var titulo = JOptionPane.showInputDialog("Titulo: ");
                    var avaliacao =
                        Integer.parseInt(JOptionPane.showInputDialog("Avaliação: "));
                    for(int i = 0; i < musicas.size();i++){
                        if (musicas.get(i).getTitulo().equals(titulo)) {
                            musicas.get(i).setAvaliacao(avaliacao);
                            JOptionPane.showMessageDialog(null, "Música Avaliada!");
                            break;
                        }
                    }
                    break;
                }
                case 3:{
                    // exibir a lista ordenada pelo titulo
                    // par tal sera necessario implementar
                    //uma interface chamada Comparable na classe musica
                    Collections.sort(musicas);
                    JOptionPane.showMessageDialog(null, musicas);
                    break;
                }
                case 4:{
                    //ordenar por avaliação
                    //detalhe: não vale mexer no método compareTo
                    //avaliações mais altas primeiro
                    //se empatar, desempatar pelo titulo
                    musicas.sort(Comparator.comparingInt(Musica::getAvaliacao)
                        .reversed()
                        .thenComparing(Musica :: getTitulo));
                    JOptionPane.showMessageDialog(null, musicas);

                    // Collections.sort(musicas, new CriterioAvaliacaoComparator());
                    // JOptionPane.showMessageDialog(null, musicas);
                    break;
                }
            }
        }while(opcao != 0);
    }
}
