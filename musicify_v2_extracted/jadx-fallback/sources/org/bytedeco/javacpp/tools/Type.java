package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Type {
    java.lang.String annotations;
    boolean anonymous;
    org.bytedeco.javacpp.tools.Type[] arguments;
    org.bytedeco.javacpp.tools.Attribute[] attributes;
    boolean constExpr;
    boolean constPointer;
    boolean constValue;
    boolean constructor;
    java.lang.String cppName;
    boolean destructor;
    boolean friend;
    int indirections;
    java.lang.String javaName;
    java.lang.String[] javaNames;
    boolean operator;
    boolean reference;
    boolean rvalue;
    boolean simple;
    boolean staticMember;
    boolean typedef;
    boolean using;
    boolean value;
    boolean virtual;

    public Type() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.indirections = r0
            r1.anonymous = r0
            r1.constExpr = r0
            r1.constPointer = r0
            r1.constValue = r0
            r1.constructor = r0
            r1.destructor = r0
            r1.operator = r0
            r1.simple = r0
            r1.staticMember = r0
            r1.using = r0
            r1.reference = r0
            r1.rvalue = r0
            r1.value = r0
            r1.friend = r0
            r1.typedef = r0
            r1.virtual = r0
            java.lang.String r0 = ""
            r1.annotations = r0
            r1.cppName = r0
            r1.javaName = r0
            r0 = 0
            r1.javaNames = r0
            r1.arguments = r0
            r1.attributes = r0
            return
    }

    public Type(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.indirections = r0
            r1.anonymous = r0
            r1.constExpr = r0
            r1.constPointer = r0
            r1.constValue = r0
            r1.constructor = r0
            r1.destructor = r0
            r1.operator = r0
            r1.simple = r0
            r1.staticMember = r0
            r1.using = r0
            r1.reference = r0
            r1.rvalue = r0
            r1.value = r0
            r1.friend = r0
            r1.typedef = r0
            r1.virtual = r0
            java.lang.String r0 = ""
            r1.annotations = r0
            r0 = 0
            r1.javaNames = r0
            r1.arguments = r0
            r1.attributes = r0
            r1.javaName = r2
            r1.cppName = r2
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class r3 = r4.getClass()
            if (r2 != r3) goto L29
            org.bytedeco.javacpp.tools.Type r5 = (org.bytedeco.javacpp.tools.Type) r5
            java.lang.String r2 = r4.cppName
            java.lang.String r3 = r5.cppName
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L29
            java.lang.String r4 = r4.javaName
            java.lang.String r5 = r5.javaName
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L29
            return r0
        L29:
            return r1
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.cppName
            int r0 = r0.hashCode()
            java.lang.String r1 = r1.javaName
            int r1 = r1.hashCode()
            r1 = r1 ^ r0
            return r1
    }

    public java.lang.String signature() {
            r5 = this;
            java.lang.String r5 = r5.javaName
            r0 = 32
            int r0 = r5.lastIndexOf(r0)
            int r0 = r0 + 1
            java.lang.String r5 = r5.substring(r0)
            char[] r5 = r5.toCharArray()
            int r0 = r5.length
            java.lang.String r1 = ""
            r2 = 0
        L16:
            if (r2 >= r0) goto L31
            char r3 = r5[r2]
            java.lang.StringBuilder r1 = G3.f.c(r1)
            boolean r4 = java.lang.Character.isJavaIdentifierPart(r3)
            if (r4 == 0) goto L25
            goto L27
        L25:
            r3 = 95
        L27:
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            int r2 = r2 + 1
            goto L16
        L31:
            return r1
    }
}
