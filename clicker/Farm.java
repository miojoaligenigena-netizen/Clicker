package clicker;

public class Farm {
    private String name;
    private int coinsGain;
    private int cost;
    private int initialCost;
    private int amount = 0;
    private javax.swing.JLabel jTxtPrice;
    private javax.swing.JLabel jTxtAmount;

    public Farm(
        String name, 
        int coinsGain, 
        int cost, 
        javax.swing.JLabel jTxtName, 
        javax.swing.JLabel jTxtPrice, 
        javax.swing.JLabel jTxtAmount,
        javax.swing.JLabel jTxtGain
    ) {
        this.name = name;
        this.coinsGain = coinsGain;
        this.cost = cost;
        this.jTxtPrice = jTxtPrice;
        this.jTxtAmount = jTxtAmount;
        this.initialCost = cost;
        jTxtName.setText(this.name);
        jTxtPrice.setText(String.valueOf(cost));
        jTxtGain.setText("$ " + String.valueOf(coinsGain));
    }
    
    public int buy(int coins) {
        if (coins >= this.cost) {
            coins -= this.cost;
            add();
        }        
        jTxtPrice.setText(String.valueOf(this.cost));
        jTxtAmount.setText(String.valueOf(this.amount));
        
        return coins;
    }
    
    private void add() {
        this.amount++;
        this.cost *= 1.5;
    }
        
    public void reset() {
        this.amount = 0;
        this.cost = initialCost;
        jTxtPrice.setText(String.valueOf(cost));
        jTxtAmount.setText(String.valueOf(amount));
    }
    
    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getName() {
        return name;
    }

    public int getCoinsGain() {
        return (int)(coinsGain * this.amount);
    }

    public void setCoinsGain(int coinsGain) {
        this.coinsGain = coinsGain;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }
}
