import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.click(findTestObject('Homepage BRISURF/Button Sidebar Claim'))

WebUI.delay(1)

WebUI.click(findTestObject('Homepage BRISURF/Button Sub KUPEDES'))

WebUI.scrollToElement(findTestObject('Homepage BRISURF/Button SubCat KECE'), 0)

WebUI.click(findTestObject('Homepage BRISURF/Button SubCat KECE'))

WebUI.delay(1)

WebUI.setText(findTestObject('Page Claim All Product/Field Filter Nomor Peserta'), '0000P.05035.2025.10.00009.4C.2.N')

WebUI.click(findTestObject('Page Claim All Product/Button Search Filter'))

WebUI.scrollToElement(findTestObject('Page Claim All Product/Button Claim Feedback'), 0)

WebUI.click(findTestObject('Page Claim All Product/Button Claim Feedback'))

WebUI.scrollToElement(findTestObject('Page Claim All Product/Label Keterangan Claim ConPus'), 0)

WebUI.click(findTestObject('Page Claim All Product/Dropdown Kelengkapan Doc ConPus'), FailureHandling.STOP_ON_FAILURE)

WebUI.selectOptionByIndex(findTestObject('Page Claim All Product/Dropdown Kelengkapan Doc ConPus'), 1)

WebUI.click(findTestObject('Page Claim All Product/Dropdown Persetujuan Doc ConPus'), FailureHandling.STOP_ON_FAILURE)

WebUI.selectOptionByIndex(findTestObject('Page Claim All Product/Dropdown Persetujuan Doc ConPus'), 1)

WebUI.setText(findTestObject('Page Claim All Product/Field Nominal Doc ConPus'), '1000000')

WebUI.selectOptionByIndex(findTestObject('Page Claim All Product/Dropdown Keterangan Claim ConPus'), '1')

WebUI.click(findTestObject('Page Claim All Product/Button Kirim Feedback ConPus'))

//WebUI.click(findTestObject('Page Claim All Product/Button Kirim Feedback ConPus'))
WebUI.verifyElementVisible(findTestObject('Page Claim All Product/Pop up status Claim'))

WebUI.click(findTestObject('Page Claim All Product/Button Oke Pop Up'))

WebUI.delay(1)

