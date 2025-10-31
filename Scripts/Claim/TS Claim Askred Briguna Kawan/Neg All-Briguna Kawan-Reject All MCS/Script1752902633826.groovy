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

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 1-Briguna Kawan-Appv. Confirm by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Neg 1-Birguna Kawan-rej. Confirm by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 1-Briguna Kawan-Appv. Confirm by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 2-Briguna Kawan-Appv. Checker by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Karya/Neg 2-Birguna Karya-rej. Checker by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 1-Briguna Kawan-Appv. Confirm by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 2-Briguna Kawan-Appv. Checker by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 3-Briguna Kawan-Appv. Signer by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Neg 3-Birguna Kawan-rej. Signer by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 1-Briguna Kawan-Appv. Confirm by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 2-Briguna Kawan-Appv. Checker by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 3-Briguna Kawan-Appv. Signer by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 4-Briguna Kawan-Appv.Check Keu Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Neg 4-Birguna Kawan-rej. Check Keu Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(0)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 1-Briguna Kawan-Appv. Confirm by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 2-Briguna Kawan-Appv. Checker by Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 3-Briguna Kawan-Appv. Signer by Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 4-Briguna Kawan-Appv.Check Keu Pusat'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.callTestCase(findTestCase('Claim/TS Claim Askred Briguna Kawan/Pos 5-Briguna Kawan-Appv. Setuju Keu Pusat'), [:], 
    FailureHandling.STOP_ON_FAILURE)

