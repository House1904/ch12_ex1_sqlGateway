package murach.sql;

import java.sql.*;

public class SQLUtil {
    public static String getHtmlTable(ResultSet results) throws SQLException {
        StringBuilder htmlTable = new StringBuilder();
        ResultSetMetaData metaData = results.getMetaData();
        int columnCount = metaData.getColumnCount();

        htmlTable.append("<table border='1' cellpadding='6' cellspacing='0'>");

        // header row
        htmlTable.append("<tr>");
        for (int i = 1; i <= columnCount; i++) {
            htmlTable.append("<th>");
            htmlTable.append(metaData.getColumnLabel(i));
            htmlTable.append("</th>");
        }
        htmlTable.append("</tr>");

        // rows
        while (results.next()) {
            htmlTable.append("<tr>");
            for (int i = 1; i <= columnCount; i++) {
                Object value = results.getObject(i);
                htmlTable.append("<td>");
                htmlTable.append(value == null ? "" : value.toString());
                htmlTable.append("</td>");
            }
            htmlTable.append("</tr>");
        }

        htmlTable.append("</table>");
        return htmlTable.toString();
    }
}