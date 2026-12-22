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

import java.util.regex.Pattern;
import org.gradle.api.file.Directory;

/**
 * Resolves a location given as a {@code String} option, such as a WSDL or catalog.
 * <p>
 * Worker processes do not run in the project directory, so a relative path must be
 * resolved before it is passed to the code generation tool.
 */
final class Locations {

    // RFC 3986, section 3.1
    private static final Pattern SCHEME = Pattern.compile("[A-Za-z][A-Za-z0-9+.-]*:");

    private Locations() {}

    /**
     * Whether the location is a relative file path, that is, it is not blank and starts
     * neither with a scheme, such as {@code https:} or {@code classpath:}, nor with {@code /}
     * or {@code \}. Windows drive paths such as {@code C:\} match the scheme syntax, so they
     * are not relative either. The check does not depend on the platform.
     * @param location the location
     * @return {@code true} if the location is a relative file path
     */
    static boolean isRelativePath(String location) {
        return !location.isBlank()
                && !SCHEME.matcher(location).lookingAt()
                && !location.startsWith("/")
                && !location.startsWith("\\");
    }

    /**
     * Resolves a relative file path against the project directory. Other values are
     * returned as is.
     * @param projectDirectory the project directory
     * @param location the location to resolve
     * @return the resolved location
     */
    static String resolve(Directory projectDirectory, String location) {
        if (!isRelativePath(location)) {
            return location;
        }
        return projectDirectory
                .file(location)
                .getAsFile()
                .toPath()
                .toAbsolutePath()
                .toString();
    }
}
