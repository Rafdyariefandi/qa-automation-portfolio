import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import internal.GlobalVariable as GlobalVariable
import java.math.BigDecimal
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType

// Utility: Generate number dengan panjang tertentu
def generateNumber(int length) {
    BigDecimal num = new BigDecimal(Math.random() * Math.pow(10, length)).setScale(0, BigDecimal.ROUND_FLOOR)
    return num.toString().padLeft(length, '0')
}

// Utility: Generate random alphanumeric
def generateRandomString(int length) {
    String chars = "abcdefghijklmnopqrstuvwxyz0123456789"
    Random random = new Random()
    StringBuilder sb = new StringBuilder()
    (1..length).each {
        sb.append(chars.charAt(random.nextInt(chars.length())))
    }
    return sb.toString()
}

// Utility: Generate sequence Number
def generateSequence() {
    return "${generateRandomString(3)}${generateNumber(3)}-" +
           "${generateRandomString(3)}${generateNumber(3)}-" +
           "${generateRandomString(3)}${generateNumber(3)}"
}

// Utility: Kirim request dengan JSON body
def sendAndParseJson(String path, Map bodyMap) {
    println "===== REQUEST to: ${path} ====="
    println JsonOutput.prettyPrint(JsonOutput.toJson(bodyMap))

    TestObject baseObj = findTestObject(path)
    RequestObject requestObj = new RequestObject()
    requestObj.setRestUrl(baseObj.getRestUrl())
    requestObj.setRestRequestMethod(baseObj.getRestRequestMethod())

    // Set headers
    requestObj.setHttpHeaderProperties([
        new TestObjectProperty("Content-Type", ConditionType.EQUALS, "application/json")
    ])

    // Set JSON body
    String jsonBody = JsonOutput.toJson(bodyMap)
    requestObj.setBodyContent(new HttpTextBodyContent(jsonBody, "UTF-8", "application/json"))

    def response = WS.sendRequest(requestObj)

    println "===== RESPONSE ====="
    def parsedJson = new JsonSlurper().parseText(response.getBodyContent().getText())
    println JsonOutput.prettyPrint(JsonOutput.toJson(parsedJson))

    return parsedJson
}

// List hasil
List<Map> semuaPeserta = []

// Loop peserta
for (int i = 0; i < 5; i++) {
    String NoRekPinjaman     = '600720028950167'
    String NomorPeserta      = '0000I.00953.2025.09.00044.7Y.2.N'
    String TellerID          = generateNumber(7)
    String Sequence          = generateSequence()
    String TanggalAngsuran   = "20/12/2025"
    String AngsuranPokok     = '1000000'
    String IdJenisSubro      = '5'
    String JenisSubro        = "Setoran Debitur POJK"
    String UrutanPengajuan   = String.valueOf(i + 1)

    GlobalVariable.rekPinjaman = NoRekPinjaman
    GlobalVariable.tellerId    = TellerID
    GlobalVariable.Sequence    = Sequence

    // Request Subrogation Validation
    def reqSubVal = [
        FIDProgram              : 10485,
        RequestId               : "001053075211",
        NomorPeserta            : NomorPeserta,
        NamaPeserta             : "Rafdy QA Tester",
        NomorRekeningPinjaman   : NoRekPinjaman,
        AngsuranTellerID        : TellerID,
        AngsuranJournalSequence : Sequence,
        AngsuranTanggal         : TanggalAngsuran,
        AngsuranPokok           : AngsuranPokok,
        AngsuranBunga           : 0,
        AngsuranDenda           : 0,
        FIDJenisSubrogasi       : IdJenisSubro,
        JenisSubrogasi          : JenisSubro,
        ClaimSource             : "BRISURF"
    ]

    def jsonSubVal = sendAndParseJson('FID Program Request/SubrogationValidation/FID10485', reqSubVal)

    // Request Subrogation Flag
    def reqSubFlag = [
        FIDProgram                : 10485,
        RequestId                 : "001053075211",
        NomorPeserta              : NomorPeserta,
        UrutanPengajuanSubrogasi  : UrutanPengajuan,
        TellerID                  : TellerID,
        TellerSubrogationDate     : "20/12/2025 00:00:00"
    ]

    def jsonSubFlag = sendAndParseJson('FID Program Request/SubrogationFlag/FID10485', reqSubFlag)

    semuaPeserta << [
        NomorPeserta: jsonSubVal.NomorPeserta?.toString(),
        NoRek       : NoRekPinjaman,
        TellerID    : TellerID
    ]
}
