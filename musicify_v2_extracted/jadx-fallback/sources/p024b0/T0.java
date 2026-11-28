package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p024b0.T0 f34369g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Boolean f34371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Boolean f34374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G1.c f34375f;

    static {
            b0.T0 r0 = new b0.T0
            r1 = 127(0x7f, float:1.78E-43)
            r2 = 0
            r0.<init>(r2, r2, r2, r1)
            p024b0.T0.f34369g = r0
            return
    }

    public /* synthetic */ T0(int r11, int r12, int r13, int r14) {
            r10 = this;
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = r14 & 1
            r2 = -1
            if (r1 == 0) goto L9
            r4 = r2
            goto La
        L9:
            r4 = r11
        La:
            r11 = r14 & 2
            if (r11 == 0) goto Lf
            r0 = 0
        Lf:
            r5 = r0
            r11 = r14 & 4
            if (r11 == 0) goto L15
            r12 = 0
        L15:
            r6 = r12
            r11 = r14 & 8
            if (r11 == 0) goto L1c
            r7 = r2
            goto L1d
        L1c:
            r7 = r13
        L1d:
            r8 = 0
            r9 = 0
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
    }

    public T0(int r1, java.lang.Boolean r2, int r3, int r4, java.lang.Boolean r5, G1.c r6) {
            r0 = this;
            r0.<init>()
            r0.f34370a = r1
            r0.f34371b = r2
            r0.f34372c = r3
            r0.f34373d = r4
            r0.f34374e = r5
            r0.f34375f = r6
            return
    }

    public final int a() {
            r2 = this;
            E1.p r0 = new E1.p
            int r2 = r2.f34373d
            r0.<init>(r2)
            r1 = -1
            if (r2 != r1) goto Lb
            r0 = 0
        Lb:
            if (r0 == 0) goto L10
            int r2 = r0.f3146a
            return r2
        L10:
            r2 = 1
            return r2
    }

    public final boolean b() {
            r2 = this;
            int r0 = r2.f34370a
            r1 = -1
            if (r0 != r1) goto L1b
            java.lang.Boolean r0 = r2.f34371b
            if (r0 != 0) goto L1b
            int r0 = r2.f34372c
            if (r0 != 0) goto L1b
            int r0 = r2.f34373d
            if (r0 != r1) goto L1b
            java.lang.Boolean r0 = r2.f34374e
            if (r0 != 0) goto L1b
            G1.c r2 = r2.f34375f
            if (r2 != 0) goto L1b
            r2 = 1
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public final E1.C1058q c(boolean r8) {
            r7 = this;
            E1.q r0 = new E1.q
            E1.t r1 = new E1.t
            int r2 = r7.f34370a
            r1.<init>(r2)
            r3 = -1
            r4 = 0
            if (r2 != r3) goto Le
            r1 = r4
        Le:
            if (r1 == 0) goto L14
            int r1 = r1.f3158a
        L12:
            r2 = r1
            goto L16
        L14:
            r1 = 0
            goto L12
        L16:
            r1 = 1
            java.lang.Boolean r3 = r7.f34371b
            if (r3 == 0) goto L20
            boolean r3 = r3.booleanValue()
            goto L21
        L20:
            r3 = r1
        L21:
            E1.u r5 = new E1.u
            int r6 = r7.f34372c
            r5.<init>(r6)
            if (r6 != 0) goto L2b
            goto L2c
        L2b:
            r4 = r5
        L2c:
            if (r4 == 0) goto L30
            int r1 = r4.f3159a
        L30:
            r4 = r1
            int r5 = r7.a()
            G1.c r7 = r7.f34375f
            if (r7 != 0) goto L3b
            G1.c r7 = G1.c.f4537c
        L3b:
            r6 = r7
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p024b0.T0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            b0.T0 r5 = (p024b0.T0) r5
            int r1 = r5.f34370a
            int r3 = r4.f34370a
            if (r3 != r1) goto L43
            java.lang.Boolean r1 = r4.f34371b
            java.lang.Boolean r3 = r5.f34371b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1d
            return r2
        L1d:
            int r1 = r5.f34372c
            int r3 = r4.f34372c
            if (r3 != r1) goto L43
            int r1 = r5.f34373d
            int r3 = r4.f34373d
            if (r3 != r1) goto L43
            r5.getClass()
            java.lang.Boolean r1 = r4.f34374e
            java.lang.Boolean r3 = r5.f34374e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L37
            return r2
        L37:
            G1.c r4 = r4.f34375f
            G1.c r5 = r5.f34375f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L42
            return r2
        L42:
            return r0
        L43:
            return r2
    }

    public final int hashCode() {
            r5 = this;
            int r0 = r5.f34370a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            java.lang.Boolean r3 = r5.f34371b
            if (r3 == 0) goto L13
            int r3 = r3.hashCode()
            goto L14
        L13:
            r3 = r2
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r3 = r5.f34372c
            int r0 = I.W.a(r3, r0, r1)
            int r3 = r5.f34373d
            r4 = 961(0x3c1, float:1.347E-42)
            int r0 = I.W.a(r3, r0, r4)
            java.lang.Boolean r3 = r5.f34374e
            if (r3 == 0) goto L2d
            int r3 = r3.hashCode()
            goto L2e
        L2d:
            r3 = r2
        L2e:
            int r0 = r0 + r3
            int r0 = r0 * r1
            G1.c r5 = r5.f34375f
            if (r5 == 0) goto L3a
            java.util.List<G1.b> r5 = r5.f4538a
            int r2 = r5.hashCode()
        L3a:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "KeyboardOptions(capitalization="
            r0.<init>(r1)
            int r1 = r2.f34370a
            java.lang.String r1 = E1.C1060t.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", autoCorrectEnabled="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f34371b
            r0.append(r1)
            java.lang.String r1 = ", keyboardType="
            r0.append(r1)
            int r1 = r2.f34372c
            java.lang.String r1 = E1.C1061u.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", imeAction="
            r0.append(r1)
            int r1 = r2.f34373d
            java.lang.String r1 = E1.C1057p.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", platformImeOptions=nullshowKeyboardOnFocus="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f34374e
            r0.append(r1)
            java.lang.String r1 = ", hintLocales="
            r0.append(r1)
            G1.c r2 = r2.f34375f
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
