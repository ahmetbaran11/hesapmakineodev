public class hesap_makinesi extends javax.swing.JFrame {

    public hesap_makinesi() {
        initComponents();
        jHesap.setText("0");
    }

    private double first = 0;
    private String op = "";
    private boolean startNew = true;

    private void initComponents() {

        jNum1 = new javax.swing.JButton();
        jTopla = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jToggleSign = new javax.swing.JButton();
        jNum3 = new javax.swing.JButton();
        jNum4 = new javax.swing.JButton();
        jNum2 = new javax.swing.JButton();
        jEsit = new javax.swing.JButton();
        jNum5 = new javax.swing.JButton();
        jNum6 = new javax.swing.JButton();
        jNum7 = new javax.swing.JButton();
        jCikar = new javax.swing.JButton();
        jNum8 = new javax.swing.JButton();
        jNum9 = new javax.swing.JButton();
        jNum10 = new javax.swing.JButton();
        jCarp = new javax.swing.JButton();
        jBol = new javax.swing.JButton();
        jSil = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jHesap = new javax.swing.JTextField();
        jHepsiniSil = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jNum1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jNum1.setText("0");
        jNum1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNum1ActionPerformed(evt);
            }
        });

        jTopla.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jTopla.setText("+");
        jTopla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToplaActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jButton2.setText(".");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jToggleSign.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jToggleSign.setText("+/-");
        jToggleSign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleSignActionPerformed(evt);
            }
        });

        jNum3.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jNum3.setText("2");
        jNum3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNum3ActionPerformed(evt);
            }
        });

        jNum4.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jNum4.setText("3");
        jNum4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNum4ActionPerformed(evt);
            }
        });

        jNum2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jNum2.setText("1");
        jNum2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNum2ActionPerformed(evt);
            }
        });

        jEsit.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jEsit.setText("=");
        jEsit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jEsitActionPerformed(evt);
            }
        });

        jNum5.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jNum5.setText("4");
        jNum5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNum5ActionPerformed(evt);
            }
        });

        jNum6.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jNum6.setText("5");
        jNum6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNum6ActionPerformed(evt);
            }
        });

        jNum7.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jNum7.setText("6");
        jNum7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNum7ActionPerformed(evt);
            }
        });

        jCikar.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jCikar.setText("-");
        jCikar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCikarActionPerformed(evt);
            }
        });

        jNum8.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jNum8.setText("7");
        jNum8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNum8ActionPerformed(evt);
            }
        });

        jNum9.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jNum9.setText("8");
        jNum9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNum9ActionPerformed(evt);
            }
        });

        jNum10.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jNum10.setText("9");
        jNum10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jNum10ActionPerformed(evt);
            }
        });

        jCarp.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jCarp.setText("x");
        jCarp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCarpActionPerformed(evt);
            }
        });

        jBol.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jBol.setText("/");
        jBol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBolActionPerformed(evt);
            }
        });

        jSil.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jSil.setText("DEL");
        jSil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jSilActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 0, Short.MAX_VALUE));
        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 0, Short.MAX_VALUE));

        jHesap.setEditable(false);
        jHesap.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jHesap.setHorizontalAlignment(javax.swing.JTextField.RIGHT);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jHesap));
        jPanel2Layout.setVerticalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jHesap, javax.swing.GroupLayout.PREFERRED_SIZE, 85,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)));

        jHepsiniSil.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jHepsiniSil.setText("AC");
        jHepsiniSil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jHepsiniSilActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(jNum5,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 118,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(36, 36, 36)
                                                                .addComponent(jNum6,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 118,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(jToggleSign,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 118,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(36, 36, 36)
                                                                .addComponent(jNum1,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 118,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(jNum2,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 118,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(36, 36, 36)
                                                                .addComponent(jNum3,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 118,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(jNum8,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE, 118,
                                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(36, 36, 36)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jHepsiniSil,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                118,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jNum9,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                118,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))))
                                                .addGap(36, 36, 36)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jNum10, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jNum7, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jNum4, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jSil, javax.swing.GroupLayout.PREFERRED_SIZE, 118,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(36, 36, 36)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jEsit, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jBol, javax.swing.GroupLayout.PREFERRED_SIZE, 111,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jTopla, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jCikar, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jCarp, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                111, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(36, 36, 36)));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(36, 36, 36)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jSil, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jBol, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jHepsiniSil, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(36, 36, 36)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jNum8, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jNum9, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jNum10, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jCarp, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(36, 36, 36)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jNum5, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jNum6, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jNum7, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jCikar, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(36, 36, 36)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jNum4, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jNum2, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jTopla, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jNum3, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(36, 36, 36)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jNum1, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jToggleSign, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jEsit, javax.swing.GroupLayout.PREFERRED_SIZE, 53,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(36, 36, 36)));

        pack();
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit(".");
    }

    private void jNum1ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit("0");
    }

    private void jNum2ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit("1");
    }

    private void jNum3ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit("2");
    }

    private void jNum4ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit("3");
    }

    private void jNum5ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit("4");
    }

    private void jNum6ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit("5");
    }

    private void jNum7ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit("6");
    }

    private void jNum8ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit("7");
    }

    private void jNum9ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit("8");
    }

    private void jNum10ActionPerformed(java.awt.event.ActionEvent evt) {
        appendDigit("9");
    }

    private void jToplaActionPerformed(java.awt.event.ActionEvent evt) {
        setOperator("+");
    }

    private void jCikarActionPerformed(java.awt.event.ActionEvent evt) {
        setOperator("-");
    }

    private void jCarpActionPerformed(java.awt.event.ActionEvent evt) {
        setOperator("*");
    }

    private void jBolActionPerformed(java.awt.event.ActionEvent evt) {
        setOperator("/");
    }

    private void jEsitActionPerformed(java.awt.event.ActionEvent evt) {
        calculateResult();
    }

    private void jSilActionPerformed(java.awt.event.ActionEvent evt) {
        backspace();
    }

    private void jHepsiniSilActionPerformed(java.awt.event.ActionEvent evt) {
        clearAll();
        jHesap.setText("0");
    }

    private void jToggleSignActionPerformed(java.awt.event.ActionEvent evt) {
        toggleSign();
    }

    /**
     * @param args the command line arguments
     */

    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(hesap_makinesi.class.getName()).log(java.util.logging.Level.SEVERE, null,
                    ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(hesap_makinesi.class.getName()).log(java.util.logging.Level.SEVERE, null,
                    ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(hesap_makinesi.class.getName()).log(java.util.logging.Level.SEVERE, null,
                    ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(hesap_makinesi.class.getName()).log(java.util.logging.Level.SEVERE, null,
                    ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new hesap_makinesi().setVisible(true);
            }
        });
    }

    private void appendDigit(String d) {
        if (startNew) {
            jHesap.setText(d.equals(".") ? "0." : d);
            startNew = false;
        } else {

            if (d.equals(".") && jHesap.getText().contains("."))
                return;
            jHesap.setText(jHesap.getText() + d);
        }
    }

    private void toggleSign() {
        String t = jHesap.getText();

        if (t == null || t.isEmpty() || t.equals("Error"))
            return;

        if (t.equals("0") || t.equals("0.0"))
            return;

        if (t.startsWith("-"))
            jHesap.setText(t.substring(1));
        else
            jHesap.setText("-" + t);
    }

    private void setOperator(String operator) {

        if (jHesap.getText().isEmpty() || jHesap.getText().equals("-"))
            return;

        first = Double.parseDouble(jHesap.getText());
        op = operator;
        startNew = true;
    }

    private void calculateResult() {
        if (op.isEmpty() || jHesap.getText().isEmpty() || jHesap.getText().equals("-"))
            return;

        double second = Double.parseDouble(jHesap.getText());
        double result;

        switch (op) {
            case "+":
                result = first + second;
                break;
            case "-":
                result = first - second;
                break;
            case "*":
                result = first * second;
                break;
            case "/":
                if (second == 0) {
                    jHesap.setText("Error");
                    op = "";
                    startNew = true;
                    return;
                }
                result = first / second;
                break;
            default:
                return;
        }

        if (result == (long) result)
            jHesap.setText(String.valueOf((long) result));
        else
            jHesap.setText(String.valueOf(result));

        op = "";
        startNew = true;
    }

    private void clearAll() {
        jHesap.setText("");
        first = 0;
        op = "";
        startNew = true;
    }

    private void backspace() {
        String t = jHesap.getText();
        if (t == null || t.isEmpty() || startNew)
            return;
        jHesap.setText(t.substring(0, t.length() - 1));
        if (jHesap.getText().isEmpty())
            startNew = true;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBol;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jCarp;
    private javax.swing.JButton jCikar;
    private javax.swing.JButton jEsit;
    private javax.swing.JButton jHepsiniSil;
    private javax.swing.JTextField jHesap;
    private javax.swing.JButton jNum1;
    private javax.swing.JButton jNum10;
    private javax.swing.JButton jNum2;
    private javax.swing.JButton jNum3;
    private javax.swing.JButton jNum4;
    private javax.swing.JButton jNum5;
    private javax.swing.JButton jNum6;
    private javax.swing.JButton jNum7;
    private javax.swing.JButton jNum8;
    private javax.swing.JButton jNum9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton jSil;
    private javax.swing.JButton jToggleSign;
    private javax.swing.JButton jTopla;
    // End of variables declaration//GEN-END:variables
}