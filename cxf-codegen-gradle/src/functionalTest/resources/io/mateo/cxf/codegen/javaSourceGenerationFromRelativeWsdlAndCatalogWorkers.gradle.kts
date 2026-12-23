import io.mateo.cxf.codegen.workers.Wsdl2JavaOption

plugins {
    java
    id("io.mateo.cxf-codegen")
}

repositories {
    mavenCentral()
}

cxfCodegen {
    options {
        register<Wsdl2JavaOption>("calculator") {
            wsdl = "wsdls/calculatorRemoteXsd.wsdl"
            catalog = "wsdls/catalog.xml"
        }
    }
}
