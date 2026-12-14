package library.management.system.Slibrary;

import java.awt.Component;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public abstract class DatabaseFrame extends JFrame {

    protected Connection con;
    protected PreparedStatement pst;
    protected ResultSet rs;

    private boolean databaseReady;

    protected DatabaseFrame() {
        try {
            String url = requiredSetting("SLIBRARY_DB_URL");
            String user = requiredSetting("SLIBRARY_DB_USER");
            String password = requiredSetting("SLIBRARY_DB_PASSWORD");

            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
            databaseReady = true;
        } catch (ClassNotFoundException ex) {
            showConnectionError("MySQL Connector/J was not found on the classpath.");
        } catch (SQLException ex) {
            showConnectionError("Could not connect to the library database: " + ex.getMessage());
        }
    }

    private String requiredSetting(String name) throws SQLException {
        String value = System.getenv(name);
        if (value == null) {
            throw new SQLException("Set the " + name + " environment variable.");
        }
        return value;
    }

    protected final boolean isDatabaseReady() {
        return databaseReady;
    }

    protected final PreparedStatement prepareStatement(String sql) throws SQLException {
        closeSqlResources();
        pst = con.prepareStatement(sql);
        return pst;
    }

    protected final void closeSqlResources() {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException ex) {
                Logger.getLogger(getClass().getName()).log(Level.WARNING, "Could not close result set", ex);
            } finally {
                rs = null;
            }
        }

        if (pst != null) {
            try {
                pst.close();
            } catch (SQLException ex) {
                Logger.getLogger(getClass().getName()).log(Level.WARNING, "Could not close statement", ex);
            } finally {
                pst = null;
            }
        }
    }

    protected final void showDatabaseError(String action, SQLException ex) {
        Logger.getLogger(getClass().getName()).log(Level.SEVERE, action, ex);
        JOptionPane.showMessageDialog(this, action + ": " + ex.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
    }

    protected final void showValidationError(String message) {
        JOptionPane.showMessageDialog(this, message, "Check Input", JOptionPane.WARNING_MESSAGE);
    }

    protected final void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    protected final String requiredText(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            showValidationError(label + " is required.");
            return null;
        }
        return value.trim();
    }

    protected final Integer positiveInt(String value, String label) {
        String trimmed = value == null ? "" : value.trim();
        if (!trimmed.matches("\\d+")) {
            showValidationError(label + " must be a positive whole number.");
            return null;
        }
        try {
            int parsed = Integer.parseInt(trimmed);
            if (parsed <= 0) {
                showValidationError(label + " must be greater than zero.");
                return null;
            }
            return parsed;
        } catch (NumberFormatException ex) {
            showValidationError(label + " is outside the supported numeric range.");
            return null;
        }
    }

    protected final int selectedModelRow(JTable table) {
        int selectedViewRow = table.getSelectedRow();
        if (selectedViewRow < 0) {
            showValidationError("Select a table row first.");
            return -1;
        }
        return table.convertRowIndexToModel(selectedViewRow);
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible && !databaseReady) {
            return;
        }
        super.setVisible(visible);
        if (!visible && isDisplayable()) {
            dispose();
        }
    }

    private void showConnectionError(String message) {
        Logger.getLogger(getClass().getName()).log(Level.SEVERE, message);
        JOptionPane.showMessageDialog((Component) null, message,
                "Database Connection Error", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public void dispose() {
        closeSqlResources();
        if (con != null) {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(getClass().getName()).log(Level.WARNING, "Could not close database connection", ex);
            } finally {
                con = null;
            }
        }
        super.dispose();
    }
}
