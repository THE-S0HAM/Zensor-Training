# JDBC (Java Database Connectivity) Steps
## 1. Load/Register Database Driver --> Class.forName("Driver className)
## 2. Create Connection Object --> Connection con=DriverManager.getConnection("url", "user", "password");
## 3. Create Statement --> Statement stmt = con.createStatement();
## 4. Execute query --> ResultSet rs= stmt.executeQuery("select * from Employee");
## 5. close Connection --> con.close()
