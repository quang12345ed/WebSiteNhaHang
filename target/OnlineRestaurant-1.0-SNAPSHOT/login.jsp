<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Đăng nhập - OnlineRestaurant</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f2f2f2; }
        .container { width: 350px; margin: 80px auto; padding: 20px; background: white; border-radius: 5px; box-shadow: 0 0 10px gray; }
        h2 { text-align: center; }
        input[type=text], input[type=password] {
            width: 100%; padding: 10px; margin: 8px 0; border: 1px solid #ccc; border-radius: 4px;
        }
        input[type=submit] {
            width: 100%; padding: 10px; background: #28a745; color: white; border: none; border-radius: 4px;
            cursor: pointer;
        }
        input[type=submit]:hover { background: #218838; }
        .link { text-align: center; margin-top: 10px; }
    </style>
</head>
<body>
<div class="container">
    <h2>Đăng nhập</h2>
    <form action="UserServlet" method="post">
        <input type="hidden" name="action" value="login"/>
        <label>Tên đăng nhập:</label>
        <input type="text" name="username" required/>
        <label>Mật khẩu:</label>
        <input type="password" name="password" required/>
        <input type="submit" value="Đăng nhập"/>
    </form>
    <div class="link">
        Chưa có tài khoản? <a href="register.jsp">Đăng ký</a>
    </div>
    <%-- Hiển thị lỗi nếu có --%>
    <p style="color:red; text-align:center;">
        <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
    </p>
</div>
</body>
</html>
