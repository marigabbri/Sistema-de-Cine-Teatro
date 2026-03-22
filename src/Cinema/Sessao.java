package Cinema;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Sessao {
    private int id;
    private LocalDateTime horario;
    private int sala;

    private Filme filme; // agregação
    private ArrayList<Ingresso> ingressos; // composição

    public Sessao(int id, LocalDateTime horario, int sala){
        this.id = id;
        this.horario = horario;
        this.sala = sala;
        this.ingressos = new ArrayList<>();
    }

    public void vincularFilme(Filme f){
        this.filme = f;
    }

    public void venderIngresso(int id, String assento, String tipo, float preco){
        Ingresso i = new Ingresso(id, assento, tipo, preco);
        ingressos.add(i);
    }

    @Override
    public String toString(){
        return "Sessão: " + filme + "\nSala: " + sala +
                "\nHorário: " + horario +
                "\nIngressos: " + ingressos;
    }
}