/*
 * Copyright 2020-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.mateo.cxf.codegen.workers;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LocationsTests {

    @ParameterizedTest
    @ValueSource(
            strings = {
                "calculator.wsdl",
                "wsdls/calculator.wsdl",
                "./wsdls/calculator.wsdl",
                "../shared/calculator.wsdl",
                "wsdls\\calculator.wsdl",
                "my wsdls/calculator.wsdl"
            })
    void relativePath(String location) {
        assertThat(Locations.isRelativePath(location)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "",
                " ",
                "/wsdls/calculator.wsdl",
                "\\wsdls\\calculator.wsdl",
                "\\\\server\\share\\calculator.wsdl",
                "//server/share/calculator.wsdl",
                "C:\\wsdls\\calculator.wsdl",
                "C:/wsdls/calculator.wsdl",
                "file:///wsdls/calculator.wsdl",
                "classpath:wsdls/calculator.wsdl",
                "https://example.com/My Service/calculator.asmx?WSDL"
            })
    void notRelativePath(String location) {
        assertThat(Locations.isRelativePath(location)).isFalse();
    }
}
