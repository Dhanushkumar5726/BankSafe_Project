package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Accounts;


public class AccountDAOImpl implements AccountDAO {

    
    private List<Accounts> accountsList = new ArrayList<Accounts>();

    public List<Accounts> getAllAccounts() throws SQLException {

        List<Accounts> accounts = new ArrayList<>();

        String sql = "SELECT * FROM Accounts";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Accounts account = new Accounts();

                account.setAccountId(rs.getInt("accountId"));
                account.setCustomerId(rs.getInt("customerId"));
                account.setBalance(rs.getDouble("balance"));

                accounts.add(account);
            }
        }

        return accounts;
    }


    public List<Accounts> getAllAccountsByCustomer(int customer_id)
            throws SQLException {

        List<Accounts> accounts = new ArrayList<>();

        String sql = "SELECT * FROM Accounts WHERE customerId = ?";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, customer_id);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Accounts account = new Accounts();

                    account.setAccountId(rs.getInt("accountId"));
                    account.setCustomerId(rs.getInt("customerId"));
                    account.setBalance(rs.getDouble("balance"));

                    accounts.add(account);
                }
            }
        }

        return accounts;
    }


    public Accounts getAccountById(int accountId)
            throws SQLException {

        String sql = "SELECT * FROM Accounts WHERE accountId = ?";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, accountId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Accounts account = new Accounts();

                    account.setAccountId(rs.getInt("accountId"));
                    account.setCustomerId(rs.getInt("customerId"));
                    account.setBalance(rs.getDouble("balance"));

                    return account;
                }
            }
        }

        return null;
    }


    public int addAccount(Accounts accounts)
            throws SQLException {

        String sql =
                "INSERT INTO Accounts (customerId, balance) VALUES (?, ?)";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = connection.prepareStatement(
                     sql,
                     Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, accounts.getCustomerId());
            stmt.setDouble(2, accounts.getBalance());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return -1;
    }


    public void updateAccount(Accounts accounts)
            throws SQLException {

        String sql =
                "UPDATE Accounts SET customerId = ?, balance = ? "
              + "WHERE accountId = ?";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, accounts.getCustomerId());
            stmt.setDouble(2, accounts.getBalance());
            stmt.setInt(3, accounts.getAccountId());

            stmt.executeUpdate();
        }
    }


    public void deleteAccount(int accountId)
            throws SQLException {

        String sql = "DELETE FROM Accounts WHERE accountId = ?";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, accountId);

            stmt.executeUpdate();
        }
    }
}
