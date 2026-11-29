// non-compiled with javac: Compilable with Java28

package com.puppycrawl.tools.checkstyle.grammar.java28;

public class InputValueAsIdentifier {
    int value = 1;

    value field = null;

    int value() {
        int value = this.value;
        return value;
    }

    static class value {
    }
}
