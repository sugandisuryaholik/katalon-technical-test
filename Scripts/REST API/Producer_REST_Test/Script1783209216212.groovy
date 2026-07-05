import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent

RequestObject request = new RequestObject('Create Data')
request.setRestUrl('https://jsonplaceholder.typicode.com/posts')
request.setRestRequestMethod('POST')
request.setHttpHeaderProperties([
	new TestObjectProperty('Content-Type', ConditionType.EQUALS, 'application/json')
])

request.setBodyContent(new HttpTextBodyContent(
	'{"title":"QA Test","body":"Katalon as producer","userId":1}',
	'UTF-8',
	'application/json'
))

def response = WS.sendRequest(request)
WS.verifyResponseStatusCode(response, 201)