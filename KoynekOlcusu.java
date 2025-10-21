package map;

public enum KoynekOlcusu {

    S("Kicik"),
    M("Orta"),
    L("Boyuk"),
    XL("Cox Boyuk");

    String aciqlama;


    KoynekOlcusu(String aciqlama) {
        this.aciqlama = aciqlama;



    }

public String  getAciqlama() {
    return aciqlama;
}


}
