<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>FID10485</name>
   <tag></tag>
   <elementGuidId>ba64c0e0-a4e9-4109-9f7e-52c8dba82911</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>0</connectionTimeout>
   <followRedirects>true</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n    \&quot;RequestId\&quot;: \&quot;133152392616\&quot;,\n    \&quot;FIDProgram\&quot;: 10485,\n    \&quot;TanggalMulaiCovering\&quot;: \&quot;${tglMulaiCov}\&quot;,\n    \&quot;TanggalAkhirCovering\&quot;: \&quot;${tglAkhirCov}\&quot;,\n    \&quot;Plafon\&quot;:  ${plafon},\n    \&quot;FIDKategoriJenisFasilitas\&quot;: 0,\n    \&quot;PlafonSebelumnya\&quot;: 0,\n    \&quot;TanggalMulaiCoveringSebelumnya\&quot;: \&quot;01\\/01\\/1900\&quot;,\n    \&quot;TanggalAkhirCoveringSebelumnya\&quot;: \&quot;01\\/01\\/1900\&quot;,\n    \&quot;KodeJenisPenggunaan\&quot;: \&quot;\&quot;,\n    \&quot;JangkaWaktu\&quot;: \&quot;12\&quot;,\n    \&quot;KodePosAgunan\&quot;: \&quot;\&quot;,\n    \&quot;TahunAgunan\&quot;: 0,\n    \&quot;FlagPasar\&quot;: 2,\n    \&quot;KodePasar\&quot;: \&quot;\&quot;,\n    \&quot;RangkaBangunan\&quot;: \&quot;\&quot;,\n    \&quot;PenutupAtap\&quot;: \&quot;\&quot;,\n    \&quot;BahanLantai\&quot;: \&quot;\&quot;,\n    \&quot;BahanDinding\&quot;: \&quot;\&quot;,\n    \&quot;JumlahLantai\&quot;: 0,\n    \&quot;NominalObjekPertanggungan\&quot;: 0,\n    \&quot;PlatNomorKendaraan\&quot;: \&quot;\&quot;,\n    \&quot;KodeJenisKendaraan\&quot;: \&quot;\&quot;,\n    \&quot;TanggalLahir\&quot;: \&quot;02\\/01\\/1999\&quot;,\n    \&quot;NomorIdentitas\&quot;: \&quot;${noKtp}\&quot;,\n    \&quot;NamaPeserta\&quot;: \&quot;Rafdy QA Tester\&quot;,\n    \&quot;TempatLahir\&quot;: \&quot;Kebayoran Lama\&quot;,\n    \&quot;NomorHP\&quot;: \&quot;08121320511\&quot;,\n    \&quot;Alamat1\&quot;: \&quot;Jl. Qa Tester baru\&quot;,\n    \&quot;CIF\&quot;: \&quot;AQO5599\&quot;,\n    \&quot;MakerBranch\&quot;: \&quot;504\&quot;,\n    \&quot;ListRekeningByCIF\&quot;: [],\n    \&quot;AdditionalInformation1\&quot;: \&quot;K566\&quot;,\n    \&quot;AdditionalInformation2\&quot;: \&quot;\&quot;,\n    \&quot;AdditionalInformation3\&quot;: \&quot;\&quot;,\n    \&quot;AdditionalInformation4\&quot;: \&quot;\&quot;\n}&quot;,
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
      <webElementGuid>bbadc22d-88b4-4aa9-98a4-1f09ebe14eff</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>PostmanRuntime/7.32.2</value>
      <webElementGuid>26e45512-dbdb-4592-b06e-9e46beb4e58f</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>*/*</value>
      <webElementGuid>d30e550d-6ea3-4b60-880f-e1908ed42abc</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept-Encoding</name>
      <type>Main</type>
      <value>gzip, deflate, br</value>
      <webElementGuid>2a23c111-fd88-4e35-8a7d-45a245ee81cf</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Connection</name>
      <type>Main</type>
      <value>keep-alive</value>
      <webElementGuid>19813a00-f3c1-4b82-a872-956249e70801</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>9.7.5</katalonVersion>
   <maxResponseSize>0</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>https://dev-brisurf.brins.co.id/BRISURF/CoveringSimulation</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>0</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <variables>
      <defaultValue>0</defaultValue>
      <description></description>
      <id>95fed740-186a-4cb8-8389-39ea65ee9b01</id>
      <masked>false</masked>
      <name>noKtp</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.tanggalMulaiCovering</defaultValue>
      <description></description>
      <id>a5ceddb3-15bb-4096-aad8-8a2a484b383c</id>
      <masked>false</masked>
      <name>tglMulaiCov</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.tanggalAkhirCovering</defaultValue>
      <description></description>
      <id>70b7d04a-f205-40cc-88d6-a44896e9ef21</id>
      <masked>false</masked>
      <name>tglAkhirCov</name>
   </variables>
   <variables>
      <defaultValue>GlobalVariable.plafon</defaultValue>
      <description></description>
      <id>a2a9bc9a-f730-47e9-b440-63812c16dc67</id>
      <masked>false</masked>
      <name>plafon</name>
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
