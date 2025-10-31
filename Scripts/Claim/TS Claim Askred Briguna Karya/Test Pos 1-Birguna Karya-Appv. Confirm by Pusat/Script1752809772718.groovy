import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

// Daftar nomor peserta yang mau di-loop
List<String> nomorPesertaList = [
    '0000I.00953.2025.08.00181.7Y.2.N',
    '0000I.00953.2025.08.00182.7Y.2.N',
    '0000I.00953.2025.08.00183.7Y.2.N',
    '0000I.00953.2025.08.00184.7Y.2.N',
    '0000I.00953.2025.08.00185.7Y.2.N'
]

// Loop untuk setiap nomor peserta
for (String nomorPeserta : nomorPesertaList) {

    println("Proses untuk Nomor Peserta: $nomorPeserta")

    // Navigasi ke menu Claim
    WebUI.click(findTestObject('Homepage BRISURF/Button Sidebar Claim'))
    WebUI.delay(1)
    WebUI.click(findTestObject('Homepage BRISURF/Button Sub BRIGUNA'))
    WebUI.delay(1)
    WebUI.click(findTestObject('Homepage BRISURF/Button SubCat BRIGUNA KARYA'))
    WebUI.delay(1)

    // Isi filter Nomor Peserta
    WebUI.setText(findTestObject('Page Claim All Product/Field Filter Nomor Peserta'), nomorPeserta)
    WebUI.click(findTestObject('Page Claim All Product/Button Search Filter'))

    // Proses Claim Feedback
    WebUI.scrollToElement(findTestObject('Page Claim All Product/Button Claim Feedback'), 0)
    WebUI.click(findTestObject('Page Claim All Product/Button Claim Feedback'))
    WebUI.scrollToElement(findTestObject('Page Claim All Product/Label Keterangan Claim ConPus'), 0)

    WebUI.click(findTestObject('Page Claim All Product/Dropdown Kelengkapan Doc ConPus'), FailureHandling.STOP_ON_FAILURE)
    WebUI.selectOptionByIndex(findTestObject('Page Claim All Product/Dropdown Kelengkapan Doc ConPus'), 1)

    WebUI.click(findTestObject('Page Claim All Product/Dropdown Persetujuan Doc ConPus'), FailureHandling.STOP_ON_FAILURE)
    WebUI.selectOptionByIndex(findTestObject('Page Claim All Product/Dropdown Persetujuan Doc ConPus'), 1)

    WebUI.setText(findTestObject('Page Claim All Product/Field Nominal Doc ConPus'), '12000000')

    WebUI.selectOptionByIndex(findTestObject('Page Claim All Product/Dropdown Keterangan Claim ConPus'), 1)
    WebUI.click(findTestObject('Page Claim All Product/Button Kirim Feedback ConPus'))

    // Verifikasi pop-up & tutup
    WebUI.verifyElementVisible(findTestObject('Page Claim All Product/Pop up status Claim'))
    WebUI.click(findTestObject('Page Claim All Product/Button Oke Pop Up'))
    WebUI.delay(1)
}
