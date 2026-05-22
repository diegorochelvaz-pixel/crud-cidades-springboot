<!DOCTYPE html>
<html>

<head>
    <title>Editar Cidade</title>
</head>

<body>

<h1>Editar Cidade</h1>

<form action="/atualizar" method="post">

    <input type="hidden"
           name="id"
           value="${cidade.id}">

    <label>Nome:</label>

    <input type="text"
           name="nome"
           value="${cidade.nome}">

    <br><br>

    <label>Estado:</label>

    <input type="text"
           name="estado"
           value="${cidade.estado}">

    <br><br>

    <button type="submit">
        Salvar
    </button>

</form>

</body>
</html>