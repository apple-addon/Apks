package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Declaration {
    Type type = null;
    Declarator declarator = null;
    boolean abstractMember = false;
    boolean constMember = false;
    boolean inaccessible = false;
    boolean incomplete = false;
    boolean function = false;
    boolean variable = false;
    boolean comment = false;
    boolean custom = false;
    String signature = "";
    String text = "";

    public String toString() {
        return this.text;
    }
}
