package pe.gob.segdi.iotramitesgd.dao.impl;

import java.io.Serializable;

import javax.sql.DataSource;

import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import pe.gob.segdi.iotramitesgd.dao.IDocumentoExternoDao;


/**
 * 
 * Objeto : DocumentoExternoDaoImpl.java.
 * Descripción : Clase de servicio, contiene los métodos de acceso a la capa DAO (inserciones,actualizaciones y consultas).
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
@Repository("iDocumentoExternoDao")
public class DocumentoExternoDaoImpl extends JdbcTemplate implements IDocumentoExternoDao,Serializable{
    
	private static final long serialVersionUID = 1L;
	private static Logger depurador = Logger.getLogger(DocumentoExternoDaoImpl.class.getName());

	@Autowired
    public DocumentoExternoDaoImpl(DataSource dataSource) {
        super.setDataSource(dataSource);
    }

	
	
   
}
