package pe.gob.segdi.validadorDocumental.bean;

import java.io.Serializable;

public class Expediente implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String co_tipo_doc;
	private String desc_tipo_doc;
	private String nu_doc;
	private String clave_doc;
	private String uuid;	
	private String pdf_bin;
	private byte[] doc_pdf;
	private String est_doc_emi;

	//HENRY
	private String nu_ann;
	private String nu_emi;
	private String de_ruta_origen;


	
	public Expediente() {
		super();
	}


	public String getNu_ann() {
		return nu_ann;
	}

	public void setNu_ann(String nu_ann) {
		this.nu_ann = nu_ann;
	}

	public String getNu_emi() {
		return nu_emi;
	}

	public void setNu_emi(String nu_emi) {
		this.nu_emi = nu_emi;
	}


	public String getCo_tipo_doc() {
		return co_tipo_doc;
	}


	public String getDe_ruta_origen() {
		return de_ruta_origen;
	}

	public void setDe_ruta_origen(String de_ruta_origen) {
		this.de_ruta_origen = de_ruta_origen;
	}

	public void setCo_tipo_doc(String co_tipo_doc) {
		this.co_tipo_doc = co_tipo_doc;
	}







	public String getDesc_tipo_doc() {
		return desc_tipo_doc;
	}




	public void setDesc_tipo_doc(String desc_tipo_doc) {
		this.desc_tipo_doc = desc_tipo_doc;
	}




	




	public String getNu_doc() {
		return nu_doc;
	}







	public void setNu_doc(String nu_doc) {
		this.nu_doc = nu_doc;
	}







	public String getClave_doc() {
		return clave_doc;
	}




	public void setClave_doc(String clave_doc) {
		this.clave_doc = clave_doc;
	}




	public String getUuid() {
		return uuid;
	}




	public void setUuid(String uuid) {
		this.uuid = uuid;
	}




	public String getPdf_bin() {
		return pdf_bin;
	}




	public void setPdf_bin(String pdf_bin) {
		this.pdf_bin = pdf_bin;
	}




	public String getEst_doc_emi() {
		return est_doc_emi;
	}




	public void setEst_doc_emi(String est_doc_emi) {
		this.est_doc_emi = est_doc_emi;
	}
	
	




	public byte[] getDoc_pdf() {
		return doc_pdf;
	}




	public void setDoc_pdf(byte[] doc_pdf) {
		this.doc_pdf = doc_pdf;
	}




	@Override
	public String toString() {
		return "Expediente [cod_tipo_doc=" + co_tipo_doc + ", num_doc="
				+ nu_doc + ", clave_doc=" + clave_doc + "]";
	}
	
	


}
