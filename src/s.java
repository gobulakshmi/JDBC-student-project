import java.sql.*;
public class s {
    public static void main (String[] args) throws SQLException {
        //class.forName("com.mysql.ci.jdbc.Driver");
        String url="jdbc:mysql://localhost:3306/project ";
        String user_name="root";
        String password="Bala@2002";
        Connection con=DriverManager.getConnection(url,user_name,password);
        int roll_no =3;
        String Team="Team-3";
        String sql="insert into  seminor values(?,?)";
        PreparedStatement st=con.prepareStatement(sql);
        st.setInt(1,roll_no);
        st.setString(2,Team);
       //String sql="insert into  seminor values(1,'Team')";
       int ans=st.executeUpdate();
       System.out.println(ans+"row's Affcted");
       //st.executeUpdate(sql);
//       ResultSet rs= st.executeQuery(sql);
//      while (rs.next()) {
//          System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
//      }
      con.close();

    }
}
