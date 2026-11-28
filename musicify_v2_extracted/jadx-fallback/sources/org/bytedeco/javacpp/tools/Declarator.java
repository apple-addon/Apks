package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Declarator {
    boolean constPointer;
    java.lang.String cppName;
    org.bytedeco.javacpp.tools.Declaration definition;
    int indices;
    int indirections;
    int infoNumber;
    java.lang.String javaName;
    boolean operator;
    org.bytedeco.javacpp.tools.Parameters parameters;
    boolean reference;
    boolean rvalue;
    java.lang.String signature;
    org.bytedeco.javacpp.tools.Type type;

    public Declarator() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.type = r0
            r1.parameters = r0
            r1.definition = r0
            r0 = 0
            r1.infoNumber = r0
            r1.indices = r0
            r1.indirections = r0
            r1.constPointer = r0
            r1.operator = r0
            r1.reference = r0
            r1.rvalue = r0
            java.lang.String r0 = ""
            r1.cppName = r0
            r1.javaName = r0
            r1.signature = r0
            return
    }
}
