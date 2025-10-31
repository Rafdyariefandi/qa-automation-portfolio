<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description></description>
   <name>FID10486</name>
   <tag></tag>
   <elementGuidId>6dab9e99-26e5-4b82-be98-fac8b5d2390d</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>false</useRalativeImagePath>
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>-1</connectionTimeout>
   <followRedirects>true</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  &quot;text&quot;: &quot;{\n    \&quot;FIDProgram\&quot;: 10486,\n    \&quot;NomorPeserta\&quot;: \&quot;${NomorPeserta}\&quot;,\n    \&quot;StatusRekeningPinjamanRefund\&quot;: 1,\n    \&quot;OutstandingRefund\&quot;: 0,\n    \&quot;TanggalPelunasan\&quot;: \&quot;25\\/05\\/2025\&quot;,\n    \&quot;TanggalPembatalan\&quot;: \&quot;01\\/01\\/1900\&quot;,\n    \&quot;TanggalJatuhTempo\&quot;: \&quot;01\\/01\\/2024\&quot;,\n    \&quot;CoveringSource\&quot;: \&quot;BRISURF\&quot;,\n    \&quot;FIDJenisRefund\&quot;: 0,\n    \&quot;JenisRefund\&quot;: \&quot;\&quot;\n}&quot;,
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
      <webElementGuid>4ea0b0de-811e-4e5b-b6fb-acc3e6f32c1e</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>10.2.4</katalonVersion>
   <maxResponseSize>-1</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <path></path>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>https://dev-brisurf.brins.co.id/BRISURF/RefundConfirmation</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>-1</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <variables>
      <defaultValue>''</defaultValue>
      <description></description>
      <id>abd1a551-5207-486d-b448-53c22267f50c</id>
      <masked>false</masked>
      <name>NomorPeserta</name>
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
