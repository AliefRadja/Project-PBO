package view;

import data.DataStore;
import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TransaksiForm extends JFrame {

    DefaultTableModel model;

    public TransaksiForm() {
        setTitle("Transaksi Sewa");
        setSize(600,350);
        setLocationRelativeTo(null);

        JComboBox<Pelanggan> cbPelanggan = new JComboBox<>();
        JComboBox<PlayStation> cbPS = new JComboBox<>();

        for (Pelanggan p : DataStore.listPelanggan) cbPelanggan.addItem(p);
        for (PlayStation ps : DataStore.listPS) cbPS.addItem(ps);

        JTextField txtJam = new JTextField();
        JButton btnSimpan = new JButton("Simpan");

        model = new DefaultTableModel(
                new String[]{"Pelanggan","PS","Jam","Total"},0);
        JTable table = new JTable(model);

        btnSimpan.addActionListener(e -> {
            Pelanggan p = (Pelanggan) cbPelanggan.getSelectedItem();
            PlayStation ps = (PlayStation) cbPS.getSelectedItem();
            int jam = Integer.parseInt(txtJam.getText());

            Transaksi t = new Transaksi(p, ps, jam);
            DataStore.listTransaksi.add(t);

            model.addRow(new Object[]{
                    p.getNama(), ps.getTipe(), jam, t.getTotal()
            });
        });

        JPanel input = new JPanel(new GridLayout(4,2,10,10));
        input.add(new JLabel("Pelanggan")); input.add(cbPelanggan);
        input.add(new JLabel("PlayStation")); input.add(cbPS);
        input.add(new JLabel("Jam")); input.add(txtJam);
        input.add(new JLabel("")); input.add(btnSimpan);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(input, BorderLayout.SOUTH);
        setVisible(true);
    }
}
