public class Config {

    private String siglaExpressa = " "; // passa a ser o que estiver na planilha;
    private String siglaNormal = " "; // passa a ser o que estiver na planilha;
    private float precoKgExpressa = 0f;
    private float precoKgNormal = 0f;

    public String getSiglaExpressa() {
        return siglaExpressa;
    }

    public void setSiglaExpressa(String siglaExpressa) {
        this.siglaExpressa = siglaExpressa;
    }

    public String getSiglaNormal() {
        return siglaNormal;
    }

    public void setSiglaNormal(String siglaNormal) {
        this.siglaNormal = siglaNormal;
    }

    public float getPrecoKgExpressa() {
        return precoKgExpressa;
    }

    public void setPrecoKgExpressa(float precoKgExpressa) {
        this.precoKgExpressa = precoKgExpressa;
    }

    public float getPrecoKgNormal() {
        return precoKgNormal;
    }

    public void setPrecoKgNormal(float precoKgNormal) {
        this.precoKgNormal = precoKgNormal;
    }

}
