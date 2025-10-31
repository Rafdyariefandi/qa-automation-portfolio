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
import com.kms.katalon.core.testobject.ConditionType as ConditionType

WebUI.callTestCase(findTestCase('TS Report Asmik/BASC-17-01-007 Filter tipe report Covering summary product Asuransi Mikro'), 
    [:], FailureHandling.STOP_ON_FAILURE)

WebUI.scrollToElement(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/labelFormRequest'), 0)

WebUI.delay(1)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page Reporting - Covering (Form Request)/dropdownSemuaProgram'), 
    '4', true)

WebUI.delay(1)

TestObject opsiCovering = new TestObject().addProperty('xpath', ConditionType.EQUALS, '//li[contains(text(),\'Covering Summary\')]')

boolean tidakAda = !(WebUI.waitForElementPresent(opsiCovering, 3, FailureHandling.OPTIONAL))

if (tidakAda) {
    WebUI.comment('✅ Validasi sukses: \'Covering Summary\' tidak muncul.')
} else {
    WebUI.comment('❌ Validasi gagal: \'Covering Summary\' muncul padahal tidak boleh.')
}

WebUI.delay(1)

