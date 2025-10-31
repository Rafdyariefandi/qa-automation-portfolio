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

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 1-Birguna Karya-Appv. Confirm by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Neg 1-Birguna Karya-rej. Confirm by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 1-Birguna Karya-Appv. Confirm by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 2-Birguna Karya-Appv. Checker Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Neg 2-Birguna Karya-rej. Checker by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 1-Birguna Karya-Appv. Confirm by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 2-Birguna Karya-Appv. Checker Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 3-Birguna Karya-Appv. Signer Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Neg 3-Birguna Karya-rej. Signer by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 1-Birguna Karya-Appv. Confirm by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 2-Birguna Karya-Appv. Checker Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 3-Birguna Karya-Appv. Signer Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 4-Birguna Karya-Appv. Check Keu Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Neg 4-Birguna Karya-rej. Check Keu Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 1-Birguna Karya-Appv. Confirm by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 2-Birguna Karya-Appv. Checker Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 3-Birguna Karya-Appv. Signer Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 4-Birguna Karya-Appv. Check Keu Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Pos 5-Birguna Karya-Appv. Setuju Keu Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

