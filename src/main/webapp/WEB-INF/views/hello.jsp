<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Hello Page</title>
</head>
<body>
    <h1>${message}</h1>
    <p>Nếu bạn thấy dòng này tức là Servlet + JSP chạy OK!</p>
    <a href="<%= request.getContextPath() %>/index.jsp">Quay lại trang chủ</a>
</body>
</html>
