package com.WhereClause;

		import java.sql.Connection;
		import java.sql.DriverManager;
		import java.sql.ResultSet;
		import java.sql.SQLException;
		import java.sql.Statement;

		public class ExecutionForWhereClause {
			static final String DB_URL="jdbc:mysql://127.0.0.1:3306/selenium_test_base";
			static final String USER="root";
			static final String PASS="Coforge@123456";
			static final String QUERY="SELECT * FROM selenium_test_base.book_detl;";
			
			public static void main(String []args) {
				try(Connection conn= DriverManager.getConnection(DB_URL,USER,PASS);
						Statement stmt=conn.createStatement();
						ResultSet rs=stmt.executeQuery(QUERY);){
					while (rs.next()) {
						System.out.print(" Bno.:"+rs.getString("book_no"));
						System.out.print("  tit:"+rs.getString("title"));
						System.out.print("  scode:"+rs.getString("sub_code"));
						System.out.print("  aut:"+rs.getString("author"));
						System.out.println();
					}
				} catch(SQLException e) {
					e.printStackTrace();
				}
			}
			

}
