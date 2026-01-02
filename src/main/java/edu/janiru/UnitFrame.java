package edu.janiru;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Insets;
import java.awt.event.ActionListener;
import javax.swing.DefaultButtonModel;
import javax.swing.*;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;


public class UnitFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(UnitFrame.class.getName());

    private String unitName = "";
    private int health = 100;
    private int fuel = 0;
    private int fuel1 = 0;
    private int ammo = 100;
    private int helathTimer = 0;
    private int unitCode = -1;
    private Timer healthTimer;
    private Timer healTimer;
    private Timer fuelTimer;
    private int ammo1 = 25;
    private int ammo2 = 25;
    private int ammo3 = 25;
    private int ammo4 = 25;
    private int priority = 0;

    public UnitFrame(String unitName) {
        initComponents();
        layoutChanges(unitName);
        customPowerShow();
        editableAccess();
        inCodeMods();
        this.unitName = unitName;
        unitNameText.setText(unitName);
        healthDecreases();
    }

    public final void layoutChanges(String unitName) {
        level1Attack.setEnabled(false);
        level2Attack.setEnabled(false);
        level3Attack.setEnabled(false);
        level4Attack.setEnabled(false);
        switch (unitName) {
            case "Tank":
                level1Attack.setText("Fire Machine Gun");
                level2Attack.setText("Fire Main Cannon");
                level3Attack.setText("Launch HE Shell");
                level4Attack.setText("Launch ATGM (Guided)");
                helathTimer = 2000;
                unitCode = 1;
                fuel = 1000;

                break;
            case "Submarine":
                level1Attack.setText("Deploy Noise Pulse");
                level2Attack.setText("Launch Torpedo");
                level3Attack.setText("Fire Cruise Missile");
                level4Attack.setText("Launch Nuclear Torpedo");
                helathTimer = 5000;
                unitCode = 2;
                fuel = 10000;
                break;
            case "Helicopter":
                level1Attack.setText("Fire Minigun");
                level2Attack.setText("Launch Rockets");
                level3Attack.setText("Fire Missile");
                level4Attack.setText("Deploy Guided Missiles");
                helathTimer = 1000;
                unitCode = 3;
                fuel = 100;
                break;

            default:
                level1Attack.setText("No Signal");
                level2Attack.setText("No Signal");
                level3Attack.setText("No Signal");
                level4Attack.setText("No Signal");

        }
        fuel1 = fuel;
    }

    public final void inCodeMods() {
        unitInfoPanel2.setBorder(new EmptyBorder(10, 10, 10, 10));
        jPanel2.setBorder(new EmptyBorder(10, 10, 10, 10));
        inputChatText.setMargin(new Insets(1, 1, 1, 5));

        logScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        logScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        unitLog.setMargin(new Insets(10, 10, 10, 10));
        mainChat.setMargin(new Insets(10, 10, 10, 10));

        unitInfoPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        unitInfoPanel.setBorder(new MatteBorder(1, 1, 1, 1, Color.black));
        unitInfoPanel.setBackground(new Color(200, 200, 200));

        unitInfoPanel2.setBackground(new Color(200, 200, 200));

    }

    public final void editableAccess() {
        JTextArea[] modAccess = new JTextArea[2];
        modAccess[0] = unitLog;

        modAccess[1] = mainChat;
        for (JTextArea modAcces : modAccess) {
            modAcces.setEditable(false);
            modAcces.setEnabled(true);
            modAcces.setFocusable(false);
            modAcces.setRequestFocusEnabled(false);
            modAcces.setCaretColor(unitLog.getBackground());
        }

    }

    public void updateChat() {
        String chatText = inputChatText.getText();
        String sendText = DefenceSystem.mainComs.reciveChat() + unitName + " : " + chatText + "\n";
        mainChat.setText(sendText);
        inputChatText.setText("");
        DefenceSystem.controlRoom.setChat(sendText);
    }

    public void updateChat(String chatText) {
        String sendText = DefenceSystem.mainComs.reciveChat() + unitName + " : " + chatText + "\n";
        mainChat.setText(sendText);
        inputChatText.setText("");
        DefenceSystem.controlRoom.setChat(sendText);

    }

    public void updatelog(String chatText) {
        String getLog = "";
        switch (unitCode) {
            case 1:
                getLog = DefenceSystem.mainComs.reciveTankLog();
                break;
            case 2:
                getLog = DefenceSystem.mainComs.reciveSubmarineLog();
                break;
            case 3:
                getLog = DefenceSystem.mainComs.reciveHelicopterLog();
                break;
            default:
                getLog = "No Signal ";
                break;
        }
        String sendText = getLog + "System : " + chatText + "\n";
        unitLog.setText(sendText);

        switch (unitCode) {
            case 1:
                DefenceSystem.mainComs.updateTankLog(sendText);
                break;
            case 2:
                DefenceSystem.mainComs.updateSubmarineLog(sendText);
                break;
            case 3:
                DefenceSystem.mainComs.updateHelicopterLog(sendText);
                break;
            default:
                break;
        }

        DefenceSystem.controlRoom.updateUnitInfo();
    }

    public void reciveChat() {
        mainChat.setText(DefenceSystem.mainComs.reciveChat());
    }

    public void reciveAreaClearStatus() {
        switch (DefenceSystem.mainComs.reciveChatAreaClearedCode()) {
            case 1:
                areaClearedText.setText("Area : Cleared");
                battleStatus.setText("Area Cleared");
                stopHelthTimer();
                customPowerShow();
                priority = 1;
                break;
            case -1:
                areaClearedText.setText("Area : Not Cleared");
                battleStatus.setText("Attacking");
                healthDecreases();
                priority = 0;
                break;
            default:
                areaClearedText.setText("Area : No Signal");
                battleStatus.setText("No Signal");
                customPowerShow();
                priority = 0;
        }
    }

    public void reciverSliderValues() {
        int sliderValue = DefenceSystem.mainComs.reciversliderValues();
        if (priority == 0) {

            if (sliderValue <= 0) {
                customPowerShow();
            } else if (sliderValue == 25) {
                customPowerShow();
                if (ammo1 > 0) {
                    level1Attack.setEnabled(true);
                }

                powerLevel1.setBackground(new Color(0, 255, 0));
                powerLevel2.setBackground(new Color(85, 255, 0));
            } else if (sliderValue == 50) {
                customPowerShow();
                if (ammo1 > 0) {
                    level1Attack.setEnabled(true);
                }
                powerLevel1.setBackground(new Color(0, 255, 0));
                powerLevel2.setBackground(new Color(85, 255, 0));
                if (ammo2 > 0) {
                    level2Attack.setEnabled(true);
                }
                powerLevel3.setBackground(new Color(170, 255, 0));
                powerLevel4.setBackground(new Color(255, 255, 0));
            } else if (sliderValue == 75) {
                customPowerShow();
                if (ammo1 > 0) {
                    level1Attack.setEnabled(true);
                }
                powerLevel1.setBackground(new Color(0, 255, 0));
                powerLevel2.setBackground(new Color(85, 255, 0));
                if (ammo2 > 0) {
                    level2Attack.setEnabled(true);
                }
                powerLevel3.setBackground(new Color(170, 255, 0));
                powerLevel4.setBackground(new Color(255, 255, 0));
                if (ammo3 > 0) {
                    level3Attack.setEnabled(true);
                }
                powerLevel5.setBackground(new Color(255, 204, 0));
                powerLevel6.setBackground(new Color(255, 153, 0));
            } else if (sliderValue == 100) {
                customPowerShow();
                if (ammo1 > 0) {
                    level1Attack.setEnabled(true);
                }
                powerLevel1.setBackground(new Color(0, 255, 0));
                powerLevel2.setBackground(new Color(85, 255, 0));
                if (ammo2 > 0) {
                    level2Attack.setEnabled(true);
                }
                powerLevel3.setBackground(new Color(170, 255, 0));
                powerLevel4.setBackground(new Color(255, 255, 0));
                if (ammo3 > 0) {
                    level3Attack.setEnabled(true);
                }
                powerLevel5.setBackground(new Color(255, 204, 0));
                powerLevel6.setBackground(new Color(255, 153, 0));
                if (ammo4 > 0) {
                    level4Attack.setEnabled(true);
                }
                powerLevel7.setBackground(new Color(255, 85, 0));
                powerLevel8.setBackground(new Color(255, 0, 0));
            }
        }

    }

    public final void customPowerShow() {

        level1Attack.setEnabled(false);
        level2Attack.setEnabled(false);
        level3Attack.setEnabled(false);
        level4Attack.setEnabled(false);
        JButton[] powerColorButtons = new JButton[8];
        powerColorButtons[0] = powerLevel1;
        powerColorButtons[1] = powerLevel2;
        powerColorButtons[2] = powerLevel3;
        powerColorButtons[3] = powerLevel4;
        powerColorButtons[4] = powerLevel5;
        powerColorButtons[5] = powerLevel6;
        powerColorButtons[6] = powerLevel7;
        powerColorButtons[7] = powerLevel8;
        for (JButton powerColorButton : powerColorButtons) {
            powerColorButton.setEnabled(true);
            powerColorButton.setFocusable(false);
            powerColorButton.setRequestFocusEnabled(false);
            powerColorButton.setFocusPainted(false);
            powerColorButton.setBorderPainted(true);
            powerColorButton.setContentAreaFilled(true);
            for (ActionListener al : powerColorButton.getActionListeners()) {
                powerColorButton.removeActionListener(al);
            }
            powerColorButton.addActionListener(e -> {
            });
            powerColorButton.setCursor(Cursor.getDefaultCursor());
            powerColorButton.setModel(new DefaultButtonModel() {
                @Override
                public boolean isRollover() {
                    return false;
                }

                @Override
                public boolean isPressed() {
                    return false;
                }

                @Override
                public boolean isArmed() {
                    return false;
                }
            });
            powerColorButton.setBackground(new Color(173, 173, 173));
            powerColorButton.setContentAreaFilled(false);
            powerColorButton.setOpaque(true);
        }

    }

    public final void healthDecreases() {

        healthTimer = new Timer(helathTimer, null);
        healthTimer.addActionListener(e -> {
            if (health >= 0) {
                healthBar.setValue(health--);

                if (health >= 0) {
                    DefenceSystem.controlRoom.updateUnitInfo();
                    healthText.setText(health + "%");
                    switch (unitCode) {
                        case 1:
                            DefenceSystem.mainComs.setTankHealth(health);
                            break;
                        case 2:
                            DefenceSystem.mainComs.setSubmarineHealth(health);
                            break;
                        case 3:
                            DefenceSystem.mainComs.setHelicopterHealth(health);
                            break;
                        default:
                            break;
                    }
                }
                switch (health) {
                    case 25:
                        updatelog("25% Health Remaining");
                        DefenceSystem.controlRoom.setEmergencyMessege("Health Low", 1, unitCode);
                        break;
                    case 50:
                        updatelog("50% Health Remaining");
                        break;
                    case 75:
                        updatelog("75% Health Remaining");
                        break;
                    case 100:
                        updatelog("100% Health Remaining");
                        break;
                    default:
                        break;
                }

            } else {
                updateChat("Unit is Destroyed");
                updatelog("Unit is Destroyed");
                switch (unitName) {
                    case "Tank":
                        DefenceSystem.mainComs.setTankHealth(0);
                        DefenceSystem.mainComs.setTankFuel(0);
                        DefenceSystem.mainComs.setTankAmmo(0);
                        break;
                    case "Helicopter":
                        DefenceSystem.mainComs.setHelicopterHealth(0);
                        DefenceSystem.mainComs.setHelicopterAmmo(0);
                        DefenceSystem.mainComs.setHelicopterFuel(0);
                        break;
                    case "Submarine":
                        DefenceSystem.mainComs.setSubmarineHealth(0);
                        DefenceSystem.mainComs.setSubmarineAmmo(0);
                        DefenceSystem.mainComs.setSubmarineFuel(0);
                        break;
                    default:
                }
                ((Timer) e.getSource()).stop();
                disableElements();
            }
        });
        healthTimer.start();
    }

    public final void healthIncrease() {

        healTimer = new Timer(500, null);
        healTimer.addActionListener(e -> {
            if (health <= 100) {
                healthBar.setValue(health++);
                if (health <= 100) {
                    DefenceSystem.controlRoom.updateUnitInfo();
                    healthText.setText(health + "%");
                    switch (unitCode) {
                        case 1:
                            DefenceSystem.mainComs.setTankHealth(health);
                            break;
                        case 2:
                            DefenceSystem.mainComs.setSubmarineHealth(health);
                            break;
                        case 3:
                            DefenceSystem.mainComs.setHelicopterHealth(health);
                            break;
                        default:
                            break;
                    }
                }
                switch (health) {
                    case 25:
                        updatelog("25% Health Reacharged");
                        break;
                    case 50:
                        updatelog("50% Health Reacharged");
                        break;
                    case 75:
                        updatelog("75% Health Reacharged");
                        break;
                    case 100:
                        updatelog("100% Health Reacharged");
                        break;
                    default:
                        break;
                }

            } else {
                ((Timer) e.getSource()).stop();
                updateChat("Unit is Completely Repaired");
                updatelog("Unit is Completely Repaired");
                reciverSliderValues();
                healthTimer.start();
            }
        });
        healTimer.start();
    }

    public final void fuelIncrease() {

        fuelTimer = new Timer(1000, null);
        fuelTimer.addActionListener(e -> {
            if (fuel < fuel1) {
                fuelBar.setValue(fuel++);
                if (fuel < fuel1) {
                    int sendFuel = 0;
                    DefenceSystem.controlRoom.updateUnitInfo();
                    switch (unitCode) {
                        case 1: {
                            sendFuel = fuel / 10;
                            fuelText.setText("" + sendFuel);
                            DefenceSystem.mainComs.setTankFuel(sendFuel);
                            insideFuelUpdate(sendFuel);
                            break;
                        }
                        case 2: {
                            sendFuel = fuel / 100;
                            DefenceSystem.mainComs.setSubmarineFuel(sendFuel);
                            fuelText.setText("" + sendFuel);
                            insideFuelUpdate(sendFuel);
                            break;
                        }
                        case 3:
                            DefenceSystem.mainComs.setHelicopterFuel(fuel);
                            fuelText.setText("" + fuel);
                            insideFuelUpdate(fuel);
                            break;
                        default:
                            break;
                    }
                }

            } else {
                ((Timer) e.getSource()).stop();
                updateChat("Unit is Completely REFUELD");
                updatelog("Unit is Completely REFUELD");
                reciverSliderValues();
            }
        });
        fuelTimer.start();
    }

    public void stopHelthTimer() {
        healthTimer.stop();

    }

    public void insideFuelUpdate(int fuelInside) {
        switch (fuelInside) {
            case 25:
                updatelog("25% Refueled");
                break;
            case 50:
                updatelog("50% Refueled");
                break;
            case 75:
                updatelog("75% Refueled");
                break;
            case 100:
                updatelog("100% Refueled");
                break;
            default:
                break;
        }
    }

    public void updateAmmoStat() {
        switch (unitCode) {
            case 1:
                DefenceSystem.mainComs.setTankAmmo((ammo1 + ammo2 + ammo3 + ammo4));
                break;
            case 2:
                DefenceSystem.mainComs.setSubmarineAmmo((ammo1 + ammo2 + ammo3 + ammo4));
                break;
            case 3:
                DefenceSystem.mainComs.setHelicopterAmmo((ammo1 + ammo2 + ammo3 + ammo4));
                break;
            default:
                break;
        }
        DefenceSystem.controlRoom.updateUnitInfo();
    }

    public void updateFuelStat() {
        fuel -= 1;
        switch (unitCode) {
            case 1: {
                int sendFuel = fuel / 10;
                fuelText.setText("" + sendFuel);
                DefenceSystem.mainComs.setTankFuel(sendFuel);
                break;
            }
            case 2: {
                int sendFuel = fuel / 100;
                DefenceSystem.mainComs.setSubmarineFuel(sendFuel);
                fuelText.setText("" + sendFuel);
                break;
            }
            case 3:
                DefenceSystem.mainComs.setHelicopterFuel(fuel);
                fuelText.setText("" + fuel);
                break;
            default:
                break;
        }
        DefenceSystem.controlRoom.updateUnitInfo();
    }

    public void disableElements() {
        customPowerShow();
        JComponent[] disable = {inputChatText, mainChat, moreFire, repairUnit, refuelUnit, reloadUnit, unitLog, healthBar, fuelBar, ammoBar};
        for (JComponent object : disable) {
            object.setEnabled(false);
        }
        healthTimer.stop();
    }

    public void enableElements() {
        JComponent[] disable = {inputChatText, mainChat, moreFire, repairUnit, refuelUnit, reloadUnit, unitLog, healthBar, fuelBar, ammoBar};
        for (JComponent object : disable) {
            object.setEnabled(true);
        }
        layoutChanges(unitName);
        customPowerShow();
        editableAccess();
        inCodeMods();
        this.unitName = unitName;
        unitNameText.setText(unitName);
        healthDecreases();
        health=100;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        inputChatText = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        mainChat = new javax.swing.JTextArea();
        jPanel4 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        areaClearedText = new javax.swing.JLabel();
        battleStatus = new javax.swing.JLabel();
        unitInfoPanel = new javax.swing.JPanel();
        unitInfoPanel2 = new javax.swing.JPanel();
        healthBar = new javax.swing.JProgressBar();
        fuelBar = new javax.swing.JProgressBar();
        ammoBar = new javax.swing.JProgressBar();
        javax.swing.JLabel jLabel1 = new javax.swing.JLabel();
        unitNameText = new javax.swing.JLabel();
        healthText = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        fuelText = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        ammoText = new javax.swing.JLabel();
        logScrollPane = new javax.swing.JScrollPane();
        unitLog = new javax.swing.JTextArea();
        jPanel10 = new javax.swing.JPanel();
        jPanel19 = new javax.swing.JPanel();
        repairUnit = new javax.swing.JButton();
        refuelUnit = new javax.swing.JButton();
        reloadUnit = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        unitMove = new javax.swing.JButton();
        jCheckBox1 = new javax.swing.JCheckBox();
        jPanel20 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        level4Attack = new javax.swing.JButton();
        level3Attack = new javax.swing.JButton();
        level2Attack = new javax.swing.JButton();
        level1Attack = new javax.swing.JButton();
        jPanel21 = new javax.swing.JPanel();
        powerLevel7 = new javax.swing.JButton();
        powerLevel8 = new javax.swing.JButton();
        powerLevel6 = new javax.swing.JButton();
        powerLevel5 = new javax.swing.JButton();
        powerLevel4 = new javax.swing.JButton();
        powerLevel3 = new javax.swing.JButton();
        powerLevel1 = new javax.swing.JButton();
        powerLevel2 = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        moreFire = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setText("Send");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        mainChat.setColumns(20);
        mainChat.setRows(5);
        jScrollPane2.setViewportView(mainChat);

        areaClearedText.setText("Area : Cleared");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
                jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel9Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(areaClearedText)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
                jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                                .addContainerGap(18, Short.MAX_VALUE)
                                .addComponent(areaClearedText)
                                .addGap(17, 17, 17))
        );

        battleStatus.setText("On Attacking");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
                jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(battleStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
                jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(battleStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
                jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel6Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                .addComponent(inputChatText)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                                                .addGap(0, 0, Short.MAX_VALUE)
                                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
                jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(inputChatText, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton1))
                                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel2Layout.setVerticalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        unitInfoPanel.setPreferredSize(new java.awt.Dimension(840, 252));

        unitInfoPanel2.setPreferredSize(new java.awt.Dimension(280, 252));

        ammoBar.setToolTipText("");

        jLabel1.setText("Satus : Active");
        jLabel1.setToolTipText("");

        unitNameText.setText("Tank");
        unitNameText.setToolTipText("");

        healthText.setText("4:30");

        jLabel4.setText("Health");

        jLabel5.setText("Fuel");

        fuelText.setText("100");

        jLabel7.setText("Ammo");

        ammoText.setText("100");

        logScrollPane.setToolTipText("");

        unitLog.setColumns(20);
        unitLog.setRows(5);
        logScrollPane.setViewportView(unitLog);

        javax.swing.GroupLayout unitInfoPanel2Layout = new javax.swing.GroupLayout(unitInfoPanel2);
        unitInfoPanel2.setLayout(unitInfoPanel2Layout);
        unitInfoPanel2Layout.setHorizontalGroup(
                unitInfoPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(unitInfoPanel2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(unitInfoPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, unitInfoPanel2Layout.createSequentialGroup()
                                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(healthText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, unitInfoPanel2Layout.createSequentialGroup()
                                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(fuelText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(unitInfoPanel2Layout.createSequentialGroup()
                                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(ammoText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(logScrollPane, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(unitInfoPanel2Layout.createSequentialGroup()
                                                .addGroup(unitInfoPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(unitInfoPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                                .addComponent(healthBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 264, Short.MAX_VALUE)
                                                                .addComponent(fuelBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(unitNameText, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(ammoBar, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(0, 14, Short.MAX_VALUE)))
                                .addContainerGap())
        );
        unitInfoPanel2Layout.setVerticalGroup(
                unitInfoPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(unitInfoPanel2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(unitNameText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addGroup(unitInfoPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(healthText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(healthBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addGroup(unitInfoPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(fuelText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(fuelBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(unitInfoPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(ammoText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ammoBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(logScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())
        );

        jPanel10.setPreferredSize(new java.awt.Dimension(280, 252));

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
                jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 280, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
                jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout unitInfoPanelLayout = new javax.swing.GroupLayout(unitInfoPanel);
        unitInfoPanel.setLayout(unitInfoPanelLayout);
        unitInfoPanelLayout.setHorizontalGroup(
                unitInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(unitInfoPanelLayout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addComponent(unitInfoPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(560, 560, 560)
                                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
        );
        unitInfoPanelLayout.setVerticalGroup(
                unitInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(unitInfoPanelLayout.createSequentialGroup()
                                .addGroup(unitInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(unitInfoPanelLayout.createSequentialGroup()
                                                .addContainerGap()
                                                .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, 552, Short.MAX_VALUE))
                                        .addComponent(unitInfoPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 558, Short.MAX_VALUE))
                                .addContainerGap())
        );

        repairUnit.setText("Repair");
        repairUnit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                repairUnitActionPerformed(evt);
            }
        });

        refuelUnit.setText("Re-Fuel");
        refuelUnit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refuelUnitActionPerformed(evt);
            }
        });

        reloadUnit.setText("Re- Load");
        reloadUnit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reloadUnitActionPerformed(evt);
            }
        });

        jButton9.setText("Send Reinforcements");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jLabel9.setText("Requests");

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
                jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel19Layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addComponent(jLabel9)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel19Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jButton9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel19Layout.createSequentialGroup()
                                                .addComponent(repairUnit)
                                                .addGap(18, 18, 18)
                                                .addComponent(refuelUnit)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 13, Short.MAX_VALUE)
                                                .addComponent(reloadUnit)))
                                .addContainerGap())
        );
        jPanel19Layout.setVerticalGroup(
                jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel19Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(refuelUnit)
                                        .addComponent(reloadUnit)
                                        .addComponent(repairUnit))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(61, 61, 61))
        );

        jLabel12.setText("Clear to Engage");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
                jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGap(209, 209, 209)
                                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
                jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addComponent(jLabel12)
                                .addContainerGap(26, Short.MAX_VALUE))
        );

        jLabel10.setText("Commands");

        jLabel13.setText("Position");

        unitMove.setText("Moving");
        unitMove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                unitMoveActionPerformed(evt);
            }
        });

        jCheckBox1.setText("In Position");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
                jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel14Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel13)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel14Layout.createSequentialGroup()
                                .addGap(107, 107, 107)
                                .addComponent(unitMove)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jCheckBox1)
                                .addGap(47, 47, 47))
        );
        jPanel14Layout.setVerticalGroup(
                jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel14Layout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(unitMove)
                                        .addComponent(jCheckBox1))
                                .addGap(0, 17, Short.MAX_VALUE))
        );

        jLabel14.setText("Attack");

        level4Attack.setText("Shoot");
        level4Attack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                level4AttackActionPerformed(evt);
            }
        });

        level3Attack.setText("Shoot");
        level3Attack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                level3AttackActionPerformed(evt);
            }
        });

        level2Attack.setText("Shoot");
        level2Attack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                level2AttackActionPerformed(evt);
            }
        });

        level1Attack.setText("Shoot");
        level1Attack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                level1AttackActionPerformed(evt);
            }
        });

        powerLevel7.setMaximumSize(new java.awt.Dimension(215, 30));
        powerLevel7.setMinimumSize(new java.awt.Dimension(215, 30));
        powerLevel7.setPreferredSize(new java.awt.Dimension(215, 30));
        powerLevel7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                powerLevel7ActionPerformed(evt);
            }
        });

        powerLevel8.setMaximumSize(new java.awt.Dimension(223, 30));
        powerLevel8.setMinimumSize(new java.awt.Dimension(223, 30));
        powerLevel8.setPreferredSize(new java.awt.Dimension(223, 30));
        powerLevel8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                powerLevel8ActionPerformed(evt);
            }
        });

        powerLevel6.setMaximumSize(new java.awt.Dimension(200, 30));
        powerLevel6.setMinimumSize(new java.awt.Dimension(200, 30));
        powerLevel6.setPreferredSize(new java.awt.Dimension(200, 30));
        powerLevel6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                powerLevel6ActionPerformed(evt);
            }
        });

        powerLevel5.setMaximumSize(new java.awt.Dimension(185, 30));
        powerLevel5.setMinimumSize(new java.awt.Dimension(185, 30));
        powerLevel5.setPreferredSize(new java.awt.Dimension(185, 30));
        powerLevel5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                powerLevel5ActionPerformed(evt);
            }
        });

        powerLevel4.setMaximumSize(new java.awt.Dimension(170, 30));
        powerLevel4.setMinimumSize(new java.awt.Dimension(170, 30));
        powerLevel4.setPreferredSize(new java.awt.Dimension(170, 30));
        powerLevel4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                powerLevel4ActionPerformed(evt);
            }
        });

        powerLevel3.setMaximumSize(new java.awt.Dimension(155, 30));
        powerLevel3.setMinimumSize(new java.awt.Dimension(155, 30));
        powerLevel3.setPreferredSize(new java.awt.Dimension(155, 30));
        powerLevel3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                powerLevel3ActionPerformed(evt);
            }
        });

        powerLevel1.setMaximumSize(new java.awt.Dimension(125, 30));
        powerLevel1.setMinimumSize(new java.awt.Dimension(125, 30));
        powerLevel1.setPreferredSize(new java.awt.Dimension(125, 30));
        powerLevel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                powerLevel1ActionPerformed(evt);
            }
        });

        powerLevel2.setMaximumSize(new java.awt.Dimension(14, 30));
        powerLevel2.setMinimumSize(new java.awt.Dimension(140, 30));
        powerLevel2.setPreferredSize(new java.awt.Dimension(140, 30));
        powerLevel2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                powerLevel2ActionPerformed(evt);
            }
        });

        jLabel15.setText("Granted Power");

        moreFire.setText("More Fire Power");
        moreFire.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                moreFireActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
                jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel21Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(moreFire, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel21Layout.createSequentialGroup()
                                                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                                                .addComponent(powerLevel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addComponent(powerLevel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addComponent(powerLevel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addComponent(powerLevel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addComponent(powerLevel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addComponent(powerLevel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addComponent(powerLevel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addComponent(powerLevel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addComponent(jLabel15))
                                                .addGap(0, 1, Short.MAX_VALUE)))
                                .addContainerGap())
        );
        jPanel21Layout.setVerticalGroup(
                jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel21Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel15)
                                .addGap(30, 30, 30)
                                .addComponent(powerLevel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(powerLevel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(powerLevel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(powerLevel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(powerLevel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(powerLevel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(powerLevel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(powerLevel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(87, 87, 87)
                                .addComponent(moreFire)
                                .addGap(51, 51, 51))
        );

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
                jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel20Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel20Layout.createSequentialGroup()
                                                .addComponent(jLabel14)
                                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(jPanel20Layout.createSequentialGroup()
                                                .addComponent(jPanel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGap(18, 18, 18)
                                                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(level4Attack, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(level2Attack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(level3Attack, javax.swing.GroupLayout.DEFAULT_SIZE, 242, Short.MAX_VALUE)
                                                        .addComponent(level1Attack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                .addGap(44, 44, 44))))
        );
        jPanel20Layout.setVerticalGroup(
                jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel20Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel14)
                                .addGap(64, 64, 64)
                                .addComponent(level4Attack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(42, 42, 42)
                                .addComponent(level3Attack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(44, 44, 44)
                                .addComponent(level2Attack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(43, 43, 43)
                                .addComponent(level1Attack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(214, 214, 214))
                        .addGroup(jPanel20Layout.createSequentialGroup()
                                .addGap(32, 32, 32)
                                .addComponent(jPanel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
                jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jPanel14, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                                                .addContainerGap()
                                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(jPanel5Layout.createSequentialGroup()
                                                                .addComponent(jLabel10)
                                                                .addGap(0, 0, Short.MAX_VALUE))
                                                        .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                .addContainerGap())
                        .addComponent(jPanel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
                jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addComponent(jLabel10)
                                .addGap(40, 40, 40)
                                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addContainerGap()
                                                .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(unitInfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(unitInfoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 564, Short.MAX_VALUE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>


    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        updateChat();

    }

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {
        updateChat("Requesting Reinforcements");
        updatelog("Requesting Reinforcements");
    }

    private void refuelUnitActionPerformed(java.awt.event.ActionEvent evt) {
        fuelIncrease();
        customPowerShow();
    }

    private void reloadUnitActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void repairUnitActionPerformed(java.awt.event.ActionEvent evt) {
        stopHelthTimer();
        customPowerShow();
        healthIncrease();
    }

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void unitMoveActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void moreFireActionPerformed(java.awt.event.ActionEvent evt) {
        updateChat("Requesting More Fire Power");
        updatelog("Requesting More Fire Power");
    }

    private void powerLevel7ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void powerLevel8ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void powerLevel6ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void powerLevel5ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void powerLevel4ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void powerLevel3ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void level3AttackActionPerformed(java.awt.event.ActionEvent evt) {
        if (ammo3 > 0) {
            ammo3--;
        } else {
            level3Attack.setEnabled(false);
            updatelog("Level 3 Ammo RELOAD");
        }
        updateAmmoStat();
        updateFuelStat();

        ammoText.setText("" + (ammo1 + ammo2 + ammo3 + ammo4));

    }

    private void level2AttackActionPerformed(java.awt.event.ActionEvent evt) {
        if (ammo2 > 0) {
            ammo2--;
        } else {
            level2Attack.setEnabled(false);
            updatelog("Level 2 Ammo RELOAD");
        }
        updateAmmoStat();
        updateFuelStat();
        ammoText.setText("" + (ammo1 + ammo2 + ammo3 + ammo4));
    }

    private void powerLevel1ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void powerLevel2ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void level1AttackActionPerformed(java.awt.event.ActionEvent evt) {
        if (ammo1 > 0) {
            ammo1--;
        } else {
            level1Attack.setEnabled(false);
            updatelog("Level 1 Ammo RELOAD");
        }
        updateAmmoStat();

        updateFuelStat();
        ammoText.setText("" + (ammo1 + ammo2 + ammo3 + ammo4));
    }

    private void level4AttackActionPerformed(java.awt.event.ActionEvent evt) {
        if (ammo4 > 0) {
            ammo4--;
        } else {
            level4Attack.setEnabled(false);
            updatelog("Level 4 Ammo RELOAD");
        }
        updateFuelStat();
        updateAmmoStat();
        ammoText.setText("" + (ammo1 + ammo2 + ammo3 + ammo4));
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new UnitFrame("").setVisible(true));
    }

    // Variables declaration - do not modify
    private javax.swing.JProgressBar ammoBar;
    private javax.swing.JLabel ammoText;
    private javax.swing.JLabel areaClearedText;
    private javax.swing.JLabel battleStatus;
    private javax.swing.JProgressBar fuelBar;
    private javax.swing.JLabel fuelText;
    private javax.swing.JProgressBar healthBar;
    private javax.swing.JLabel healthText;
    private javax.swing.JTextField inputChatText;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton9;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton level1Attack;
    private javax.swing.JButton level2Attack;
    private javax.swing.JButton level3Attack;
    private javax.swing.JButton level4Attack;
    private javax.swing.JScrollPane logScrollPane;
    private javax.swing.JTextArea mainChat;
    private javax.swing.JButton moreFire;
    private javax.swing.JButton powerLevel1;
    private javax.swing.JButton powerLevel2;
    private javax.swing.JButton powerLevel3;
    private javax.swing.JButton powerLevel4;
    private javax.swing.JButton powerLevel5;
    private javax.swing.JButton powerLevel6;
    private javax.swing.JButton powerLevel7;
    private javax.swing.JButton powerLevel8;
    private javax.swing.JButton refuelUnit;
    private javax.swing.JButton reloadUnit;
    private javax.swing.JButton repairUnit;
    private javax.swing.JPanel unitInfoPanel;
    private javax.swing.JPanel unitInfoPanel2;
    private javax.swing.JTextArea unitLog;
    private javax.swing.JButton unitMove;
    private javax.swing.JLabel unitNameText;
    // End of variables declaration
}
