package com.runWhereClause;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.ResultSet;
	import java.sql.Statement;
	public class BookSelectQuery {
	    static String DB_URL = "jdbc:mysql://localhost:3306/selenium_test_base";
	    static String USER   = "root";
	    static String PASS   = "Coforge@123456";
	    public static void main(String[] args) {
	        try {
	            Connection con = DriverManager.getConnection(DB_URL, USER, PASS);
	            Statement st = con.createStatement();
	            // List of queries
	            String[] queries = {
	                "select * from book_detl where sub_code='bio'",
	                "select * from book_detl where sub_code='Bio'",
	                "select * from book_detl where author='ian'",
	                "select * from book_detl where price > 300",
	                "select * from book_detl where price > 250",
	                "select * from book_detl where price < 250",
	                "select * from book_detl where price < 300",
	                "select * from book_detl where sub_code='phy' and price > 300",
	                "select * from book_detl where sub_code='phy' or price > 300",
	                "select * from book_detl where sub_code in ('bio','mat')",
	                "select * from book_detl where price between 300 and 700"
	            };
	            // Execute queries one by one
	            for (int i = 0; i < queries.length; i++) {
	                System.out.println("\nQuery " + (i + 1) + ": " + queries[i]);
	                System.out.println("-------------------------------------------");
	                ResultSet rs = st.executeQuery(queries[i]);
	                while (rs.next()) {
	                    System.out.println(
	                            rs.getString("book_no") + " | " +
	                            rs.getString("title") + " | " +
	                            rs.getString("sub_code") + " | " +
	                            rs.getString("author") + " | " +
	                            rs.getString("publisher") + " | " +
	                            rs.getString("status") + " | " +
	                            rs.getString("yop") + " | " +
	                            rs.getInt("price")
	                    );
	                }
	                rs.close();
	            }
	            st.close();
	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
