package AdvJava01;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;
public class EmployeeRegistration 
{
	Scanner sc=new Scanner(System.in);
	String driver="oracle.jdbc.OracleDriver";
	String DBurl="jdbc:oracle:thin:@localhost:1521:xe";
	String DBUname="system";
	String DBUpwd="manager";
	Connection connect()
	{
		Connection con=null;
		try
		{
			Class.forName(driver); // Loding the driver
			con=DriverManager.getConnection(DBurl, DBUname, DBUpwd);
			System.out.println("Database connected Successfully!!!\n");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	void EmpResg()
	{
		System.out.println("Reteriving the data from the database");	
		Connection con=connect();
		try
		{
			 
			PreparedStatement pstm1=con.prepareStatement("insert into  EmployeeRegistration values(?,?,?,?,?,?,?)");
			//('ab','12','fab','lab','hyd','ab@gmail.com',9999999)
			while(true)
			{
				System.err.println("welcome to database");
				System.out.println("enter EmployeeRegistration details");
				System.out.println("enter name ");
				String egname=sc.nextLine();
				System.out.println("enter password ");
				String egpswd=sc.nextLine();
				System.out.println("enter firstname ");
				String egfname=sc.nextLine();
				System.out.println("enter lastname ");
				String eglname=sc.nextLine();
				System.out.println("enter address ");
				String egaddr=sc.nextLine();
				System.out.println("enter mailid ");
				String egmid=sc.nextLine();
				System.out.println("enter phonenbr ");
				int egphno=Integer.parseInt(sc.nextLine());
				System.out.println("***************1");
				
				
				pstm1.setString(1, egname);
				pstm1.setString(2, egpswd);
				pstm1.setString(3, egfname);
				pstm1.setString(4, eglname);
				pstm1.setString(5,egaddr);
				pstm1.setString(6, egmid);
				pstm1.setInt(7, egphno);
				
				System.out.println("see the table");
				int rowcount1=pstm1.executeUpdate();
				if(rowcount1>0)
				{
					System.out.println("data inserted");
				}
				else
				{
					System.out.println("data is not inserted");
				}
				System.out.println(egname+"  registration is successfull");
			break;
			}
			//con.close();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}		
	}
	void EmpLogin()
	{
		System.out.println("To see your registration details ");
		System.out.println("Enter your login details ");
		System.out.println("enter REGISTERD name");
		sc.nextLine();
	}
			
	
	public static void main(String[] args)
	{
		EmployeeRegistration obj=new EmployeeRegistration();
		obj.EmpResg();
		obj.EmpLogin();
		
	}

}
