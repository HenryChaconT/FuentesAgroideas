package pe.gob.segdi.validadorDocumental.controller;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;

//import org.jboss.logging.Logger;
import org.primefaces.context.RequestContext;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import pe.gob.segdi.validadorDocumental.bean.Anexo;
import pe.gob.segdi.validadorDocumental.bean.Expediente;
import pe.gob.segdi.validadorDocumental.bean.TipoDocumento;
import pe.gob.segdi.validadorDocumental.service.IExpedienteService;
import pe.gob.segdi.validadorDocumental.util.validator.VO;




@ManagedBean(name="cVerificaExpediente")
@SessionScoped
public class CVerificaExpediente extends BaseController{
	private static final long serialVersionUID = 1L;
	private static Logger depurador = LoggerFactory.getLogger(CVerificaExpediente.class.getName());
	@ManagedProperty(value = "#{iExpedienteService}")
	private IExpedienteService iExpedienteService;
	private List<TipoDocumento>  listaTipoDocumento;
	private List<Anexo> listAnexo;
	private String ptipodocumento;
	private String mensajeEncontrado0;
	private Expediente expediente;
	RequestContext ReqContext;
	private String	urlObject;
	private StreamedContent streamedContent;
	//private RequestContext 	reqContext;
	@SuppressWarnings("unused")
	private int match;
	
	public CVerificaExpediente(){
		
	}

	@PostConstruct
	public void init(){
		inicializarVariable();
		iniciarCombos();
	}
	
	@Override
	public String inicializarControladora() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void inicializarVariable() {
		listaTipoDocumento = new ArrayList<TipoDocumento>();
		expediente = new Expediente();
	}

	@Override
	public void limpiarObjectos() {
				
	}
	
	public void iniciarCombos() {
		depurador.info("iniciarCombos ==>");
		try {
			listaTipoDocumento = iExpedienteService.getListaTipoDocumento();
		} catch (Exception e) {
			depurador.error(null,e);
		}
	}
	
	public boolean verDocumentoPrincipal(){
		
		if(! (this.getExpediente().getNu_doc().length()>0 && this.getExpediente().getClave_doc().length()==7))	{
			addInfoMessage("Atención", "Debe Ingresar Nro de Documento correcto y Código de Verificación");
			return false;
		}
		
		Boolean swCaptcha = validarCaptcha();
		if (!swCaptcha) {						
			return false;
		}		
			
		try {
			Expediente returexpediente = iExpedienteService.getDocumentoPrincipal(expediente);			
			if (!VO.isEmpty(returexpediente.getNu_doc())){				
				this.setUrlObject("verDocumento?P_CO_TIP_DOC_ADM=" + expediente.getCo_tipo_doc() + "&P_NU_DOC=" + expediente.getNu_doc() + "&P_NCLAVE_ACCESO=" + expediente.getClave_doc() );
				this.setListAnexo(iExpedienteService.getListaDocumentoAnexo(this.getExpediente()));
				addCallbackComponent("PF('dlg0').show()");
			}else {				
				addInfoMessage("Atención", "Verifique! No se Encontraron Documentos");
				return false;
			}			
			
		} catch (Exception e) {
			depurador.error(null,e);		
			addErrorMessage("Error", e.toString());
			//ReqContext.update("mensajeExp");
		}
		return true;
	}
	
	public void descargarFileReporte(Anexo anexo){
		Anexo anexo2 = new Anexo();
		try {
			anexo2 = iExpedienteService.getDocumentoAnexo(anexo);
		
			StreamedContent streamedContent = new DefaultStreamedContent(new ByteArrayInputStream(anexo2.getDoc_pdf()), "application/" + anexo2.getExtension(), anexo2.getDe_det());
			this.setStreamedContent(streamedContent);
		} catch (Exception e) {
			depurador.error(null,e);
		}
	}
	
	public void limpiar(){
		this.setExpediente(new Expediente());
	}
	
	public boolean validarCaptcha() {

		match = 1;
		FacesContext fctx = FacesContext.getCurrentInstance();
		ExternalContext ectx = fctx.getExternalContext();
		HttpServletRequest request = (HttpServletRequest) ectx.getRequest();
		if (rpHash(request.getParameter("defaultReal")).equals(request.getParameter("defaultRealHash"))) {
			match = 1;
		} else {
			match = 0;
			addWarnMessage("Atención", "Código de seguridad incorrecto");
			return false;
		}
		match = 1;
		return true;
	}
	
	private String rpHash(String value) {
		int hash = 5381;
		value = value.toUpperCase();
		for (int i = 0; i < value.length(); i++) {
			hash = ((hash << 5) + hash) + value.charAt(i);
		}
		return String.valueOf(hash);
	}
	
	/*
	 * ****************************************
	 * *****************************************
	 * ****************************************
	 */
	
	public IExpedienteService getiExpedienteService() {
		return iExpedienteService;
	}

	public void setiExpedienteService(IExpedienteService iExpedienteService) {
		this.iExpedienteService = iExpedienteService;
	}

	

	public String getPtipodocumento() {
		return ptipodocumento;
	}

	public void setPtipodocumento(String ptipodocumento) {
		this.ptipodocumento = ptipodocumento;
	}

	public Expediente getExpediente() {
		return expediente;
	}

	public void setExpediente(Expediente expediente) {
		this.expediente = expediente;
	}

	public List<TipoDocumento> getListaTipoDocumento() {
		return listaTipoDocumento;
	}

	public void setListaTipoDocumento(List<TipoDocumento> listaTipoDocumento) {
		this.listaTipoDocumento = listaTipoDocumento;
	}

	public String getUrlObject() {
		return urlObject;
	}

	public void setUrlObject(String urlObject) {
		this.urlObject = urlObject;
	}

	public List<Anexo> getListAnexo() {
		return listAnexo;
	}

	public void setListAnexo(List<Anexo> listAnexo) {
		this.listAnexo = listAnexo;
	}

	public StreamedContent getStreamedContent() {
		return streamedContent;
	}

	public void setStreamedContent(StreamedContent streamedContent) {
		this.streamedContent = streamedContent;
	}

	public String getMensajeEncontrado0() {
		return mensajeEncontrado0;
	}

	public void setMensajeEncontrado0(String mensajeEncontrado0) {
		this.mensajeEncontrado0 = mensajeEncontrado0;
	}

	
}
