package org.bytedeco.javacpp.tools;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p000A.C0002c;
import p133G3.C1491f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class TemplateMap extends LinkedHashMap<String, Type> {
    TemplateMap parent;
    Type type = null;
    Declarator declarator = null;
    boolean variadic = false;

    public TemplateMap(TemplateMap templateMap) {
        this.parent = templateMap;
    }

    public boolean empty() {
        Iterator<Type> it = values().iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                return false;
            }
        }
        return true;
    }

    public boolean full() {
        Iterator<Type> it = values().iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return false;
            }
        }
        return true;
    }

    public Type get(String str) {
        TemplateMap templateMap;
        Type type = (Type) super.get((Object) str);
        return (type != null || (templateMap = this.parent) == null) ? type : templateMap.get(str);
    }

    public String getName() {
        Type type = this.type;
        if (type != null) {
            return type.cppName;
        }
        Declarator declarator = this.declarator;
        if (declarator != null) {
            return declarator.cppName;
        }
        return null;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        String strConcat = "<";
        for (Map.Entry<String, Type> entry : entrySet()) {
            if (strConcat.length() > 1) {
                strConcat = strConcat.concat(",");
            }
            Type value = entry.getValue();
            StringBuilder sbM2562c = C1491f.m2562c(strConcat);
            sbM2562c.append(value != null ? value.cppName : entry.getKey());
            strConcat = sbM2562c.toString();
        }
        if (strConcat.endsWith(">")) {
            strConcat = strConcat.concat(" ");
        }
        return C0002c.m10d(strConcat, ">");
    }
}
