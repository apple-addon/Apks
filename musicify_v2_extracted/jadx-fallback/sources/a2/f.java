package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends Z1.d {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f28693A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f28694B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f28695C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f28696D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f28697E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f28698F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public int f28699G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public int f28700H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public float f28701I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public float f28702J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public float f28703K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public float f28704L0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public p048c2.g f28705n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, java.lang.Float> f28706o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, java.lang.Float> f28707p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, java.lang.Float> f28708q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f28709r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f28710s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f28711t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f28712u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f28713v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f28714w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f28715x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f28716y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f28717z0;

    public f(Z1.f r3, Z1.f.d r4) {
            r2 = this;
            r2.<init>(r3, r4)
            r3 = 0
            r2.f28709r0 = r3
            r0 = -1
            r2.f28710s0 = r0
            r2.f28711t0 = r0
            r2.f28712u0 = r0
            r2.f28713v0 = r0
            r2.f28714w0 = r0
            r2.f28715x0 = r0
            r1 = 2
            r2.f28716y0 = r1
            r2.f28717z0 = r1
            r2.f28693A0 = r3
            r2.f28694B0 = r3
            r2.f28695C0 = r3
            r2.f28696D0 = r3
            r2.f28697E0 = r3
            r2.f28698F0 = r3
            r2.f28699G0 = r0
            r2.f28700H0 = r3
            r3 = 1056964608(0x3f000000, float:0.5)
            r2.f28701I0 = r3
            r2.f28702J0 = r3
            r2.f28703K0 = r3
            r2.f28704L0 = r3
            Z1.f$d r3 = Z1.f.d.VERTICAL_FLOW
            if (r4 != r3) goto L39
            r3 = 1
            r2.f28700H0 = r3
        L39:
            return
    }

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
            r5 = this;
            r5.s()
            c2.g r0 = r5.f28705n0
            r5.a(r0)
            c2.g r0 = r5.f28705n0
            int r1 = r5.f28700H0
            r0.f36512a1 = r1
            int r1 = r5.f28709r0
            r0.f36510Y0 = r1
            int r1 = r5.f28699G0
            r2 = -1
            if (r1 == r2) goto L19
            r0.f36511Z0 = r1
        L19:
            int r1 = r5.f28695C0
            if (r1 == 0) goto L1f
            r0.f36547B0 = r1
        L1f:
            int r1 = r5.f28697E0
            if (r1 == 0) goto L25
            r0.f36554x0 = r1
        L25:
            int r1 = r5.f28696D0
            if (r1 == 0) goto L2b
            r0.f36548C0 = r1
        L2b:
            int r1 = r5.f28698F0
            if (r1 == 0) goto L31
            r0.f36555y0 = r1
        L31:
            int r1 = r5.f28694B0
            if (r1 == 0) goto L37
            r0.f36506U0 = r1
        L37:
            int r1 = r5.f28693A0
            if (r1 == 0) goto L3d
            r0.f36507V0 = r1
        L3d:
            float r1 = r5.f27549h
            r3 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 == 0) goto L47
            r0.f36500O0 = r1
        L47:
            float r1 = r5.f28703K0
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 == 0) goto L4f
            r0.f36502Q0 = r1
        L4f:
            float r1 = r5.f28704L0
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 == 0) goto L57
            r0.f36504S0 = r1
        L57:
            float r1 = r5.f27551i
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 == 0) goto L5f
            r0.f36501P0 = r1
        L5f:
            float r1 = r5.f28701I0
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 == 0) goto L67
            r0.f36503R0 = r1
        L67:
            float r1 = r5.f28702J0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L6f
            r0.f36505T0 = r1
        L6f:
            int r1 = r5.f28717z0
            r3 = 2
            if (r1 == r3) goto L76
            r0.f36508W0 = r1
        L76:
            int r1 = r5.f28716y0
            if (r1 == r3) goto L7c
            r0.f36509X0 = r1
        L7c:
            int r1 = r5.f28710s0
            if (r1 == r2) goto L82
            r0.f36495J0 = r1
        L82:
            int r1 = r5.f28711t0
            if (r1 == r2) goto L88
            r0.f36497L0 = r1
        L88:
            int r1 = r5.f28712u0
            if (r1 == r2) goto L8e
            r0.f36499N0 = r1
        L8e:
            int r1 = r5.f28713v0
            if (r1 == r2) goto L94
            r0.f36494I0 = r1
        L94:
            int r1 = r5.f28714w0
            if (r1 == r2) goto L9a
            r0.f36496K0 = r1
        L9a:
            int r1 = r5.f28715x0
            if (r1 == r2) goto La0
            r0.f36498M0 = r1
        La0:
            r5.r()
            return
    }

    @Override // Z1.d
    public final p048c2.j s() {
            r1 = this;
            c2.g r0 = r1.f28705n0
            if (r0 != 0) goto Lb
            c2.g r0 = new c2.g
            r0.<init>()
            r1.f28705n0 = r0
        Lb:
            c2.g r1 = r1.f28705n0
            return r1
    }
}
