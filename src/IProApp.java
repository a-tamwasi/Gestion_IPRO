import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class IProApp extends JFrame {

    // Paramètres de connexion MySQL
    String url = "jdbc:mysql://localhost:3306/gestion_IPRO";
    String user = "root";
    String password = "qwerty"; // Mot de passe MySQL (vide par défaut sur XAMPP)

    // Charger le driver MySQL au démarrage
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Erreur : Driver MySQL non trouvé !");
            System.err.println("Veuillez ajouter le fichier mysql-connector-java.jar au classpath.");
            e.printStackTrace();
        }
    }

    // Éléments de l'interface
    JTextField txtNom, txtPostnom, txtTel, txtAdresse;
    JButton btnAjouter, btnActualiser;
    JTable table;
    DefaultTableModel model;

    public IProApp() {
        setTitle("SYSTÈME DE GESTION I-PRO - UPC 2026");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- PANNEAU DE SAISIE (HAUT) ---
        JPanel panelForm = new JPanel(new GridLayout(3, 4, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Enregistrement Client"));

        panelForm.add(new JLabel("Nom :"));
        txtNom = new JTextField();
        panelForm.add(txtNom);

        panelForm.add(new JLabel("Postnom :"));
        txtPostnom = new JTextField();
        panelForm.add(txtPostnom);

        panelForm.add(new JLabel("Téléphone :"));
        txtTel = new JTextField();
        panelForm.add(txtTel);

        panelForm.add(new JLabel("Adresse :"));
        txtAdresse = new JTextField();
        panelForm.add(txtAdresse);

        btnAjouter = new JButton("Enregistrer");
        btnAjouter.setBackground(Color.GREEN);
        panelForm.add(btnAjouter);

        btnActualiser = new JButton("Actualiser Liste");
        panelForm.add(btnActualiser);

        add(panelForm, BorderLayout.NORTH);

        // --- TABLEAU DES DONNÉES (CENTRE) ---
        model = new DefaultTableModel(new String[]{"ID", "Nom", "Postnom", "Téléphone", "Adresse"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- LOGIQUE DES BOUTONS ---
        btnAjouter.addActionListener(e -> enregistrerClient());
        btnActualiser.addActionListener(e -> chargerDonnees());

        // Charger les données au démarrage
        chargerDonnees();
    }

    // Fonction pour enregistrer un client dans MySQL
    private void enregistrerClient() {
        String sql = "INSERT INTO CLIENT (Nom_Cli, Postnom_Cli, Tel_Cli, Adresse_Cli) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, txtNom.getText());
            pstmt.setString(2, txtPostnom.getText());
            pstmt.setString(3, txtTel.getText());
            pstmt.setString(4, txtAdresse.getText());

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Client ajouté avec succès !");

            // Vider les champs
            txtNom.setText(""); txtPostnom.setText(""); txtTel.setText(""); txtAdresse.setText("");
            chargerDonnees(); // Rafraîchir le tableau

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur Connexion : " + ex.getMessage());
        }
    }

    // Fonction pour lire les données de MySQL et les afficher dans le tableau
    private void chargerDonnees() {
        model.setRowCount(0); // Vider le tableau actuel
        String sql = "SELECT * FROM CLIENT";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("Id_Client"),
                        rs.getString("Nom_Cli"),
                        rs.getString("Postnom_Cli"),
                        rs.getString("Tel_Cli"),
                        rs.getString("Adresse_Cli")
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur chargement : " + ex.getMessage(), 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Lancer l'application
        SwingUtilities.invokeLater(() -> {
            new IProApp().setVisible(true);
        });
    }
}

