package edu.janiru;


import edu.janiru.DefenceSystem;
import java.awt.Color;
import java.awt.Insets;
import javax.swing.*;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;


public class MainControllerFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainControllerFrame.class.getName());

    private Timer EMtimer;
    private Timer Rtimer;
    private int wasCleared = 0;

    public MainControllerFrame() {

        initComponents();
        editableAccess();
        inCodeMods();
        sliderValues();
    }

    public final void inCodeMods() {
        //Borders
        jPanel2.setBorder(new EmptyBorder(10, 10, 10, 10));

        //Slider
        powerSlider.setMajorTickSpacing(25);
        powerSlider.setPaintTicks(true);
        powerSlider.setPaintLabels(true);
        powerSlider.setSnapToTicks(true);
        //Margines
        JScrollPane[] modAccess = new JScrollPane[4];
        modAccess[0] = mainChatScrollPane;
        modAccess[1] = tankLogScrollPane;
        modAccess[2] = helicopterScrollPane;
        modAccess[3] = submarineScrollPane;
        for (JScrollPane modAcces : modAccess) {
            modAcces.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            modAcces.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        }
        mainChat.setMargin(new Insets(10, 10, 10, 10));
        tankLog.setMargin(new Insets(10, 10, 10, 10));
        submarineLog.setMargin(new Insets(10, 10, 10, 10));
        helicopterLog.setMargin(new Insets(10, 10, 10, 10));
        inputChatText.setMargin(new Insets(1, 1, 1, 5));

        tankInfoPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        tankInfoPanel.setBorder(new MatteBorder(1, 1, 1, 1, Color.black));
        submarineInfoPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        submarineInfoPanel.setBorder(new MatteBorder(1, 1, 1, 1, Color.black));
        helicopterPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        helicopterPanel.setBorder(new MatteBorder(1, 1, 1, 1, Color.black));

        tankInfoPanel.setBackground(new Color(200, 200, 200));
        submarineInfoPanel.setBackground(new Color(200, 200, 200));
        helicopterPanel.setBackground(new Color(200, 200, 200));

        tankReinforcements.setEnabled(false);
        submarineReinforcements.setEnabled(false);
        helicopterReinforcements.setEnabled(false);

    }

    public final void editableAccess() {
        JTextArea[] modAccess = new JTextArea[4];
        modAccess[0] = tankLog;
        modAccess[1] = submarineLog;
        modAccess[2] = helicopterLog;
        modAccess[3] = mainChat;
        for (JTextArea modAcces : modAccess) {
            modAcces.setEditable(false);
            modAcces.setEnabled(true);
            modAcces.setFocusable(false);
            modAcces.setRequestFocusEnabled(false);
            modAcces.setCaretColor(tankLog.getBackground());
        }

    }

    public void updateChat(String user) {
        String chatText = inputChatText.getText();
        String sendText = DefenceSystem.mainComs.reciveChat() + user + " : " + chatText + "\n";
        mainChat.setText(sendText);
        inputChatText.setText("");
        DefenceSystem.controlRoom.setChat(sendText);
    }

    public void updateChat(String user, String sytemText) {
        String sendText = DefenceSystem.mainComs.reciveChat() + user + " : " + sytemText + "\n";
        mainChat.setText(sendText);
        inputChatText.setText("");
        DefenceSystem.controlRoom.setChat(sendText);
    }

    public void reciveChat() {
        mainChat.setText(DefenceSystem.mainComs.reciveChat());
    }

    public void areaClearedStatus() {

        if (areaClearedCheckBox.isSelected()) {
            DefenceSystem.controlRoom.setAreaClearedStatus(1);
            updateChat("Control Room", "Area Cleared");
            powerSlider.setValue(0);
            wasCleared = 1;
            DefenceSystem.controlRoom.setsliderValues(powerSlider.getValue());
            battleStatus.setText("Area Cleared");
        } else if (wasCleared == 1) {
            DefenceSystem.controlRoom.setAreaClearedStatus(-1);
            updateChat("Control Room", "Cleare To Engage");
            powerSlider.setValue(0);
            wasCleared = 0;
            DefenceSystem.controlRoom.setsliderValues(powerSlider.getValue());
            battleStatus.setText("Attacking");
        } else {
            DefenceSystem.controlRoom.setAreaClearedStatus(-1);
            battleStatus.setText("Attacking");
        }
    }

    public final void sliderValues() {
        powerSlider.addChangeListener(e -> {
            DefenceSystem.controlRoom.setsliderValues(powerSlider.getValue());
            if (!powerSlider.getValueIsAdjusting()) {
                sendSliderSystemInfo(powerSlider.getValue());
            }

        });

    }

    public void sendSliderSystemInfo(int sliderValue) {
        switch (sliderValue) {
            case 0:
                updateChat("Control Room", "Granted Power : 0%");
                break;
            case 25:
                updateChat("Control Room", "Granted Power : 25%");
                break;
            case 50:
                updateChat("Control Room", "Granted Power : 50%");
                break;
            case 75:
                updateChat("Control Room", "Granted Power : 75%");
                break;
            case 100:
                updateChat("Control Room", "Granted Power : 100%");
                break;
            default:
                break;
        }
    }

    public void unitsInfoUpdate() {
        //Tank
        tankHealthBar.setValue(DefenceSystem.mainComs.getTankHelth());
        tankHealthText.setText(DefenceSystem.mainComs.getTankHelth() + "%");
        tankFuelBar.setValue(DefenceSystem.mainComs.getTankFuel());
        tankFuelText.setText("" + DefenceSystem.mainComs.getTankFuel());
        tankAmmoBar.setValue(DefenceSystem.mainComs.getTankAmmo());
        tankAmmoText.setText("" + DefenceSystem.mainComs.getTankAmmo());
        //Submarine
        submarineHealthBar.setValue(DefenceSystem.mainComs.getSubmarineHelth());
        submarineHealthText.setText(DefenceSystem.mainComs.getSubmarineHelth() + "%");
        submarineFuelBar.setValue(DefenceSystem.mainComs.getSubmarineFuel());
        submarineFuelText.setText("" + DefenceSystem.mainComs.getSubmarineFuel());
        submarineAmmoBar.setValue(DefenceSystem.mainComs.getSubmarineAmmo());
        submarineAmmoText.setText("" + DefenceSystem.mainComs.getSubmarineAmmo());
        //Helicopter
        helicopterHealthBar.setValue(DefenceSystem.mainComs.getHelicopterHelth());
        helicopterHealthText.setText(DefenceSystem.mainComs.getHelicopterHelth() + "%");
        helicopterFuelBar.setValue(DefenceSystem.mainComs.getHelicopterFuel());
        helicopterFuelText.setText("" + DefenceSystem.mainComs.getHelicopterFuel());
        helicopterAmmoBar.setValue(DefenceSystem.mainComs.getHelicopterAmmo());
        helicopterAmmoText.setText("" + DefenceSystem.mainComs.getHelicopterAmmo());
        //Logs
        tankLog.setText(DefenceSystem.mainComs.reciveTankLog());
        submarineLog.setText(DefenceSystem.mainComs.reciveSubmarineLog());
        helicopterLog.setText(DefenceSystem.mainComs.reciveHelicopterLog());

        if (DefenceSystem.mainComs.getTankHelth() == 0) {
            tankReinforcements.setEnabled(true);
        }

        if (DefenceSystem.mainComs.getSubmarineHelth() == 0) {
            submarineReinforcements.setEnabled(true);
        }
        if (DefenceSystem.mainComs.getHelicopterHelth() == 0) {
            helicopterReinforcements.setEnabled(true);
        }
    }

    public void EStatus(String messege, int emergencyLevel, int unitCode) {
        int emergencyType = 0;
        JPanel[] panelUpdate = {tankEPanel, tankEPanel, submarinEPanel, helicopterEPanel};
        JLabel[] textUpdate = {tankEText, tankEText, submarineEText, helicopterEText};

        textUpdate[unitCode].setText(messege);


        switch (emergencyLevel) {
            case 1:
                emergencyType = 500;
                break;
            case 2:
                emergencyType = 1000;
                break;
            case 3:
                emergencyType = 1500;
                break;
            case 4:
                emergencyType = 2000;
                break;
            default:

        }
        int[] colorN = {0};
        int[] previousHelth = {101};
        EMtimer = new Timer(emergencyType, null);
        EMtimer.addActionListener(e -> {
            int healthHere = 0;
            switch (unitCode) {
                case 1:
                    healthHere = DefenceSystem.mainComs.getTankHelth();
                    break;
                case 2:
                    healthHere = DefenceSystem.mainComs.getSubmarineHelth();
                    break;
                case 3:
                    healthHere = DefenceSystem.mainComs.getHelicopterHelth();
                    break;
                default:
                    break;
            }

            boolean check = previousHelth[0] < healthHere;
            colorN[0]++;

            if (check) {
                panelUpdate[unitCode].setBackground(Color.GREEN);
                textUpdate[unitCode].setText("Unit Healing");
            } else if (!check) {
                if ((colorN[0] % 2) == 1) {
                    panelUpdate[unitCode].setBackground(Color.RED);
                } else {
                    panelUpdate[unitCode].setBackground(Color.GREEN);
                }

            }
            previousHelth[0] = healthHere;

            if (healthHere == 0) {
                panelUpdate[unitCode].setBackground(Color.RED);
                textUpdate[unitCode].setText("Unit destroyed");
                ((Timer) e.getSource()).stop();
            } else if (healthHere == 100) {
                panelUpdate[unitCode].setBackground(Color.WHITE);
                textUpdate[unitCode].setText("Unit : Stable");
                ((Timer) e.getSource()).stop();
            }
        });
        EMtimer.start();
    }

    public void tankEStatusStop() {
        EMtimer.stop();
        tankEPanel.setBackground(Color.WHITE);
    }

    public void sendReinforcements(int unitCode) {
        JPanel[] panelUpdate = {tankEPanel, tankEPanel, submarinEPanel, helicopterEPanel};
        JLabel[] textUpdate = {tankEText, tankEText, submarineEText, helicopterEText};
        JButton[] buttonDisable = {tankReinforcements,tankReinforcements,submarineReinforcements,helicopterReinforcements};
        buttonDisable[unitCode].setEnabled(false);
        panelUpdate[unitCode].setBackground(Color.WHITE);

        int[] unitStat = {0};
        Rtimer = new Timer(1000, null);
        Rtimer.addActionListener(e -> {
            unitStat[0]++;
            int m = (100-unitStat[0])/60;
            int s = (100-unitStat[0])%60;
            textUpdate[unitCode].setText(String.format("%02d : %02d", m, s));
            switch (unitCode) {
                case 1:
                    DefenceSystem.mainComs.setTankHealth(unitStat[0]);
                    DefenceSystem.mainComs.setTankFuel(unitStat[0]);
                    DefenceSystem.mainComs.setTankAmmo(unitStat[0]);
                    break;
                case 2:
                    DefenceSystem.mainComs.setSubmarineHealth(unitStat[0]);
                    DefenceSystem.mainComs.setSubmarineAmmo(unitStat[0]);
                    DefenceSystem.mainComs.setSubmarineFuel(unitStat[0]);
                    break;
                case 3:
                    DefenceSystem.mainComs.setHelicopterHealth(unitStat[0]);
                    DefenceSystem.mainComs.setHelicopterAmmo(unitStat[0]);
                    DefenceSystem.mainComs.setHelicopterFuel(unitStat[0]);

                    break;
                default:
            }
            unitsInfoUpdate();

            if (unitStat[0] == 100) {
                panelUpdate[unitCode].setBackground(Color.WHITE);
                textUpdate[unitCode].setText("Unit : Stable");
                DefenceSystem.controlRoom.updateLog("System : Unit Back Online");
                DefenceSystem.controlRoom.enableFunctions();
                ((Timer) e.getSource()).stop();
            }
        });
        Rtimer.start();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        inputChatText = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        mainChatScrollPane = new javax.swing.JScrollPane();
        mainChat = new javax.swing.JTextArea();
        jPanel4 = new javax.swing.JPanel();
        battleStatus = new javax.swing.JLabel();
        areaClearedCheckBox = new javax.swing.JCheckBox();
        jButton10 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        tankInfoPanel = new javax.swing.JPanel();
        tankHealthBar = new javax.swing.JProgressBar();
        tankFuelBar = new javax.swing.JProgressBar();
        tankAmmoBar = new javax.swing.JProgressBar();
        javax.swing.JLabel jLabel1 = new javax.swing.JLabel();
        javax.swing.JLabel jLabel2 = new javax.swing.JLabel();
        tankHealthText = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        tankFuelText = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        tankAmmoText = new javax.swing.JLabel();
        tankReinforcements = new javax.swing.JButton();
        tankLogScrollPane = new javax.swing.JScrollPane();
        tankLog = new javax.swing.JTextArea();
        tankEPanel = new javax.swing.JPanel();
        tankEText = new javax.swing.JLabel();
        submarineInfoPanel = new javax.swing.JPanel();
        submarineHealthBar = new javax.swing.JProgressBar();
        submarineFuelBar = new javax.swing.JProgressBar();
        submarineAmmoBar = new javax.swing.JProgressBar();
        javax.swing.JLabel jLabel39 = new javax.swing.JLabel();
        javax.swing.JLabel jLabel40 = new javax.swing.JLabel();
        submarineHealthText = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        submarineFuelText = new javax.swing.JLabel();
        jLabel65 = new javax.swing.JLabel();
        submarineAmmoText = new javax.swing.JLabel();
        submarineReinforcements = new javax.swing.JButton();
        submarineScrollPane = new javax.swing.JScrollPane();
        submarineLog = new javax.swing.JTextArea();
        submarinEPanel = new javax.swing.JPanel();
        submarineEText = new javax.swing.JLabel();
        helicopterPanel = new javax.swing.JPanel();
        helicopterHealthBar = new javax.swing.JProgressBar();
        helicopterFuelBar = new javax.swing.JProgressBar();
        helicopterAmmoBar = new javax.swing.JProgressBar();
        javax.swing.JLabel jLabel75 = new javax.swing.JLabel();
        javax.swing.JLabel jLabel76 = new javax.swing.JLabel();
        helicopterHealthText = new javax.swing.JLabel();
        jLabel78 = new javax.swing.JLabel();
        jLabel79 = new javax.swing.JLabel();
        helicopterFuelText = new javax.swing.JLabel();
        jLabel81 = new javax.swing.JLabel();
        helicopterAmmoText = new javax.swing.JLabel();
        helicopterReinforcements = new javax.swing.JButton();
        helicopterScrollPane = new javax.swing.JScrollPane();
        helicopterLog = new javax.swing.JTextArea();
        helicopterEPanel = new javax.swing.JPanel();
        helicopterEText = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        javax.swing.JLabel jLabel15 = new javax.swing.JLabel();
        powerSlider = new javax.swing.JSlider();
        jPanel8 = new javax.swing.JPanel();
        jButton12 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        jButton22 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setText("Send");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        mainChat.setColumns(20);
        mainChat.setRows(5);
        mainChatScrollPane.setViewportView(mainChat);

        battleStatus.setText("On Attacking");

        areaClearedCheckBox.setText("Area Cleared");
        areaClearedCheckBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                areaClearedCheckBoxActionPerformed(evt);
            }
        });

        jButton10.setText("Confirm");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
                jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(battleStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(areaClearedCheckBox)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jButton10)
                                                .addGap(25, 25, 25))))
        );
        jPanel4Layout.setVerticalGroup(
                jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addContainerGap(22, Short.MAX_VALUE)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(areaClearedCheckBox)
                                        .addComponent(jButton10))
                                .addGap(18, 18, 18)
                                .addComponent(battleStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
                jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel6Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                .addComponent(inputChatText)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                                                .addGap(0, 0, Short.MAX_VALUE)
                                                .addComponent(mainChatScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
                jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(mainChatScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        jPanel3.setPreferredSize(new java.awt.Dimension(840, 252));

        tankInfoPanel.setMaximumSize(new java.awt.Dimension(280, 32767));
        tankInfoPanel.setMinimumSize(new java.awt.Dimension(280, 100));
        tankInfoPanel.setPreferredSize(new java.awt.Dimension(280, 252));

        tankHealthBar.setPreferredSize(new java.awt.Dimension(250, 4));

        tankFuelBar.setPreferredSize(new java.awt.Dimension(250, 4));

        tankAmmoBar.setToolTipText("");
        tankAmmoBar.setPreferredSize(new java.awt.Dimension(250, 4));

        jLabel1.setText("Satus : Active");
        jLabel1.setToolTipText("");

        jLabel2.setText("Tank");
        jLabel2.setToolTipText("");

        tankHealthText.setText("4:30");

        jLabel4.setText("Health");

        jLabel5.setText("Fuel");

        tankFuelText.setText("4:30");

        jLabel7.setText("Ammo");

        tankAmmoText.setText("4:30");

        tankReinforcements.setText("Send Reinforcements");
        tankReinforcements.setMaximumSize(new java.awt.Dimension(250, 27));
        tankReinforcements.setMinimumSize(new java.awt.Dimension(250, 27));
        tankReinforcements.setPreferredSize(new java.awt.Dimension(250, 27));
        tankReinforcements.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tankReinforcementsActionPerformed(evt);
            }
        });

        tankLogScrollPane.setToolTipText("");
        tankLogScrollPane.setMaximumSize(new java.awt.Dimension(232, 84));
        tankLogScrollPane.setMinimumSize(new java.awt.Dimension(232, 84));
        tankLogScrollPane.setPreferredSize(new java.awt.Dimension(232, 84));

        tankLog.setColumns(20);
        tankLog.setRows(5);
        tankLog.setMaximumSize(new java.awt.Dimension(232, 84));
        tankLog.setMinimumSize(new java.awt.Dimension(232, 84));
        tankLogScrollPane.setViewportView(tankLog);

        tankEText.setText("Unit : Stable");

        javax.swing.GroupLayout tankEPanelLayout = new javax.swing.GroupLayout(tankEPanel);
        tankEPanel.setLayout(tankEPanelLayout);
        tankEPanelLayout.setHorizontalGroup(
                tankEPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(tankEPanelLayout.createSequentialGroup()
                                .addGap(103, 103, 103)
                                .addComponent(tankEText)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tankEPanelLayout.setVerticalGroup(
                tankEPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tankEPanelLayout.createSequentialGroup()
                                .addContainerGap(23, Short.MAX_VALUE)
                                .addComponent(tankEText)
                                .addGap(19, 19, 19))
        );

        javax.swing.GroupLayout tankInfoPanelLayout = new javax.swing.GroupLayout(tankInfoPanel);
        tankInfoPanel.setLayout(tankInfoPanelLayout);
        tankInfoPanelLayout.setHorizontalGroup(
                tankInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tankInfoPanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(tankInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(tankInfoPanelLayout.createSequentialGroup()
                                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(tankHealthText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(tankInfoPanelLayout.createSequentialGroup()
                                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(tankFuelText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, tankInfoPanelLayout.createSequentialGroup()
                                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(tankAmmoText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, tankInfoPanelLayout.createSequentialGroup()
                                                .addGroup(tankInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                        .addComponent(tankHealthBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(tankFuelBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(tankAmmoBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(tankReinforcements, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(tankLogScrollPane, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(tankEPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                .addGap(0, 18, Short.MAX_VALUE)))
                                .addContainerGap())
        );
        tankInfoPanelLayout.setVerticalGroup(
                tankInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(tankInfoPanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addGroup(tankInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(tankHealthText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(tankHealthBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addGroup(tankInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(tankFuelText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(tankFuelBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(tankInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(tankAmmoText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(tankAmmoBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tankEPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addComponent(tankReinforcements, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(tankLogScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE))
        );

        submarineInfoPanel.setMaximumSize(new java.awt.Dimension(280, 32767));
        submarineInfoPanel.setMinimumSize(new java.awt.Dimension(280, 100));
        submarineInfoPanel.setPreferredSize(new java.awt.Dimension(280, 252));

        submarineHealthBar.setPreferredSize(new java.awt.Dimension(250, 4));

        submarineFuelBar.setPreferredSize(new java.awt.Dimension(250, 4));

        submarineAmmoBar.setToolTipText("");
        submarineAmmoBar.setPreferredSize(new java.awt.Dimension(250, 4));

        jLabel39.setText("Satus : Active");
        jLabel39.setToolTipText("");

        jLabel40.setText("Submarine");
        jLabel40.setToolTipText("");

        submarineHealthText.setText("4:30");

        jLabel62.setText("Health");

        jLabel63.setText("Fuel");

        submarineFuelText.setText("4:30");

        jLabel65.setText("Ammo");

        submarineAmmoText.setText("4:30");

        submarineReinforcements.setText("Send Reinforcements");
        submarineReinforcements.setMaximumSize(new java.awt.Dimension(250, 27));
        submarineReinforcements.setMinimumSize(new java.awt.Dimension(250, 27));
        submarineReinforcements.setPreferredSize(new java.awt.Dimension(250, 27));
        submarineReinforcements.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                submarineReinforcementsActionPerformed(evt);
            }
        });

        submarineScrollPane.setToolTipText("");

        submarineLog.setColumns(20);
        submarineLog.setRows(5);
        submarineLog.setMaximumSize(new java.awt.Dimension(250, 125));
        submarineLog.setMinimumSize(new java.awt.Dimension(250, 125));
        submarineLog.setName(""); // NOI18N
        submarineScrollPane.setViewportView(submarineLog);

        submarineEText.setText("Unit : Stable");

        javax.swing.GroupLayout submarinEPanelLayout = new javax.swing.GroupLayout(submarinEPanel);
        submarinEPanel.setLayout(submarinEPanelLayout);
        submarinEPanelLayout.setHorizontalGroup(
                submarinEPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(submarinEPanelLayout.createSequentialGroup()
                                .addGap(103, 103, 103)
                                .addComponent(submarineEText)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        submarinEPanelLayout.setVerticalGroup(
                submarinEPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, submarinEPanelLayout.createSequentialGroup()
                                .addContainerGap(23, Short.MAX_VALUE)
                                .addComponent(submarineEText)
                                .addGap(19, 19, 19))
        );

        javax.swing.GroupLayout submarineInfoPanelLayout = new javax.swing.GroupLayout(submarineInfoPanel);
        submarineInfoPanel.setLayout(submarineInfoPanelLayout);
        submarineInfoPanelLayout.setHorizontalGroup(
                submarineInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(submarineInfoPanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(submarineInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(submarineInfoPanelLayout.createSequentialGroup()
                                                .addGroup(submarineInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(submarineInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                                .addComponent(submarineHealthBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                .addComponent(submarineFuelBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                        .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGroup(submarineInfoPanelLayout.createSequentialGroup()
                                                                .addGap(6, 6, 6)
                                                                .addGroup(submarineInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                                        .addComponent(submarineScrollPane)
                                                                        .addComponent(submarineReinforcements, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                        .addComponent(submarinEPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                        .addComponent(submarineAmmoBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                                .addGap(18, 18, 18))
                                        .addGroup(submarineInfoPanelLayout.createSequentialGroup()
                                                .addGroup(submarineInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, submarineInfoPanelLayout.createSequentialGroup()
                                                                .addComponent(jLabel62, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                .addComponent(submarineHealthText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, submarineInfoPanelLayout.createSequentialGroup()
                                                                .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                .addComponent(submarineFuelText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(submarineInfoPanelLayout.createSequentialGroup()
                                                                .addComponent(jLabel65, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                .addComponent(submarineAmmoText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                .addContainerGap())))
        );
        submarineInfoPanelLayout.setVerticalGroup(
                submarineInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(submarineInfoPanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addGroup(submarineInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(submarineHealthText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel62, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(submarineHealthBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addGroup(submarineInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(submarineFuelText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(submarineFuelBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(submarineInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(submarineAmmoText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel65, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(submarineAmmoBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(submarinEPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addComponent(submarineReinforcements, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(submarineScrollPane))
        );

        helicopterPanel.setMaximumSize(new java.awt.Dimension(280, 32767));
        helicopterPanel.setMinimumSize(new java.awt.Dimension(280, 100));
        helicopterPanel.setPreferredSize(new java.awt.Dimension(280, 252));

        helicopterHealthBar.setPreferredSize(new java.awt.Dimension(250, 4));

        helicopterFuelBar.setPreferredSize(new java.awt.Dimension(250, 4));

        helicopterAmmoBar.setToolTipText("");
        helicopterAmmoBar.setPreferredSize(new java.awt.Dimension(250, 4));

        jLabel75.setText("Satus : Active");
        jLabel75.setToolTipText("");

        jLabel76.setText("Helicopter");
        jLabel76.setToolTipText("");

        helicopterHealthText.setText("4:30");

        jLabel78.setText("Health");

        jLabel79.setText("Fuel");

        helicopterFuelText.setText("4:30");

        jLabel81.setText("Ammo");

        helicopterAmmoText.setText("4:30");

        helicopterReinforcements.setText("Send Reinforcements");
        helicopterReinforcements.setMaximumSize(new java.awt.Dimension(250, 27));
        helicopterReinforcements.setMinimumSize(new java.awt.Dimension(250, 27));
        helicopterReinforcements.setPreferredSize(new java.awt.Dimension(250, 27));
        helicopterReinforcements.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                helicopterReinforcementsActionPerformed(evt);
            }
        });

        helicopterScrollPane.setToolTipText("");

        helicopterLog.setColumns(20);
        helicopterLog.setRows(5);
        helicopterScrollPane.setViewportView(helicopterLog);

        helicopterEPanel.setPreferredSize(new java.awt.Dimension(172, 58));

        helicopterEText.setText("Unit : Stable");

        javax.swing.GroupLayout helicopterEPanelLayout = new javax.swing.GroupLayout(helicopterEPanel);
        helicopterEPanel.setLayout(helicopterEPanelLayout);
        helicopterEPanelLayout.setHorizontalGroup(
                helicopterEPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(helicopterEPanelLayout.createSequentialGroup()
                                .addGap(86, 86, 86)
                                .addComponent(helicopterEText)
                                .addContainerGap(101, Short.MAX_VALUE))
        );
        helicopterEPanelLayout.setVerticalGroup(
                helicopterEPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, helicopterEPanelLayout.createSequentialGroup()
                                .addContainerGap(23, Short.MAX_VALUE)
                                .addComponent(helicopterEText)
                                .addGap(19, 19, 19))
        );

        javax.swing.GroupLayout helicopterPanelLayout = new javax.swing.GroupLayout(helicopterPanel);
        helicopterPanel.setLayout(helicopterPanelLayout);
        helicopterPanelLayout.setHorizontalGroup(
                helicopterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(helicopterPanelLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(helicopterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, helicopterPanelLayout.createSequentialGroup()
                                                .addComponent(jLabel78, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(helicopterHealthText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, helicopterPanelLayout.createSequentialGroup()
                                                .addComponent(jLabel79, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(helicopterFuelText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(helicopterPanelLayout.createSequentialGroup()
                                                .addComponent(jLabel81, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(helicopterAmmoText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(helicopterPanelLayout.createSequentialGroup()
                                                .addGroup(helicopterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(helicopterReinforcements, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGroup(helicopterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                                .addComponent(helicopterHealthBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                .addComponent(helicopterFuelBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                        .addComponent(jLabel75, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel76, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(helicopterScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(helicopterAmmoBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(0, 11, Short.MAX_VALUE)))
                                .addContainerGap())
                        .addGroup(helicopterPanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(helicopterEPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        helicopterPanelLayout.setVerticalGroup(
                helicopterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(helicopterPanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel76, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel75, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addGroup(helicopterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(helicopterHealthText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel78, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(helicopterHealthBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addGroup(helicopterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(helicopterFuelText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel79, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(helicopterFuelBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(helicopterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(helicopterAmmoText, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel81, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(helicopterAmmoBar, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(helicopterEPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addComponent(helicopterReinforcements, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(helicopterScrollPane))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addComponent(tankInfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(submarineInfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                                .addComponent(helicopterPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(tankInfoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 532, Short.MAX_VALUE)
                        .addComponent(submarineInfoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 532, Short.MAX_VALUE)
                        .addComponent(helicopterPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 532, Short.MAX_VALUE)
        );

        jLabel15.setText("Power");
        jLabel15.setToolTipText("");

        powerSlider.setValue(0);

        jButton12.setText("Retreat");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });

        jButton11.setText("Hold Fire");

        jButton13.setText("Engage on Sight");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });

        jButton22.setText("Engage on Sight");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
                jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGap(37, 37, 37)
                                .addComponent(jButton12)
                                .addGap(121, 121, 121)
                                .addComponent(jButton11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton13)
                                .addGap(84, 84, 84)
                                .addComponent(jButton22)
                                .addGap(73, 73, 73))
        );
        jPanel8Layout.setVerticalGroup(
                jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGap(19, 19, 19)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jButton12)
                                        .addComponent(jButton11)
                                        .addComponent(jButton13)
                                        .addComponent(jButton22))
                                .addContainerGap(29, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
                jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                                .addGap(32, 32, 32)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(powerSlider, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(33, 33, 33))
        );
        jPanel5Layout.setVerticalGroup(
                jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(powerSlider, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(25, 25, 25))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 899, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 532, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void tankReinforcementsActionPerformed(java.awt.event.ActionEvent evt) {
        sendReinforcements(1);
    }

    private void areaClearedCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        updateChat("Control Room");
    }

    private void submarineReinforcementsActionPerformed(java.awt.event.ActionEvent evt) {
        sendReinforcements(2);
    }

    private void helicopterReinforcementsActionPerformed(java.awt.event.ActionEvent evt) {
        sendReinforcements(3);
    }

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {
        areaClearedStatus();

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
        java.awt.EventQueue.invokeLater(() -> new MainControllerFrame().setVisible(true));
    }

    // Variables declaration - do not modify
    private javax.swing.JCheckBox areaClearedCheckBox;
    private javax.swing.JLabel battleStatus;
    private javax.swing.JProgressBar helicopterAmmoBar;
    private javax.swing.JLabel helicopterAmmoText;
    private javax.swing.JPanel helicopterEPanel;
    private javax.swing.JLabel helicopterEText;
    private javax.swing.JProgressBar helicopterFuelBar;
    private javax.swing.JLabel helicopterFuelText;
    private javax.swing.JProgressBar helicopterHealthBar;
    private javax.swing.JLabel helicopterHealthText;
    private javax.swing.JTextArea helicopterLog;
    private javax.swing.JPanel helicopterPanel;
    private javax.swing.JButton helicopterReinforcements;
    private javax.swing.JScrollPane helicopterScrollPane;
    private javax.swing.JTextField inputChatText;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton22;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel jLabel79;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JTextArea mainChat;
    private javax.swing.JScrollPane mainChatScrollPane;
    private javax.swing.JSlider powerSlider;
    private javax.swing.JPanel submarinEPanel;
    private javax.swing.JProgressBar submarineAmmoBar;
    private javax.swing.JLabel submarineAmmoText;
    private javax.swing.JLabel submarineEText;
    private javax.swing.JProgressBar submarineFuelBar;
    private javax.swing.JLabel submarineFuelText;
    private javax.swing.JProgressBar submarineHealthBar;
    private javax.swing.JLabel submarineHealthText;
    private javax.swing.JPanel submarineInfoPanel;
    private javax.swing.JTextArea submarineLog;
    private javax.swing.JButton submarineReinforcements;
    private javax.swing.JScrollPane submarineScrollPane;
    private javax.swing.JProgressBar tankAmmoBar;
    private javax.swing.JLabel tankAmmoText;
    private javax.swing.JPanel tankEPanel;
    private javax.swing.JLabel tankEText;
    private javax.swing.JProgressBar tankFuelBar;
    private javax.swing.JLabel tankFuelText;
    private javax.swing.JProgressBar tankHealthBar;
    private javax.swing.JLabel tankHealthText;
    private javax.swing.JPanel tankInfoPanel;
    private javax.swing.JTextArea tankLog;
    private javax.swing.JScrollPane tankLogScrollPane;
    private javax.swing.JButton tankReinforcements;
    // End of variables declaration
}
