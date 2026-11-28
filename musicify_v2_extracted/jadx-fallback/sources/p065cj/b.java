package p065cj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f37346a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.LinkedHashMap f37347b = null;

    static {
            r0 = 107(0x6b, float:1.5E-43)
            java.lang.Character r1 = java.lang.Character.valueOf(r0)
            r0 = 111(0x6f, float:1.56E-43)
            java.lang.Character r2 = java.lang.Character.valueOf(r0)
            r0 = 116(0x74, float:1.63E-43)
            java.lang.Character r3 = java.lang.Character.valueOf(r0)
            r0 = 108(0x6c, float:1.51E-43)
            java.lang.Character r4 = java.lang.Character.valueOf(r0)
            r0 = 105(0x69, float:1.47E-43)
            java.lang.Character r5 = java.lang.Character.valueOf(r0)
            r0 = 110(0x6e, float:1.54E-43)
            java.lang.Character r6 = java.lang.Character.valueOf(r0)
            java.lang.Character[] r0 = new java.lang.Character[]{r1, r2, r3, r4, r5, r6}
            java.util.List r0 = p042bi.o.t(r0)
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r4 = 0
            r5 = 0
            java.lang.String r2 = ""
            r3 = 0
            r6 = 62
            java.lang.String r0 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            p065cj.b.f37346a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r13 = "Long"
            java.lang.String r14 = "J"
            java.lang.String r1 = "Boolean"
            java.lang.String r2 = "Z"
            java.lang.String r3 = "Char"
            java.lang.String r4 = "C"
            java.lang.String r5 = "Byte"
            java.lang.String r6 = "B"
            java.lang.String r7 = "Short"
            java.lang.String r8 = "S"
            java.lang.String r9 = "Int"
            java.lang.String r10 = "I"
            java.lang.String r11 = "Float"
            java.lang.String r12 = "F"
            java.lang.String r15 = "Double"
            java.lang.String r16 = "D"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16}
            java.util.List r1 = p042bi.o.t(r1)
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            int r2 = r2 + (-1)
            r3 = 0
            r4 = 2
            int r2 = P0.o.k(r3, r2, r4)
            if (r2 < 0) goto Ld3
            r4 = r3
        L7b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = p065cj.b.f37346a
            r5.append(r6)
            r7 = 47
            r5.append(r7)
            java.lang.Object r8 = r1.get(r4)
            java.lang.String r8 = (java.lang.String) r8
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            int r8 = r4 + 1
            java.lang.Object r9 = r1.get(r8)
            r0.put(r5, r9)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r6)
            r5.append(r7)
            java.lang.Object r6 = r1.get(r4)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r7 = "Array"
            java.lang.String r5 = J3.B.a(r5, r6, r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "["
            r6.<init>(r7)
            java.lang.Object r7 = r1.get(r8)
            java.lang.String r7 = (java.lang.String) r7
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r0.put(r5, r6)
            if (r4 == r2) goto Ld3
            int r4 = r4 + 2
            goto L7b
        Ld3:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = p065cj.b.f37346a
            r1.append(r2)
            java.lang.String r2 = "/Unit"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "V"
            r0.put(r1, r2)
            java.lang.String r1 = "Any"
            java.lang.String r2 = "java/lang/Object"
            a(r0, r1, r2)
            java.lang.String r1 = "Nothing"
            java.lang.String r2 = "java/lang/Void"
            a(r0, r1, r2)
            java.lang.String r1 = "Annotation"
            java.lang.String r2 = "java/lang/annotation/Annotation"
            a(r0, r1, r2)
            java.lang.String r7 = "Cloneable"
            java.lang.String r8 = "Number"
            java.lang.String r4 = "String"
            java.lang.String r5 = "CharSequence"
            java.lang.String r6 = "Throwable"
            java.lang.String r9 = "Comparable"
            java.lang.String r10 = "Enum"
            java.lang.String[] r1 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10}
            java.util.List r1 = p042bi.o.t(r1)
            java.util.Iterator r1 = r1.iterator()
        L11a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L138
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "java/lang/"
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            a(r0, r2, r4)
            goto L11a
        L138:
            java.lang.String r7 = "List"
            java.lang.String r8 = "Set"
            java.lang.String r5 = "Iterator"
            java.lang.String r6 = "Collection"
            java.lang.String r9 = "Map"
            java.lang.String r10 = "ListIterator"
            java.lang.String[] r1 = new java.lang.String[]{r5, r6, r7, r8, r9, r10}
            java.util.List r1 = p042bi.o.t(r1)
            java.util.Iterator r1 = r1.iterator()
        L150:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L191
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r4 = "collections/"
            java.lang.String r4 = A.b.e(r4, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "java/util/"
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            a(r0, r4, r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "collections/Mutable"
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            a(r0, r4, r2)
            goto L150
        L191:
            java.lang.String r1 = "collections/Iterable"
            java.lang.String r2 = "java/lang/Iterable"
            a(r0, r1, r2)
            java.lang.String r1 = "collections/MutableIterable"
            a(r0, r1, r2)
            java.lang.String r1 = "collections/Map.Entry"
            java.lang.String r2 = "java/util/Map$Entry"
            a(r0, r1, r2)
            java.lang.String r1 = "collections/MutableMap.MutableEntry"
            a(r0, r1, r2)
        L1a9:
            r1 = 23
            if (r3 >= r1) goto L1f1
            java.lang.String r1 = "Function"
            java.lang.String r1 = F9.c.a(r3, r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = p065cj.b.f37346a
            r2.append(r4)
            java.lang.String r5 = "/jvm/functions/Function"
            r2.append(r5)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            a(r0, r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "reflect/KFunction"
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            java.lang.String r4 = "/reflect/KFunction"
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            a(r0, r1, r2)
            int r3 = r3 + 1
            goto L1a9
        L1f1:
            java.lang.String r9 = "Long"
            java.lang.String r10 = "Double"
            java.lang.String r4 = "Char"
            java.lang.String r5 = "Byte"
            java.lang.String r6 = "Short"
            java.lang.String r7 = "Int"
            java.lang.String r8 = "Float"
            java.lang.String r11 = "String"
            java.lang.String r12 = "Enum"
            java.lang.String[] r1 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12}
            java.util.List r1 = p042bi.o.t(r1)
            java.util.Iterator r1 = r1.iterator()
        L20f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L234
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = ".Companion"
            java.lang.String r3 = A.c.d(r2, r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = p065cj.b.f37346a
            java.lang.String r6 = "/jvm/internal/"
            java.lang.String r7 = "CompanionObject"
            java.lang.String r2 = I3.C1283d.e(r4, r5, r6, r2, r7)
            a(r0, r3, r2)
            goto L20f
        L234:
            p065cj.b.f37347b = r0
            return
    }

    public static final void a(java.util.LinkedHashMap r2, java.lang.String r3, java.lang.String r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = p065cj.b.f37346a
            r0.append(r1)
            r1 = 47
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "L"
            r0.<init>(r1)
            r0.append(r4)
            r4 = 59
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r2.put(r3, r4)
            return
    }

    public static final java.lang.String b(java.lang.String r3) {
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.LinkedHashMap r0 = p065cj.b.f37347b
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L2b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "L"
            r0.<init>(r1)
            r1 = 46
            r2 = 36
            java.lang.String r3 = Gj.w.C(r3, r1, r2)
            r0.append(r3)
            r3 = 59
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        L2b:
            return r0
    }
}
