package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class p implements Re.Q, com.google.android.gms.internal.measurement.Z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5570a;

    public /* synthetic */ p(int r1) {
            r0 = this;
            r0.f5570a = r1
            r0.<init>()
            return
    }

    public static I.C1253n b(float r9, float r10, int r11) {
            r11 = r11 & 2
            if (r11 == 0) goto L5
            r10 = 0
        L5:
            I.n r0 = new I.n
            I.T0 r1 = I.i1.f6768a
            java.lang.Float r2 = java.lang.Float.valueOf(r9)
            I.o r3 = new I.o
            r3.<init>(r10)
            r4 = -9223372036854775808
            r6 = -9223372036854775808
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r6, r8)
            return r0
    }

    public static Nj.L0 c() {
            Nj.L0 r0 = new Nj.L0
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    public static final Gj.k d(java.util.regex.Matcher r0, int r1, java.lang.CharSequence r2) {
            boolean r1 = r0.find(r1)
            if (r1 != 0) goto L8
            r0 = 0
            return r0
        L8:
            Gj.k r1 = new Gj.k
            r1.<init>(r0, r2)
            return r1
    }

    public static I.C1253n e(I.C1253n r9, float r10, float r11, int r12) {
            r0 = r12 & 1
            if (r0 == 0) goto L10
            z0.C0 r10 = r9.f6803b
            java.lang.Object r10 = r10.getValue()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
        L10:
            r12 = r12 & 2
            if (r12 == 0) goto L1a
            V extends I.s r11 = r9.f6804c
            I.o r11 = (I.C1255o) r11
            float r11 = r11.f6810a
        L1a:
            long r4 = r9.f6805d
            long r6 = r9.f6806e
            boolean r8 = r9.f6807f
            I.n r0 = new I.n
            I.S0<T, V extends I.s> r1 = r9.f6802a
            java.lang.Float r2 = java.lang.Float.valueOf(r10)
            I.o r3 = new I.o
            r3.<init>(r11)
            r0.<init>(r1, r2, r3, r4, r6, r8)
            return r0
    }

    public static final p445vi.d f(p445vi.e r5) {
            boolean r0 = r5 instanceof p445vi.d
            if (r0 == 0) goto L7
            vi.d r5 = (p445vi.d) r5
            return r5
        L7:
            boolean r0 = r5 instanceof p445vi.q
            if (r0 == 0) goto L6c
            vi.q r5 = (p445vi.q) r5
            java.util.List r5 = r5.getUpperBounds()
            r0 = r5
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L51
            java.lang.Object r1 = r0.next()
            r3 = r1
            vi.p r3 = (p445vi.p) r3
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl"
            kotlin.jvm.internal.l.e(r3, r4)
            yi.e0 r3 = (p503yi.e0) r3
            uj.z r3 = r3.f85726a
            uj.Y r3 = r3.n0()
            Ei.h r3 = r3.d()
            boolean r4 = r3 instanceof Ei.InterfaceC1072e
            if (r4 == 0) goto L3e
            r2 = r3
            Ei.e r2 = (Ei.InterfaceC1072e) r2
        L3e:
            if (r2 == 0) goto L18
            Ei.f r3 = r2.getKind()
            Ei.f r4 = Ei.EnumC1073f.INTERFACE
            if (r3 == r4) goto L18
            Ei.f r2 = r2.getKind()
            Ei.f r3 = Ei.EnumC1073f.ANNOTATION_CLASS
            if (r2 == r3) goto L18
            r2 = r1
        L51:
            vi.p r2 = (p445vi.p) r2
            if (r2 != 0) goto L5c
            java.lang.Object r5 = p042bi.v.d0(r5)
            r2 = r5
            vi.p r2 = (p445vi.p) r2
        L5c:
            if (r2 == 0) goto L63
            vi.d r5 = g(r2)
            return r5
        L63:
            kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            vi.d r5 = r5.b(r0)
            return r5
        L6c:
            yi.h0 r0 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot calculate JVM erasure for type: "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5)
            throw r0
    }

    public static final p445vi.d g(p445vi.p r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            vi.e r0 = r3.a()
            if (r0 == 0) goto L10
            vi.d r3 = f(r0)
            return r3
        L10:
            yi.h0 r0 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot calculate JVM erasure for type: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final p426uj.W h(p426uj.W r5, Fi.g r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            Fi.g r0 = p426uj.C6317i.a(r5)
            if (r0 != r6) goto Lc
            return r5
        Lc:
            vi.l<java.lang.Object>[] r0 = p426uj.C6317i.f77055a
            r1 = 0
            r0 = r0[r1]
            Aj.q r1 = p426uj.C6317i.f77056b
            r1.getClass()
            java.lang.String r2 = "property"
            kotlin.jvm.internal.l.g(r0, r2)
            Aj.c r0 = r5.d()
            int r1 = r1.f506a
            java.lang.Object r0 = r0.get(r1)
            uj.h r0 = (p426uj.C6316h) r0
            if (r0 == 0) goto L6d
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L30
            goto L5e
        L30:
            Aj.c<T> r1 = r5.f511a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L3b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L52
            java.lang.Object r3 = r1.next()
            r4 = r3
            uj.U r4 = (p426uj.U) r4
            boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
            if (r4 != 0) goto L3b
            r2.add(r3)
            goto L3b
        L52:
            int r0 = r2.size()
            Aj.c<T> r1 = r5.f511a
            int r1 = r1.d()
            if (r0 != r1) goto L60
        L5e:
            r0 = r5
            goto L69
        L60:
            uj.W$a r0 = p426uj.W.f77019b
            r0.getClass()
            uj.W r0 = uj.W.a.j(r2)
        L69:
            if (r0 != 0) goto L6c
            goto L6d
        L6c:
            r5 = r0
        L6d:
            java.util.Iterator r0 = r6.iterator()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L7e
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L7e
            goto La9
        L7e:
            uj.h r0 = new uj.h
            r0.<init>(r6)
            vi.d r6 = r0.b()
            uj.W$a r1 = p426uj.W.f77019b
            r1.getClass()
            java.lang.String r6 = r6.h()
            kotlin.jvm.internal.l.d(r6)
            java.lang.Object r2 = r1.f499a
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
            Aj.B r3 = new Aj.B
            r4 = 0
            r3.<init>(r1, r4)
            int r6 = r1.k(r2, r6, r3)
            Aj.c<T> r1 = r5.f511a
            java.lang.Object r6 = r1.get(r6)
            if (r6 == 0) goto Laa
        La9:
            return r5
        Laa:
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto Lba
            uj.W r5 = new uj.W
            java.util.List r6 = Bd.c.l(r0)
            r5.<init>(r6)
            return r5
        Lba:
            java.util.List r5 = p042bi.v.M0(r5)
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.ArrayList r5 = p042bi.v.v0(r0, r5)
            uj.W r5 = uj.W.a.j(r5)
            return r5
    }

    public static final p426uj.W i(Fi.g r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L13
            uj.W$a r2 = p426uj.W.f77019b
            r2.getClass()
            uj.W r2 = p426uj.W.f77020c
            return r2
        L13:
            uj.W$a r0 = p426uj.W.f77019b
            uj.h r1 = new uj.h
            r1.<init>(r2)
            java.util.List r2 = Bd.c.l(r1)
            r0.getClass()
            uj.W r2 = uj.W.a.j(r2)
            return r2
    }

    public static java.lang.String j(byte[] r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.length
            r0.<init>(r1)
            r1 = 0
        L7:
            int r2 = r5.length
            if (r1 >= r2) goto L86
            r2 = r5[r1]
            r3 = 34
            if (r2 == r3) goto L7e
            r3 = 39
            if (r2 == r3) goto L78
            r3 = 92
            if (r2 == r3) goto L72
            switch(r2) {
                case 7: goto L6c;
                case 8: goto L66;
                case 9: goto L60;
                case 10: goto L5a;
                case 11: goto L54;
                case 12: goto L4e;
                case 13: goto L48;
                default: goto L1b;
            }
        L1b:
            r4 = 32
            if (r2 < r4) goto L28
            r4 = 126(0x7e, float:1.77E-43)
            if (r2 > r4) goto L28
            char r2 = (char) r2
            r0.append(r2)
            goto L83
        L28:
            r0.append(r3)
            int r3 = r2 >>> 6
            r3 = r3 & 3
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            int r3 = r2 >>> 3
            r3 = r3 & 7
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            r2 = r2 & 7
            int r2 = r2 + 48
            char r2 = (char) r2
            r0.append(r2)
            goto L83
        L48:
            java.lang.String r2 = "\\r"
            r0.append(r2)
            goto L83
        L4e:
            java.lang.String r2 = "\\f"
            r0.append(r2)
            goto L83
        L54:
            java.lang.String r2 = "\\v"
            r0.append(r2)
            goto L83
        L5a:
            java.lang.String r2 = "\\n"
            r0.append(r2)
            goto L83
        L60:
            java.lang.String r2 = "\\t"
            r0.append(r2)
            goto L83
        L66:
            java.lang.String r2 = "\\b"
            r0.append(r2)
            goto L83
        L6c:
            java.lang.String r2 = "\\a"
            r0.append(r2)
            goto L83
        L72:
            java.lang.String r2 = "\\\\"
            r0.append(r2)
            goto L83
        L78:
            java.lang.String r2 = "\\'"
            r0.append(r2)
            goto L83
        L7e:
            java.lang.String r2 = "\\\""
            r0.append(r2)
        L83:
            int r1 = r1 + 1
            goto L7
        L86:
            java.lang.String r5 = r0.toString()
            return r5
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f5570a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.o()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.L5 r2 = com.google.android.gms.internal.measurement.L5.f53551b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.P5 r2 = (com.google.android.gms.internal.measurement.P5) r2
            boolean r2 = r2.g()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
