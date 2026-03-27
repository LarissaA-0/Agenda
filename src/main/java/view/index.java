package view;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import model.*;
import control.*;
import java.util.*;

@WebServlet("/index")
public class index extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		contato model = (contato) session.getAttribute("model");
		Contato c = new Contato();
		 Contato DAO = new Contato();
		 List<contato> lista = DAO.listarTodos(); // busca contato

	        // envia a lista para o index.jsp
	       request.setAttribute("listaContatos", lista);
	        
	
		
		if (model == null) {
			try {
				model = c.ConsultaContato(c.retornaUltimoId());
			} catch (SQLException e) {
				e.printStackTrace();

			}
			session.setAttribute("model", model);
		}
		request.getRequestDispatcher("index.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		Contato c = new Contato();
		
		String action = request.getParameter("action");
		String txtId = request.getParameter("txtId");
		List<contato> lista = c.listarTodos();
		
		int pos = 0;

		// encontra a posição atual da lista
		for (int i = 0; i < lista.size(); i++) {
		    if (lista.get(i).getId() == Integer.parseInt(txtId)) {
		        pos = i;
		        break;
		    }
		}
		if(action != null) {
			contato model = null;
			switch(action) {
		    case "anterior":
		        if (pos > 0) {
		            model = lista.get(pos - 1);
		        } else {
		            model = lista.get(0);
		        }
		        break;
		    case "proximo":
		        if (pos < lista.size() - 1) {
		            model = lista.get(pos + 1);
		        } else {
		            model = lista.get(lista.size() - 1);
		        }
		        break;
//			case "anterior":
//				int idAnterior = Integer.parseInt(txtId) - 1;
//				model = c.ConsultaContato(idAnterior);
//				break;
//			case "proximo":
//				int idProximo = Integer.parseInt(txtId) +1;
//				model = c.ConsultaContato(idProximo);
//				break;
			case "primeiro":
				try {
					model= c.ConsultaContato(c.retornaPrimeiroId());
				}catch(SQLException e) {
					e.printStackTrace();
				}
				break;
			case "ultimo":
				try {
					model= c.ConsultaContato(c.retornaUltimoId());
				}catch(SQLException e) {
					e.printStackTrace();
				}
				break;
			case "novo":
				model = new contato();
				model.setId(0);
				break;
				
			case "salvar":
				model = new contato();
				model.setId(Integer.parseInt(txtId));
				model.setNome(request.getParameter("txtNome"));
				model.setTelefone(request.getParameter("txtTelefone"));
				model.setEndereco(request.getParameter("txtEndereco"));
				model.setComplemento(request.getParameter("txtComplemento"));
				model.setCidade(request.getParameter("txtCidade"));
				model.setEstado(request.getParameter("txtEstado"));
				
				try {
					if(txtId.equals(null) || txtId.isEmpty() || txtId.equals("0")) {
						c.InserirContato(model);
						response.getWriter().println
						("<html><body><script>alert('"+"Contato Cadastrado"+"'); window.location='index.jsp';</script></body></html>");
					}else {
						c.AtualizaContato(model);
						response.getWriter().println
						("<html><body><script>alert('"+"Contato Atualizado"+"'); window.location='index.jsp';</script></body></html>");
					}
				}catch(Exception ex) {
					ex.printStackTrace();
				}
				
				break;
			case "excluir":
				try {
					c.ExcluiContato(Integer.parseInt(txtId));
					response.getWriter().println
					("<html><body><script> alert('"+"Contato Excluido" +"');"+
					"window.location='index.jsp';</script></body></html>");
					
				}catch(NumberFormatException e) {
					e.printStackTrace();
					
				}catch(SQLException e) {
					e.printStackTrace();	
				}
				break;
			}
			if (model != null) {
				session.setAttribute("model", model);
			}
			
		}
		
		Contato DAO = new Contato();
		//List<contato> lista = DAO.listarTodos();
        request.setAttribute("listaContatos", lista);
	        
		request.getRequestDispatcher("index.jsp").forward(request,response);
	}
	
}

