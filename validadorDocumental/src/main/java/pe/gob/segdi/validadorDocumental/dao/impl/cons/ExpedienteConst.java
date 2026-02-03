package pe.gob.segdi.validadorDocumental.dao.impl.cons;

/**
 * 
 * Objeto : PersonaConst.java.
 * Descripción : Clase para los script SQL.
 * Fecha de Creación : 02/03/2018.
 * Autor : Arturo Delgado.
 * 
 * ------------------------------------------------------------------------
 * Modificaciones
 * Fecha            Nombre                     Descripción
 * ------------------------------------------------------------------------
 * XXXXXXXXX       XXXXXXXXX                 XXXXXXXXXXXXXXXXXX.
 * 
 */
public final class ExpedienteConst {
	
	/** */
	
	public static String GET_LISTA_TIPO_DOCUMENTO = getListaTipoDocumento();
	public static String GET_DOCUMENTO_PRINCIPAL = getDocumentoPrincipal();
	public static String GET_LISTA_DOCUMENTO_ANEXO = getListaDocumentoAnexo();
	public static String GET_DOCUMENTO_ANEXO = getDocumentoAnexo();
	public static String GET_RUTA_IMAGEN = "/mnt/imagen_remoto/produccion";
	
	static String getListaTipoDocumento(){
		StringBuilder sql = new StringBuilder();
		sql.append(" SELECT")
				.append(" CO_TIPO_DOC, ")
				.append(" CASE ")
				.append(" WHEN CHARINDEX('.', NOM_ARCHIVO) > 1 ")
				.append(" THEN SUBSTRING(NOM_ARCHIVO, 1, CHARINDEX('.', NOM_ARCHIVO) - 1) ")
				.append(" ELSE NOM_ARCHIVO ")
				.append(" END AS desc_tipo_doc")
				.append(" FROM")
				.append(" IDOSGD.TDTR_PLANTILLA_DOCX")
				.append(" WHERE")
				.append(" ES_DOC = 1 AND")
				.append(" FLAT_GLOSA = 1 AND")
				.append(" CO_DEP = '00000'");

		System.out.println(sql.toString());

//		sql.append(" SELECT").
//		append(" CO_TIPO_DOC, substr(NOM_ARCHIVO, 0, instr(NOM_ARCHIVO, '.',1,1)-1) AS desc_tipo_doc").
//		append(" FROM").
//		append(" IDOSGD.TDTR_PLANTILLA_DOCX").
//		append(" WHERE").
//		append(" ES_DOC = 1 AND").
//		append(" FLAT_GLOSA = 1 AND").
//		append(" CO_DEP = '00000'");
		return sql.toString();
	}
	
	static String getDocumentoPrincipal(){
		StringBuilder sql = new StringBuilder();
		
		 sql.append(" SELECT")
	      .append("  X.*,")
	      .append(" IDOSGD.PK_SGD_DESCRIPCION_DE_DOCUMENTO(X.CO_TIP_DOC_ADM) DESC_TIPO_DOC,")
	      .append(" ROW_NUMBER() OVER(ORDER BY X.NU_DOC ASC) AS Row FROM (SELECT  C.NU_ANN, C.NU_EMI, C.DE_RUTA_ORIGEN, B.NU_DOC, C.BL_DOC AS doc_pdf, A.CO_TIP_DOC_ADM")
	      .append(" FROM")
	      .append(" IDOSGD.TDTV_REMITOS A INNER JOIN IDOSGD.TDTX_REMITOS_RESUMEN B")
	      .append(" ON B.NU_ANN=A.NU_ANN AND")
	      .append(" B.NU_EMI=A.NU_EMI")
	      .append(" INNER JOIN IDOSGD.TDTV_ARCHIVO_DOC C")
	      .append(" ON A.NU_EMI = C.NU_EMI AND")
	      .append(" A.NU_ANN = C.NU_ANN")
	      .append(" WHERE")
	      .append(" IDOSGD.F_MY_STR(C.DE_RUTA_ORIGEN,'$',2) = ? AND")
	      
	      .append(" CO_TIP_DOC_ADM = ? AND")
	      .append(" A.COD_VER_EXT = ? AND")
	      .append(" A.TI_EMI = ? AND")
	      .append(" B.TI_EMI = ?) X");
		 
		 /*
		sql.append(" SELECT").
		append("  X.*,").
		append(" IDOSGD.PK_SGD_DESCRIPCION.DE_DOCUMENTO(X.CO_TIP_DOC_ADM) DESC_TIPO_DOC,").
		append(" ROWNUM FROM (SELECT   B.NU_DOC, C.BL_DOC AS doc_pdf, A.CO_TIP_DOC_ADM").
		append(" FROM").
		append(" IDOSGD.TDTV_REMITOS A INNER JOIN IDOSGD.TDTX_REMITOS_RESUMEN B").
		append(" ON B.NU_ANN=A.NU_ANN AND").
		append(" B.NU_EMI=A.NU_EMI").
		append(" INNER JOIN IDOSGD.TDTV_ARCHIVO_DOC C").
		append(" ON A.NU_EMI = C.NU_EMI AND").
		append(" A.NU_ANN = C.NU_ANN").
		append(" WHERE").
		append(" TRIM(REPLACE(substr(C.DE_RUTA_ORIGEN, instr(C.DE_RUTA_ORIGEN,'$',1,2)+1, instr(C.DE_RUTA_ORIGEN,'$',1,3)-instr(C.DE_RUTA_ORIGEN,'$',1,2)-1), '$', ' ')) = ? AND").
		append(" CO_TIP_DOC_ADM = ? AND").
		append(" A.COD_VER_EXT = ? AND").
		append(" A.TI_EMI = ? AND").
		append(" B.TI_EMI = ?").
		append(" ORDER BY A.NU_COR_EMI DESC) X");*/
		return sql.toString();
	}
	
	static String getListaDocumentoAnexo(){
		StringBuilder sql = new StringBuilder();
		
		   sql.append(" SELECT")
		      .append("  X.NU_EMI, X.NU_ANN,d.DE_DET,d.NU_ANE  FROM (  SELECT")
		      .append(" A.NU_ANN,B.NU_EXPEDIENTE,A.NU_EMI,B.NU_EMI AS NU_EMIBB")
		      .append(" FROM IDOSGD.TDTV_REMITOS A INNER JOIN IDOSGD.TDTX_REMITOS_RESUMEN B")
		      .append(" ON B.NU_ANN=A.NU_ANN AND")
		      .append(" B.NU_EMI=A.NU_EMI")
		      .append(" INNER JOIN IDOSGD.TDTV_ARCHIVO_DOC C")
		      .append(" ON A.NU_EMI = C.NU_EMI AND")
		      .append(" A.NU_ANN = C.NU_ANN")
		      .append(" WHERE")
		      
		      .append(" IDOSGD.F_MY_STR(C.DE_RUTA_ORIGEN,'$',2) = ? AND")
		      .append(" CO_TIP_DOC_ADM = ? AND")
		      .append(" A.COD_VER_EXT = ? AND")
		      .append(" A.TI_EMI= ?  AND")
		      .append(" B.TI_EMI= ? ) X")
		      .append(" left join IDOSGD.tdtv_anexos d")
		      .append(" ON d.NU_EMI = X.NU_EMI AND")
		      .append(" d.NU_ANN = X.NU_ANN")
		      .append(" ORDER BY d.NU_ANE");
		   /*
		   
		sql.append(" SELECT").
		append("  X.NU_EMI, X.NU_ANN,d.DE_DET,d.NU_ANE  FROM (  SELECT").
		append(" A.NU_ANN,B.NU_EXPEDIENTE,A.NU_EMI,B.NU_EMI AS NU_EMIBB").
		append(" FROM TDTV_REMITOS A INNER JOIN TDTX_REMITOS_RESUMEN B").
		append(" ON B.NU_ANN=A.NU_ANN AND").
		append(" B.NU_EMI=A.NU_EMI").
		append(" INNER JOIN TDTV_ARCHIVO_DOC C").
		append(" ON A.NU_EMI = C.NU_EMI AND").
		append(" A.NU_ANN = C.NU_ANN").
		append(" WHERE").
		append(" TRIM(REPLACE(substr(C.DE_RUTA_ORIGEN,   instr(C.DE_RUTA_ORIGEN,'$',1,2)+1,  instr(C.DE_RUTA_ORIGEN,'$',1,3)-instr(C.DE_RUTA_ORIGEN,'$',1,2)-1), '$', ' ')) = ? AND").
		append(" CO_TIP_DOC_ADM = ? AND").
		append(" A.COD_VER_EXT = ? AND").
		append(" A.TI_EMI= ?  AND").
		append(" B.TI_EMI= ? ) X").
		append(" left join tdtv_anexos d").
		append(" ON d.NU_EMI = X.NU_EMI AND").
		append(" d.NU_ANN = X.NU_ANN").
		append(" ORDER BY d.NU_ANE");*/
		
		return sql.toString();
	}
	
	static String getDocumentoAnexo(){
		StringBuilder sql = new StringBuilder();
		
		  sql.append(" SELECT")
	      .append("  d.NU_EMI, d.NU_ANN, d.DE_DET,")
	      .append(" d.NU_ANE, d.BL_DOC as doc_pdf, SUBSTRING(D.DE_DET, len(D.DE_DET)-2, len(D.DE_DET)) AS EXTENSION")
	      .append(" FROM")
	      .append(" IDOSGD.tdtv_anexos d")
	      .append(" WHERE")
	      .append(" d.NU_ANN = ? and")
	      .append(" d.NU_EMI = ? and")
	      .append(" d.NU_ANE=?");
		  
		/*
		sql.append(" SELECT").
		append("  d.NU_EMI, d.NU_ANN, d.DE_DET,").
		append(" d.NU_ANE, d.BL_DOC as doc_pdf, substr(D.DE_DET, length(D.DE_DET)-2, length(D.DE_DET)) AS EXTENSION").
		append(" FROM").
		append(" tdtv_anexos d").
		append(" WHERE").
		append(" d.NU_ANN = ? and").
		append(" d.NU_EMI = ? and").
		append(" d.NU_ANE=?");*/
		return sql.toString(); 
	}
}
