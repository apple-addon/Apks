package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends Z1.d {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public String f28718A0;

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
    public String f28730x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public String f28731y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public String f28732z0;

    public g(Z1.f fVar, Z1.f.d dVar) {
        super(fVar, dVar);
        this.f28721o0 = 0;
        this.f28722p0 = 0;
        this.f28723q0 = 0;
        this.f28724r0 = 0;
        if (dVar == Z1.f.d.ROW) {
            this.f28726t0 = 1;
        } else if (dVar == Z1.f.d.COLUMN) {
            this.f28727u0 = 1;
        }
    }

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
        s();
        p026b2.b bVar = this.f28720n0;
        int i10 = this.f28725s0;
        bVar.getClass();
        if ((i10 == 0 || i10 == 1) && bVar.f34993V0 != i10) {
            bVar.f34993V0 = i10;
        }
        int i11 = this.f28726t0;
        if (i11 != 0) {
            p026b2.b bVar2 = this.f28720n0;
            if (i11 > 50) {
                bVar2.getClass();
            } else if (bVar2.f34984M0 != i11) {
                bVar2.f34984M0 = i11;
                bVar2.m0();
                bVar2.i0();
            }
        }
        int i12 = this.f28727u0;
        if (i12 != 0) {
            p026b2.b bVar3 = this.f28720n0;
            if (i12 > 50) {
                bVar3.getClass();
            } else if (bVar3.f34986O0 != i12) {
                bVar3.f34986O0 = i12;
                bVar3.m0();
                bVar3.i0();
            }
        }
        float f10 = this.f28728v0;
        if (f10 != 0.0f) {
            p026b2.b bVar4 = this.f28720n0;
            if (f10 < 0.0f) {
                bVar4.getClass();
            } else if (bVar4.f34987P0 != f10) {
                bVar4.f34987P0 = f10;
            }
        }
        float f11 = this.f28729w0;
        if (f11 != 0.0f) {
            p026b2.b bVar5 = this.f28720n0;
            if (f11 < 0.0f) {
                bVar5.getClass();
            } else if (bVar5.f34988Q0 != f11) {
                bVar5.f34988Q0 = f11;
            }
        }
        String str = this.f28730x0;
        if (str != null && !str.isEmpty()) {
            p026b2.b bVar6 = this.f28720n0;
            String str2 = this.f28730x0;
            String str3 = bVar6.f34989R0;
            if (str3 == null || !str3.equals(str2)) {
                bVar6.f34989R0 = str2;
            }
        }
        String str4 = this.f28731y0;
        if (str4 != null && !str4.isEmpty()) {
            p026b2.b bVar7 = this.f28720n0;
            String str5 = this.f28731y0;
            String str6 = bVar7.f34990S0;
            if (str6 == null || !str6.equals(str5)) {
                bVar7.f34990S0 = str5;
            }
        }
        String str7 = this.f28732z0;
        if (str7 != null && !str7.isEmpty()) {
            p026b2.b bVar8 = this.f28720n0;
            String str8 = this.f28732z0;
            String str9 = bVar8.f34991T0;
            if (str9 == null || !str9.equals(str8.toString())) {
                bVar8.f34982K0 = false;
                bVar8.f34991T0 = str8.toString();
            }
        }
        String str10 = this.f28718A0;
        if (str10 != null && !str10.isEmpty()) {
            p026b2.b bVar9 = this.f28720n0;
            String str11 = this.f28718A0;
            String str12 = bVar9.f34992U0;
            if (str12 == null || !str12.equals(str11)) {
                bVar9.f34982K0 = false;
                bVar9.f34992U0 = str11;
            }
        }
        p026b2.b bVar10 = this.f28720n0;
        bVar10.f34998a1 = this.f28719B0;
        int i13 = this.f28721o0;
        bVar10.f36556z0 = i13;
        bVar10.f36547B0 = i13;
        bVar10.f36548C0 = i13;
        bVar10.f36546A0 = this.f28722p0;
        bVar10.f36554x0 = this.f28723q0;
        bVar10.f36555y0 = this.f28724r0;
        r();
    }

    @Override // Z1.d
    public final p048c2.j s() {
        if (this.f28720n0 == null) {
            this.f28720n0 = new p026b2.b();
        }
        return this.f28720n0;
    }
}
