package pe.gob.segdi.validadorDocumental.bean;

public class SortDescargo implements Comparable<SortDescargo> {
	private String fecharSort;
	private String tipoObjeto;
	private String orden;

	
	public SortDescargo() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getFecharSort() {
		return fecharSort;
	}

	public void setFecharSort(String fecharSort) {
		this.fecharSort = fecharSort;
	}

	
	public String getTipoObjeto() {
		return tipoObjeto;
	}

	public void setTipoObjeto(String tipoObjeto) {
		this.tipoObjeto = tipoObjeto;
	}

	public String getOrden() {
		return orden;
	}

	public void setOrden(String orden) {
		this.orden = orden;
	}

	@Override
	public int compareTo(SortDescargo o) {
		String a=new String(this.getFecharSort());
        String b=new String(o.getFecharSort());
        return b.compareTo(a);
	}

}
