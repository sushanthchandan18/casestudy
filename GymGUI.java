package caseStudy;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.*;

public class GymGUI {

    static gym gym = new gym();

    public static void main(String[] args) {

        UIManager.put("Panel.background", new Color(245,245,247));

        JFrame frame = new JFrame("Gym Management System");

        frame.setSize(520,480);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());

        root.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        // Title
        JLabel title = new JLabel("Gym Management System");

        title.setFont(new Font("SansSerif",Font.BOLD,17));

        title.setBorder(BorderFactory.createEmptyBorder(0,0,14,0));

        // Form panel
        JPanel formCard = new JPanel(new GridBagLayout());

        formCard.setBackground(Color.WHITE);

        formCard.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220,220,225),1,true),
            BorderFactory.createEmptyBorder(14,16,14,16)
        ));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(4,6,4,6);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont = new Font("SansSerif",Font.PLAIN,11);

        Color labelColor = new Color(120,120,130);

        // Section label
        JLabel section = new JLabel("MEMBER DETAILS");

        section.setFont(new Font("SansSerif",Font.BOLD,10));

        section.setForeground(labelColor);

        gbc.gridx = 0;

        gbc.gridy = 0;

        gbc.gridwidth = 6;

        formCard.add(section,gbc);

        gbc.gridwidth = 2;

        // Labels
        addLabel(formCard,"Member ID",labelFont,labelColor,0,1,gbc);

        addLabel(formCard,"Full Name",labelFont,labelColor,2,1,gbc);

        addLabel(formCard,"Age",labelFont,labelColor,4,1,gbc);

        // Fields
        JTextField idField = styledField(8);

        JTextField nameField = styledField(12);

        JTextField ageField = styledField(4);

        addField(formCard,idField,0,2,gbc);

        addField(formCard,nameField,2,2,gbc);

        addField(formCard,ageField,4,2,gbc);

        // Goal
        addLabel(formCard,"Goal",labelFont,labelColor,0,3,gbc);

        String[] goals = {"Bulk","Cut","Weight loss"};

        JComboBox<String> goalBox = new JComboBox<>(goals);

        goalBox.setFont(new Font("SansSerif",Font.PLAIN,13));

        gbc.gridx = 0;

        gbc.gridy = 4;

        gbc.gridwidth = 2;

        formCard.add(goalBox,gbc);

        // Trainer
        JCheckBox trainerBox = new JCheckBox("Include trainer");

        trainerBox.setBackground(Color.WHITE);

        trainerBox.setFont(new Font("SansSerif",Font.PLAIN,13));

        gbc.gridx = 2;

        gbc.gridy = 4;

        gbc.gridwidth = 4;

        formCard.add(trainerBox,gbc);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(1,4,8,0));

        btnPanel.setOpaque(false);

        btnPanel.setBorder(BorderFactory.createEmptyBorder(10,0,10,0));

        JButton addBtn = primaryBtn("Add member");

        JButton planBtn = outlineBtn("Assign plan");

        JButton viewBtn = outlineBtn("View members");

        JButton refreshBtn = outlineBtn("Refresh");

        btnPanel.add(addBtn);

        btnPanel.add(planBtn);

        btnPanel.add(viewBtn);

        btnPanel.add(refreshBtn);

        // Output
        JPanel outputCard = new JPanel(new BorderLayout());

        outputCard.setBackground(Color.WHITE);

        outputCard.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220,220,225),1,true),
            BorderFactory.createEmptyBorder(12,14,12,14)
        ));

        JLabel outLabel = new JLabel("OUTPUT");

        outLabel.setFont(new Font("SansSerif",Font.BOLD,10));

        outLabel.setForeground(labelColor);

        JTextArea output = new JTextArea(8,35);

        output.setEditable(false);

        output.setFont(new Font("Monospaced",Font.PLAIN,13));

        output.setBackground(new Color(248,248,250));

        output.setBorder(BorderFactory.createEmptyBorder(6,8,6,8));

        outputCard.add(outLabel,BorderLayout.NORTH);

        outputCard.add(new JScrollPane(output),BorderLayout.CENTER);

        // Layout
        JPanel center = new JPanel();

        center.setLayout(new BoxLayout(center,BoxLayout.Y_AXIS));

        center.setOpaque(false);

        center.add(formCard);

        center.add(btnPanel);

        center.add(outputCard);

        root.add(title,BorderLayout.NORTH);

        root.add(center,BorderLayout.CENTER);

        frame.setContentPane(root);

        // Enter navigation
        bindEnter(idField,nameField);

        bindEnter(nameField,ageField);

        bindEnter(ageField,goalBox);

        // Add member
        addBtn.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText().trim());

                String name = nameField.getText().trim();

                int age = Integer.parseInt(ageField.getText().trim());

                String goal = ((String)goalBox.getSelectedItem()).toLowerCase();

                boolean useTrainer = trainerBox.isSelected();

                member m = new member(id,name,age);

                gym.addMember(m);

                // Save in desktop file
                FileWriter fw = new FileWriter(
                    System.getProperty("user.home") + "\\Desktop\\members.txt",
                    true
                );

                fw.write(
                    "ID: " + id +
                    " | Name: " + name +
                    " | Age: " + age +
                    " | Goal: " + goal +
                    " | Trainer: " + useTrainer +
                    "\n"
                );

                fw.close();

                output.setText("✅ Member Added & Saved");

                idField.setText("");

                nameField.setText("");

                ageField.setText("");

                goalBox.setSelectedIndex(0);

                trainerBox.setSelected(false);

                idField.requestFocusInWindow();
            }

            catch(Exception ex) {

                output.setText("❌ Invalid Input");
            }
        });

        // Assign plan
        planBtn.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText().trim());

                String goal = ((String)goalBox.getSelectedItem()).toLowerCase();

                boolean useTrainer = trainerBox.isSelected();

                boolean found = false;

                for(member m : gym.getMembers()) {

                    if(m.memberId == id) {

                        plan p = new plan(101,goal);

                        if(useTrainer) {

                            trainer t = new trainer(1,"Arjun","Fitness");

                            t.suggestPlan(m,p);
                        }

                        else {

                            m.assignPlan(p,false);
                        }

                        output.setText("✅ Plan Assigned");

                        found = true;

                        break;
                    }
                }

                if(!found) {

                    output.setText("❌ Member Not Found");
                }
            }

            catch(Exception ex) {

                output.setText("❌ Invalid ID");
            }
        });

        // View members
        viewBtn.addActionListener(e -> {

            StringBuilder sb = new StringBuilder();

            for(member m : gym.getMembers()) {

                sb.append("ID: ").append(m.memberId)
                .append(" | ").append(m.name)
                .append(" | Age: ").append(m.age)
                .append("\n");

                int total = 0;

                if(m.plan != null) {

                    sb.append("Goal: ").append(m.plan.goal)
                    .append(" | Fee: ₹")
                    .append(m.plan.planFee)
                    .append("\n");

                    total += m.plan.planFee;
                }

                else {

                    sb.append("No plan assigned\n");
                }

                if(m.hasTrainer) {

                    sb.append("Trainer: Yes (+₹1000)\n");

                    total += 1000;
                }

                sb.append("Total: ₹").append(total).append("\n");

                sb.append("────────────────────\n");
            }

            output.setText(
                sb.length() > 0 ?
                sb.toString() :
                "No members found"
            );
        });

        // Refresh
        refreshBtn.addActionListener(e -> {

            idField.setText("");

            nameField.setText("");

            ageField.setText("");

            goalBox.setSelectedIndex(0);

            trainerBox.setSelected(false);

            output.setText("");

            idField.requestFocusInWindow();
        });

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }

    // Label
    static void addLabel(JPanel p,String text,Font f,Color c,int x,int y,GridBagConstraints g) {

        JLabel l = new JLabel(text);

        l.setFont(f);

        l.setForeground(c);

        g.gridx = x;

        g.gridy = y;

        p.add(l,g);
    }
    static void addField(JPanel p,JTextField f,int x,int y,GridBagConstraints g) {

        g.gridx = x;

        g.gridy = y;

        p.add(f,g);
    }


    static JTextField styledField(int cols) {

        JTextField f = new JTextField(cols);

        f.setFont(new Font("SansSerif",Font.PLAIN,13));

        f.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(210,210,215),1,true),
            BorderFactory.createEmptyBorder(4,8,4,8)
        ));

        return f;
    }

    // Purple button
    static JButton primaryBtn(String text) {

        JButton b = new JButton(text);

        b.setBackground(new Color(127,119,221));

        b.setForeground(Color.WHITE);

        b.setFocusPainted(false);

        return b;
    }

    static JButton outlineBtn(String text) {

        JButton b = new JButton(text);

        b.setBackground(Color.ORANGE);

        b.setBorder(new LineBorder(new Color(210,210,215),1,true));

        b.setFocusPainted(false);

        return b;
    }

    // Enter navigation
    static void bindEnter(JComponent from,JComponent to) {

        from.getInputMap().put(
            KeyStroke.getKeyStroke("ENTER"),
            "next"
        );

        from.getActionMap().put("next",new AbstractAction() {

            public void actionPerformed(java.awt.event.ActionEvent e) {

                to.requestFocusInWindow();
            }
        });
    }
}