import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import internal.GlobalVariable as GlobalVariable
import java.math.BigDecimal as BigDecimal
import groovy.json.JsonOutput as JsonOutput
import groovy.json.JsonSlurper as JsonSlurper
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.RequestObject as RequestObject
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent as HttpTextBodyContent
import com.kms.katalon.core.testobject.TestObjectProperty as TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType as ConditionType

// Utility: Generate number dengan panjang tertentu
// Utility: Generate random alphanumeric
// Utility: Generate sequence Number
// Utility: Kirim request dengan JSON body
// Set headers
// Set JSON body
// List hasil
List<Map> semuaPeserta = []

// Loop peserta
for (int i = 0; i < 5; i++) {
    String NoRekPinjaman = '530594351972927'

    String NomorPeserta = '0000P.05035.2025.10.00022.4C.2.N'

    String TellerID = generateNumber(7)

    String Sequence = generateSequence()

    String TanggalAngsuran = '20/12/2025'

    String AngsuranPokok = '4000000'

    String IdJenisSubro = '5'

    String JenisSubro = 'Setoran Debitur POJK'

    String UrutanPengajuan = String.valueOf(i + 4)

    GlobalVariable.rekPinjaman = NoRekPinjaman

    GlobalVariable.tellerId = TellerID

    GlobalVariable.Sequence = Sequence

    // Request Subrogation Validation
    def reqSubVal = [('FIDProgram') : 10487, ('RequestId') : '001053075211', ('NomorPeserta') : NomorPeserta, ('NamaPeserta') : 'Rafdy QA Tester'
        , ('NomorRekeningPinjaman') : NoRekPinjaman, ('AngsuranTellerID') : TellerID, ('AngsuranJournalSequence') : Sequence
        , ('AngsuranTanggal') : TanggalAngsuran, ('AngsuranPokok') : AngsuranPokok, ('AngsuranBunga') : 0, ('AngsuranDenda') : 0
        , ('FIDJenisSubrogasi') : IdJenisSubro, ('JenisSubrogasi') : JenisSubro, ('ClaimSource') : 'BRISURF']

    def jsonSubVal = sendAndParseJson('FID Program Request/SubrogationValidation/FID10485', reqSubVal)

    // Request Subrogation Flag
    def reqSubFlag = [('FIDProgram') : 10485, ('RequestId') : '001053075211', ('NomorPeserta') : NomorPeserta, ('UrutanPengajuanSubrogasi') : UrutanPengajuan
        , ('TellerID') : TellerID, ('TellerSubrogationDate') : '20/12/2025 00:00:00']

    def jsonSubFlag = sendAndParseJson('FID Program Request/SubrogationFlag/FID10485', reqSubFlag)

    semuaPeserta << [('NomorPeserta') : jsonSubVal.NomorPeserta.toString(), ('NoRek') : NoRekPinjaman, ('TellerID') : TellerID]
}

def generateNumber(int length) {
    BigDecimal num = new BigDecimal(Math.random() * Math.pow(10, length)).setScale(0, BigDecimal.ROUND_FLOOR)

    return num.toString().padLeft(length, '0')
}

def generateRandomString(int length) {
    String chars = 'abcdefghijklmnopqrstuvwxyz0123456789'

    Random random = new Random()

    StringBuilder sb = new StringBuilder()

    (1..length).each({ 
            sb.append(chars.charAt(random.nextInt(chars.length())))
        })

    return sb.toString()
}

def generateSequence() {
    return "${generateRandomString(3)}${generateNumber(3)}-" +
           "${generateRandomString(3)}${generateNumber(3)}-" +
           "${generateRandomString(3)}${generateNumber(3)}"
}

def sendAndParseJson(String path, Map bodyMap) {
    println("===== REQUEST to: $path =====")

    println(JsonOutput.prettyPrint(JsonOutput.toJson(bodyMap)))

    TestObject baseObj = findTestObject(path)

    RequestObject requestObj = new RequestObject()

    requestObj.setRestUrl(baseObj.getRestUrl())

    requestObj.setRestRequestMethod(baseObj.getRestRequestMethod())

    requestObj.setHttpHeaderProperties([new TestObjectProperty('Content-Type', ConditionType.EQUALS, 'application/json')])

    String jsonBody = JsonOutput.toJson(bodyMap)

    requestObj.setBodyContent(new HttpTextBodyContent(jsonBody, 'UTF-8', 'application/json'))

    def response = WS.sendRequest(requestObj)

    println('===== RESPONSE =====')

    def parsedJson = new JsonSlurper().parseText(response.getBodyContent().getText())

    println(JsonOutput.prettyPrint(JsonOutput.toJson(parsedJson)))

    return parsedJson
}

