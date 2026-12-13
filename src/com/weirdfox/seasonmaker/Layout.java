package com.weirdfox.seasonmaker;
import javax.swing.*;
import java.awt.*;

public class Layout extends JPanel {
        private Logic mainLogic = new Logic();
        private String path = "";
    public Layout() {

        //Layout settings
        BoxLayout bl = new BoxLayout(this, BoxLayout.Y_AXIS);

        setLayout(bl);

        //Lines
        JPanel prefixLayout = new JPanel(new FlowLayout());
        JPanel spnSeasonsLayout = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel labelLocationLayout = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel locationLayout = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel makeLayout = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        //Labels
        JLabel lblPrefix = new JLabel("Prefix:");
        JLabel lblFrom = new JLabel("From:");
        JLabel lblTo = new JLabel("To:");
        JLabel lblLocation = new JLabel("Location:");

        //Prefix field
        JTextField txtPrefix = new JTextField(30);

        //Total seasons number
        JSpinner spnFromSeasons = new JSpinner(new SpinnerNumberModel(1, 0, 4096, 1));
        spnFromSeasons.setPreferredSize(new Dimension(60, 20));
        JSpinner spnToSeasons = new JSpinner(new SpinnerNumberModel(1, 1, 4096, 1));
        spnToSeasons.setPreferredSize(new Dimension(60, 20));

        //Location field
        JFileChooser fcLocation = new JFileChooser();
        fcLocation.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        JButton btnFolderChoose = new JButton("Choose");
        JTextField txtFolderChoose = new JTextField(15);
        txtFolderChoose.setEditable(false);
        txtFolderChoose.setText("Please choose a folder...");

        //Make folders button
        JButton btnMakeFolders = new JButton("Make!");
        btnMakeFolders.setEnabled(false);

        //Adding in layouts
        prefixLayout.add(lblPrefix);
        prefixLayout.add(txtPrefix);

        spnSeasonsLayout.add(lblFrom);
        spnSeasonsLayout.add(spnFromSeasons);
        spnSeasonsLayout.add(lblTo);
        spnSeasonsLayout.add(spnToSeasons);

        labelLocationLayout.add(lblLocation);

        locationLayout.add(btnFolderChoose);
        locationLayout.add(txtFolderChoose);

        makeLayout.add(btnMakeFolders);

        //Adding elements
        add(prefixLayout);
        add(spnSeasonsLayout);
        add(labelLocationLayout);
        add(locationLayout);
        add(makeLayout);

        //Adding actions to buttons
        btnFolderChoose.addActionListener(e -> {
            path = mainLogic.chooseFolder(fcLocation, this, btnMakeFolders, txtFolderChoose);
        });
        btnMakeFolders.addActionListener(e-> {
            mainLogic.createFolders(path, txtPrefix, spnFromSeasons, spnToSeasons, this);
        });
    }

}
