package pe.gob.segdi.iotramitesgd.dao.impl.cons;

/**
 * Objeto : PersonaConst.java.
 * Descripción : Clase para los script SQL.
 * Fecha de Creación : 02/03/2018.
 * Autor : Arturo Delgado.
 * <p>
 * ------------------------------------------------------------------------
 * Modificaciones
 * Fecha            Nombre                     Descripción
 * ------------------------------------------------------------------------
 * XXXXXXXXX       XXXXXXXXX                 XXXXXXXXXXXXXXXXXX.
 */
public final class ReporteConst {

    /**
     *
     */

    public static String GET_BANDEJA_DESPACHO = getBandejaDespacho();
    public static String GET_BANDEJA_DESPACHO_TOTAL_ENVIADOS = getBandejaDespachoTotalEnviados();
    public static String GET_BANDEJA_RECEPCION = getBandejaRecepcion();
    public static String GET_BANDEJA_RECEPCION_TOTAL_RECEPCIONADOS = getBandejaRecepcionTotalRecepcionados();
    public static String GET_BANDEJA_DESPACHO_POR_FECHA = getBandejaDespachoXFecha();
    public static String GET_BANDEJA_RECEPCION_POR_FECHA = getBandejaRecepcionXFecha();
    public static String GET_PEDIENTES_POR_MES_BANDEJA_DESPACHO = getDocumentosPendientesPorMesBandejaDespacho();
    public static String GET_PEDIENTES_POR_MES_BANDEJA_RECEPCION = getDocumentosPendientesPorMesBandejaRecepcion();


    static String getBandejaDespacho() {
        StringBuilder sql = new StringBuilder();
        sql.append("  SELECT SUM(X.CANTIDAD) AS CANTIDAD, X.CFLGEST from (").
                append("  SELECT").
                append("  COUNT(CFLGEST) AS CANTIDAD,").
                append(" '01' AS CFLGEST ").
                append("  FROM IDOSGD.IOTDTC_DESPACHO").
                append("  WHERE CFLGEST= 'P' AND CAST(YEAR(DFECREG) AS VARCHAR(4)) = ? AND CFLGANU <> 'S' ) X").
                append("  GROUP BY X.CFLGEST ").
                append("  UNION ").
                append("  SELECT SUM(X.CANTIDAD) AS CANTIDAD, X.CFLGEST from (").
                append("  SELECT").
                append("  COUNT(CFLGEST) AS CANTIDAD,").
                append("  '02' AS CFLGEST ").
                append("  FROM IDOSGD.IOTDTC_DESPACHO ").
                append("  WHERE CFLGEST= 'E' AND CAST(YEAR(DFECREG) AS VARCHAR(4)) = ? AND CFLGANU <> 'S' ) X").
                append("  GROUP BY X.CFLGEST ").
                append("  UNION ").
                append("   SELECT SUM(X.CANTIDAD) AS CANTIDAD, X.CFLGEST from (").
                append("  SELECT").
                append("  COUNT(CFLGEST) AS CANTIDAD,").
                append("  '03' AS CFLGEST ").
                append("  FROM IDOSGD.IOTDTC_DESPACHO ").
                append("  WHERE CFLGEST IN ('R','O','S') AND CAST(YEAR(DFECREG) AS VARCHAR(4)) = ? AND CFLGANU <> 'S' ) X").
                append("  GROUP BY X.CFLGEST ").
                append("  ORDER BY CFLGEST ASC");

        return sql.toString();
    }

    static String getBandejaRecepcion() {
        StringBuilder sql = new StringBuilder();
        sql.append("  SELECT SUM(X.CANTIDAD) AS CANTIDAD, X.CFLGEST from (").
                append("  SELECT").
                append("  COUNT(CFLGEST) AS CANTIDAD,").
                append(" '01' AS CFLGEST ").
                append("  FROM IDOSGD.IOTDTC_RECEPCION").
                append("  WHERE CFLGEST= 'P' AND CAST(YEAR(DFECREG) AS VARCHAR(4)) = ? AND CFLGANU <> 'S' ) X").
                append("  GROUP BY X.CFLGEST ").
                append("  UNION ").
                append("  SELECT SUM(X.CANTIDAD) AS CANTIDAD, X.CFLGEST from (").
                append("  SELECT").
                append("  COUNT(CFLGEST) AS CANTIDAD,").
                append("  '02' AS CFLGEST ").
                append("  FROM IDOSGD.IOTDTC_RECEPCION ").
                append("  WHERE CFLGEST IN ('R','O') AND CAST(YEAR(DFECREG) AS VARCHAR(4)) = ? AND CFLGANU <> 'S' ) X").
                append("  GROUP BY X.CFLGEST ").
                append("  ORDER BY CFLGEST ASC");

        return sql.toString();
    }

    static String getBandejaDespachoTotalEnviados() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT").
                append(" COUNT(CFLGEST) AS CANTIDAD,  RIGHT(REPLICATE('0', 2) + CAST(MONTH(DFECREG) AS VARCHAR(2)), 2) VMES").
                append(" FROM IDOSGD.IOTDTC_DESPACHO").
                append(" WHERE").
                append(" CFLGEST IN ('E','R') AND").
                append(" CAST(YEAR(DFECREG) AS VARCHAR(4)) = ?").
                append(" GROUP BY RIGHT(REPLICATE('0', 2) + CAST(MONTH(DFECREG) AS VARCHAR(2)), 2) ").
                append(" ORDER BY RIGHT(REPLICATE('0', 2) + CAST(MONTH(DFECREG) AS VARCHAR(2)), 2) ASC");

        return sql.toString();
    }

    static String getBandejaRecepcionTotalRecepcionados() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT").
                append(" COUNT(CFLGEST) AS CANTIDAD,  RIGHT(REPLICATE('0', 2) + CAST(MONTH(DFECREG) AS VARCHAR(2)), 2) VMES").
                append(" FROM IDOSGD.IOTDTC_RECEPCION").
                append(" WHERE").
                append(" CFLGEST IN ('R','O') AND").
                append(" CAST(YEAR(DFECREG) AS VARCHAR(4)) = ?").
                append(" GROUP BY RIGHT(REPLICATE('0', 2) + CAST(MONTH(DFECREG) AS VARCHAR(2)), 2) ").
                append(" ORDER BY RIGHT(REPLICATE('0', 2) + CAST(MONTH(DFECREG) AS VARCHAR(2)), 2) ASC");

        return sql.toString();
    }

    static String getBandejaDespachoXFecha() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT").
                append(" COUNT(CFLGEST) AS CANTIDAD, CFLGEST FROM IDOSGD.IOTDTC_DESPACHO").
                append(" WHERE").
                append(" DFECREG BETWEEN TO_DATE(?,'dd/mm/YY') AND TO_DATE(?,'dd/mm/YY') +1").
                append(" GROUP BY CFLGEST");
        return sql.toString();
    }

    static String getBandejaRecepcionXFecha() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT").
                append(" COUNT(CFLGEST) AS CANTIDAD, CFLGEST FROM IDOSGD.IOTDTC_RECEPCION").
                append(" WHERE").
                append(" DFECREG BETWEEN TO_DATE(?,'dd/mm/YY') AND TO_DATE(?,'dd/mm/YY') +1").
                append(" GROUP BY CFLGEST");
        return sql.toString();
    }

    static String getDocumentosPendientesPorMesBandejaDespacho() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT").
                append(" COUNT(CFLGEST) AS CANTIDAD, CFLGEST, TO_CHAR(DFECREG,'yyyy') ANIO, TO_CHAR(DFECREG,'MM') MES").
                append(" FROM IDOSGD.IOTDTC_DESPACHO").
                append(" WHERE").
                append(" CFLGEST = 'P' AND").
                append(" TO_CHAR(DFECREG,'yyyy') = ?").
                append(" GROUP BY CFLGEST, TO_CHAR(DFECREG,'yyyy-MM'),  TO_CHAR(DFECREG,'yyyy') , TO_CHAR(DFECREG,'MM')").
                append(" ORDER BY TO_CHAR(DFECREG,'MM') ASC");
        return sql.toString();
    }

    static String getDocumentosPendientesPorMesBandejaRecepcion() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT").
                append(" COUNT(CFLGEST) AS CANTIDAD, CFLGEST, TO_CHAR(DFECREG,'yyyy') ANIO, TO_CHAR(DFECREG,'MM') MES").
                append(" FROM IDOSGD.IOTDTC_RECEPCION").
                append(" WHERE").
                append(" CFLGEST = 'P' AND").
                append(" TO_CHAR(DFECREG,'yyyy') = ?").
                append(" GROUP BY CFLGEST, TO_CHAR(DFECREG,'yyyy-MM'),  TO_CHAR(DFECREG,'yyyy') , TO_CHAR(DFECREG,'MM')").
                append(" ORDER BY TO_CHAR(DFECREG,'MM') ASC");
        return sql.toString();
    }


}
