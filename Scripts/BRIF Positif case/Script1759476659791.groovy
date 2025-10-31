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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://dev-app-bpark.brins.co.id/login')

WebUI.setText(findTestObject('Object Repository/Page_BPARK - Authentication/input_Username_form-control'), 'azkarik')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_BPARK - Authentication/input_Password_form-control'), 'ifKWK3q3ULefsCNaR9F0KA==')

WebUI.sendKeys(findTestObject('Object Repository/Page_BPARK - Authentication/input_Password_form-control'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Object Repository/Page_BPARK - Authentication/div_Login                                  _6dcad6'))

WebUI.setEncryptedText(findTestObject('Object Repository/Page_BPARK - Authentication/input_Password_form-control'), 'kZNclIwIib59CSX3WOp+Kw==')

WebUI.sendKeys(findTestObject('Object Repository/Page_BPARK - Authentication/input_Password_form-control'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Object Repository/Page_BPARK - Authentication/a_Masuk'))

WebUI.setText(findTestObject('Object Repository/Page_Monitoring Data Survey - BRIF/input_External ID_form-control'), '00010028202510080001-20251008113333')

WebUI.click(findTestObject('Object Repository/Page_Monitoring Data Survey - BRIF/button_Cari'))

WebUI.click(findTestObject('Object Repository/Page_Monitoring Data Survey - BRIF/a_Code Survey_btn btn-sm btn-primary text-white'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Putusan Survey --          _ce26fa'), 
    'approve', true)

WebUI.click(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Tanggal Kadaluarsa_form-control flatp_a9a60f'))

WebUI.click(findTestObject('Object Repository/Page_Survey Feedback - BRIF/span_30'))

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Nama Surveyor_form-control'), 'QA Testing prepare UAT')

WebUI.click(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Nama Surveyor_form-control'))

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Nama Supervisor Surveyor_form-control'), 
    'QA Testing prepare UAT')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Tanggal Survey_form-control flatpickr_746f95'), 
    '')

WebUI.click(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Tanggal Survey_form-control flatpickr_746f95'))

WebUI.click(findTestObject('Object Repository/Page_Survey Feedback - BRIF/span_1'))

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Lokasi_form-control'), 'QA Testing prepare UAT')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Lokasi_form-control'), 'QA Testing prepare UAT')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Alamat Lokasi Survey_form-control'), 'QA Testing prepare UAT')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Input Nama Brand Kendaraan --    _468b21'), 
    'DODGE', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Input Nama Model Kendaraan --    _b20583'), 
    'JOURNEY', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Input Tipe Kendaraan --          _074b9a'), 
    'DODGE JOURNEY SXT PLAT 2.4 AT', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Tahun Perakitan_form-control'), '2025')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Warna_form-control'), 'Hitam')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Apakah Warna Sesuai --           _29d50c'), 
    '1', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Kilometer_form-control'), '123')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Jenis Bahan Bakar Kendaraan_19b56d'), 
    'Bensin', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Nama di STNK_form-control'), 'QA Testing prepare UAT')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Alamat di STNK_form-control'), 'QA Testing prepare UAT')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Status Dokumen --          _b95c91'), 
    'Asli', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Status Dokumen --          _b95c91_1'), 
    'Asli', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Status Dokumen --          _b95c91_1_2'), 
    'Asli', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Status Dokumen --          _b95c91_1_2_3'), 
    'Asli', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Status Dokumen --          _1f0a4f'), 
    'Ada', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Status Dokumen --          _1f0a4f_1'), 
    'Ada', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Status Dokumen --          _1f0a4f_1_2'), 
    'Ada', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Status Dokumen --          _1f0a4f_1_2_3'), 
    'Ada', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Status Surat --            _53084b'), 
    'Ada', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Cat Mobil --       _453506'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Cat Mobil_form-control'), 'mengkilap')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi AC --              _8e7c98'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan AC Mobil_form-control'), 'dingin')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Accu --            _bb1aba'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Accu Mobil_form-control'), 
    'nyetrum')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Jok Mobil --       _dbbff3'), 
    'HR', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Jok Mobil_form-control'), 'empuk')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Dashboard Mobil -- _332124'), 
    'Modifikasi', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Dashboard Mobil_form-control'), 
    'keren')

WebUI.click(findTestObject('Object Repository/Page_Survey Feedback - BRIF/div_Kondisi Atap Mobil                     _a8972e'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Atap Mobil --      _65667b'), 
    'TA', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Atap Mobil_form-control'), 
    'racing')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Bumper --          _901655'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Bumper_form-control'), 'modif')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Lampu Besar --     _5050bc'), 
    'HR', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Lampu Besar_form-control'), 
    'terang')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Lampu Sein --      _780966'), 
    'Modifikasi', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Lampu Sein_form-control'), 
    'kencang')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Grill --           _ff0584'), 
    'TA', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Grill_form-control'), 'modif')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Kap Mesin --       _1abd47'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Kap Mesin_form-control'), 'carbon')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Kaca --            _978002'), 
    'Modifikasi', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Kaca_form-control'), 'cemerlang')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Pintu --           _8af66b'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Pintu_form-control'), 'kuat')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Kap Bagasi --      _f3c76b'), 
    'TA', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Kap Bagasi_form-control'), 
    'bisa ditutup')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Spakboard --       _109448'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Spakboard_form-control'), 'racing')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Wiper --           _0bce49'), 
    'TA', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Wiper_form-control'), 'kencang')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Ban Mobil Utama -- _c78d49'), 
    'HR', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Ban Mobil Utama_form-control'), 
    'racing')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Ban Serep Velg --  _fd327e'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Ban Serep Velg_form-control'), 
    'TE37')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Kaca Spion --      _c3f93c'), 
    'Modifikasi', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Kaca Spion_form-control'), 
    'carbon')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Dop Roda Velg --   _2cdc8d'), 
    'TA', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Dop Roda Velg_form-control'), 
    'rays')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Radio Tape LCD --  _0df27c'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Radio Tape LCD_form-control'), 
    'dj panda')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Alarm Remote --    _06d98b'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Alarm Remote_form-control'), 
    'bisa dipencet')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Central Lock --    _3c9392'), 
    'TA', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Central Lock_form-control'), 
    'ngunci')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Kunci Serep --     _5b8c4b'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Kunci Serep_form-control'), 
    'ada')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Power Window --    _0cf508'), 
    'Modifikasi', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Power Window_form-control'), 
    'jalan')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Electric Mirror -- _4e8ea2'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Electric Mirror_form-control'), 
    'nyetrum')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Box Bak Kayu Besi -_d647c3'), 
    'Baik', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Box Bak Kayu Besi_form-control'), 
    'pickup')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi List Pintu Depan Be_3c45cd'), 
    'HR', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan List Pintu Depan Belakang__8fcf3b'), 
    'carbon')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Lampu Sein Spion --_3f916c'), 
    'Modifikasi', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Lampu Sein Spion_form-control'), 
    'terang')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Talang Air --      _49ecb3'), 
    'TA', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Talang Air_form-control'), 
    'payung')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Sasis Roda Depan --_6e4d37'), 
    'Modifikasi', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Sasis Roda Depan_form-control'), 
    'racing')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Sasis Roda Belakang_ad2762'), 
    'Modifikasi', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Sasis Roda Belakang_form-control'), 
    'otista')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Kamera Parkir --   _9deb08'), 
    'TA', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Kamera Parkir_form-control'), 
    'maju')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Sensor Parkir --   _16285f'), 
    'HR', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Sensor Parkir_form-control'), 
    'bunyi')

WebUI.click(findTestObject('Object Repository/Page_Survey Feedback - BRIF/div_Kondisi Pijakan Kaki                   _105462'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Pijakan Kaki --    _ef9acb'), 
    'TA', true)

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Keterangan Pijakan Kaki_form-control'), 
    'kuat')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Perusahaan Pembuat_form-control'), 'QA Testing prepare UAT')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Tipe Kendaraan_form-control'), 'QA Testing prepare UAT')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Kapasitas Kendaraan_form-control'), '12345678')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Satuan Kapasitas_form-control'), 'cc')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Material Kendaraan_form-control'), 'racing system')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Tahun Kendaraan_form-control'), '2028')

WebUI.setText(findTestObject('Object Repository/Page_Survey Feedback - BRIF/input_Jarak Tempuh_form-control'), '7654321')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Mesin Stater Pertam_fe3234'), 
    'Hidup', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Kondisi Interior --        _7d4296'), 
    'Buruk', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih No Rangka Dan Mesin Terliha_444119'), 
    'Buruk', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Bekas Ketrikan --          _1a96cc'), 
    'Ya', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Hasil Survey --            _c35edc'), 
    'Tidak Layak', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Hasil Survey --            _c35edc'), 
    'Layak', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Penilaian Asuransi --      _a9ad6e'), 
    'Layak Cover Asuransi', true)

WebUI.click(findTestObject('Object Repository/Page_Survey Feedback - BRIF/button_Submit                              _259e73'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Survey Feedback - BRIF/select_-- Pilih Jenis Transmisi Kendaraan -_093269'), 
    'AT', true)

WebUI.click(findTestObject('Object Repository/Page_Survey Feedback - BRIF/button_Submit                              _259e73'))

WebUI.setText(findTestObject('Object Repository/Page_Monitoring Data Survey - BRIF/input_External ID_form-control'), '00010028202509290004-20251003092950')

WebUI.click(findTestObject('Object Repository/Page_Monitoring Data Survey - BRIF/button_Cari'))

WebUI.click(findTestObject('Object Repository/Page_Monitoring Data Survey - BRIF/a_Code Survey_btn btn-sm btn-warning text-white'))

WebUI.setText(findTestObject('Object Repository/Page_Upload Hasil Survey - BRIF/input_Alamat Showroom_geolocation'), '00010028202509290004-20251003092950')

WebUI.click(findTestObject('Object Repository/Page_Upload Hasil Survey - BRIF/div_Upload Hasil Survey                    _e4beb9'))

WebUI.setText(findTestObject('Object Repository/Page_Upload Hasil Survey - BRIF/input_Alamat Showroom_geolocation'), 'QA Testing prepare UAT')

WebUI.click(findTestObject('Object Repository/Page_Upload Hasil Survey - BRIF/button_Submit                              _59c571'))

