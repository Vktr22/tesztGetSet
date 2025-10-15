package modell;

public class LadaValasztoModell {
    public static final int LADA_DB = 3;
    private Lada[] ladak;

    public LadaValasztoModell() {
        ladak = new Lada[LADA_DB];
        ladak[0] = new Lada("arany", "Én rejtem a kincset!");
        ladak[1] = new Lada("ezüst", "NEM én rejtem a kincset!", true);
        ladak[2] = new Lada("bronz", "Az arany hazudik!");
    }
    
    public Lada melyik(int ladaIndex){
        if(ladaIndex < 0 || ladaIndex >= LADA_DB){
            throw new IllegalArgumentException("nem létező lda!");
        }
        return ladak[ladaIndex];
    }
}
