package Atm_project;

public enum ValyutaType {
    AZN("Azerbaijani manati"),
    USD("US Dollar"),
    EUR("Euro");

    private final String valyutaAd;

    ValyutaType(String valyutaAd) {
        this.valyutaAd = valyutaAd;
    }

    public String getValyutaAd() {
        return valyutaAd;


    }

}

