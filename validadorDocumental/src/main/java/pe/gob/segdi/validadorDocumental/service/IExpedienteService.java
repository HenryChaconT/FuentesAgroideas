package pe.gob.segdi.validadorDocumental.service;

import java.util.List;

import pe.gob.segdi.validadorDocumental.bean.Anexo;
import pe.gob.segdi.validadorDocumental.bean.Expediente;
import pe.gob.segdi.validadorDocumental.bean.TipoDocumento;


public interface IExpedienteService{
	
	List<TipoDocumento> getListaTipoDocumento() throws Exception;
	
	Expediente getDocumentoPrincipal(Expediente expediente) 	throws Exception;
	
	List<Anexo> getListaDocumentoAnexo(Expediente expediente) throws Exception	; 
	
	Anexo getDocumentoAnexo(Anexo anexo)  throws Exception;

}
