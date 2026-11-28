package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f27984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z3.InterfaceC2808p f27987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z3.M f27988g;

    public H(int r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f27982a = r1
            r0.f27983b = r2
            r0.f27984c = r3
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r4) {
            r3 = this;
            r3.f27987f = r4
            r0 = 1024(0x400, float:1.435E-42)
            r1 = 4
            Z3.M r4 = r4.track(r0, r1)
            r3.f27988g = r4
            z3.r$a r0 = new z3.r$a
            r0.<init>()
            java.lang.String r1 = r3.f27984c
            java.lang.String r2 = p509z3.A.n(r1)
            r0.f86958m = r2
            java.lang.String r1 = p509z3.A.n(r1)
            r0.f86959n = r1
            J3.C1365w.a(r0, r4)
            Z3.p r4 = r3.f27987f
            r4.endTracks()
            Z3.p r4 = r3.f27987f
            Z3.I r0 = new Z3.I
            r0.<init>()
            r4.b(r0)
            r4 = 1
            r3.f27986e = r4
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r6) throws java.io.IOException {
            r5 = this;
            r0 = 1
            r1 = 0
            int r2 = r5.f27983b
            int r5 = r5.f27982a
            r3 = -1
            if (r5 == r3) goto Ld
            if (r2 == r3) goto Ld
            r3 = r0
            goto Le
        Ld:
            r3 = r1
        Le:
            F3.m.y(r3)
            C3.K r3 = new C3.K
            r3.<init>(r2)
            byte[] r4 = r3.f1638a
            Z3.j r6 = (Z3.C2802j) r6
            r6.peekFully(r4, r1, r2, r1)
            int r6 = r3.H()
            if (r6 != r5) goto L24
            return r0
        L24:
            return r1
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r10, Z3.E r11) throws java.io.IOException {
            r9 = this;
            int r11 = r9.f27986e
            r0 = -1
            r1 = 2
            r2 = 1
            if (r11 == r2) goto L10
            if (r11 != r1) goto La
            return r0
        La:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>()
            throw r9
        L10:
            Z3.M r11 = r9.f27988g
            r11.getClass()
            r3 = 1024(0x400, float:1.435E-42)
            int r10 = r11.a(r10, r3, r2)
            r11 = 0
            if (r10 != r0) goto L2f
            r9.f27986e = r1
            Z3.M r2 = r9.f27988g
            int r6 = r9.f27985d
            r7 = 0
            r8 = 0
            r3 = 0
            r5 = 1
            r2.e(r3, r5, r6, r7, r8)
            r9.f27985d = r11
            return r11
        L2f:
            int r0 = r9.f27985d
            int r0 = r0 + r10
            r9.f27985d = r0
            return r11
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r1, long r3) {
            r0 = this;
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 1
            if (r1 == 0) goto Ld
            int r1 = r0.f27986e
            if (r1 != r2) goto Lc
            goto Ld
        Lc:
            return
        Ld:
            r0.f27986e = r2
            r1 = 0
            r0.f27985d = r1
            return
    }
}
