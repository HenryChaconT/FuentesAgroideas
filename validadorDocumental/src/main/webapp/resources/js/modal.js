function confirmacionGenerico(){
	$("#InfoDataTitle").html("");
	$("#tipoRpt_modal").html("")
	$('#modalConfirmacionCrud').modal('show');
}

function confirmacionExpDev(){
	$("#InfoDataTitle").html("");
	$("#tipoRpt_modal").html("")
	$('#modalConfirmacionExpedienteDevolucion').modal('show');
}

function confirmacionGenericoHidden(){
	$("#modalConfirmacionCrud #btnConfirmarGeneric").attr("onclick","confirmar()");
	$('#modalConfirmacionCrud').modal('hide');
}

function confirmacionExpDevHidden(){
	$("#modalConfirmacionExpedienteDevolucion #btnConfirmarGeneric").attr("onclick","confirmar()");
	$('#modalConfirmacionExpedienteDevolucion').modal('hide');
}

function confirmacionCerraSession(){
	 $("#InfoDataTitle").html();
	 $("#tipoRpt_modal").html();
	 $('#modalConfirmacion').modal('show');
}
// function cancelarModal(){
// 	$('#modalConfirmacion').hidden();
// };

function cancelarModalSearch(){
	$('#modalExpdienteSearch').modal('hide');
};

function confirmacionGenericoExportar(subTitle,tipo){
	$("#txt_confir_de_exp").html(subTitle);
	$("#tipoRpt_modal_exp").val(tipo);
	$('#modalConfirmacionExpor').modal('show');
}


function modalConfirmacionExporHidden(){
	if ($("#tipoRpt_modal_exp").val()=="2") {
		$('#busqueda-container #id_reporte_RFID').prop('selectedIndex',0);
	}
	$('#modalConfirmacionExpor').modal('hide');
}

function confirmacionGenericoHiddenExp(){
	$('#modalConfirmacionExpor').modal('hide');
}
function modalVerdocumento(){
	$('#modalVerdocumento').modal('show');
}