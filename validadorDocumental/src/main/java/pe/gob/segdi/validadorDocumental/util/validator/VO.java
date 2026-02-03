package pe.gob.segdi.validadorDocumental.util.validator;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class VO {

	/********************************************************************************************
	 * Empty Verification Methods
	 ********************************************************************************************/

	public static boolean isEmpty(Object obj) {
		if ((obj == null) || (obj.toString().trim().length() == 0)) {
			return true;
		}
		return false;
	}

	public static boolean isNull(Object obj) {
		if ((obj == null)) {
			return true;
		}
		return false;
	}

	public static boolean isEmptyList(List<?> obj) {
		if ((obj == null) || (obj.size() == 0)) {
			return true;
		}
		return false;
	}

	public static boolean isObjectsEquals(Object obj, Object object) {
		if (obj.equals(object)) {
			return true;
		}
		return false;
	}

	public static boolean isEquals(String obj, String object) {
		if (obj.equals(object)) {
			return true;
		}
		return false;
	}

	public static String getLike(String obj, Boolean sw) {

		if (sw) {
			return obj;
		} else {
			return "%" + obj + "%";
		}
	}

	public static String getVoid(String obj) {

		if (obj == null) {
			return "";
		} else {
			return obj;
		}
	}


	public static String getEmpty(String obj) {

		if (obj == null) {
			return "";
		} else {
			return obj;
		}
	}

	public static String getString(String obj) {
		if (obj == null) {
			return "";
		} else {
			return obj;
		}
	}

	public static Integer getInteger(Integer obj) {
		if (obj == null) {
			return 0;
		} else {
			return obj;
		}
	}

	// public static void setCodigoFull(SystemObject so) {
	//
	// if(so==null){
	// so= new SystemObject();
	// }
	//
	// if(so.getEO()==null){
	// so.setEO(new SystemEO());
	// }
	//
	// if (so.getEO().getORG()==null){
	// so.getEO().setORG("");
	// }
	//
	// if (so.getEO().getEMP()==null){
	// so.getEO().setEMP("");
	// }
	//
	// if (so.getEO().getSED()==null){
	// so.getEO().setSED("");
	// }
	//
	// if (so.getCodigo()==null){
	// so.setCodigo("");
	// }
	//
	// if (so.getVersion()==null){
	// so.setVersion("");
	// }
	//
	//
	// }

	// public static void setCodigoFullProc(ProcessObject so) {
	//
	// if(so==null){
	// so= new ProcessObject();
	// }
	//
	// if(so.getEO()==null){
	// so.setEO(new SystemEO());
	// }
	//
	// if (so.getEO().getORG()==null){
	// so.getEO().setORG("");
	// }
	//
	// if (so.getEO().getEMP()==null){
	// so.getEO().setEMP("");
	// }
	//
	// if (so.getEO().getSED()==null){
	// so.getEO().setSED("");
	// }
	//
	// if (so.getPeriodo()==null){
	// so.setPeriodo("");
	// }
	//
	// if (so.getCodigo()==null){
	// so.setCodigo("");
	// }
	//
	// if (so.getVersion()==null){
	// so.setVersion("");
	// }
	// }

	// public static void setVoidCodReg(Tabla tabla) {
	//
	// if(tabla==null){
	// tabla= new Tabla();
	// tabla.setCodReg("");
	// }else if (tabla.getCodReg()==null){
	// tabla.setCodReg("");
	// }
	// }

	public static String getParseLike(Object obj, Boolean sw) {
		return isEmpty(obj) ? "%" : getLike(obj.toString(), sw);
	}

	public static Boolean oldLike(String val) {
		if (!isEmpty(val)) {
			return val.equals("%") || val.equals("%%") || val.equals("%%%");
		}
		return false;
	}
	
	/********************************************************************************************
	 * Verification Methods
	 ********************************************************************************************/
	public static boolean validateEmail(String email) {
		final String PATTERN_EMAIL = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"+"[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"; 
        // Compiles the given regular expression into a pattern.
        Pattern pattern = Pattern.compile(PATTERN_EMAIL);
 
        // Match the given input against this pattern
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
 
    }
	
	public static String convertNameFile(String fileNameComplete){
		StringBuilder fileNameFull = new StringBuilder();
		
		String fileName = fileNameComplete.substring(0, fileNameComplete.lastIndexOf("."));
		String extension = fileNameComplete.substring(fileNameComplete.lastIndexOf(".") + 1);
		
		Date fechaHora = new Date();
        
		SimpleDateFormat formatDia = new SimpleDateFormat("dd");
        SimpleDateFormat formatMes = new SimpleDateFormat("MM");
        SimpleDateFormat formatAnio = new SimpleDateFormat("yyyy");
		
        String dia = formatDia.format(fechaHora);
        String mes = formatMes.format(fechaHora).toUpperCase();
        String anio = formatAnio.format(fechaHora);
        
        SimpleDateFormat formatHora = new SimpleDateFormat("HH");
        SimpleDateFormat formatMin = new SimpleDateFormat("mm");
        SimpleDateFormat formatSeg = new SimpleDateFormat("ss");
        
        String hh = formatHora.format(fechaHora);
        String mm = formatMin.format(fechaHora);
        String ss = formatSeg.format(fechaHora);
        
        fileNameFull.append(fileName);
        
        fileNameFull.append("_");
        fileNameFull.append(dia);
        fileNameFull.append("-");
        fileNameFull.append(mes);
        fileNameFull.append("-");
        fileNameFull.append(anio);
        
        fileNameFull.append("_");
        fileNameFull.append(hh);
        fileNameFull.append("-");
        fileNameFull.append(mm);
        fileNameFull.append("-");
        fileNameFull.append(ss);
        fileNameFull.append(".");
        fileNameFull.append(extension);
		
		return fileNameFull.toString();
	}
}
