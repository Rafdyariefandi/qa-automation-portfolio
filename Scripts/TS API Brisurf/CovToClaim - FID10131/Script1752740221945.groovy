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

List<Map> semuaPeserta = []
List<Map> pesertaBerhasil = []
List<Map> pesertaGagal = []

// Generate data dan request Covering
for (int i = 0; i < 5; i++) {
	String no_rek_pinjaman = generateNumber(15)
	String no_ktp = generateNumber(16)
	double plafon = 1000000.00
	String tglAkad = "20/04/2025"
	String tglAkhirCov = "20/11/2025"
	String tglBentukRek = "20/04/2025"
	GlobalVariable.rekPinjaman = no_rek_pinjaman
	GlobalVariable.noKTP = no_ktp
	GlobalVariable.plafon = plafon
	GlobalVariable.tanggalAkad = tglAkad
	GlobalVariable.tanggalAkhirCovering = tglAkhirCov
	GlobalVariable.tanggalPembentukanRekening = tglBentukRek

println "Generated Rekening Pinjaman: ${no_rek_pinjaman}"
//	println "Generated KTP: ${no_ktp}"
	
	// Covering Validation
	def jsonVal  = sendAndParse('FID Program Request/CoveringValidation/FID10131',
		[noKtp: no_ktp,
		norekpin: no_rek_pinjaman,
		plafon: plafon,
		tglAkad: tglAkad,
		tglAkhirCov: tglAkhirCov,
		tglBentukRek: tglBentukRek
		])
	println "Response Validation:\n${JsonOutput.prettyPrint(JsonOutput.toJson(jsonVal))}"
	
	// Covering Flag
	def jsonFlag = sendAndParse('FID Program Request/CoveringFlag/FID10131',
		[noKtp: no_ktp,
		norekpin: no_rek_pinjaman])
	println "Response Flag:\n${JsonOutput.prettyPrint(JsonOutput.toJson(jsonFlag))}"

	semuaPeserta << [
		nomorPeserta: jsonFlag.NomorPeserta?.toString(),
		noRek       : no_rek_pinjaman,
		noKtp       : no_ktp
	]
}

WebUI.delay(0)

	// Claim Confirmation
semuaPeserta.each { peserta ->
	String tglKolek = "03/08/2025"
	GlobalVariable.tanggalKolek = tglKolek
	def jsonClaim = sendAndParse('FID Program Request/ClaimConfirmation/FID10131',
		[NomorPeserta: peserta.nomorPeserta,
		tglKolek: tglKolek])
	println "Response Claim for ${peserta.nomorPeserta}:\n${JsonOutput.prettyPrint(JsonOutput.toJson(jsonClaim))}"

	if (jsonClaim.ResponseCode == '00') {
		pesertaBerhasil << peserta
	} else {
		pesertaGagal << peserta
	}
}

// 3. Print hasil
println "List NomorPeserta BERHASIL Claim:\n" + 
    pesertaBerhasil.collect { "'${it.nomorPeserta}' - '${it.noRek}'" }.join(", \n")

println "List NomorPeserta GAGAL Claim:\n" + 
    pesertaGagal.collect { "'${it.nomorPeserta}' - '${it.noRek}'" }.join(", \n")

