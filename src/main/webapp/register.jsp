<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Đăng ký - OnlineRestaurant</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f2f2f2; }
        .container { width: 400px; margin: 80px auto; padding: 20px; background: white; border-radius: 5px; box-shadow: 0 0 10px gray; }
        h2 { text-align: center; }
        input[type=text], input[type=password], input[type=email] {
            width: 100%; padding: 10px; margin: 8px 0; border: 1px solid #ccc; border-radius: 4px;
        }
        input[type=submit] {
            width: 100%; padding: 10px; background: #007bff; color: white; border: none; border-radius: 4px;
            cursor: pointer;
        }
        input[type=submit]:hover { background: #0056b3; }
        .link { text-align: center; margin-top: 10px; }
    </style>
</head>
<body>
<div class="container">
    <h2>Đăng ký tài khoản</h2>
    <form action="UserServlet" method="post">
        <input type="hidden" name="action" value="register"/>
        <label>Tên đăng nhập:</label>
        <input type="text" name="username" required/>
        <label>Email:</label>
        <input type="email" name="email" required/>
        <label>Mật khẩu:</label>
        <input type="password" name="password" required/>
        <label>Xác nhận mật khẩu:</label>
        <input type="password" name="confirmPassword" required/>
        <input type="submit" value="Đăng ký"/>
    </form>
    <div class="link">
        Đã có tài khoản? <a href="login.jsp">Đăng nhập</a>
    </div>
    <%-- Hiển thị thông báo nếu có --%>
    <p style="color:red; text-align:center;">
        <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
    </p>
    <p style="color:green; text-align:center;">
        <%= request.getAttribute("success") != null ? request.getAttribute("success") : "" %>
    </p>
</div>
</body>
</html>
