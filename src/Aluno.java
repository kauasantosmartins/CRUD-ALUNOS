import java.time.LocalDate;

public class Aluno {
    private long id;
    private LocalDate nascimento;
    private String ra;
    private String nome;

    @Override 
    public String toString(){
        return("ID DO ALUNO : " +id+ " / DATA DE NASCIMENTO : " +nascimento+ " / RA DO ALUNO : " +ra+ " / NOME DO ALUNO : " +nome );
    }

    public Aluno( long id,LocalDate nascimento,String ra,String nome){
        this.id = id;
        this.nascimento = nascimento;
        this.ra = ra;
        this.nome = nome;
    }

    public Long GetId(){
        return id;
    }

    public void SetId(long id){
        this.id = id;
    }
    
    public LocalDate GetNascimento(){
        return nascimento;
    }

    public void SetNome(String nome){
        this.nome = nome;
    }
     public String GetNome(){
        return nome;
    }

    public void SetNascimento(LocalDate nascimento){
        this.nascimento = nascimento;
    }

     public String GetRa(){
        return ra;
    }

    public void SetRa(String ra){
        this.ra = ra;
    }
}
