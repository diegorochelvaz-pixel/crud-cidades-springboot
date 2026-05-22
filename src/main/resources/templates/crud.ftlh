<! DOCTYPE html>
<html>

<head>
    <title>Cidades</title>
</head>

<body>

    <h1>Lista de cidades</h1>

    <h2>Cadastrar Cidade</h2>

    <form action="/cadastrar" method="post">

        <label>Nome:</label>
        <input type="text" name="nome">

        <br><br>

        <label>Estado:</label>
        <input type="text" name="estado">

        <br><br>

        <button type="submit">Cadastrar</button>

    </form>

    <hr>

    <table border="1">

        <tr>
            <th>Nome</th>
            <th>Estado</th>
            <th>Ações</th>
        </tr>

        <#list listaCidades as cidade>

            <tr>
                <td>${cidade.nome}</td>
                <td>${cidade.estado}</td>

                <td>
                    <form action="/excluir" method= "post">

                        <input type="hidden"
                               name="id"
                               value="${cidade.id}">

                        <button type="submit">
                            Excluir
                        </button>

                    </form>

                    <br>

                <a href="/editar/${cidade.id}">
                    Editar
                </a>

                </td>

            </tr>

        </#list>

</table>

</body>
</html>