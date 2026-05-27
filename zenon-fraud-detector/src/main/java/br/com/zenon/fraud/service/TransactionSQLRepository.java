package br.com.zenon.fraud.service;

import br.com.zenon.fraud.domain.Customer;
import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.domain.TypeEnum;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class TransactionSQLRepository implements TransactionRepository {

    public void save(Transaction transaction){

        String sqlInsert = """
                INSERT INTO zenon_frauds.transactions
                       (step, `type`, amount, name_origin, old_balance_origin, new_balance_origin, name_recipient, old_balance_recipient, new_balance_recipient, is_fraud, is_flagged_fraud)
                       VALUES(?,?,?,?,?,?,?,?,?,?,?);
                """;
        try (Connection conn = ConnectionFactory.getConnection()){

            PreparedStatement ps = conn.prepareStatement(sqlInsert);

            ps.setLong(1, transaction.step());
            ps.setString(2, transaction.type().name());
            ps.setBigDecimal(3, transaction.amount());
            ps.setString(4, transaction.origem().name());
            ps.setBigDecimal(5, transaction.origem().oldBalance());
            ps.setBigDecimal(6, transaction.origem().newBalance());
            ps.setString(7, transaction.destino().name());
            ps.setBigDecimal(8, transaction.destino().oldBalance());
            ps.setBigDecimal(9, transaction.destino().newBalance());
            ps.setInt(10, transaction.isFraud() ? 1 : 0);
            ps.setInt(11, transaction.isFlaggedFraud() ? 1 : 0);

            ps.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar transação: " + transaction, e);
        }
    }

    @Override
    public Optional<Transaction> findByOrigemName(String nome) {

        String sql = """
                SELECT id, step, `type`, amount, name_origin, old_balance_origin, new_balance_origin, name_recipient, old_balance_recipient, new_balance_recipient, is_fraud, is_flagged_fraud
                FROM zenon_frauds.transactions
                WHERE name_origin = ?
                LIMIT 1
                """;


        try (Connection conn = ConnectionFactory.getConnection()){

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nome);

            try (ResultSet rs = ps.executeQuery()){

                if (rs.next()){
                    IO.println(rs.getString("name_origin"));

                    Transaction transaction = mapResultSetToTransaction(rs);
                    return Optional.of(transaction);
                }else{
                    IO.println("Transação não encontrada para " + nome );
                    return Optional.empty();
                }

            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar transação da origem: " + nome, e);
        }

    }

    private Transaction mapResultSetToTransaction(ResultSet rs) {

        try {
            long step = rs.getLong("step");
            TypeEnum type = TypeEnum.valueOf(rs.getString("type"));
            String nameOrigin = rs.getString("name_origin");
            String nameRecipient = rs.getString("name_recipient");
            BigDecimal amount = rs.getBigDecimal("amount");

            BigDecimal oldBalanceOrigin = rs.getBigDecimal("old_balance_origin");
            BigDecimal new_balance_origin = rs.getBigDecimal("new_balance_origin");
            BigDecimal old_balance_recipient = rs.getBigDecimal("old_balance_recipient");
            BigDecimal new_balance_recipient = rs.getBigDecimal("new_balance_recipient");

            Customer CustomerOrigem = new Customer(nameOrigin, oldBalanceOrigin, new_balance_origin);
            Customer CustomerDestino = new Customer(nameRecipient, old_balance_recipient, new_balance_recipient);

            boolean isFraud = 1 == rs.getInt("is_fraud");
            boolean isFlaggedFraud = 1 == rs.getInt("is_flagged_fraud");

            return new Transaction(step, type, amount, CustomerOrigem, CustomerDestino, isFraud, isFlaggedFraud);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
