package p252m1;

/* JADX INFO: renamed from: m1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5468s implements p252m1.A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p252m1.A0[] f64996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p252m1.T0 f64997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p252m1.r f64998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p252m1.T0 f64999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p252m1.r f65000e;

    public C5468s(p252m1.A0[] r5) {
            r4 = this;
            r4.<init>()
            r4.f64996a = r5
            int r5 = r5.length
            m1.T0[] r0 = new p252m1.T0[r5]
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r5) goto L19
            m1.A0[] r3 = r4.f64996a
            r3 = r3[r2]
            m1.T0 r3 = r3.a()
            r0[r2] = r3
            int r2 = r2 + 1
            goto La
        L19:
            m1.R0 r5 = new m1.R0
            r5.<init>(r0)
            m1.T0 r0 = new m1.T0
            r0.<init>(r5)
            r4.f64997b = r0
            m1.A0[] r5 = r4.f64996a
            int r5 = r5.length
            m1.r[] r0 = new p252m1.r[r5]
            r2 = r1
        L2b:
            if (r2 >= r5) goto L3a
            m1.A0[] r3 = r4.f64996a
            r3 = r3[r2]
            m1.r r3 = r3.b()
            r0[r2] = r3
            int r2 = r2 + 1
            goto L2b
        L3a:
            m1.r r5 = new m1.r
            m1.p r2 = new m1.p
            r2.<init>(r0)
            r5.<init>(r2)
            r4.f64998c = r5
            m1.A0[] r5 = r4.f64996a
            int r5 = r5.length
            m1.T0[] r0 = new p252m1.T0[r5]
            r2 = r1
        L4c:
            if (r2 >= r5) goto L5b
            m1.A0[] r3 = r4.f64996a
            r3 = r3[r2]
            m1.T0 r3 = r3.d()
            r0[r2] = r3
            int r2 = r2 + 1
            goto L4c
        L5b:
            m1.S0 r5 = new m1.S0
            r5.<init>(r0)
            m1.T0 r0 = new m1.T0
            r0.<init>(r5)
            r4.f64999d = r0
            m1.A0[] r5 = r4.f64996a
            int r5 = r5.length
            m1.r[] r0 = new p252m1.r[r5]
        L6c:
            if (r1 >= r5) goto L7b
            m1.A0[] r2 = r4.f64996a
            r2 = r2[r1]
            m1.r r2 = r2.c()
            r0[r1] = r2
            int r1 = r1 + 1
            goto L6c
        L7b:
            m1.r r5 = new m1.r
            m1.q r1 = new m1.q
            r1.<init>(r0)
            r5.<init>(r1)
            r4.f65000e = r5
            return
    }

    @Override // p252m1.A0
    public final p252m1.T0 a() {
            r0 = this;
            m1.T0 r0 = r0.f64997b
            return r0
    }

    @Override // p252m1.A0
    public final p252m1.r b() {
            r0 = this;
            m1.r r0 = r0.f64998c
            return r0
    }

    @Override // p252m1.A0
    public final p252m1.r c() {
            r0 = this;
            m1.r r0 = r0.f65000e
            return r0
    }

    @Override // p252m1.A0
    public final p252m1.T0 d() {
            r0 = this;
            m1.T0 r0 = r0.f64999d
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.String r3 = ")"
            r4 = 0
            m1.A0[] r0 = r6.f64996a
            r1 = 0
            java.lang.String r2 = "innermostOf("
            r5 = 57
            java.lang.String r6 = p042bi.n.b0(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
