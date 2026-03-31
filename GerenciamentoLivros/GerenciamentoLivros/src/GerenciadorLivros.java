//import java.util.ArrayList;
//
//public class GerenciadorLivros {
//
//    ArrayList<String> listaLivros= new ArrayList<>();
//
//    public void CadastrarLivro(String nomeLivro){
//        try {
//
//            listaLivros.add(nomeLivro);
//            System.out.printf("O livro %s foi cadastrado com sucesso!", nomeLivro);
//
//        } catch (Exception e) {
//            System.out.println("Erro ao cadastrar o livro: " + e);
//        }
//    }
//
//    public void ListarLivro(){
//
//        listaLivros.add("Quarta Asa");
//        listaLivros.add("Verity");
//        listaLivros.add("Como eu era antes de você");
//
//        for (String livros : listaLivros){
//            System.out.println(livros);
//        }
//    }
//
//    public void AtualizarLivro(int posicao, String novoNome){
//        if(posicao < 0 || posicao >= listaLivros.size()){
//            System.out.println("Indice invalido!");
//        }
//
//        String valorAntigo = listaLivros.get(posicao);
//        listaLivros.set(posicao, novoNome);
//
//        System.out.printf("Livro %s atualizado para %s", valorAntigo, novoNome);
//    }
//
//    public void DeletarLivro(){}
//
//}

import java.util.ArrayList;

public class GerenciadorLivros {
    ArrayList<String> listarLivros = new ArrayList<>();


    public void CadastrarLivro (String nomeLivro) {
        try{
            listarLivros.add(nomeLivro);
            System.out.printf("O Livros: %s foi cadastrado com sucesso!", nomeLivro);
        }catch (Exception e){
            System.out.println("ERRO AO CADASTRAR LIVRO: ");
        }
    }

    public void ListarLivro() {
        System.out.println("==== Lista de Livros =====");
        for (int i = 0; i < listarLivros.size(); i++){
            System.out.println((i + 1) + ". " + listarLivros.get(i));
        }
    }
    public  void AtualizarLivro (int posicao, String novoNome) {
        if (posicao < 0 || posicao >= listarLivros.size()){
            System.out.println("Indice e Invalido");
        }
        String valorantigo = listarLivros.get(posicao);
        listarLivros.set(posicao, novoNome);

        System.out.printf("Livro '%s' atulizado para '%s' ", valorantigo, novoNome);

    }
    public void DeletarLivro(String nomelivro){
        boolean removido = listarLivros.remove(nomelivro);

        if (removido){
            System.out.println("Livro  " + nomelivro + " ===== Removido com sucesso =====");

        }else {
            System.out.println("Livro nao encontrado");
        }
    }
}
