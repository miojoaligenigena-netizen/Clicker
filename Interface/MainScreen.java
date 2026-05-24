package Interface;

import clicker.Farm;
import clicker.RebirthComplement;
import javax.swing.Timer;

public class MainScreen extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainScreen.class.getName());
    private RebirthComplement rebirth = new RebirthComplement();
    
    private int coins = 0;
    private int gainPerSecond;
    private int multipler = 1;
    
    private Farm farm;
    private Farm store;
    private Farm factory;
    private Farm mine;
    private Farm bank;
    private Farm laboratory;
    private Farm spaceStation;
    private Farm quantumPlant;
    
    Timer timer;
    
    public MainScreen() {
        initComponents();
        
        jTxtPriceRebirth.setText("$ " + String.valueOf(rebirth.getCostToRebirth()));
        jTxtMultipler.setText("x " + String.valueOf(this.multipler));
        
        farm = new Farm("Farm",  10, 100, jTxtNameFarm1, jTxtPriceFarm1, jTxtAmountFarm1, jTxtGainFarm1);
        store = new Farm("Store", 25, 250, jTxtNameFarm2, jTxtPriceFarm2, jTxtAmountFarm2, jTxtGainFarm2);
        factory = new Farm("Factory", 50, 500, jTxtNameFarm3, jTxtPriceFarm3, jTxtAmountFarm3, jTxtGainFarm3);
        mine = new Farm("Mine", 120, 1500, jTxtNameFarm4, jTxtPriceFarm4, jTxtAmountFarm4, jTxtGainFarm4);
        bank = new Farm("Bank", 350, 5000, jTxtNameFarm5, jTxtPriceFarm5, jTxtAmountFarm5, jTxtGainFarm5);
        laboratory = new Farm("Laboratory", 1000, 15000, jTxtNameFarm7, jTxtPriceFarm7, jTxtAmountFarm7, jTxtGainFarm7);
        spaceStation = new Farm("Space Station", 3500, 60000, jTxtNameFarm8, jTxtPriceFarm8, jTxtAmountFarm8, jTxtGainFarm8);
        quantumPlant = new Farm("Quantum Plant", 12000, 250000, jTxtNameFarm9, jTxtPriceFarm9, jTxtAmountFarm9, jTxtGainFarm9);
        
        Farm[] farms = new Farm[] {
            farm,
            store,
            factory,
            mine,
            bank,
            laboratory,
            spaceStation,
            quantumPlant
        };
        
        this.timer = new Timer(1000, e -> {
            if (rebirth.rebirth(multipler, farms)) coins = 0;
            
            gainPerSecond = 0;
            for (Farm i : farms) {
                coins += i.getCoinsGain() * multipler;
                gainPerSecond += i.getCoinsGain() * multipler;
            }
            jTxtGainPerSecond.setText(String.valueOf(this.gainPerSecond));
            jTxtCoins.setText(String.valueOf(this.coins));
        });
        
        timer.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        Farm1 = new javax.swing.JPanel();
        jButtonBuyFarm1 = new javax.swing.JButton();
        jTxtNameFarm1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jTxtPriceFarm1 = new javax.swing.JLabel();
        jTxtAmountFarm1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTxtGainFarm1 = new javax.swing.JLabel();
        Farm2 = new javax.swing.JPanel();
        jButtonBuyFarm2 = new javax.swing.JButton();
        jTxtNameFarm2 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jTxtPriceFarm2 = new javax.swing.JLabel();
        jTxtAmountFarm2 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jTxtGainFarm2 = new javax.swing.JLabel();
        Farm3 = new javax.swing.JPanel();
        jButtonBuyFarm3 = new javax.swing.JButton();
        jTxtNameFarm3 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jTxtPriceFarm3 = new javax.swing.JLabel();
        jTxtAmountFarm3 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jTxtGainFarm3 = new javax.swing.JLabel();
        Farm4 = new javax.swing.JPanel();
        jButtonBuyFarm4 = new javax.swing.JButton();
        jTxtNameFarm4 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jTxtPriceFarm4 = new javax.swing.JLabel();
        jTxtAmountFarm4 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jTxtGainFarm4 = new javax.swing.JLabel();
        Farm5 = new javax.swing.JPanel();
        jButtonBuyFarm5 = new javax.swing.JButton();
        jTxtNameFarm5 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jTxtPriceFarm5 = new javax.swing.JLabel();
        jTxtAmountFarm5 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jTxtGainFarm5 = new javax.swing.JLabel();
        Farm7 = new javax.swing.JPanel();
        jButtonBuyFarm7 = new javax.swing.JButton();
        jTxtNameFarm7 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jTxtPriceFarm7 = new javax.swing.JLabel();
        jTxtAmountFarm7 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jTxtGainFarm7 = new javax.swing.JLabel();
        Farm9 = new javax.swing.JPanel();
        jButtonBuyFarm9 = new javax.swing.JButton();
        jTxtNameFarm9 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jTxtPriceFarm9 = new javax.swing.JLabel();
        jTxtAmountFarm9 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jTxtGainFarm9 = new javax.swing.JLabel();
        Farm8 = new javax.swing.JPanel();
        jButtonBuyFarm8 = new javax.swing.JButton();
        jTxtNameFarm8 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jTxtPriceFarm8 = new javax.swing.JLabel();
        jTxtAmountFarm8 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jTxtGainFarm8 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jTxtCoins = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTxtGainPerSecond = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jButtonBuyRebirth = new javax.swing.JButton();
        jTxtPriceRebirth = new javax.swing.JLabel();
        jTxtMultipler = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jScrollPane1.setBackground(new java.awt.Color(102, 102, 102));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setToolTipText("");
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));
        jPanel1.setAutoscrolls(true);

        jButtonBuyFarm1.setText("buy");
        jButtonBuyFarm1.addActionListener(this::jButtonBuyFarm1ActionPerformed);

        jTxtNameFarm1.setText("Farm 1");

        jLabel1.setText("$");

        jTxtPriceFarm1.setText("---");

        jTxtAmountFarm1.setText("0");

        jLabel5.setText("x");

        jTxtGainFarm1.setText("$ 0");

        javax.swing.GroupLayout Farm1Layout = new javax.swing.GroupLayout(Farm1);
        Farm1.setLayout(Farm1Layout);
        Farm1Layout.setHorizontalGroup(
            Farm1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonBuyFarm1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Farm1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtPriceFarm1))
                    .addComponent(jTxtNameFarm1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm1Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtAmountFarm1, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTxtGainFarm1))
                .addContainerGap())
        );
        Farm1Layout.setVerticalGroup(
            Farm1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Farm1Layout.createSequentialGroup()
                        .addGroup(Farm1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTxtNameFarm1)
                            .addComponent(jTxtGainFarm1))
                        .addGap(9, 9, 9)
                        .addGroup(Farm1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jTxtPriceFarm1)
                            .addComponent(jTxtAmountFarm1)
                            .addComponent(jLabel5)))
                    .addComponent(jButtonBuyFarm1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jButtonBuyFarm2.setText("buy");
        jButtonBuyFarm2.addActionListener(this::jButtonBuyFarm2ActionPerformed);

        jTxtNameFarm2.setText("Farm 1");

        jLabel9.setText("$");

        jTxtPriceFarm2.setText("---");

        jTxtAmountFarm2.setText("0");

        jLabel10.setText("x");

        jTxtGainFarm2.setText("$ 0");

        javax.swing.GroupLayout Farm2Layout = new javax.swing.GroupLayout(Farm2);
        Farm2.setLayout(Farm2Layout);
        Farm2Layout.setHorizontalGroup(
            Farm2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonBuyFarm2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Farm2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm2Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtPriceFarm2))
                    .addComponent(jTxtNameFarm2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm2Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtAmountFarm2, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTxtGainFarm2))
                .addContainerGap())
        );
        Farm2Layout.setVerticalGroup(
            Farm2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Farm2Layout.createSequentialGroup()
                        .addGroup(Farm2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTxtNameFarm2)
                            .addComponent(jTxtGainFarm2))
                        .addGap(9, 9, 9)
                        .addGroup(Farm2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(jTxtPriceFarm2)
                            .addComponent(jTxtAmountFarm2)
                            .addComponent(jLabel10)))
                    .addComponent(jButtonBuyFarm2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jButtonBuyFarm3.setText("buy");
        jButtonBuyFarm3.addActionListener(this::jButtonBuyFarm3ActionPerformed);

        jTxtNameFarm3.setText("Farm 1");

        jLabel11.setText("$");

        jTxtPriceFarm3.setText("---");

        jTxtAmountFarm3.setText("0");

        jLabel12.setText("x");

        jTxtGainFarm3.setText("$ 0");

        javax.swing.GroupLayout Farm3Layout = new javax.swing.GroupLayout(Farm3);
        Farm3.setLayout(Farm3Layout);
        Farm3Layout.setHorizontalGroup(
            Farm3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonBuyFarm3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Farm3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm3Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtPriceFarm3))
                    .addComponent(jTxtNameFarm3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm3Layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtAmountFarm3, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTxtGainFarm3))
                .addContainerGap())
        );
        Farm3Layout.setVerticalGroup(
            Farm3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Farm3Layout.createSequentialGroup()
                        .addGroup(Farm3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTxtNameFarm3)
                            .addComponent(jTxtGainFarm3))
                        .addGap(9, 9, 9)
                        .addGroup(Farm3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(jTxtPriceFarm3)
                            .addComponent(jTxtAmountFarm3)
                            .addComponent(jLabel12)))
                    .addComponent(jButtonBuyFarm3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jButtonBuyFarm4.setText("buy");
        jButtonBuyFarm4.addActionListener(this::jButtonBuyFarm4ActionPerformed);

        jTxtNameFarm4.setText("Farm 1");

        jLabel13.setText("$");

        jTxtPriceFarm4.setText("---");

        jTxtAmountFarm4.setText("0");

        jLabel14.setText("x");

        jTxtGainFarm4.setText("$ 0");

        javax.swing.GroupLayout Farm4Layout = new javax.swing.GroupLayout(Farm4);
        Farm4.setLayout(Farm4Layout);
        Farm4Layout.setHorizontalGroup(
            Farm4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonBuyFarm4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Farm4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm4Layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtPriceFarm4))
                    .addComponent(jTxtNameFarm4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm4Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtAmountFarm4, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTxtGainFarm4))
                .addContainerGap())
        );
        Farm4Layout.setVerticalGroup(
            Farm4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Farm4Layout.createSequentialGroup()
                        .addGroup(Farm4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTxtNameFarm4)
                            .addComponent(jTxtGainFarm4))
                        .addGap(9, 9, 9)
                        .addGroup(Farm4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(jTxtPriceFarm4)
                            .addComponent(jTxtAmountFarm4)
                            .addComponent(jLabel14)))
                    .addComponent(jButtonBuyFarm4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jButtonBuyFarm5.setText("buy");
        jButtonBuyFarm5.addActionListener(this::jButtonBuyFarm5ActionPerformed);

        jTxtNameFarm5.setText("Farm 1");

        jLabel15.setText("$");

        jTxtPriceFarm5.setText("---");

        jTxtAmountFarm5.setText("0");

        jLabel16.setText("x");

        jTxtGainFarm5.setText("$ 0");

        javax.swing.GroupLayout Farm5Layout = new javax.swing.GroupLayout(Farm5);
        Farm5.setLayout(Farm5Layout);
        Farm5Layout.setHorizontalGroup(
            Farm5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonBuyFarm5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Farm5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm5Layout.createSequentialGroup()
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtPriceFarm5))
                    .addComponent(jTxtNameFarm5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm5Layout.createSequentialGroup()
                        .addComponent(jLabel16)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtAmountFarm5, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTxtGainFarm5))
                .addContainerGap())
        );
        Farm5Layout.setVerticalGroup(
            Farm5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Farm5Layout.createSequentialGroup()
                        .addGroup(Farm5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTxtNameFarm5)
                            .addComponent(jTxtGainFarm5))
                        .addGap(9, 9, 9)
                        .addGroup(Farm5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel15)
                            .addComponent(jTxtPriceFarm5)
                            .addComponent(jTxtAmountFarm5)
                            .addComponent(jLabel16)))
                    .addComponent(jButtonBuyFarm5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jButtonBuyFarm7.setText("buy");
        jButtonBuyFarm7.addActionListener(this::jButtonBuyFarm7ActionPerformed);

        jTxtNameFarm7.setText("Farm 1");

        jLabel19.setText("$");

        jTxtPriceFarm7.setText("---");

        jTxtAmountFarm7.setText("0");

        jLabel20.setText("x");

        jTxtGainFarm7.setText("$ 0");

        javax.swing.GroupLayout Farm7Layout = new javax.swing.GroupLayout(Farm7);
        Farm7.setLayout(Farm7Layout);
        Farm7Layout.setHorizontalGroup(
            Farm7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonBuyFarm7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Farm7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm7Layout.createSequentialGroup()
                        .addComponent(jLabel19)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtPriceFarm7))
                    .addComponent(jTxtNameFarm7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm7Layout.createSequentialGroup()
                        .addComponent(jLabel20)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtAmountFarm7, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTxtGainFarm7))
                .addContainerGap())
        );
        Farm7Layout.setVerticalGroup(
            Farm7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Farm7Layout.createSequentialGroup()
                        .addGroup(Farm7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTxtNameFarm7)
                            .addComponent(jTxtGainFarm7))
                        .addGap(9, 9, 9)
                        .addGroup(Farm7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19)
                            .addComponent(jTxtPriceFarm7)
                            .addComponent(jTxtAmountFarm7)
                            .addComponent(jLabel20)))
                    .addComponent(jButtonBuyFarm7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jButtonBuyFarm9.setText("buy");
        jButtonBuyFarm9.addActionListener(this::jButtonBuyFarm9ActionPerformed);

        jTxtNameFarm9.setText("Farm 1");

        jLabel23.setText("$");

        jTxtPriceFarm9.setText("---");

        jTxtAmountFarm9.setText("0");

        jLabel24.setText("x");

        jTxtGainFarm9.setText("$ 0");

        javax.swing.GroupLayout Farm9Layout = new javax.swing.GroupLayout(Farm9);
        Farm9.setLayout(Farm9Layout);
        Farm9Layout.setHorizontalGroup(
            Farm9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonBuyFarm9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Farm9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm9Layout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtPriceFarm9))
                    .addComponent(jTxtNameFarm9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm9Layout.createSequentialGroup()
                        .addComponent(jLabel24)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtAmountFarm9, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTxtGainFarm9))
                .addContainerGap())
        );
        Farm9Layout.setVerticalGroup(
            Farm9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm9Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Farm9Layout.createSequentialGroup()
                        .addGroup(Farm9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTxtNameFarm9)
                            .addComponent(jTxtGainFarm9))
                        .addGap(9, 9, 9)
                        .addGroup(Farm9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel23)
                            .addComponent(jTxtPriceFarm9)
                            .addComponent(jTxtAmountFarm9)
                            .addComponent(jLabel24)))
                    .addComponent(jButtonBuyFarm9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jButtonBuyFarm8.setText("buy");
        jButtonBuyFarm8.addActionListener(this::jButtonBuyFarm8ActionPerformed);

        jTxtNameFarm8.setText("Farm 1");

        jLabel21.setText("$");

        jTxtPriceFarm8.setText("---");

        jTxtAmountFarm8.setText("0");

        jLabel22.setText("x");

        jTxtGainFarm8.setText("$ 0");

        javax.swing.GroupLayout Farm8Layout = new javax.swing.GroupLayout(Farm8);
        Farm8.setLayout(Farm8Layout);
        Farm8Layout.setHorizontalGroup(
            Farm8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonBuyFarm8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Farm8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm8Layout.createSequentialGroup()
                        .addComponent(jLabel21)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtPriceFarm8))
                    .addComponent(jTxtNameFarm8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Farm8Layout.createSequentialGroup()
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtAmountFarm8, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jTxtGainFarm8))
                .addContainerGap())
        );
        Farm8Layout.setVerticalGroup(
            Farm8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Farm8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(Farm8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Farm8Layout.createSequentialGroup()
                        .addGroup(Farm8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTxtNameFarm8)
                            .addComponent(jTxtGainFarm8))
                        .addGap(9, 9, 9)
                        .addGroup(Farm8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel21)
                            .addComponent(jTxtPriceFarm8)
                            .addComponent(jTxtAmountFarm8)
                            .addComponent(jLabel22)))
                    .addComponent(jButtonBuyFarm8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(Farm8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(Farm9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Farm3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Farm2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Farm1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Farm5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Farm4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Farm7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(93, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Farm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Farm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Farm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Farm4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Farm5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Farm7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Farm8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Farm9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel1);

        jButton1.addActionListener(this::jButton1ActionPerformed);

        jPanel2.setBackground(new java.awt.Color(204, 204, 255));

        jTxtCoins.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTxtCoins.setForeground(new java.awt.Color(0, 0, 0));
        jTxtCoins.setText("0");
        jTxtCoins.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTxtCoins, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTxtCoins, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel2.setText("Coins/s: ");

        jTxtGainPerSecond.setText("0");

        jPanel3.setBackground(new java.awt.Color(153, 153, 153));

        jLabel3.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Rebirth");

        jButtonBuyRebirth.setText("buy");
        jButtonBuyRebirth.addActionListener(this::jButtonBuyRebirthActionPerformed);

        jTxtPriceRebirth.setForeground(new java.awt.Color(0, 0, 0));
        jTxtPriceRebirth.setText("$ ----");

        jTxtMultipler.setFont(new java.awt.Font("Sitka Text", 1, 12)); // NOI18N
        jTxtMultipler.setForeground(new java.awt.Color(0, 0, 0));
        jTxtMultipler.setText("x 1");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3)
                    .addComponent(jButtonBuyRebirth))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTxtPriceRebirth)
                    .addComponent(jTxtMultipler))
                .addContainerGap(81, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTxtMultipler))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonBuyRebirth)
                    .addComponent(jTxtPriceRebirth))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTxtGainPerSecond, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(177, 177, 177)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 197, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(100, 100, 100)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTxtGainPerSecond))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        this.coins += 1 * multipler;
        jTxtCoins.setText(String.valueOf(this.coins));
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButtonBuyFarm1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBuyFarm1ActionPerformed
        coins = farm.buy(coins);
    }//GEN-LAST:event_jButtonBuyFarm1ActionPerformed

    private void jButtonBuyFarm2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBuyFarm2ActionPerformed
        coins = store.buy(coins);
    }//GEN-LAST:event_jButtonBuyFarm2ActionPerformed

    private void jButtonBuyFarm3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBuyFarm3ActionPerformed
        coins = factory.buy(coins);
    }//GEN-LAST:event_jButtonBuyFarm3ActionPerformed

    private void jButtonBuyFarm4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBuyFarm4ActionPerformed
        coins = mine.buy(coins);
    }//GEN-LAST:event_jButtonBuyFarm4ActionPerformed

    private void jButtonBuyFarm5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBuyFarm5ActionPerformed
        coins = bank.buy(coins);
    }//GEN-LAST:event_jButtonBuyFarm5ActionPerformed

    private void jButtonBuyFarm7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBuyFarm7ActionPerformed
        coins = laboratory.buy(coins);
    }//GEN-LAST:event_jButtonBuyFarm7ActionPerformed

    private void jButtonBuyFarm8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBuyFarm8ActionPerformed
        coins = spaceStation.buy(coins);
    }//GEN-LAST:event_jButtonBuyFarm8ActionPerformed

    private void jButtonBuyFarm9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBuyFarm9ActionPerformed
        coins = quantumPlant.buy(coins);
    }//GEN-LAST:event_jButtonBuyFarm9ActionPerformed

    private void jButtonBuyRebirthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBuyRebirthActionPerformed
        if (rebirth.buyRebirth(coins)){
            this.coins = 0;
            this.multipler++;
            
            jTxtPriceRebirth.setText("$ " + String.valueOf(rebirth.getCostToRebirth()));
            jTxtMultipler.setText("x " + String.valueOf(this.multipler));
        }
    }//GEN-LAST:event_jButtonBuyRebirthActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new MainScreen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Farm1;
    private javax.swing.JPanel Farm2;
    private javax.swing.JPanel Farm3;
    private javax.swing.JPanel Farm4;
    private javax.swing.JPanel Farm5;
    private javax.swing.JPanel Farm7;
    private javax.swing.JPanel Farm8;
    private javax.swing.JPanel Farm9;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButtonBuyFarm1;
    private javax.swing.JButton jButtonBuyFarm2;
    private javax.swing.JButton jButtonBuyFarm3;
    private javax.swing.JButton jButtonBuyFarm4;
    private javax.swing.JButton jButtonBuyFarm5;
    private javax.swing.JButton jButtonBuyFarm7;
    private javax.swing.JButton jButtonBuyFarm8;
    private javax.swing.JButton jButtonBuyFarm9;
    private javax.swing.JButton jButtonBuyRebirth;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel jTxtAmountFarm1;
    private javax.swing.JLabel jTxtAmountFarm2;
    private javax.swing.JLabel jTxtAmountFarm3;
    private javax.swing.JLabel jTxtAmountFarm4;
    private javax.swing.JLabel jTxtAmountFarm5;
    private javax.swing.JLabel jTxtAmountFarm7;
    private javax.swing.JLabel jTxtAmountFarm8;
    private javax.swing.JLabel jTxtAmountFarm9;
    private javax.swing.JLabel jTxtCoins;
    private javax.swing.JLabel jTxtGainFarm1;
    private javax.swing.JLabel jTxtGainFarm2;
    private javax.swing.JLabel jTxtGainFarm3;
    private javax.swing.JLabel jTxtGainFarm4;
    private javax.swing.JLabel jTxtGainFarm5;
    private javax.swing.JLabel jTxtGainFarm7;
    private javax.swing.JLabel jTxtGainFarm8;
    private javax.swing.JLabel jTxtGainFarm9;
    private javax.swing.JLabel jTxtGainPerSecond;
    private javax.swing.JLabel jTxtMultipler;
    private javax.swing.JLabel jTxtNameFarm1;
    private javax.swing.JLabel jTxtNameFarm2;
    private javax.swing.JLabel jTxtNameFarm3;
    private javax.swing.JLabel jTxtNameFarm4;
    private javax.swing.JLabel jTxtNameFarm5;
    private javax.swing.JLabel jTxtNameFarm7;
    private javax.swing.JLabel jTxtNameFarm8;
    private javax.swing.JLabel jTxtNameFarm9;
    private javax.swing.JLabel jTxtPriceFarm1;
    private javax.swing.JLabel jTxtPriceFarm2;
    private javax.swing.JLabel jTxtPriceFarm3;
    private javax.swing.JLabel jTxtPriceFarm4;
    private javax.swing.JLabel jTxtPriceFarm5;
    private javax.swing.JLabel jTxtPriceFarm7;
    private javax.swing.JLabel jTxtPriceFarm8;
    private javax.swing.JLabel jTxtPriceFarm9;
    private javax.swing.JLabel jTxtPriceRebirth;
    // End of variables declaration//GEN-END:variables
}
