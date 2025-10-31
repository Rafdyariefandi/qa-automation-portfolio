<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>FID10485</name>
   <tag></tag>
   <elementGuidId>712c542a-dfd7-4db0-bb2b-9ae01b4e6637</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>0</connectionTimeout>
   <followRedirects>true</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n    \&quot;FIDProgram\&quot;: 10485,\n    \&quot;RequestId\&quot;: \&quot;001053075211\&quot;,\n    \&quot;NomorPeserta\&quot;:\&quot;${NomorPeserta}\&quot;,\n    \&quot;NamaPeserta\&quot;: \&quot;Rafdy QA Tester\&quot;,\n    \&quot;NomorRekeningPinjaman\&quot;:\&quot;${no_rek_pinjaman}\&quot;,\n    \&quot;AngsuranTellerID\&quot;:\&quot;${TellerId}\&quot;,\n    \&quot;AngsuranJournalSequence\&quot;: \&quot;${Sequence}\&quot;,\n    \&quot;AngsuranTanggal\&quot;: \&quot;${TanggalAngsuran}\&quot;,\n    \&quot;AngsuranPokok\&quot;: ${AngsuranPokok},\n    \&quot;AngsuranBunga\&quot;: 0,\n    \&quot;AngsuranDenda\&quot;: 0,\n    \&quot;FIDJenisSubrogasi\&quot;: ${IdJenisSubro},\n    \&quot;JenisSubrogasi\&quot;: \&quot;${JenisSubro}\&quot;,\n    \&quot;ClaimSource\&quot;: \&quot;BRISURF\&quot;\n}&quot;,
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
      <webElementGuid>de4e2735-04be-42b9-a738-9134e7b14981</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>PostmanRuntime/7.32.2</value>
      <webElementGuid>f33d2e8c-af8b-44d3-9e08-43cacfdbd7f6</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>*/*</value>
      <webElementGuid>219aef57-5387-4527-b1d9-0880e8a97d23</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept-Encoding</name>
      <type>Main</type>
      <value>gzip, deflate, br</value>
      <webElementGuid>6a3b15a7-5bc4-4eb4-a585-70fb74772a8d</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Connection</name>
      <type>Main</type>
      <value>keep-alive</value>
      <webElementGuid>8487f4c4-0894-47d3-b48c-b191f87ab586</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>9.7.5</katalonVersion>
   <maxResponseSize>0</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>https://dev-brisurf.brins.co.id/BRISURF/SubrogationValidation</restUrl>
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
      <id>0ee82861-36f1-4d14-a1eb-e42cd2327946</id>
      <masked>false</masked>
      <name>no_rek_pinjaman</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>0aded427-a2b4-4162-b820-6ae905561851</id>
      <masked>false</masked>
      <name>NomorPeserta</name>
   </variables>
   <variables>
      <defaultValue>0</defaultValue>
      <description></description>
      <id>55ed77b6-7be2-40e3-a990-3b0b1a24f579</id>
      <masked>false</masked>
      <name>AngsuranPokok</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>c6dbf612-cbf0-441f-95df-a40bbb4171ac</id>
      <masked>false</masked>
      <name>JenisSubro</name>
   </variables>
   <variables>
      <defaultValue>0</defaultValue>
      <description></description>
      <id>e85bc99d-d027-431c-9473-6abecaac9084</id>
      <masked>false</masked>
      <name>IdJenisSubro</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>abfba098-9169-49de-8b8d-54bc43560441</id>
      <masked>false</masked>
      <name>TanggalAngsuran</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>779bb1b4-a28a-481c-9eeb-85a4b19ab4f3</id>
      <masked>false</masked>
      <name>Sequence</name>
   </variables>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>e79ab29f-dbd4-4771-bc01-89ae33f5ffd1</id>
      <masked>false</masked>
      <name>TellerId</name>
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
