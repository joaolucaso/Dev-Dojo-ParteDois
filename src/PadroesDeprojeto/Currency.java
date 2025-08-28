package PadroesDeprojeto;

public interface Currency {

    String getsymbol();
}

class Real implements Currency{
    @Override
    public String getsymbol() {
        return "R$";
    }
}
class UsDollar implements Currency{
    @Override
    public String getsymbol() {
        return "$";
    }
}
