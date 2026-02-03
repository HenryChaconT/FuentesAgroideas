package pe.gob.segdi.validadorDocumental.util.validator;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;

import javax.faces.context.FacesContext;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//import org.jboss.logging.Logger;
/**
* Resumen.
* Objeto : Utilitarios.
* Descripción : Contiene los métodos de uso común para todas las clases que forman parte del proyecto.
* Fecha de Creación : 02/03/2018.
* Autor : Arturo Delgado.
* ------------------------------------------------------------------------
* Modificaciones
* Fecha            Nombre                     Descripción
* ------------------------------------------------------------------------
* 
*/

public class Utilitarios {
	private static Logger depurador = LoggerFactory.getLogger(Utilitarios.class.getName());
    
    /**
     * Obtiene el valor de un archivo properties.
     * @param archivo Nombre del archivo properties, tipo String.
     * @param dato Identificador de la linea del properties, tipo String.
     * @return variable Cadena obtenida del propwerties, tipo String.
     * @throws Exception Retorna mensaje de errror.
     */
     public static String ObtenerDatosProperties(String archivo, String dato) {
        String variable = "";
        try {												//pe.gob.segdi.validadorDocumental.messageresource
            ResourceBundle bundle = ResourceBundle.getBundle("pe.gob.segdi.validadorDocumental.messageresource."+archivo);
            variable = bundle.getString(dato);
        } catch (Exception e) {
        	e.printStackTrace();
        }
        return variable;
     }
     
    
}
