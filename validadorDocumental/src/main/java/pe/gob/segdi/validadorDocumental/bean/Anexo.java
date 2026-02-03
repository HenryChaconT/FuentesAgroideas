package pe.gob.segdi.validadorDocumental.bean;

import java.io.Serializable;

public class Anexo implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String nu_emi;
	private String nu_ann;
	private String nu_ane;
	private String de_det;
	private byte[] doc_pdf;
	private String extension;
		
	public Anexo(String nuEmision, String nuAnnio, String nuAnexo,
			String nombreAnexo) {
		super();
		this.nu_emi = nuEmision;
		this.nu_ann = nuAnnio;
		this.nu_ane = nuAnexo;
		this.de_det = nombreAnexo;
	}
	
	public Anexo() {		
		super();
	}

	public String getNu_emi() {
		return nu_emi;
	}

	public void setNu_emi(String nu_emi) {
		this.nu_emi = nu_emi;
	}

	public String getNu_ann() {
		return nu_ann;
	}

	public void setNu_ann(String nu_ann) {
		this.nu_ann = nu_ann;
	}

	public String getNu_ane() {
		return nu_ane;
	}

	public void setNu_ane(String nu_ane) {
		this.nu_ane = nu_ane;
	}

	public String getDe_det() {
		return de_det;
	}

	public void setDe_det(String de_det) {
		this.de_det = de_det;
	}

	public byte[] getDoc_pdf() {
		return doc_pdf;
	}

	public void setDoc_pdf(byte[] doc_pdf) {
		this.doc_pdf = doc_pdf;
	}

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}
	
	
}
