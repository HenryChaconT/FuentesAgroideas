package pe.gob.segdi.validadorDocumental.servlet;

import java.io.IOException;
import java.io.OutputStream;

import javax.faces.bean.ManagedProperty;
//import javax.inject.Inject;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.jboss.logging.Logger;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

import pe.gob.segdi.validadorDocumental.bean.Expediente;
import pe.gob.segdi.validadorDocumental.service.IExpedienteService;
import pe.gob.segdi.validadorDocumental.service.impl.ExpedienteServiceImp;


@WebServlet("/verDocumento")
public class DocumentoAdjuntoServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	private static Logger depurador = LoggerFactory.getLogger(DocumentoAdjuntoServlet.class.getName());
	@Autowired
	private IExpedienteService iExpedienteService;
	
	
	public DocumentoAdjuntoServlet(){
		super();
	}
	
	@Override
	public void init(ServletConfig config) throws ServletException{
		super.init(config);
		SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
		
	}
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		depurador.info("doGet ==>");
		String P_CO_TIP_DOC_ADM 	 = request.getParameter("P_CO_TIP_DOC_ADM");
		String P_NU_DOC 	 = request.getParameter("P_NU_DOC");		
		String P_NCLAVE_ACCESO 	 = request.getParameter("P_NCLAVE_ACCESO");
				
		depurador.info("P_CO_TIP_DOC_ADM - getParameter: " + P_CO_TIP_DOC_ADM);
		depurador.info("P_NU_DOC - getParameter: " + P_NU_DOC);		
		depurador.info("P_NCLAVE_ACCESO - getParameter: " + P_NCLAVE_ACCESO);
				
		Expediente expediente = new Expediente();
		expediente.setNu_doc(P_NU_DOC);
		expediente.setCo_tipo_doc(P_CO_TIP_DOC_ADM);
		expediente.setClave_doc(P_NCLAVE_ACCESO);
		Expediente returexpediente;
		
		try {
			depurador.info("ANTES ==>");
			
			returexpediente = iExpedienteService.getDocumentoPrincipal(expediente);
						    
			if(returexpediente!=null && returexpediente.getDoc_pdf() != null){
				response.setContentType("application/pdf");

				String headerKey = "Content-Disposition";
			    String headerValue = String.format("inline; filename=\"%s\"", returexpediente.getDesc_tipo_doc()+" N°"+expediente.getNu_doc()+".pdf");
			    response.setHeader(headerKey, headerValue);
				
		        OutputStream outStream = response.getOutputStream();
		        outStream.write(returexpediente.getDoc_pdf());
			    outStream.close();
		    }
		} catch (Exception e) {
			depurador.error(null,e);
		}
		
		
	}

	public IExpedienteService getiExpedienteService() {
		return iExpedienteService;
	}

	public void setiExpedienteService(IExpedienteService iExpedienteService) {
		this.iExpedienteService = iExpedienteService;
	}

	
	

	
}
