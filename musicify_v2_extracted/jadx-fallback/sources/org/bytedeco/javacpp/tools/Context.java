package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Context {
    java.lang.String baseType;
    boolean beanify;
    java.lang.String constBaseName;
    java.lang.String constName;
    java.lang.String cppName;
    boolean immutable;
    boolean inaccessible;
    org.bytedeco.javacpp.tools.InfoMap infoMap;
    java.lang.String javaName;
    java.lang.String namespace;
    java.util.Map<java.lang.String, java.lang.String> namespaceMap;
    boolean objectify;
    org.bytedeco.javacpp.tools.TemplateMap templateMap;
    boolean upcast;
    java.util.List<java.lang.String> usingList;
    org.bytedeco.javacpp.tools.Declarator variable;
    boolean virtualize;

    public Context() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.namespace = r0
            r2.baseType = r0
            r2.cppName = r0
            r2.javaName = r0
            r2.constName = r0
            r2.constBaseName = r0
            r1 = 0
            r2.immutable = r1
            r2.inaccessible = r1
            r2.beanify = r1
            r2.objectify = r1
            r2.upcast = r1
            r2.virtualize = r1
            r2.variable = r0
            r2.infoMap = r0
            r2.templateMap = r0
            r2.usingList = r0
            r2.namespaceMap = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.usingList = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.namespaceMap = r0
            return
    }

    public Context(org.bytedeco.javacpp.tools.Context r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.namespace = r0
            r2.baseType = r0
            r2.cppName = r0
            r2.javaName = r0
            r2.constName = r0
            r2.constBaseName = r0
            r1 = 0
            r2.immutable = r1
            r2.inaccessible = r1
            r2.beanify = r1
            r2.objectify = r1
            r2.upcast = r1
            r2.virtualize = r1
            r2.variable = r0
            r2.infoMap = r0
            r2.templateMap = r0
            r2.usingList = r0
            r2.namespaceMap = r0
            java.lang.String r0 = r3.namespace
            r2.namespace = r0
            java.lang.String r0 = r3.baseType
            r2.baseType = r0
            java.lang.String r0 = r3.cppName
            r2.cppName = r0
            java.lang.String r0 = r3.javaName
            r2.javaName = r0
            java.lang.String r0 = r3.constName
            r2.constName = r0
            java.lang.String r0 = r3.constBaseName
            r2.constBaseName = r0
            boolean r0 = r3.immutable
            r2.immutable = r0
            boolean r0 = r3.inaccessible
            r2.inaccessible = r0
            boolean r0 = r3.beanify
            r2.beanify = r0
            boolean r0 = r3.objectify
            r2.objectify = r0
            boolean r0 = r3.upcast
            r2.upcast = r0
            boolean r0 = r3.virtualize
            r2.virtualize = r0
            org.bytedeco.javacpp.tools.Declarator r0 = r3.variable
            r2.variable = r0
            org.bytedeco.javacpp.tools.InfoMap r0 = r3.infoMap
            r2.infoMap = r0
            org.bytedeco.javacpp.tools.TemplateMap r0 = r3.templateMap
            r2.templateMap = r0
            java.util.List<java.lang.String> r0 = r3.usingList
            r2.usingList = r0
            java.util.Map<java.lang.String, java.lang.String> r3 = r3.namespaceMap
            r2.namespaceMap = r3
            return
    }

    public java.lang.String[] qualify(java.lang.String r2) {
            r1 = this;
            r0 = 0
            java.lang.String[] r1 = r1.qualify(r2, r0)
            return r1
    }

    public java.lang.String[] qualify(java.lang.String r19, java.lang.String r20) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = 0
            if (r1 == 0) goto L1a4
            int r4 = r1.length()
            if (r4 != 0) goto L11
            goto L1a4
        L11:
            java.lang.String r4 = "::"
            boolean r5 = r1.startsWith(r4)
            r6 = 2
            if (r5 == 0) goto L23
            java.lang.String r0 = r1.substring(r6)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            return r0
        L23:
            java.util.Map<java.lang.String, java.lang.String> r5 = r0.namespaceMap
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L2d:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L62
            java.lang.Object r7 = r5.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.Object r9 = r7.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r8 = J3.B.a(r8, r9, r4)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            r9.append(r7)
            r9.append(r4)
            java.lang.String r7 = r9.toString()
            java.lang.String r1 = r1.replaceAll(r8, r7)
            goto L2d
        L62:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.String r7 = r0.namespace
            java.lang.String r8 = ""
            if (r7 == 0) goto L6e
            goto L6f
        L6e:
            r7 = r8
        L6f:
            org.bytedeco.javacpp.tools.InfoMap r9 = r0.infoMap
            r10 = 1
            java.lang.String r9 = r9.normalize(r1, r3, r10)
        L76:
            if (r7 == 0) goto L197
            int r11 = r7.length()
            if (r11 <= 0) goto L83
            java.lang.String r11 = J3.C1334e.a(r7, r4, r1)
            goto L84
        L83:
            r11 = r1
        L84:
            if (r2 == 0) goto L99
            boolean r12 = r11.endsWith(r2)
            if (r12 == 0) goto L99
            int r12 = r11.length()
            int r13 = r2.length()
            int r12 = r12 - r13
            java.lang.String r11 = r11.substring(r3, r12)
        L99:
            org.bytedeco.javacpp.tools.TemplateMap r12 = r0.templateMap
            java.lang.String r13 = ">"
            boolean r14 = r11.endsWith(r13)
            if (r14 != 0) goto L11d
        La3:
            if (r12 == 0) goto L11d
            java.lang.String r14 = r12.getName()
            if (r2 == 0) goto Lc1
            if (r14 == 0) goto Lc1
            boolean r15 = r14.endsWith(r2)
            if (r15 == 0) goto Lc1
            int r15 = r14.length()
            int r16 = r2.length()
            int r15 = r15 - r16
            java.lang.String r14 = r14.substring(r3, r15)
        Lc1:
            boolean r14 = r11.equals(r14)
            if (r14 == 0) goto L118
            java.util.Collection r12 = r12.values()
            java.util.Iterator r12 = r12.iterator()
            java.lang.String r14 = "<"
            r15 = r8
        Ld2:
            boolean r16 = r12.hasNext()
            if (r16 == 0) goto Lf7
            java.lang.Object r16 = r12.next()
            r17 = r6
            r6 = r16
            org.bytedeco.javacpp.tools.Type r6 = (org.bytedeco.javacpp.tools.Type) r6
            if (r6 == 0) goto Lf4
            java.lang.StringBuilder r14 = A.e.e(r14, r15)
            java.lang.String r6 = r6.cppName
            r14.append(r6)
            java.lang.String r6 = r14.toString()
            java.lang.String r15 = ","
            r14 = r6
        Lf4:
            r6 = r17
            goto Ld2
        Lf7:
            r17 = r6
            java.lang.StringBuilder r6 = A.e.e(r11, r14)
            boolean r12 = r14.endsWith(r13)
            if (r12 == 0) goto L105
            java.lang.String r13 = " >"
        L105:
            r6.append(r13)
            if (r2 == 0) goto L10c
            r12 = r2
            goto L10d
        L10c:
            r12 = r8
        L10d:
            r6.append(r12)
            java.lang.String r6 = r6.toString()
            r5.add(r6)
            goto L11f
        L118:
            r17 = r6
            org.bytedeco.javacpp.tools.TemplateMap r12 = r12.parent
            goto La3
        L11d:
            r17 = r6
        L11f:
            r5.add(r11)
            java.util.List<java.lang.String> r6 = r0.usingList
            java.util.Iterator r6 = r6.iterator()
        L128:
            boolean r11 = r6.hasNext()
            if (r11 == 0) goto L177
            java.lang.Object r11 = r6.next()
            java.lang.String r11 = (java.lang.String) r11
            int r12 = r11.lastIndexOf(r4)
            int r12 = r12 + 2
            int r13 = r7.length()
            if (r13 <= 0) goto L150
            java.lang.StringBuilder r13 = A.e.e(r7, r4)
            java.lang.String r14 = r11.substring(r3, r12)
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            goto L154
        L150:
            java.lang.String r13 = r11.substring(r3, r12)
        L154:
            java.lang.String r11 = r11.substring(r12)
            int r12 = r11.length()
            if (r12 == 0) goto L164
            boolean r11 = r9.equals(r11)
            if (r11 == 0) goto L128
        L164:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r13)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            r5.add(r11)
            goto L128
        L177:
            org.bytedeco.javacpp.tools.InfoMap r6 = r0.infoMap
            java.lang.String r6 = r6.normalize(r7, r3, r10)
            int r7 = r6.lastIndexOf(r4)
            if (r7 < 0) goto L189
            java.lang.String r6 = r6.substring(r3, r7)
        L187:
            r7 = r6
            goto L193
        L189:
            int r6 = r6.length()
            if (r6 <= 0) goto L191
            r7 = r8
            goto L193
        L191:
            r6 = 0
            goto L187
        L193:
            r6 = r17
            goto L76
        L197:
            int r0 = r5.size()
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r0 = r5.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            return r0
        L1a4:
            java.lang.String[] r0 = new java.lang.String[r3]
            return r0
    }

    public java.lang.String shorten(java.lang.String r6) {
            r5 = this;
            java.lang.String r0 = r5.javaName
            if (r0 == 0) goto L3d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = r5.javaName
            r1 = 46
            java.lang.String r5 = H.C1151a.f(r0, r5, r1)
            r0 = 0
            r2 = r0
        L13:
            int r3 = r6.length()
            if (r0 >= r3) goto L34
            int r3 = r5.length()
            if (r0 >= r3) goto L34
            char r3 = r6.charAt(r0)
            char r4 = r5.charAt(r0)
            if (r3 == r4) goto L2a
            goto L34
        L2a:
            char r3 = r6.charAt(r0)
            if (r3 != r1) goto L31
            r2 = r0
        L31:
            int r0 = r0 + 1
            goto L13
        L34:
            if (r2 <= 0) goto L3d
            int r2 = r2 + 1
            java.lang.String r5 = r6.substring(r2)
            return r5
        L3d:
            return r6
    }
}
