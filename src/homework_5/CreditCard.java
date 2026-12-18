package homework_5;

public class CreditCard {
    private String owner = "";
    private int debit = 0;
    private static int numcard;
    private int idcard;

    public CreditCard(String owner, int debit){
        this.owner = owner;
        this.debit = debit;

        numcard ++;
        this.idcard = numcard;
    }

    public void Dep(int sumdep){
        debit += sumdep;
        Ost("после пополнения");
    }

    public void Drawal(int sumdep){
        debit -= sumdep;
        Ost("после снятия");
    }

    private void Ost(String typeop){
        System.out.println("Остаток " + typeop + " : " + debit);
    }

    public void Ost(){
        System.out.println("Остаток : " + debit);
    }
}

