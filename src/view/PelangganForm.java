package view;

import data.DataStore;
import model.Pelanggan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PelangganForm extends JFrame {

    DefaultTableModel model;
    JTextField txtId, txtNama;

    public PelangganForm() {
        setTitle("Data Pelanggan");
        setSize(450,300);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new String[]{"ID","Nama"},0);
        JTable table = new JTable(model);

        txtId = new JTextField();
        txtNama = new JTextField();

        JButton btnTambah = new JButton("Tambah");
        btnTambah.addActionListener(e -> {
            Pelanggan p = new Pelanggan(txtId.getText(), txtNama.getText());
            DataStore.listPelanggan.add(p);
            model.addRow(new Object[]{p.getId(), p.getNama()});
        });

        JPanel input = new JPanel(new GridLayout(3,2,10,10));
        input.add(new JLabel("ID")); input.add(txtId);
        input.add(new JLabel("Nama")); input.add(txtNama);
        input.add(new JLabel("")); input.add(btnTambah);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(input, BorderLayout.SOUTH);
        setVisible(true);
    }
}
