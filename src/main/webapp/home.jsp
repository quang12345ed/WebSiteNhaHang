<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Online Restaurant</title></head>
<body>
<h2>Welcome to Online Restaurant</h2>

<form action="register" method="post">
    <h3>Register</h3>
    Username: <input name="username"/><br/>
    Password: <input type="password" name="password"/><br/>
    Role: <select name="role">
        <option value="customer">Customer</option>
        <option value="chef">Chef</option>
    </select><br/>
    <button type="submit">Register</button>
</form>

<form action="login" method="post">
    <h3>Login</h3>
    Username: <input name="username"/><br/>
    Password: <input type="password" name="password"/><br/>
    <button type="submit">Login</button>
</form>

<form action="dish" method="post">
    <h3>Add Dish</h3>
    Name: <input name="name"/><br/>
    Description: <input name="description"/><br/>
    Price: <input name="price"/><br/>
    <button type="submit">Add</button>
</form>

<a href="logout">Logout</a>
</body>
</html>
