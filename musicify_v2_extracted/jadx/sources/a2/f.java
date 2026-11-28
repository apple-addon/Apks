package a2;

import java.util.HashMap;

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
    public HashMap<String, Float> f28706o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public HashMap<String, Float> f28707p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public HashMap<String, Float> f28708q0;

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

    public f(Z1.f fVar, Z1.f.d dVar) {
        super(fVar, dVar);
        this.f28709r0 = 0;
        this.f28710s0 = -1;
        this.f28711t0 = -1;
        this.f28712u0 = -1;
        this.f28713v0 = -1;
        this.f28714w0 = -1;
        this.f28715x0 = -1;
        this.f28716y0 = 2;
        this.f28717z0 = 2;
        this.f28693A0 = 0;
        this.f28694B0 = 0;
        this.f28695C0 = 0;
        this.f28696D0 = 0;
        this.f28697E0 = 0;
        this.f28698F0 = 0;
        this.f28699G0 = -1;
        this.f28700H0 = 0;
        this.f28701I0 = 0.5f;
        this.f28702J0 = 0.5f;
        this.f28703K0 = 0.5f;
        this.f28704L0 = 0.5f;
        if (dVar == Z1.f.d.VERTICAL_FLOW) {
            this.f28700H0 = 1;
        }
    }

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
        s();
        a(this.f28705n0);
        p048c2.g gVar = this.f28705n0;
        gVar.f36512a1 = this.f28700H0;
        gVar.f36510Y0 = this.f28709r0;
        int i10 = this.f28699G0;
        if (i10 != -1) {
            gVar.f36511Z0 = i10;
        }
        int i11 = this.f28695C0;
        if (i11 != 0) {
            gVar.f36547B0 = i11;
        }
        int i12 = this.f28697E0;
        if (i12 != 0) {
            gVar.f36554x0 = i12;
        }
        int i13 = this.f28696D0;
        if (i13 != 0) {
            gVar.f36548C0 = i13;
        }
        int i14 = this.f28698F0;
        if (i14 != 0) {
            gVar.f36555y0 = i14;
        }
        int i15 = this.f28694B0;
        if (i15 != 0) {
            gVar.f36506U0 = i15;
        }
        int i16 = this.f28693A0;
        if (i16 != 0) {
            gVar.f36507V0 = i16;
        }
        float f10 = this.f27549h;
        if (f10 != 0.5f) {
            gVar.f36500O0 = f10;
        }
        float f11 = this.f28703K0;
        if (f11 != 0.5f) {
            gVar.f36502Q0 = f11;
        }
        float f12 = this.f28704L0;
        if (f12 != 0.5f) {
            gVar.f36504S0 = f12;
        }
        float f13 = this.f27551i;
        if (f13 != 0.5f) {
            gVar.f36501P0 = f13;
        }
        float f14 = this.f28701I0;
        if (f14 != 0.5f) {
            gVar.f36503R0 = f14;
        }
        float f15 = this.f28702J0;
        if (f15 != 0.5f) {
            gVar.f36505T0 = f15;
        }
        int i17 = this.f28717z0;
        if (i17 != 2) {
            gVar.f36508W0 = i17;
        }
        int i18 = this.f28716y0;
        if (i18 != 2) {
            gVar.f36509X0 = i18;
        }
        int i19 = this.f28710s0;
        if (i19 != -1) {
            gVar.f36495J0 = i19;
        }
        int i20 = this.f28711t0;
        if (i20 != -1) {
            gVar.f36497L0 = i20;
        }
        int i21 = this.f28712u0;
        if (i21 != -1) {
            gVar.f36499N0 = i21;
        }
        int i22 = this.f28713v0;
        if (i22 != -1) {
            gVar.f36494I0 = i22;
        }
        int i23 = this.f28714w0;
        if (i23 != -1) {
            gVar.f36496K0 = i23;
        }
        int i24 = this.f28715x0;
        if (i24 != -1) {
            gVar.f36498M0 = i24;
        }
        r();
    }

    @Override // Z1.d
    public final p048c2.j s() {
        if (this.f28705n0 == null) {
            this.f28705n0 = new p048c2.g();
        }
        return this.f28705n0;
    }
}
