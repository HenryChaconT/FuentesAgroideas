
package pe.gob.segdi.validadorDocumental.service.impl;

import java.io.Serializable;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.gob.segdi.validadorDocumental.bean.Anexo;
import pe.gob.segdi.validadorDocumental.bean.Expediente;
import pe.gob.segdi.validadorDocumental.bean.TipoDocumento;
import pe.gob.segdi.validadorDocumental.dao.IExpedienteDao;
import pe.gob.segdi.validadorDocumental.service.IExpedienteService;
/**
 * 
 * Objeto : DocumentoAnexoServiceImp.java.
 * Descripción : Clase que implementa los métodos de la interface documentos anexos , contiene los métodos de acceso a la capa DAO (inserciones,actualizaciones y consultas).
 * Fecha de Creación : 02/03/2018.
 * Autor : Arturo Delgado.
 * 
 * ------------------------------------------------------------------------
 * Modificaciones
 * Fecha            Nombre                     Descripción
 * ------------------------------------------------------------------------
 * XXXXXXXXX      XXXXXXXXX                 XXXXXXXXXXXXXXXXXX.
 * 
 * 
 */
@Service("iExpedienteService")
public class ExpedienteServiceImp implements IExpedienteService, Serializable  {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static Logger depurador = LoggerFactory.getLogger(ExpedienteServiceImp.class);
	@Autowired
	private IExpedienteDao iExpedienteDao;
	
    @Override
    @Transactional(readOnly=true, rollbackFor = Exception.class)
	public List<TipoDocumento> getListaTipoDocumento() throws Exception {
    	depurador.info("listarTipoDocumentales ==>");
    	return iExpedienteDao.getListaTipoDocumento();
	}

	@Override
	@Transactional(readOnly=true, rollbackFor = Exception.class)
	public Expediente getDocumentoPrincipal(Expediente expediente) throws Exception {
		depurador.info("getDocumentoPrincipal ==>");
		return iExpedienteDao.getDocumentoPrincipal(expediente);
	}

	@Override
	public List<Anexo> getListaDocumentoAnexo(Expediente expediente) throws Exception {
		return iExpedienteDao.getListaDocumentoAnexo(expediente);
	}

	@Override
	public Anexo getDocumentoAnexo(Anexo anexo) throws Exception {
		return iExpedienteDao.getDocumentoAnexo(anexo);
	}
   
	
}
