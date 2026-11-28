package org.bytedeco.javacpp.tools;

import p133G3.C1491f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Type {
    String annotations;
    boolean anonymous;
    Type[] arguments;
    Attribute[] attributes;
    boolean constExpr;
    boolean constPointer;
    boolean constValue;
    boolean constructor;
    String cppName;
    boolean destructor;
    boolean friend;
    int indirections;
    String javaName;
    String[] javaNames;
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
        this.indirections = 0;
        this.anonymous = false;
        this.constExpr = false;
        this.constPointer = false;
        this.constValue = false;
        this.constructor = false;
        this.destructor = false;
        this.operator = false;
        this.simple = false;
        this.staticMember = false;
        this.using = false;
        this.reference = false;
        this.rvalue = false;
        this.value = false;
        this.friend = false;
        this.typedef = false;
        this.virtual = false;
        this.annotations = "";
        this.cppName = "";
        this.javaName = "";
        this.javaNames = null;
        this.arguments = null;
        this.attributes = null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            Type type = (Type) obj;
            if (this.cppName.equals(type.cppName) && this.javaName.equals(type.javaName)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.javaName.hashCode() ^ this.cppName.hashCode();
    }

    public String signature() {
        String str = this.javaName;
        String string = "";
        for (char c10 : str.substring(str.lastIndexOf(32) + 1).toCharArray()) {
            StringBuilder sbM2562c = C1491f.m2562c(string);
            if (!Character.isJavaIdentifierPart(c10)) {
                c10 = '_';
            }
            sbM2562c.append(c10);
            string = sbM2562c.toString();
        }
        return string;
    }

    public Type(String str) {
        this.indirections = 0;
        this.anonymous = false;
        this.constExpr = false;
        this.constPointer = false;
        this.constValue = false;
        this.constructor = false;
        this.destructor = false;
        this.operator = false;
        this.simple = false;
        this.staticMember = false;
        this.using = false;
        this.reference = false;
        this.rvalue = false;
        this.value = false;
        this.friend = false;
        this.typedef = false;
        this.virtual = false;
        this.annotations = "";
        this.javaNames = null;
        this.arguments = null;
        this.attributes = null;
        this.javaName = str;
        this.cppName = str;
    }
}
