import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import java.math.BigDecimal
import groovy.json.JsonOutput
import groovy.json.JsonSlurper

// Utility function
def generateNumber(int length) {
	BigDecimal num = new BigDecimal(Math.random() * Math.pow(10, length)).setScale(0, BigDecimal.ROUND_FLOOR)
	return num.toString().padLeft(length, '0')
}

def sendAndParse(String path, Map params) {
	def response = WS.sendRequest(findTestObject(path, params))
	return new JsonSlurper().parseText(response.getBodyContent().getText())
}

// List untuk menyimpan semua peserta
List<Map> semuaPeserta = []

// Generate data dan request Covering
for (int i = 0; i < 2; i++) {
	String no_rek_pinjaman = generateNumber(15)
	String no_ktp = generateNumber(16)
	double plafon = 25000000.00
	String tglMulaiCov = "25/04/2025"
	String tglAkhirCov = "25/04/2026"
	String tglBentukRek = "25/04/2025"

	GlobalVariable.rekPinjaman = no_rek_pinjaman
	GlobalVariable.noKTP = no_ktp
	GlobalVariable.plafon = plafon
	GlobalVariable.tanggalMulaiCovering = tglMulaiCov
	GlobalVariable.tanggalAkhirCovering = tglAkhirCov
	GlobalVariable.tanggalPembentukanRekening = tglBentukRek

	// Covering Simulation
	def jsonSim = sendAndParse(
		'FID Program Request/CoveringSimulation/FID10485', 
		[noKtp: no_ktp,
		tglMulaiCov: tglMulaiCov,
		tglAkhirCov: tglAkhirCov,
		plafon: plafon])
	println "Response Simulation:\n${JsonOutput.prettyPrint(JsonOutput.toJson(jsonSim))}"
	
	// Covering Validation
	def jsonVal = sendAndParse('FID Program Request/CoveringValidation/FID10485',
		[noKtp: no_ktp,
		norekpin: no_rek_pinjaman,
		plafon: plafon,
		tglMulaiCov: tglMulaiCov,
		tglAkhirCov: tglAkhirCov,
		tglBentukRek: tglBentukRek])
	println "Response Validation:\n${JsonOutput.prettyPrint(JsonOutput.toJson(jsonVal))}"
	
	// Covering Flag
	def jsonFlag = sendAndParse('FID Program Request/CoveringFlag/FID10485',
		[noKtp: no_ktp,
		norekpin: no_rek_pinjaman])
	println "Response Flag:\n${JsonOutput.prettyPrint(JsonOutput.toJson(jsonFlag))}"

	// Simpan data peserta
	semuaPeserta << [
		nomorPeserta: jsonFlag.NomorPeserta?.toString(),
		noRek       : no_rek_pinjaman,
		noKtp       : no_ktp
	]
}

// Cetak semua Nomor Peserta
println "\n=== DAFTAR NOMOR PESERTA ==="
semuaPeserta.eachWithIndex { p, idx ->
	println "${idx + 1}. NomorPeserta: ${p.nomorPeserta} | NoRek: ${p.noRek} | NoKTP: ${p.noKtp}"
}
