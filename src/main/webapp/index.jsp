
<%@page import="java.util.List"%>
<%@page import="model.*"%>
<%@page import="control.*"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link rel="stylesheet" href="css/ProjectStyle.css">
<script src="js/script.js" defer></script>
<title>Contatos</title>
</head>
<body>
	<section class="mainContainer">
		<div class="pesquisa">

			<div class="paragrafo noActive">
				<p>Felipe Vicente, nº05</p>
				<p>Henrique Francisco dos Santos Hubner, nº09</p>
				<p>Larissa Antonio Gonçalves, nº12</p>
				<p>Luiz Felipe Moura, nº16</p>
				<p>Yasmim Toledo de Jesus, nº31</p>
			</div>

			<button type="button" class="btnIntegrantes">Integrantes</button>


		</div>

		<div class="card cadastroActive">
			<div class="esquerda">
				<form class="formListaContato" action="index" method="POST">
				
					<div class="cardLista">
					<div class="lista">
					<h1>Lista de Contatos</h1>
					<table class="tabelaContatos">
					<thead>
						<tr>
							<th>ID</th>
							<th>Nome</th>
							<th>Telefone</th>
							<th>Endereço</th>
							<th>Complemento</th>
							<th>Cidade</th>
							<th>Estado</th>
						</tr>
					</thead>
					
					<tbody>
					<!-- pega os dados da lista e chama de c -->
						<c:forEach var="c" items="${listaContatos}">
							<tr>
								<td>${c.id}</td>
								<td>${c.nome}</td>
								<td>${c.telefone}</td>
								<td>${c.endereco}</td>
								<td>${c.complemento}</td>
								<td>${c.cidade}</td>
								<td>${c.estado}</td>
							</tr>
						</c:forEach>
						</tbody>
					</table>
					</div>
					</div>
				</form>


				<div class="listaContato">
					<button class="btnListaContato">LISTA DE CONTATOS</button>
				</div>
			</div>



			<div class="direita">
				<form class="formCriarContato" action="index" method="POST">

					<h1>Cadastro de Contatos</h1>
					<!--<label for="id">ID</label>-->
					<input type="number" id="txtId" name="txtId" placeholder="ID"
						value="${sessionScope.model.id}" readonly>

					<!--<label for="nome">Nome</label>-->
					<input type="text" id="txtNome" name="txtNome" placeholder="Nome"
						value="${sessionScope.model.nome}" required>

					<!--<label for="telefone">Telefone</label>-->
					<input type="text" id="txtTelefone" name="txtTelefone"
						placeholder="Telefone" value="${sessionScope.model.telefone}"
						required>

					<!--<label for="endereco">Endereço</label>-->
					<input type="text" id="txtEndereco" name="txtEndereco"
						placeholder="Endereço" value="${sessionScope.model.endereco}"
						required>

					<!--<label for="complemento">Complemento</label>-->
					<input type="text" id="txtComplemento" name="txtComplemento"
						placeholder="Complemento"
						value="${sessionScope.model.complemento}">

					<!--<label for="cidade">Cidade</label>-->
					<input type="text" id="txtCidade" name="txtCidade" placeholder="Cidade"
						value="${sessionScope.model.cidade}" required>

					<!--<label for="estado">Estado</label>-->
					<input type="text" id="txtEstado" name="txtEstado"
						placeholder="Estado" value="${sessionScope.model.estado}" required>

					<div class="SalvarContato">
					<button type="submit" name="action" value="salvar"
						class="btnSalvar">Salvar</button>
					<button type="submit" name="action" value="novo" class="btnNovo">Novo</button>
					</div>
					<div class="button-group">
					<button type="submit" name="action" value="primeiro"><<</button>
					<button type="submit" name="action" value="anterior"><</button>
					<button type="submit" name="action" value="proximo">></button>
					<button type="submit" name="action" value="ultimo">>></button>
					<button type="submit" name="action" value="excluir"
						class="btnExcluir">
						<img src="trash.png" alt="">
					</button>
					</div>
				</form>


				<div class="criarContato">
					<button class="btnCriarContato">CRIAR CONTATO</button>
				</div>
			</div>
		</div>

	</section>
</body>
</html>