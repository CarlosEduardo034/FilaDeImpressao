public class TrabalhoImpressao {
    private int idAluno;
    private String nomeArquivo;
    private int numPaginas;

    public TrabalhoImpressao(int idAluno, String nomeArquivo, int numPaginas) {
        this.idAluno = idAluno;
        this.nomeArquivo = nomeArquivo;
        this.numPaginas = numPaginas;
    }

    public int getIdAluno() {
        return idAluno;
    }

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    @Override
    public String toString() {
        return "Aluno ID: " + idAluno +
               " | Arquivo: " + nomeArquivo +
               " | Páginas: " + numPaginas;
    }
}