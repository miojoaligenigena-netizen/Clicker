package clicker;

public class RebirthComplement {
    private int costToRebirth = 1000000;
    private int rebirth = 1;
    
    public boolean buyRebirth(int coins) {
        if (coins < costToRebirth) return false;
        costToRebirth *= 5;
        return true;
    }
    
    public boolean rebirth(int multipler, Farm[] farms) {
        if (multipler <= rebirth) return false;
        rebirth++;
        for (Farm farm : farms) {
            farm.reset();
        }
        return true;
    }
    public int getCostToRebirth() {
        return costToRebirth;
    }

    public void setCostToRebirth(int costToRebirth) {
        this.costToRebirth = costToRebirth;
    }
}
