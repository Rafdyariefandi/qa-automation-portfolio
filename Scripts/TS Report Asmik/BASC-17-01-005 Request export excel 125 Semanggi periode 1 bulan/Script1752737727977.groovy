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

WebUI.callTestCase(findTestCase('TS Report Asmik/BASC-17-01-004 Request export excel semua cabang periode 1 tahun'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.scrollToElement(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/labelFormRequest'), 0)

WebUI.delay(1)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/dropdownSemuaProgram'), 
    '7', true)

WebUI.delay(1)

WebUI.click(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/dropdownCabangBrins'))

WebUI.delay(1)

WebUI.setText(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/fieldSearchCabangBrins'), '125')

WebUI.delay(1)

WebUI.sendKeys(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/fieldSearchCabangBrins'), Keys.chord(
        Keys.ENTER))

WebUI.delay(1)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/dropdownBulanAwal'), 
    '01', true)

WebUI.delay(1)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/dropdownTahunAwal'), 
    '2025', true)

WebUI.delay(1)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/dropdownBulanAkhir'), 
    '01', true)

WebUI.delay(1)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/dropdownTahunAkhir'), 
    '2025', true)

WebUI.delay(1)

WebUI.click(findTestObject('Page Reporting - Covering (Form Request)/buttonRequestExportExcel'))

WebUI.delay(1)