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

WebUI.callTestCase(findTestCase('TS Brisurf Landing Page/landingPageToHomePage'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 1-KECE-Appv. Confirm by Pusat DUP 3'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Neg 1-KECE-Rej. Check Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 1-KECE-Appv. Confirm by Pusat DUP 3'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 2-KECE-Appv. Checker by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Neg 2-KECE-Rej. Signer Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 1-KECE-Appv. Confirm by Pusat DUP 3'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 2-KECE-Appv. Checker by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 3-KECE-Appv. Signer by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(30)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Neg 3-KECE-Rej. Check Keu Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 1-KECE-Appv. Confirm by Pusat DUP 3'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 2-KECE-Appv. Checker by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 3-KECE-Appv. Signer by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(30)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 4-KECE-Appv. Check Keu Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Neg 4-KECE-Rej. Signer Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 1-KECE-Appv. Confirm by Pusat DUP 3'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 2-KECE-Appv. Checker by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 3-KECE-Appv. Signer by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(30)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 4-KECE-Appv. Check Keu Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Kupedes Kece/Pos 5-KECE-Appv. Setuju Keu Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

