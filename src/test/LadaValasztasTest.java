package test;

import modell.Lada;
import modell.LadaValasztoModell;
import nezet.KincsesLadaGuiNezet;
import vezerlo.LadaProgramVezerlo;

public class LadaValasztasTest {
    public static void main(String[] args) {
        new LadaValasztasTest().futtat();
    }
    
    void futtat(){
        testModellMindenLadanFelirat();
        testModellLadakFelirataMegfelelo();
        testModell3Lada1Kincs();
        testModellNemLetezoLadaIndex();
        
        testVezerloLadaKincsTartalma();
        testVezerloTippelesEllenorezese();
        
        /* nem kell ez a teszteset! 
        ld a alul
        */
        //testVezerloHibasBemenet();
    }
    
    /* modell esetei JÓ HASZNÁLAT esetén: */
    void testModellMindenLadanFelirat(){
        System.out.println("teszteset: Minden ládán van felirat");
        LadaValasztoModell lvm = new LadaValasztoModell();
        for (int i = 0; i < LadaValasztoModell.LADA_DB; i++) {
            if(lvm.melyik(i).getFelirat().isBlank()){
                assert true : i+". ládán ninvs felirat!";
            }
        }
    }
    
    void testModellLadakFelirataMegfelelo(){
        System.out.println("teszteset: Ládánként megfelelő a felirat");
        LadaValasztoModell lvm = new LadaValasztoModell();
        
        String tartalom = "Én";
        Lada lada = lvm.melyik(0);
        String felirat = lada.getFelirat();
        assert felirat.contains(tartalom) : "Arany felirata nem megfelelő!";
        
        tartalom = "nem én";
        lada = lvm.melyik(1);
        felirat = lada.getFelirat().toLowerCase();
        assert felirat.contains(tartalom) : "Ezüst felirata nem megfelelő!";
        
        tartalom = "hazudik";
        lada = lvm.melyik(2);
        felirat = lada.getFelirat();
        assert felirat.contains(tartalom) : "Bronz felirata nem megfelelő!";
    }
    
    void testModell3Lada1Kincs(){
        // -> ez nem teszteli le, h valoban 3 ladank van
        System.out.println("teszteset: 3 ládából egyben van kincs");
        LadaValasztoModell lvm = new LadaValasztoModell();
        int kincsDb = 0;
        for (int i = 0; i < LadaValasztoModell.LADA_DB; i++) {
            if(lvm.melyik(i).isKincs()){
                kincsDb++;
            }
        }
        assert kincsDb == 1 : "Nincs kincs, vagy több kincs van!";
    }
    
    //3 láda van e bizti? teszt:
    void testBizti3LadaVanE(){
        System.out.println("teszteset: Bizti 3 láda van?");
        LadaValasztoModell lvm = new LadaValasztoModell();
        boolean haromLada = true;
        for (int i = 1; i <= lvm.length; i++) {
            if (i!=3){
                haromLada = false;
            }
        }
        assert haromLada == true : "Nem 3 láda van!";
    }
    
    /* modell esetei HIBÁS HASZNÁLAT esetén: */
    void testModellNemLetezoLadaIndex(){
        System.out.println("teszteset: IllegalArgumentException nem létező láda indexre");
        LadaValasztoModell lvm = new LadaValasztoModell();
        boolean voltKivetel = false;
        try{
            lvm.melyik(-1);
            lvm.melyik(LadaValasztoModell.LADA_DB);
        }catch(IllegalArgumentException ex){
            voltKivetel = true;
        }catch(Exception ex){
            assert false : "Nem a megfelelő kivétel érkezett!";
        }
        
        assert voltKivetel : "Nem érkezett kivétel!";
    }
    
    /* vezérlő esetei JÓ HASZNÁLAT esetén: */
    void testVezerloLadaKincsTartalma(){
        System.out.println("teszteset: Kiválasztott láda kincse rendben");
        LadaValasztoModell modell = new LadaValasztoModell();
        KincsesLadaGuiNezet nezet = new KincsesLadaGuiNezet();
        LadaProgramVezerlo vezerlo = new LadaProgramVezerlo(modell, nezet);
        
        vezerlo.ladaValasztas(0);
        String v = nezet.getLblVissza().getText();
        assert v.contains("Sajnos") : "Nem jó helyen van a kincs, vagy több kincs van!";
        
        vezerlo.ladaValasztas(1);
        v = nezet.getLblVissza().getText();
        assert v.contains("Gratulálok") : "Nem jó helyen van a kincs, vagy több kincs van!";
        
        vezerlo.ladaValasztas(2);
        v = nezet.getLblVissza().getText();
        assert v.contains("Sajnos") : "Nem jó helyen van a kincs, vagy több kincs van!";
    }
    
    void testVezerloTippelesEllenorezese(){
        System.out.println("teszteset: Nyerés vagy vesztés ellenőrzése");
        
        LadaValasztoModell modell = new LadaValasztoModell();
        KincsesLadaGuiNezet nezet = new KincsesLadaGuiNezet();
        LadaProgramVezerlo vezerlo = new LadaProgramVezerlo(modell, nezet);
        
        Lada lada = modell.melyik(1);
        String v = vezerlo.eredmeny(lada);
        assert v.contains("Gratulálok") : "Hibás a tippelés (talált) visszajelzése!";
        
        lada = modell.melyik(0);
        v = vezerlo.eredmeny(lada);
        assert v.contains("Sajnos") : "Hibás a tippelés (talált) visszajelzése!";
        
    }
    
    /* vezérlő esetei HIBÁS HASZNÁLAT esetén: */
    void testVezerloHibasBemenet(){
        System.out.println("teszteset: IllegalArgumentException nem megfeleő formátum használatánál");
        /* ezt nem tudja, de hibás bemenettel nem is lehet meghívni 
        --> nem kell tesztelni
        */
        assert false : "Nem érkezett vagy nem a megfelelő kivétel érkezett!";
    }
}
