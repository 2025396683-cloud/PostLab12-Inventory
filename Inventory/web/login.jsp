<%-- 
    Document   : login
    Created on : Dec 20, 2026, 3:23:42 PM
    Author     : Gunn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <h2 align="center">Login using MVC-DAO</h2>
    <p align="center" style="color:red;">
         ${errMessage}
    </p>

    <form action="LoginServlet" method="post">
        <table align="center">
            <tr>
                <td>Username</td>
                <td><input type="text" name="username"></td>
            </tr>
            <tr>
                <td>Password</td>
                <td><input type="password" name="password"></td>
            </tr>
            <tr>
                <td></td>
                <td>
                    <input type="submit" value="Login">
                    <input type="reset" value="Reset">
                </td>
            </tr>
        </table>
    </form>
</body>
</html>
