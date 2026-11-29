// non-compiled with javac: Compilable with Java28

package com.puppycrawl.tools.checkstyle.grammar.java28;

public value class InputValueClass {
    private final int x;

    public InputValueClass(int x) {
        this.x = x;
    }

    abstract static value class Shape {
    }

    static final value class Circle extends Shape {
    }

    value record Point(int x, int y) {
    }

    @Deprecated
    value class Annotated {
    }
}
