package pe.gob.segdi.iotramitesgd.dao.impl;

import java.io.Serializable;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import pe.gob.segdi.iotramitesgd.bean.Anexo;
import pe.gob.segdi.iotramitesgd.bean.Archivo;
import pe.gob.segdi.iotramitesgd.bean.CboTramite;
import pe.gob.segdi.iotramitesgd.bean.Destino;
import pe.gob.segdi.iotramitesgd.bean.DocumentoPorEstado;
import pe.gob.segdi.iotramitesgd.bean.EstadoMovimiento;
import pe.gob.segdi.iotramitesgd.bean.Expediente;
import pe.gob.segdi.iotramitesgd.bean.ParametrosBean;
import pe.gob.segdi.iotramitesgd.bean.Remito;
import pe.gob.segdi.iotramitesgd.dao.ITramiteDao;
import pe.gob.segdi.iotramitesgd.dao.impl.cons.TramiteConst;
import pe.gob.segdi.iotramitesgd.util.Utilitarios;


/**
 * 
 * Objeto : TramiteDaoImpl.java.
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
@Repository("iTramiteDao")
public class TramiteDaoImpl extends JdbcTemplate implements ITramiteDao,Serializable{
    
	private static final long serialVersionUID = 1L;
	private static Logger depurador = Logger.getLogger(TramiteDaoImpl.class.getName());

	@Autowired
    public TramiteDaoImpl(DataSource dataSource) {
        super.setDataSource(dataSource);
    }
	

	
	@Override
	public List<ParametrosBean> getEstadoMesaVirtual() throws Exception {
		////depurador.info("getEstadoMesaVirtual ==>");
		
		List<ParametrosBean> lista = new ArrayList<ParametrosBean>();
				lista =  query(TramiteConst.GET_ESTADO_MESA_VIRTUAL, new BeanPropertyRowMapper<ParametrosBean>(ParametrosBean.class));
				////depurador.info("listaaa ==>"+lista.size());
				return lista;
	}
		
	@Override
	public String getNumeroSecuenciaExpediente() throws Exception {
		////depurador.info("getSecuenciaExpediente ==>");
		String nu_sec_exp = "";
		nu_sec_exp = queryForObject(TramiteConst.GET_NUMERO_SECUENCIA_EXPEDIENTE,String.class);
		return nu_sec_exp;
	}



	@Override
	public String getNumeroExpediente() throws Exception {
		////depurador.info("getNumeroExpediente ==>");
		String coddepemi = getCodigoDependenciaTramite();
		////depurador.info("coddepemi ==>"+coddepemi);
		String nu_expediente = queryForObject(TramiteConst.GET_NUMERO_EXPEDIENTE,String.class,
				coddepemi);
		
		////depurador.info("nu_expediente ==>"+nu_expediente);
		return nu_expediente;
	}
	
	@Override
	public void insExpediente(Expediente expediente) throws Exception {
		////depurador.info("insExpediente ==>");
		String coddepemi = getCodigoDependenciaTramite();
		update(TramiteConst.INS_EXPEDIENTE, 
				expediente.getNusecexp(),
				coddepemi,
				expediente.getNucorrexp(),
				expediente.getNuexpediente(),
				expediente.getUscreaaudi(),
				expediente.getUscreaaudi()
				);
	}
	
	@Override
	public List<CboTramite> getTramiteOficinas() throws Exception {
		////depurador.info("getTramiteOficinas ==>");
		List<CboTramite> lstOficina = new ArrayList<CboTramite>();
		lstOficina = query(TramiteConst.GET_TRAMITE_OFICINAS, new BeanPropertyRowMapper<CboTramite>(CboTramite.class));
		return lstOficina;
	}

	@Override
	public String getCodigoTipoDocumento(String cCodTipDoc) throws Exception {
		////depurador.info("getCodigoTipoDocumento ==>"+cCodTipDoc);
		String cdoc_tipdoc = "";
		////depurador.info("SQL ==>"+TramiteConst.GET_CODIGO_TIPO_DOCUMENTO);
		cdoc_tipdoc = queryForObject(TramiteConst.GET_CODIGO_TIPO_DOCUMENTO, String.class,
				cCodTipDoc
				);
		////depurador.info("cCodTipDoc ==>"+cCodTipDoc);
		return cdoc_tipdoc;
	}

	@Override
	public String[] getResponsableOficina(String iCodOficina) throws Exception {
		////depurador.info("getResponsableOficina ==>"+iCodOficina);
		List<CboTramite> lstResponsableOficina = new ArrayList<CboTramite>();
//		lstResponsableOficina = query(TramiteConst.GET_RESPONSABLE_OFICINA, new BeanPropertyRowMapper<CboTramite>(CboTramite.class),
//				iCodOficina);
		
		String responsable = queryForObject(TramiteConst.GET_RESPONSABLE_OFICINA, String.class,iCodOficina);
		////depurador.info("responsable ==>"+responsable);
		String[] datos = responsable.split("-");
		return datos;
	}

	@Override
	public String insRemito(Remito remito) throws Exception {
		////depurador.info("insRemito ==>");
		String codigodependencia = getCodigoDependencia(remito.getCousecre());
		String coddepemi = getCodigoDependenciaTramite();
		////depurador.info("CO_DEP_EMI ==>"+coddepemi);
		String codigoempleadoemisor = getCodigoEmpleadoDependencia(codigodependencia);
		String nu_cor_doc = getCorrelativoDocumento(coddepemi, remito.getTiemi());
		String nuemi = insSecuenciaRemitos();
		
		////depurador.info("UK_TDTV_REMITOS_01 CO_DEP_EMI ==>"+coddepemi+"  TI_EMI => "+Utilitarios.ObtenerDatosProperties("Parametros", "P_TIP_EMISION")+"  CO_TIP_DOC_ADM =>"+remito.getCotipdocadm()+"  NU_COR_DOC =>"+nu_cor_doc);
		////depurador.info("UK_TDTV_REMITOS_02 CO_DEP_EMI ==>"+coddepemi+"  CO_GRU =>"+Utilitarios.ObtenerDatosProperties("Parametros", "P_COD_GRUPO")+"  NU_COR_EMI =>"+remito.getNucoremi());
	
		update(TramiteConst.INS_REMITO, 
				nuemi,
				remito.getNucoremi(),
				remito.getColocemi(),
				coddepemi,
				remito.getTiemi(),
				codigoempleadoemisor,
				remito.getNurucemi(),
				remito.getCogru(),
				remito.getDeasu(),
				remito.getEsdocemi(),
				remito.getCousecre(),
				remito.getCousecre(),
				remito.getCotipdocadm(),
				remito.getCoempres(),
				remito.getNucandes(),
				nu_cor_doc,
				remito.getDedocsig(),
				remito.getNusecexp(),
				remito.getNudetexp(),
				remito.getNufolios(),
				remito.getDeoriemi(),
				remito.getInbuscatexto(),
				codigodependencia,
				remito.getCcodoriging()
				);
		////depurador.info("nuemi ==>"+nuemi);
		return String.valueOf(nuemi);
	}
		
	@Override
	public void insDocumentoPrincipal(Archivo archivo) throws Exception {
		////depurador.info("insDocumentoPrincipal ==>"+archivo.getNuemi());
		update(TramiteConst.INS_ARCHIVO, 
				archivo.getNuemi(),
				archivo.getBldoc(),
				archivo.getDerutaorigen()
				);
	}
	
	@Override
	public void insDocumentoAnexo(Anexo anexo) throws Exception {
		////depurador.info("insDocumentoAnexo ==>");
		update(TramiteConst.INS_ANEXO, 
				anexo.getNuemi(),
				anexo.getNuane(),
				anexo.getDedet(),
				anexo.getBldoc(),
				anexo.getDerutori(),
				anexo.getCousecre(),
				anexo.getCousecre());
	}
	
	@Override
	public void insDestino(Destino destino) throws Exception {
		////depurador.info("insDestino ==>");
				
		update(TramiteConst.INS_DESTINO, 
				destino.getNuemi(),
				Utilitarios.ObtenerDatosProperties("Parametros", "P_NU_DES"),
				Utilitarios.ObtenerDatosProperties("Parametros", "P_TI_DES"),
				destino.getCodepdes(),
				destino.getCoempdes(),
				Utilitarios.ObtenerDatosProperties("Parametros", "P_ES_ELI"),
				destino.getCousemod(),
				destino.getCousecre(),
				Utilitarios.ObtenerDatosProperties("Parametros", "P_ES_DOC_REC"),
				Utilitarios.ObtenerDatosProperties("Parametros", "P_ES_ENV_POR_TRA"),
				destino.getCodepdes(),
				Utilitarios.ObtenerDatosProperties("Parametros", "P_CO_MOT")
				);
		
	}
	
	@Override
	public void insEstadoMovimiento(EstadoMovimiento estadoMovimiento) throws Exception {
		////depurador.info("insEstadoMovimiento ==>");
		update(TramiteConst.INS_ESTADO_MOVIMIENTO, 
				estadoMovimiento.getNuemi(),
				Utilitarios.ObtenerDatosProperties("Parametros", "P_TI_PROCESO"),
				Utilitarios.ObtenerDatosProperties("Parametros", "P_ES_PROCESO"),
				estadoMovimiento.getDeuser(),
				Utilitarios.ObtenerDatosProperties("Parametros", "P_DE_NAMEPC")
				);
	}
		
	public String getCodigoDependencia(String cousuario) throws Exception {
		////depurador.info(" getCodigoDependencia ==>");
		String cod_dependencia = queryForObject(TramiteConst.GET_CODIGO_DEPENDENCIA, String.class,
				cousuario);
		return cod_dependencia;
	}
	
	public String getCodigoDependenciaTramite() throws Exception {
		////depurador.info(" getCodigoDependenciaTramite ==>");
		String cod_dependencia = queryForObject(TramiteConst.GET_CODIGO_DEPENDENCIA_TRAMITE, String.class);
		////depurador.info("cod_dependencia ==>");
		return cod_dependencia;
	}
	
	public String getCodigoLocal(String codependencia) throws Exception {
		////depurador.info(" getCodigoLocal ==>");
		String ccod_local = queryForObject(TramiteConst.GET_CODIGO_EMPLEADO_DEPENDENCIA, String.class,
				codependencia);
		return ccod_local;
	}
	
	public String getCodigoEmpleadoDependencia(String codependencia)throws Exception {
		////depurador.info(" getCodigoEmpleadoDependencia ==>");
		String co_emp_emi = queryForObject(TramiteConst.GET_CODIGO_EMPLEADO_DEPENDENCIA, String.class,
				codependencia);
		return co_emp_emi;
	}
	
	public String insSecuenciaRemitos() throws Exception {
		////depurador.info("insSecuenciaRemitos ==>");
		int nuemi = 0;
			nuemi = queryForObject(TramiteConst.INS_SECUENCIA_REMITO, Integer.class);
			String snuEmi = String.format("%010d", nuemi);
		return snuEmi;
	}
	
	public String getCorrelativoDocumento(String co_dep_emi, String ti_emi) throws Exception {
		////depurador.info("getCorrelativoDocumento ==>");
		String nu_cor_doc = "";
		nu_cor_doc = queryForObject(TramiteConst.GET_CORRELATIVO_DOCUMENTO,String.class,
				co_dep_emi,
				ti_emi);
		return nu_cor_doc;
	}
	
	@Override
	public String getEstadoDocumento(String nu_emi, String nu_ann) throws Exception {
		//depurador.info("getEstadoDocumento ==>"+nu_emi+" - "+nu_ann);
		String nu_cor_doc = "";
		nu_cor_doc = queryForObject(TramiteConst.GET_ESTADO_DOCUMENTO,String.class,
				nu_emi,
				nu_ann);
		return nu_cor_doc;
	}



	@Override
	public List<DocumentoPorEstado> getNumeroDeDocumentos() throws Exception {
		////depurador.info("getNumeroDeDocumentos ==>");
		List<DocumentoPorEstado> numeroDocumetosPorEstado = new ArrayList<DocumentoPorEstado>();
		numeroDocumetosPorEstado = query(TramiteConst.GET_NUMERO_DE_DOCUMENTOS, new BeanPropertyRowMapper<DocumentoPorEstado>(DocumentoPorEstado.class));
		return numeroDocumetosPorEstado;
	}

	@Override
	public void updEstadoDocumento(String nu_emi, String nu_ann, String doc_estado_msj) throws Exception {
		//depurador.info("updEstadoDocumento ==>");
		update(TramiteConst.UPD_ESTADO_DOCUMENTO, 
				doc_estado_msj,
				nu_emi,
				nu_ann
				);
	}
	
	@Override
	public void updEstadoRemito(String nu_emi, String nu_ann, String es_doc_emi) throws Exception {
		//depurador.info("updEstadoRemito ==>"+es_doc_emi);
		update(TramiteConst.UPD_ESTADO_REMITO, 
				es_doc_emi,
				nu_emi,
				nu_ann
				);
	}
	
	@Override
	public void updTipoEnvio(String nu_emi, String nu_ann) throws Exception {
		//depurador.info("updTipoEnvio ==>");
		update(TramiteConst.UPD_TIPO_ENVIO, 
				nu_emi,
				nu_ann
				);
	}

	@Override
	public String getNumeroCorrelativoExpediente() throws Exception {
		//depurador.info("getCorrelativoExpediente ==>");
		String coddepemi = getCodigoDependenciaTramite();
		String nu_corr_exp = queryForObject(TramiteConst.GET_NUMERO_CORRELATIVO_EXPEDIENTE, String.class,
				coddepemi);

		return nu_corr_exp.trim();
	}

	@Override
	public int habilitarDocumento(String nu_emi, String nu_ann, String es_doc_emi, String doc_estado_msj
	) throws Exception {
		//depurador.info("habilitarDocumento ==>");
		int flag = update(TramiteConst.HABILITAR_DOCUMENTO,
				es_doc_emi,
				doc_estado_msj,
				nu_emi,
				nu_ann
		);
		return flag;
	}

	@Override
	public void observarDocumento(String nu_emi, String nu_ann, String ob_msj,
								  String nu_ruc_des) throws Exception {
		//depurador.info("observarDocumento ==>"+ob_msj);
		update(TramiteConst.OBSERVAR_DOCUMENTO,
				ob_msj,
				nu_emi,
				nu_ann,
				nu_ruc_des
		);
	}


}
