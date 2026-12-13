import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KalkulatorSederhana extends JFrame implements ActionListener {
    private JTextField layar;
    private double angka1 = 0;
    private String operator = "";
    private boolean mulaiBaru = true;

    public KalkulatorSederhana() {
        //pengaturan jendela utama
        setTitle("Kalkulator Sederhana");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        //layar tampilan angka di bagian atas
        layar = new JTextField("0");
        layar.setFont(new Font("Arial", Font.BOLD, 28));
        layar.setHorizontalAlignment(JTextField.RIGHT);
        layar.setEditable(false);
        layar.setBackground(Color.WHITE);
        layar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(layar, BorderLayout.NORTH);

        //panel grid untuk tombol-tombol
        JPanel panelTombol = new JPanel();
        panelTombol.setLayout(new GridLayout(4, 4, 8, 8));
        panelTombol.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        String[] daftarTombol = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        for (String teks : daftarTombol) {
            JButton tombol = new JButton(teks);
            tombol.setFont(new Font("Arial", Font.BOLD, 18));
            tombol.addActionListener(this);
            panelTombol.add(tombol);
        }

        add(panelTombol, BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String perintah = e.getActionCommand();

        //input angka 0-9
        if (perintah.matches("[0-9]")) {
            if (mulaiBaru) {
                layar.setText(perintah);
                mulaiBaru = false;
            } else {
                layar.setText(layar.getText().equals("0") ? perintah : layar.getText() + perintah);
            }
        }
        //reset kalkulator (C)
        else if (perintah.equals("C")) {
            layar.setText("0");
            angka1 = 0;
            operator = "";
            mulaiBaru = true;
        }
        //hitung hasil (=)
        else if (perintah.equals("=")) {
            if (!operator.isEmpty() && !layar.getText().equals("Error")) {
                double angka2 = Double.parseDouble(layar.getText());
                double hasil = 0;

                switch (operator) {
                    case "+": hasil = angka1 + angka2; break;
                    case "-": hasil = angka1 - angka2; break;
                    case "*": hasil = angka1 * angka2; break;
                    case "/":
                        if (angka2 == 0) {
                            layar.setText("Error");
                            operator = "";
                            mulaiBaru = true;
                            return;
                        }
                        hasil = angka1 / angka2;
                        break;
                }

                //tampilkan tanpa .0 kalau hasilnya bilangan bulat
                if (hasil == (long) hasil) {
                    layar.setText(String.valueOf((long) hasil));
                } else {
                    layar.setText(String.valueOf(hasil));
                }

                operator = "";
                mulaiBaru = true;
            }
        }
        //simpan angka pertama dan operator (+, -, *, /)
        else {
            if (layar.getText().equals("Error")) {
                layar.setText("0");
            }
            angka1 = Double.parseDouble(layar.getText());
            operator = perintah;
            mulaiBaru = true;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new KalkulatorSederhana().setVisible(true);
        });
    }
}