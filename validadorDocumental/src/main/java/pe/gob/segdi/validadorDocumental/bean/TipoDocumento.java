package pe.gob.segdi.validadorDocumental.bean;

import java.io.Serializable;

public class TipoDocumento implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String co_tipo_doc;
	private String desc_tipo_doc;
	
	
	
	
	public String getCo_tipo_doc() {
		return co_tipo_doc;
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
	
	
	
	
}
