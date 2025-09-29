package murach.sql;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionPool {
    private static DataSource dataSource;

    private static DataSource getDataSource() throws NamingException {
        if (dataSource == null) {
            InitialContext ic = new InitialContext();
            // khớp với web.xml (res-ref-name) và context.xml (name)
            dataSource = (DataSource) ic.lookup("java:comp/env/jdbc/postgres");
        }
        return dataSource;
    }

    public static Connection getConnection() throws SQLException {
        try {
            return getDataSource().getConnection();
        } catch (NamingException e) {
            throw new SQLException("Cannot lookup DataSource jdbc/postgres", e);
        }
    }
}
