<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Sistema de Compras</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>

<div class="header">
    <h1>Iniciar sesión</h1>
</div>

<div class="container">

    <form action="login" method="post" class="login-form"><div class="login-row">
        <label>Username</label>
        <input type="text" name="username">

        <label>Password</label>
        <input type="password" name="password">

        <button class="btn btn-primary" type="submit">Ingresar</button>
    </div>
    </form>

    <p class="actions">
        <a class="btn btn-secondary" href="index.html">Volver</a>
    </p>
</div>

</body>
</html>
