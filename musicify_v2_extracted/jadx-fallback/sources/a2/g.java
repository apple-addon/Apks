package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends Z1.d {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public java.lang.String f28718A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f28719B0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public p026b2.b f28720n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f28721o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f28722p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f28723q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f28724r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f28725s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f28726t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f28727u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public float f28728v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public float f28729w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public java.lang.String f28730x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public java.lang.String f28731y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public java.lang.String f28732z0;

    public g(Z1.f r2, Z1.f.d r3) {
            r1 = this;
            r1.<init>(r2, r3)
            r2 = 0
            r1.f28721o0 = r2
            r1.f28722p0 = r2
            r1.f28723q0 = r2
            r1.f28724r0 = r2
            Z1.f$d r2 = Z1.f.d.ROW
            r0 = 1
            if (r3 != r2) goto L14
            r1.f28726t0 = r0
            return
        L14:
            Z1.f$d r2 = Z1.f.d.COLUMN
            if (r3 != r2) goto L1a
            r1.f28727u0 = r0
        L1a:
            return
    }

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
            r5 = this;
            r5.s()
            b2.b r0 = r5.f28720n0
            int r1 = r5.f28725s0
            r0.getClass()
            if (r1 == 0) goto L10
            r2 = 1
            if (r1 == r2) goto L10
            goto L17
        L10:
            int r2 = r0.f34993V0
            if (r2 != r1) goto L15
            goto L17
        L15:
            r0.f34993V0 = r1
        L17:
            int r0 = r5.f28726t0
            r1 = 50
            if (r0 == 0) goto L32
            b2.b r2 = r5.f28720n0
            if (r0 <= r1) goto L25
            r2.getClass()
            goto L32
        L25:
            int r3 = r2.f34984M0
            if (r3 != r0) goto L2a
            goto L32
        L2a:
            r2.f34984M0 = r0
            r2.m0()
            r2.i0()
        L32:
            int r0 = r5.f28727u0
            if (r0 == 0) goto L4b
            b2.b r2 = r5.f28720n0
            if (r0 <= r1) goto L3e
            r2.getClass()
            goto L4b
        L3e:
            int r1 = r2.f34986O0
            if (r1 != r0) goto L43
            goto L4b
        L43:
            r2.f34986O0 = r0
            r2.m0()
            r2.i0()
        L4b:
            float r0 = r5.f28728v0
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 == 0) goto L65
            b2.b r2 = r5.f28720n0
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 >= 0) goto L5c
            r2.getClass()
            goto L65
        L5c:
            float r3 = r2.f34987P0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L63
            goto L65
        L63:
            r2.f34987P0 = r0
        L65:
            float r0 = r5.f28729w0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 == 0) goto L7e
            b2.b r2 = r5.f28720n0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 >= 0) goto L75
            r2.getClass()
            goto L7e
        L75:
            float r1 = r2.f34988Q0
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 != 0) goto L7c
            goto L7e
        L7c:
            r2.f34988Q0 = r0
        L7e:
            java.lang.String r0 = r5.f28730x0
            if (r0 == 0) goto L99
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L99
            b2.b r0 = r5.f28720n0
            java.lang.String r1 = r5.f28730x0
            java.lang.String r2 = r0.f34989R0
            if (r2 == 0) goto L97
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L97
            goto L99
        L97:
            r0.f34989R0 = r1
        L99:
            java.lang.String r0 = r5.f28731y0
            if (r0 == 0) goto Lb4
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb4
            b2.b r0 = r5.f28720n0
            java.lang.String r1 = r5.f28731y0
            java.lang.String r2 = r0.f34990S0
            if (r2 == 0) goto Lb2
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto Lb2
            goto Lb4
        Lb2:
            r0.f34990S0 = r1
        Lb4:
            java.lang.String r0 = r5.f28732z0
            r1 = 0
            if (r0 == 0) goto Lda
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lda
            b2.b r0 = r5.f28720n0
            java.lang.String r2 = r5.f28732z0
            java.lang.String r3 = r0.f34991T0
            if (r3 == 0) goto Ld2
            java.lang.String r4 = r2.toString()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto Ld2
            goto Lda
        Ld2:
            r0.f34982K0 = r1
            java.lang.String r2 = r2.toString()
            r0.f34991T0 = r2
        Lda:
            java.lang.String r0 = r5.f28718A0
            if (r0 == 0) goto Lf7
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lf7
            b2.b r0 = r5.f28720n0
            java.lang.String r2 = r5.f28718A0
            java.lang.String r3 = r0.f34992U0
            if (r3 == 0) goto Lf3
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto Lf3
            goto Lf7
        Lf3:
            r0.f34982K0 = r1
            r0.f34992U0 = r2
        Lf7:
            b2.b r0 = r5.f28720n0
            int r1 = r5.f28719B0
            r0.f34998a1 = r1
            int r1 = r5.f28721o0
            r0.f36556z0 = r1
            r0.f36547B0 = r1
            r0.f36548C0 = r1
            int r1 = r5.f28722p0
            r0.f36546A0 = r1
            int r1 = r5.f28723q0
            r0.f36554x0 = r1
            int r1 = r5.f28724r0
            r0.f36555y0 = r1
            r5.r()
            return
    }

    @Override // Z1.d
    public final p048c2.j s() {
            r1 = this;
            b2.b r0 = r1.f28720n0
            if (r0 != 0) goto Lb
            b2.b r0 = new b2.b
            r0.<init>()
            r1.f28720n0 = r0
        Lb:
            b2.b r1 = r1.f28720n0
            return r1
    }
}
