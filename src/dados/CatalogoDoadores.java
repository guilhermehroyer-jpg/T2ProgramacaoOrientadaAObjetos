package dados;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.*;
import dados.*;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.*;
import java.util.Map;

public class CatalogoDoadores {
    private Set<String> emailsCadastrados;
    private Collection<Doador> doadores;

    public CatalogoDoadores() {
        doadores = new ArrayList<Doador>();
        emailsCadastrados = new HashSet<>();
    }

    public void lerArquivo(){
        Path paths = Paths.get("recursos/doadores.txt");
        try(BufferedReader br = Files.newBufferedReader(paths, Charset.forName("UTF-8"))){
            String linha = null;
            while ((linha = br.readLine()) != null){
                if(linha.trim().isEmpty())continue;
                if(linha.toUpperCase().startsWith("NOME"))continue;

                String[] campos = linha.split(";");
                if (campos.length < 2) {
                    System.out.println("1:ERRO:formato invalido");
                    continue;
                }
                String nome = campos[0].trim();
                String email = campos[1].trim();

                if(emailsCadastrados.contains(email)) {
                    System.out.println("1:ERRO:email repetido");
                }else{
                    Doador d = new Doador(nome, email);
                    doadores.add(d);
                }
            }
        }catch(IOException e){
            System.out.println("Erro ao ler arquivo"+e.getMessage());
        }
    }
}
