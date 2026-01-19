package view;

import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Menu Utama");
        setSize(400,200);
        setLocationRelativeTo(null);

        JButton ps = new JButton("Data PS");
        JButton pelanggan = new JButton("Pelanggan");
        JButton transaksi = new JButton("Transaksi");

        ps.addActionListener(e -> new PSForm());
        pelanggan.addActionListener(e -> new PelangganForm());
        transaksi.addActionListener(e -> new TransaksiForm());

        setLayout(new GridLayout(1,3,10,10));
        add(ps); add(pelanggan); add(transaksi);
        setVisible(true);
    }
}
