package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Declaration {
    boolean abstractMember;
    boolean comment;
    boolean constMember;
    boolean custom;
    org.bytedeco.javacpp.tools.Declarator declarator;
    boolean function;
    boolean inaccessible;
    boolean incomplete;
    java.lang.String signature;
    java.lang.String text;
    org.bytedeco.javacpp.tools.Type type;
    boolean variable;

    public Declaration() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.type = r0
            r1.declarator = r0
            r0 = 0
            r1.abstractMember = r0
            r1.constMember = r0
            r1.inaccessible = r0
            r1.incomplete = r0
            r1.function = r0
            r1.variable = r0
            r1.comment = r0
            r1.custom = r0
            java.lang.String r0 = ""
            r1.signature = r0
            r1.text = r0
            return
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.text
            return r0
    }
}
