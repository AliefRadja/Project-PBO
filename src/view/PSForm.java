package view;

import data.DataStore;
import model.PlayStation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PSForm extends JFrame {

    DefaultTableModel model;
    JTable table;
    JTextField txtKode, txtTipe, txtHarga;

    public PSForm() {
        setTitle("Data PlayStation");
        setSize(500,350);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new String[]{"Kode","Tipe","Harga"},0);
        table = new JTable(model);

        txtKode = new JTextField();
        txtTipe = new JTextField();
        txtHarga = new JTextField();

        JButton btnTambah = new JButton("Tambah");

        btnTambah.addActionListener(e -> {
            PlayStation ps = new PlayStation(
                    txtKode.getText(),
                    txtTipe.getText(),
                    Integer.parseInt(txtHarga.getText())
            );
            DataStore.listPS.add(ps);
            model.addRow(new Object[]{ps.getKode(), ps.getTipe(), ps.getHarga()});
        });

        JPanel input = new JPanel(new GridLayout(4,2,10,10));
        input.add(new JLabel("Kode PS")); input.add(txtKode);
        input.add(new JLabel("Tipe")); input.add(txtTipe);
        input.add(new JLabel("Harga/Jam")); input.add(txtHarga);
        input.add(new JLabel("")); input.add(btnTambah);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(input, BorderLayout.SOUTH);
        setVisible(true);
    }
}
