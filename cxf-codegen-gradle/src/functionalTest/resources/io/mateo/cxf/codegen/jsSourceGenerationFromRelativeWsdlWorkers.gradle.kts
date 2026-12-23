import io.mateo.cxf.codegen.workers.Wsdl2JsOption

plugins {
    java
    id("io.mateo.cxf-codegen")
}

repositories {
    mavenCentral()
}

cxfCodegen {
    options {
        register<Wsdl2JsOption>("calculator") {
            wsdl = "wsdls/calculator.wsdl"
        }
    }
}
