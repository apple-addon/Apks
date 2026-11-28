package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class TemplateMap extends java.util.LinkedHashMap<java.lang.String, org.bytedeco.javacpp.tools.Type> {
    org.bytedeco.javacpp.tools.Declarator declarator;
    org.bytedeco.javacpp.tools.TemplateMap parent;
    org.bytedeco.javacpp.tools.Type type;
    boolean variadic;

    public TemplateMap(org.bytedeco.javacpp.tools.TemplateMap r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.type = r0
            r1.declarator = r0
            r0 = 0
            r1.variadic = r0
            r1.parent = r2
            return
    }

    public boolean empty() {
            r1 = this;
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            org.bytedeco.javacpp.tools.Type r0 = (org.bytedeco.javacpp.tools.Type) r0
            if (r0 == 0) goto L8
            r1 = 0
            return r1
        L18:
            r1 = 1
            return r1
    }

    public boolean full() {
            r1 = this;
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            org.bytedeco.javacpp.tools.Type r0 = (org.bytedeco.javacpp.tools.Type) r0
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L18:
            r1 = 1
            return r1
    }

    public org.bytedeco.javacpp.tools.Type get(java.lang.String r2) {
            r1 = this;
            java.lang.Object r0 = super.get(r2)
            org.bytedeco.javacpp.tools.Type r0 = (org.bytedeco.javacpp.tools.Type) r0
            if (r0 != 0) goto L11
            org.bytedeco.javacpp.tools.TemplateMap r1 = r1.parent
            if (r1 == 0) goto L11
            org.bytedeco.javacpp.tools.Type r1 = r1.get(r2)
            return r1
        L11:
            return r0
    }

    public java.lang.String getName() {
            r1 = this;
            org.bytedeco.javacpp.tools.Type r0 = r1.type
            if (r0 == 0) goto L7
            java.lang.String r1 = r0.cppName
            return r1
        L7:
            org.bytedeco.javacpp.tools.Declarator r1 = r1.declarator
            if (r1 == 0) goto Le
            java.lang.String r1 = r1.cppName
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractMap
    public java.lang.String toString() {
            r4 = this;
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
            java.lang.String r0 = "<"
        La:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            int r2 = r0.length()
            r3 = 1
            if (r2 <= r3) goto L23
            java.lang.String r2 = ","
            java.lang.String r0 = r0.concat(r2)
        L23:
            java.lang.Object r2 = r1.getValue()
            org.bytedeco.javacpp.tools.Type r2 = (org.bytedeco.javacpp.tools.Type) r2
            java.lang.StringBuilder r0 = G3.f.c(r0)
            if (r2 == 0) goto L32
            java.lang.String r1 = r2.cppName
            goto L38
        L32:
            java.lang.Object r1 = r1.getKey()
            java.lang.String r1 = (java.lang.String) r1
        L38:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto La
        L40:
            java.lang.String r4 = ">"
            boolean r1 = r0.endsWith(r4)
            if (r1 == 0) goto L4e
            java.lang.String r1 = " "
            java.lang.String r0 = r0.concat(r1)
        L4e:
            java.lang.String r4 = A.c.d(r0, r4)
            return r4
    }
}
