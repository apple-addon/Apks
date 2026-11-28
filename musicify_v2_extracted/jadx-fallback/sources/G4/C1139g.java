package G4;

/* JADX INFO: renamed from: G4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1139g implements Z3.InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G4.C1140h f4750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f4752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.I f4753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z3.InterfaceC2808p f4754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4758i;

    static {
            return
    }

    public C1139g() {
            r5 = this;
            r5.<init>()
            G4.h r0 = new G4.h
            r1 = 1
            java.lang.String r2 = "audio/mp4a-latm"
            r3 = 0
            r4 = 0
            r0.<init>(r3, r2, r4, r1)
            r5.f4750a = r0
            C3.K r0 = new C3.K
            r1 = 2048(0x800, float:2.87E-42)
            r0.<init>(r1)
            r5.f4751b = r0
            r0 = -1
            r5.f4756g = r0
            C3.K r0 = new C3.K
            r1 = 10
            r0.<init>(r1)
            r5.f4752c = r0
            C3.I r1 = new C3.I
            byte[] r0 = r0.f1638a
            int r2 = r0.length
            r1.<init>(r0, r2)
            r5.f4753d = r1
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void a(Z3.InterfaceC2808p r4) {
            r3 = this;
            r3.f4754e = r4
            G4.K$c r0 = new G4.K$c
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2)
            G4.h r3 = r3.f4750a
            r3.d(r4, r0)
            r4.endTracks()
            return
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(Z3.InterfaceC2807o r10) throws java.io.IOException {
            r9 = this;
            Z3.j r10 = (Z3.C2802j) r10
            r0 = 0
            r1 = r0
        L4:
            C3.K r2 = r9.f4752c
            byte[] r3 = r2.f1638a
            r4 = 10
            r10.peekFully(r3, r0, r4, r0)
            r2.N(r0)
            int r3 = r2.D()
            r4 = 4801587(0x494433, float:6.728456E-39)
            if (r3 == r4) goto L84
            r10.f28094f = r0
            r10.c(r1, r0)
            long r2 = r9.f4756g
            r4 = -1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L29
            long r2 = (long) r1
            r9.f4756g = r2
        L29:
            r3 = 0
            r2 = r1
            r0 = r3
            r4 = r0
        L2d:
            C3.K r5 = r9.f4752c
            byte[] r6 = r5.f1638a
            r7 = 2
            r10.peekFully(r6, r3, r7, r3)
            r5.N(r3)
            int r6 = r5.H()
            r7 = 65526(0xfff6, float:9.1821E-41)
            r6 = r6 & r7
            r7 = 65520(0xfff0, float:9.1813E-41)
            if (r6 != r7) goto L75
            r6 = 1
            int r0 = r0 + r6
            r7 = 4
            if (r0 < r7) goto L4f
            r8 = 188(0xbc, float:2.63E-43)
            if (r4 <= r8) goto L4f
            return r6
        L4f:
            byte[] r5 = r5.f1638a
            r10.peekFully(r5, r3, r7, r3)
            C3.I r5 = r9.f4753d
            r6 = 14
            r5.m(r6)
            r6 = 13
            int r5 = r5.g(r6)
            r6 = 6
            if (r5 > r6) goto L6e
            int r2 = r2 + 1
            r10.f28094f = r3
            r10.c(r2, r3)
        L6b:
            r0 = r3
            r4 = r0
            goto L7d
        L6e:
            int r6 = r5 + (-6)
            r10.c(r6, r3)
            int r4 = r4 + r5
            goto L7d
        L75:
            int r2 = r2 + 1
            r10.f28094f = r3
            r10.c(r2, r3)
            goto L6b
        L7d:
            int r5 = r2 - r1
            r6 = 8192(0x2000, float:1.148E-41)
            if (r5 < r6) goto L2d
            return r3
        L84:
            r3 = 3
            r2.O(r3)
            int r2 = r2.z()
            int r3 = r2 + 10
            int r1 = r1 + r3
            r10.c(r2, r0)
            goto L4
    }

    @Override // Z3.InterfaceC2806n
    public final int c(Z3.InterfaceC2807o r9, Z3.E r10) throws java.io.IOException {
            r8 = this;
            Z3.p r10 = r8.f4754e
            r10.getClass()
            r10 = r9
            Z3.j r10 = (Z3.C2802j) r10
            long r0 = r10.f28091c
            C3.K r10 = r8.f4751b
            byte[] r0 = r10.f1638a
            r1 = 2048(0x800, float:2.87E-42)
            Z3.j r9 = (Z3.C2802j) r9
            r2 = 0
            int r9 = r9.read(r0, r2, r1)
            r0 = -1
            r1 = 1
            if (r9 != r0) goto L1d
            r3 = r1
            goto L1e
        L1d:
            r3 = r2
        L1e:
            boolean r4 = r8.f4758i
            if (r4 == 0) goto L23
            goto L34
        L23:
            Z3.p r4 = r8.f4754e
            Z3.F$b r5 = new Z3.F$b
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.<init>(r6)
            r4.b(r5)
            r8.f4758i = r1
        L34:
            if (r3 == 0) goto L37
            return r0
        L37:
            r10.N(r2)
            r10.M(r9)
            boolean r9 = r8.f4757h
            G4.h r0 = r8.f4750a
            if (r9 != 0) goto L49
            long r3 = r8.f4755f
            r0.f4779u = r3
            r8.f4757h = r1
        L49:
            r0.b(r10)
            return r2
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
            r0 = this;
            return
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long r1, long r3) {
            r0 = this;
            r1 = 0
            r0.f4757h = r1
            G4.h r1 = r0.f4750a
            r1.seek()
            r0.f4755f = r3
            return
    }
}
