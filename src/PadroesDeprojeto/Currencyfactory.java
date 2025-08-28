package PadroesDeprojeto;

public class Currencyfactory {
    public static Currency newCurrency(Country country) {

        switch (country) {
            case US:
                return new UsDollar();
            case BRAZIL:
                return new Real();
            default:
                throw new IllegalArgumentException("No currency found for this country");

        }
    }

}



