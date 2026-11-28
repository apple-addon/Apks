package E1;

/* JADX INFO: renamed from: E1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1058q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final E1.C1058q f3147g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G1.c f3153f;

    static {
            E1.q r0 = new E1.q
            G1.c r6 = G1.c.f4537c
            r4 = 1
            r5 = 1
            r1 = 0
            r2 = 0
            r3 = 1
            r0.<init>(r1, r2, r3, r4, r5, r6)
            E1.C1058q.f3147g = r0
            return
    }

    public C1058q(boolean r1, int r2, boolean r3, int r4, int r5, G1.c r6) {
            r0 = this;
            r0.<init>()
            r0.f3148a = r1
            r0.f3149b = r2
            r0.f3150c = r3
            r0.f3151d = r4
            r0.f3152e = r5
            r0.f3153f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof E1.C1058q
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E1.q r5 = (E1.C1058q) r5
            boolean r1 = r5.f3148a
            boolean r3 = r4.f3148a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r5.f3149b
            int r3 = r4.f3149b
            if (r3 != r1) goto L3b
            boolean r1 = r4.f3150c
            boolean r3 = r5.f3150c
            if (r1 == r3) goto L20
            return r2
        L20:
            int r1 = r5.f3151d
            int r3 = r4.f3151d
            if (r3 != r1) goto L3b
            int r1 = r5.f3152e
            int r3 = r4.f3152e
            if (r3 != r1) goto L3b
            r5.getClass()
            G1.c r4 = r4.f3153f
            G1.c r5 = r5.f3153f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L3a
            return r2
        L3a:
            return r0
        L3b:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f3148a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f3149b
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r3.f3150c
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = r3.f3151d
            int r0 = I.W.a(r2, r0, r1)
            int r1 = r3.f3152e
            r2 = 961(0x3c1, float:1.347E-42)
            int r0 = I.W.a(r1, r0, r2)
            G1.c r3 = r3.f3153f
            java.util.List<G1.b> r3 = r3.f4538a
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ImeOptions(singleLine="
            r0.<init>(r1)
            boolean r1 = r2.f3148a
            r0.append(r1)
            java.lang.String r1 = ", capitalization="
            r0.append(r1)
            int r1 = r2.f3149b
            java.lang.String r1 = E1.C1060t.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", autoCorrect="
            r0.append(r1)
            boolean r1 = r2.f3150c
            r0.append(r1)
            java.lang.String r1 = ", keyboardType="
            r0.append(r1)
            int r1 = r2.f3151d
            java.lang.String r1 = E1.C1061u.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", imeAction="
            r0.append(r1)
            int r1 = r2.f3152e
            java.lang.String r1 = E1.C1057p.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", platformImeOptions=null, hintLocales="
            r0.append(r1)
            G1.c r2 = r2.f3153f
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
