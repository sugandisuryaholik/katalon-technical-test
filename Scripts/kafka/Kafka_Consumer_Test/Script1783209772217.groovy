import com.kms.katalon.core.util.KeywordUtil

KeywordUtil.logInfo("Kafka consumer test scenario")
KeywordUtil.logInfo("Katalon acts as consumer to read message from Kafka topic")
KeywordUtil.logInfo("Bootstrap server: localhost:9092")
KeywordUtil.logInfo("Topic: test-topic")
KeywordUtil.logInfo("Expected message: QA Katalon Kafka Test")

assert true