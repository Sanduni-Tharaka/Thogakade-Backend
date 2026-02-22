package edu.icet.repository.impl;

import edu.icet.model.Customer;
import edu.icet.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CustomerRepositoryImpl implements CustomerRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public boolean addCustomer(Customer customer) {
        String sql = """
                INSERT INTO customer
                (CustID, CustTitle, CustName, DOB, salary, CustAddress, City, Province, PostalCode)
                VALUES (?,?,?,?,?,?,?,?,?)
                """;

        return jdbcTemplate.update(
                sql,
                customer.getId(),
                customer.getTitle(),
                customer.getName(),
                customer.getDob(),
                customer.getSalary(),
                customer.getAddress(),
                customer.getCity(),
                customer.getProvince(),
                customer.getPostalCode()
        ) > 0;
    }

    @Override
    public List<Customer> getAll() {
        String sql = """
                SELECT CustID, CustTitle, CustName, DOB, salary, CustAddress, City, Province, PostalCode
                FROM customer
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Customer c = new Customer();
            c.setId(rs.getString("CustID"));
            c.setTitle(rs.getString("CustTitle"));
            c.setName(rs.getString("CustName"));
            c.setDob(rs.getDate("DOB"));
            c.setSalary(rs.getDouble("salary"));
            c.setAddress(rs.getString("CustAddress"));
            c.setCity(rs.getString("City"));
            c.setProvince(rs.getString("Province"));
            c.setPostalCode(rs.getString("PostalCode"));
            return c;
        });
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        String sql = """
                UPDATE customer
                SET CustTitle = ?,
                    CustName = ?,
                    DOB = ?,
                    salary = ?,
                    CustAddress = ?,
                    City = ?,
                    Province = ?,
                    PostalCode = ?
                WHERE CustID = ?
                """;

        return jdbcTemplate.update(
                sql,
                customer.getTitle(),
                customer.getName(),
                customer.getDob(),
                customer.getSalary(),
                customer.getAddress(),
                customer.getCity(),
                customer.getProvince(),
                customer.getPostalCode(),
                customer.getId()
        ) > 0;
    }

    @Override
    public boolean deleteCustomer(String id) {
        String sql = "DELETE FROM customer WHERE CustID = ?";
        return jdbcTemplate.update(sql, id) > 0;
    }

    @Override
    public boolean existsById(String id) {
        String sql = "SELECT COUNT(*) FROM customer WHERE CustID = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
        return count != null && count > 0;
    }
}