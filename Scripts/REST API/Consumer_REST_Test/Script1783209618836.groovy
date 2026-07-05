import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.RequestObject
import groovy.json.JsonSlurper

RequestObject request = new RequestObject('Get Data')
request.setRestUrl('https://jsonplaceholder.typicode.com/posts/1')
request.setRestRequestMethod('GET')

def response = WS.sendRequest(request)
WS.verifyResponseStatusCode(response, 200)

def json = new JsonSlurper().parseText(response.getResponseText())

assert json.id == 1
assert json.userId == 1
assert json.title != null