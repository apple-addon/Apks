package p065cj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g implements p021aj.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.List<java.lang.String> f37356d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String[] f37357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Set<java.lang.Integer> f37358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f37359c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37360a = null;

        static {
                bj.a$d$c$c[] r0 = bj.a.d.c.EnumC0441c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                bj.a$d$c$c r1 = bj.a.d.c.EnumC0441c.NONE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                bj.a$d$c$c r1 = bj.a.d.c.EnumC0441c.INTERNAL_TO_CLASS_ID     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                bj.a$d$c$c r1 = bj.a.d.c.EnumC0441c.DESC_TO_CLASS_ID     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                cj.g.a.f37360a = r0
                return
        }
    }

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
            java.lang.String r1 = "/Any"
            java.lang.String r2 = A.c.d(r0, r1)
            java.lang.String r1 = "/Nothing"
            java.lang.String r3 = A.c.d(r0, r1)
            java.lang.String r1 = "/Unit"
            java.lang.String r4 = A.c.d(r0, r1)
            java.lang.String r1 = "/Throwable"
            java.lang.String r5 = A.c.d(r0, r1)
            java.lang.String r1 = "/Number"
            java.lang.String r6 = A.c.d(r0, r1)
            java.lang.String r1 = "/Byte"
            java.lang.String r7 = A.c.d(r0, r1)
            java.lang.String r1 = "/Double"
            java.lang.String r8 = A.c.d(r0, r1)
            java.lang.String r1 = "/Float"
            java.lang.String r9 = A.c.d(r0, r1)
            java.lang.String r1 = "/Int"
            java.lang.String r10 = A.c.d(r0, r1)
            java.lang.String r1 = "/Long"
            java.lang.String r11 = A.c.d(r0, r1)
            java.lang.String r1 = "/Short"
            java.lang.String r12 = A.c.d(r0, r1)
            java.lang.String r1 = "/Boolean"
            java.lang.String r13 = A.c.d(r0, r1)
            java.lang.String r1 = "/Char"
            java.lang.String r14 = A.c.d(r0, r1)
            java.lang.String r1 = "/CharSequence"
            java.lang.String r15 = A.c.d(r0, r1)
            java.lang.String r1 = "/String"
            java.lang.String r16 = A.c.d(r0, r1)
            java.lang.String r1 = "/Comparable"
            java.lang.String r17 = A.c.d(r0, r1)
            java.lang.String r1 = "/Enum"
            java.lang.String r18 = A.c.d(r0, r1)
            java.lang.String r1 = "/Array"
            java.lang.String r19 = A.c.d(r0, r1)
            java.lang.String r1 = "/ByteArray"
            java.lang.String r20 = A.c.d(r0, r1)
            java.lang.String r1 = "/DoubleArray"
            java.lang.String r21 = A.c.d(r0, r1)
            java.lang.String r1 = "/FloatArray"
            java.lang.String r22 = A.c.d(r0, r1)
            java.lang.String r1 = "/IntArray"
            java.lang.String r23 = A.c.d(r0, r1)
            java.lang.String r1 = "/LongArray"
            java.lang.String r24 = A.c.d(r0, r1)
            java.lang.String r1 = "/ShortArray"
            java.lang.String r25 = A.c.d(r0, r1)
            java.lang.String r1 = "/BooleanArray"
            java.lang.String r26 = A.c.d(r0, r1)
            java.lang.String r1 = "/CharArray"
            java.lang.String r27 = A.c.d(r0, r1)
            java.lang.String r1 = "/Cloneable"
            java.lang.String r28 = A.c.d(r0, r1)
            java.lang.String r1 = "/Annotation"
            java.lang.String r29 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/Iterable"
            java.lang.String r30 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/MutableIterable"
            java.lang.String r31 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/Collection"
            java.lang.String r32 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/MutableCollection"
            java.lang.String r33 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/List"
            java.lang.String r34 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/MutableList"
            java.lang.String r35 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/Set"
            java.lang.String r36 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/MutableSet"
            java.lang.String r37 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/Map"
            java.lang.String r38 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/MutableMap"
            java.lang.String r39 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/Map.Entry"
            java.lang.String r40 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/MutableMap.MutableEntry"
            java.lang.String r41 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/Iterator"
            java.lang.String r42 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/MutableIterator"
            java.lang.String r43 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/ListIterator"
            java.lang.String r44 = A.c.d(r0, r1)
            java.lang.String r1 = "/collections/MutableListIterator"
            java.lang.String r45 = A.c.d(r0, r1)
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45}
            java.util.List r0 = p042bi.o.t(r0)
            p065cj.g.f37356d = r0
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            bi.B r0 = p042bi.v.T0(r0)
            r1 = 10
            int r1 = p042bi.p.A(r0, r1)
            int r1 = p042bi.G.n(r1)
            r2 = 16
            if (r1 >= r2) goto L161
            r1 = r2
        L161:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L16a:
            r1 = r0
            bi.C r1 = (p042bi.C) r1
            java.util.Iterator<T> r3 = r1.f36212a
            boolean r3 = r3.hasNext()
            if (r3 == 0) goto L189
            java.lang.Object r1 = r1.next()
            bi.A r1 = (p042bi.A) r1
            T r3 = r1.f36209b
            java.lang.String r3 = (java.lang.String) r3
            int r1 = r1.f36208a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.put(r3, r1)
            goto L16a
        L189:
            return
    }

    public g(java.lang.String[] r2, java.util.Set r3, java.util.ArrayList r4) {
            r1 = this;
            java.lang.String r0 = "strings"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f37357a = r2
            r1.f37358b = r3
            r1.f37359c = r4
            return
    }

    @Override // p021aj.c
    public final boolean a(int r1) {
            r0 = this;
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.util.Set<java.lang.Integer> r0 = r0.f37358b
            boolean r0 = r0.contains(r1)
            return r0
    }

    @Override // p021aj.c
    public final java.lang.String b(int r1) {
            r0 = this;
            java.lang.String r0 = r0.c(r1)
            return r0
    }

    @Override // p021aj.c
    public final java.lang.String c(int r9) {
            r8 = this;
            java.util.ArrayList r0 = r8.f37359c
            java.lang.Object r0 = r0.get(r9)
            bj.a$d$c r0 = (bj.a.d.c) r0
            int r1 = r0.f36326b
            r2 = r1 & 4
            r3 = 2
            r4 = 4
            if (r2 != r4) goto L29
            java.lang.Object r8 = r0.f36329e
            boolean r9 = r8 instanceof java.lang.String
            if (r9 == 0) goto L19
            java.lang.String r8 = (java.lang.String) r8
            goto L46
        L19:
            ej.c r8 = (p109ej.c) r8
            java.lang.String r9 = r8.E()
            boolean r8 = r8.r()
            if (r8 == 0) goto L27
            r0.f36329e = r9
        L27:
            r8 = r9
            goto L46
        L29:
            r1 = r1 & r3
            if (r1 != r3) goto L42
            java.util.List<java.lang.String> r1 = p065cj.g.f37356d
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            int r4 = r0.f36328d
            if (r4 < 0) goto L42
            if (r4 >= r2) goto L42
            java.lang.Object r8 = r1.get(r4)
            java.lang.String r8 = (java.lang.String) r8
            goto L46
        L42:
            java.lang.String[] r8 = r8.f37357a
            r8 = r8[r9]
        L46:
            java.util.List<java.lang.Integer> r9 = r0.f36331g
            int r9 = r9.size()
            java.lang.String r1 = "substring(...)"
            r2 = 0
            r4 = 1
            if (r9 < r3) goto L8c
            java.util.List<java.lang.Integer> r9 = r0.f36331g
            kotlin.jvm.internal.l.d(r9)
            java.lang.Object r5 = r9.get(r2)
            java.lang.Integer r5 = (java.lang.Integer) r5
            java.lang.Object r9 = r9.get(r4)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r6 = r5.intValue()
            if (r6 < 0) goto L8c
            int r6 = r5.intValue()
            int r7 = r9.intValue()
            if (r6 > r7) goto L8c
            int r6 = r9.intValue()
            int r7 = r8.length()
            if (r6 > r7) goto L8c
            int r5 = r5.intValue()
            int r9 = r9.intValue()
            java.lang.String r8 = r8.substring(r5, r9)
            kotlin.jvm.internal.l.f(r8, r1)
        L8c:
            java.util.List<java.lang.Integer> r9 = r0.f36333j
            int r9 = r9.size()
            if (r9 < r3) goto Lb6
            java.util.List<java.lang.Integer> r9 = r0.f36333j
            kotlin.jvm.internal.l.d(r9)
            java.lang.Object r2 = r9.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r9 = r9.get(r4)
            java.lang.Integer r9 = (java.lang.Integer) r9
            kotlin.jvm.internal.l.d(r8)
            int r2 = r2.intValue()
            char r2 = (char) r2
            int r9 = r9.intValue()
            char r9 = (char) r9
            java.lang.String r8 = Gj.w.C(r8, r2, r9)
        Lb6:
            bj.a$d$c$c r9 = r0.f36330f
            if (r9 != 0) goto Lbc
            bj.a$d$c$c r9 = bj.a.d.c.EnumC0441c.NONE
        Lbc:
            int[] r0 = cj.g.a.f37360a
            int r9 = r9.ordinal()
            r9 = r0[r9]
            if (r9 == r4) goto Lf3
            r0 = 46
            r2 = 36
            if (r9 == r3) goto Lec
            r5 = 3
            if (r9 != r5) goto Le6
            int r9 = r8.length()
            if (r9 < r3) goto Le1
            int r9 = r8.length()
            int r9 = r9 - r4
            java.lang.String r8 = r8.substring(r4, r9)
            kotlin.jvm.internal.l.f(r8, r1)
        Le1:
            java.lang.String r8 = Gj.w.C(r8, r2, r0)
            goto Lf3
        Le6:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        Lec:
            kotlin.jvm.internal.l.d(r8)
            java.lang.String r8 = Gj.w.C(r8, r2, r0)
        Lf3:
            kotlin.jvm.internal.l.d(r8)
            return r8
    }
}
