<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>FID10486</name>
   <tag></tag>
   <elementGuidId>8e4e4876-2bc8-409b-946d-7ccc9daa87c6</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>0</connectionTimeout>
   <followRedirects>true</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n    \&quot;FIDProgram\&quot;: 10486,\n    \&quot;NomorRekeningPinjaman\&quot;: \&quot;${norekpin}\&quot;,\n    \&quot;NomorRekeningSimpanan\&quot;: null,\n    \&quot;FIDAgunan\&quot;: 0,\n    \&quot;FIDCashVault\&quot;: 0,\n    \&quot;FIDCashPickup\&quot;: 0,\n    \&quot;NomorIdentitas\&quot;: \&quot;${noKtp}\&quot;,\n    \&quot;UrutanPengajuan\&quot;: 1,\n    \&quot;ChannelUniqueKeyId\&quot;: \&quot;\&quot;,\n    \&quot;ChannelUniqueKey\&quot;: \&quot;\&quot;,\n    \&quot;TellerID\&quot;: \&quot;0206891\&quot;,\n    \&quot;OriginalTellerPremiumDate\&quot;: \&quot;06\\/06\\/2024 10:29:18\&quot;,\n    \&quot;TellerPremiumDate\&quot;: \&quot;06\\/06\\/2024 10:29:18\&quot;,\n    \&quot;OriginalTellerFeeDate\&quot;: \&quot;06\\/06\\/2024 10:29:18\&quot;,\n    \&quot;TellerFeeDate\&quot;: \&quot;01\\/01\\/1900 00:00:00\&quot;,\n    \&quot;RequestId\&quot;: \&quot;025992918251\&quot;\n}&quot;,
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
      <webElementGuid>d6a18a1c-ad5c-4ed4-8614-6667f2e1862a</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>User-Agent</name>
      <type>Main</type>
      <value>PostmanRuntime/7.32.2</value>
      <webElementGuid>00f1ae5e-faf3-48fa-b957-3013d1d37bc8</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>*/*</value>
      <webElementGuid>bab50c0c-14b9-431c-9181-3e0078f02c64</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept-Encoding</name>
      <type>Main</type>
      <value>gzip, deflate, br</value>
      <webElementGuid>d3be7b34-16a5-4621-b5ef-a7ab58d3f9eb</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Connection</name>
      <type>Main</type>
      <value>keep-alive</value>
      <webElementGuid>e3b6b974-720f-405c-8ad8-7f0b1226fcc3</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>9.7.5</katalonVersion>
   <maxResponseSize>0</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>https://dev-brisurf.brins.co.id/BRISURF/CoveringFlag</restUrl>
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
      <id>546abc2a-5c1c-4be3-a561-642633db1381</id>
      <masked>false</masked>
      <name>norekpin</name>
   </variables>
   <variables>
      <defaultValue>0</defaultValue>
      <description></description>
      <id>8ef5ac81-ba5a-4c62-b582-2d4a9555f784</id>
      <masked>false</masked>
      <name>noKtp</name>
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
