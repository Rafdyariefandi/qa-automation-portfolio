<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>FID10131</name>
   <tag></tag>
   <elementGuidId>06ee43ac-4f07-4c41-8ed3-ca2798cb37a2</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>0</connectionTimeout>
   <followRedirects>true</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n  \&quot;RequestId\&quot;: \&quot;119136810486648\&quot;,\n  \&quot;NomorPeserta\&quot;: \&quot;${NomorPeserta}\&quot;,\n  \&quot;JenisClaim\&quot;: \&quot;Resiko Kolek 3\&quot;,\n  \&quot;NomorHandphoneClaim\&quot;: \&quot;\&quot;,\n  \&quot;TanggalPayoff\&quot;: \&quot;20/11/2022\&quot;,\n  \&quot;StatusRekeningPinjamanClaim\&quot;: 3,\n  \&quot;NominalPayoffSisaPokok\&quot;: 1.00,\n  \&quot;NominalPayoffBungaBerjalan\&quot;: 1,\n  \&quot;NominalPayoffDenda\&quot;: 1,\n  \&quot;NominalPayoffBiayaRupaRupa\&quot;: 0,\n  \&quot;NominalPayoffBiayaLainnya\&quot;: 0,\n  \&quot;NominalPayoffLainLain\&quot;: 0,\n  \&quot;NominalPayoffTotal\&quot;: 100000.00,\n  \&quot;CoveringSource\&quot;: \&quot;BRISURF\&quot;,\n  \&quot;TanggalKolek\&quot;: \&quot;${tglKolek}\&quot;,\n  \&quot;Kolektabilitas\&quot;: 3,\n  \&quot;FIDJenisClaim\&quot;: 1,\n  \&quot;FIDProgram\&quot;: 10131,\n  \&quot;TanggalKejadian\&quot;: \&quot;01/01/1900\&quot;,\n  \&quot;TanggalMeninggal\&quot;: \&quot;01/01/1900\&quot;,\n  \&quot;NomorReferensiDokumen\&quot;: \&quot;BRINS-BGf8HE4N1rTz0J\&quot;,\n  \&quot;NominalKerugian\&quot;: 0,\n  \&quot;NominalKerugianValas\&quot;: 0,\n  \&quot;Currency\&quot;: \&quot;\&quot;,\n  \&quot;NilaiKurs\&quot;: 0,\n  \&quot;TanggalKurs\&quot;: \&quot;1900-01-01 00:00:00\&quot;,\n  \&quot;NomorRekeningTujuanClaim\&quot;: \&quot;\&quot;,\n  \&quot;ListRekeningKoranPinjaman\&quot;: [\n    {\n      \&quot;Tanggal\&quot;: null,\n      \&quot;UraianTransaksi\&quot;: \&quot;SALDO AWAL\&quot;,\n      \&quot;Debet\&quot;: null,\n      \&quot;Kredit\&quot;: null,\n      \&quot;Saldo\&quot;: \&quot;1068152036.00\&quot;\n    },\n    {\n      \&quot;Tanggal\&quot;: null,\n      \&quot;UraianTransaksi\&quot;: \&quot;SALDO AKHIR\&quot;,\n      \&quot;Debet\&quot;: null,\n      \&quot;Kredit\&quot;: null,\n      \&quot;Saldo\&quot;: \&quot;1068152036.00\&quot;\n    }\n  ]\n}&quot;,
  &quot;contentType&quot;: &quot;application/json&quot;,
  &quot;charset&quot;: &quot;UTF-8&quot;
}</httpBodyContent>
   <httpBodyType>text</httpBodyType>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>1dec326e-327b-480b-a6e0-37ccd2d8bf0e</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>PostmanRuntime/7.32.2</value>
      <webElementGuid>1838c18a-c64f-4518-9d9f-4eacf82da2ca</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>*/*</value>
      <webElementGuid>291b0494-d820-4a9b-ade8-a53ff7c66243</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept-Encoding</name>
      <type>Main</type>
      <value>gzip, deflate, br</value>
      <webElementGuid>64a841ec-122d-4748-bdd2-ba66ddf684a2</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Connection</name>
      <type>Main</type>
      <value>CoveringValidation</value>
      <webElementGuid>f476c0b6-0a55-4a68-a820-99362d379bd2</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>9.7.5</katalonVersion>
   <maxResponseSize>0</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>https://dev-brisurf.brins.co.id/BRISURF/ClaimConfirmation</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>0</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>34c35900-3ce3-47d1-b383-c023c4db8804</id>
      <masked>false</masked>
      <name>NomorPeserta</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.tanggalKolek</defaultValue>
      <description></description>
      <id>ec0de690-3e2e-4ca2-bab9-de2bc57a2a5d</id>
      <masked>false</masked>
      <name>tglKolek</name>
   </variables>
   <verificationScript>import static org.assertj.core.api.Assertions.*

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webservice.verification.WSResponseManager

import groovy.json.JsonSlurper
import internal.GlobalVariable as GlobalVariable

RequestObject request = WSResponseManager.getInstance().getCurrentRequest()

ResponseObject response = WSResponseManager.getInstance().getCurrentResponse()</verificationScript>
   <wsdlAddress></wsdlAddress>
</WebServiceRequestEntity>
