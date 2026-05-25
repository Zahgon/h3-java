/*
 * Copyright 2022 Uber Technologies, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.uber.h3core.exceptions;

/**
 * An exception from the H3 core library.
 *
 * <p>The error code contained in an H3Exception comes from the H3 core library. The H3
 * documentation contains a <a
 * href="https://h3geo.org/docs/library/errors/#table-of-error-codes">table of error codes</a>.
 */
public class H3Exception extends RuntimeException {

    private int code;

    public H3Exception(int code) {
        super(codeToMessage(code));
        this.code = code;
    }

    public int getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String codeToMessage(int code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
