package pe.gob.segdi.validadorDocumental.dao.impl;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import pe.gob.segdi.validadorDocumental.bean.Anexo;
import pe.gob.segdi.validadorDocumental.bean.Expediente;
import pe.gob.segdi.validadorDocumental.bean.TipoDocumento;
import pe.gob.segdi.validadorDocumental.dao.IExpedienteDao;
import pe.gob.segdi.validadorDocumental.dao.impl.cons.ConstantesUtil;
import pe.gob.segdi.validadorDocumental.dao.impl.cons.ExpedienteConst;
import pe.gob.segdi.validadorDocumental.util.validator.Utilitarios;

@Repository("iExpedienteDao")
public class ExpedienteDaoImpl extends JdbcTemplate implements IExpedienteDao {

	
	private static final Logger depurador = LoggerFactory.getLogger(ExpedienteDaoImpl.class);
	
	@Autowired
    public ExpedienteDaoImpl(DataSource dataSource) {
        super.setDataSource(dataSource);
    }
	
	@Override
	public List<TipoDocumento> getListaTipoDocumento()	throws Exception {
		depurador.info("getListaTipoDocumento ==>"+ExpedienteConst.GET_LISTA_TIPO_DOCUMENTO);
		List<TipoDocumento> lsttipodoc = new ArrayList<TipoDocumento>();
		lsttipodoc = query(ExpedienteConst.GET_LISTA_TIPO_DOCUMENTO, new BeanPropertyRowMapper<TipoDocumento>(TipoDocumento.class));
		return lsttipodoc;

	}

	@Override
	public Expediente getDocumentoPrincipal(Expediente expediente) throws Exception {
		depurador.info("getDocumentoPrincipal ==>"+ExpedienteConst.GET_DOCUMENTO_PRINCIPAL);
		Expediente exp = new Expediente();		

		depurador.info("getNum_doc ==>"+expediente.getNu_doc());
		depurador.info("getCo_tipo_doc ==>"+expediente.getCo_tipo_doc());
		depurador.info("getClave_doc ==>"+expediente.getClave_doc());
		depurador.info("P_TIPO_EMISION ==>"+ConstantesUtil.P_TIPO_EMISION);
		try {
			String rutaDestino;
			exp = queryForObject(ExpedienteConst.GET_DOCUMENTO_PRINCIPAL, new BeanPropertyRowMapper<Expediente>(Expediente.class),
					expediente.getNu_doc(),
					expediente.getCo_tipo_doc(),
					expediente.getClave_doc(),
					ConstantesUtil.P_TIPO_EMISION,
					ConstantesUtil.P_TIPO_EMISION);
			System.out.println("ingreso a principal");

            if (exp != null && exp.getDoc_pdf() == null){
				System.out.println("ingreso a principal2");
				String baseRuta = ExpedienteConst.GET_RUTA_IMAGEN; // ejemplo: /glassfish/tmppcm
				System.out.println(baseRuta);
				String subRuta = exp.getNu_ann() + "/" + exp.getNu_emi(); // ejemplo: 2025/0000006429
				System.out.println(subRuta);
				String nombre= exp.getDe_ruta_origen();
				System.out.println(nombre);
				rutaDestino = baseRuta + "/" + subRuta + "/" + nombre;

				System.out.println(rutaDestino);
				System.out.println("rutaDestino: " + rutaDestino);
				byte[] docuemnto= leerArchivo(rutaDestino);
				System.out.println(docuemnto.length);
				System.out.println(docuemnto.length+" documentos lengt");
				System.out.println("ingreso a principal3");
				exp.setDoc_pdf(docuemnto);

			}

		} catch (EmptyResultDataAccessException e) {
			depurador.info("No se encontro datos");
		}
	    catch (Exception e) {
		depurador.info("No se encontro datos:"+e.getMessage());
	}
		return exp;
	}

	public byte[] leerArchivo(String rutaArchivo) throws IOException {
		File archivo = new File(rutaArchivo);
		FileInputStream fis = null;
		byte[] contenido = null;

		try {
			fis = new FileInputStream(archivo);
			contenido = new byte[(int) archivo.length()];
			fis.read(contenido);
		} finally {
			if (fis != null) {
				try {
					fis.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}

		return contenido;
	}
	

	@Override
	public List<Anexo> getListaDocumentoAnexo(final Expediente expediente)
			throws Exception {
		depurador.info("getDocumentoAnexo ==>");
		
		List<Anexo> lstAnexos = new ArrayList<Anexo>();

		lstAnexos = query(ExpedienteConst.GET_LISTA_DOCUMENTO_ANEXO, new BeanPropertyRowMapper<Anexo>(Anexo.class),
				expediente.getNu_doc(),
				expediente.getCo_tipo_doc(),
				expediente.getClave_doc(),
				ConstantesUtil.P_TIPO_EMISION,
				ConstantesUtil.P_TIPO_EMISION);
		
		depurador.info("TAMANIO  ==>"+lstAnexos.size());
		return lstAnexos;
		
	
	}	
	
	@Override
	public Anexo getDocumentoAnexo(final Anexo anexo) throws Exception {
		depurador.info("getDocumentoAnexo ==>");
		
		Anexo anx= new Anexo();

		anx = queryForObject(ExpedienteConst.GET_DOCUMENTO_ANEXO, new BeanPropertyRowMapper<Anexo>(Anexo.class),
				anexo.getNu_ann(),
				anexo.getNu_emi(),
				anexo.getNu_ane());
		
		depurador.info("TAMANIO  ==>"+anx.getNu_emi());
		return anx;
		
	
	}	
}
