package p541a2;

import java.util.HashMap;
import p519Z1.C8045d;
import p519Z1.C8047f;
import p573c2.C10113g;
import p573c2.C10116j;

/* JADX INFO: renamed from: a2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8383f extends C8045d {

    /* JADX INFO: renamed from: A0 */
    public int f29101A0;

    /* JADX INFO: renamed from: B0 */
    public int f29102B0;

    /* JADX INFO: renamed from: C0 */
    public int f29103C0;

    /* JADX INFO: renamed from: D0 */
    public int f29104D0;

    /* JADX INFO: renamed from: E0 */
    public int f29105E0;

    /* JADX INFO: renamed from: F0 */
    public int f29106F0;

    /* JADX INFO: renamed from: G0 */
    public int f29107G0;

    /* JADX INFO: renamed from: H0 */
    public int f29108H0;

    /* JADX INFO: renamed from: I0 */
    public float f29109I0;

    /* JADX INFO: renamed from: J0 */
    public float f29110J0;

    /* JADX INFO: renamed from: K0 */
    public float f29111K0;

    /* JADX INFO: renamed from: L0 */
    public float f29112L0;

    /* JADX INFO: renamed from: n0 */
    public C10113g f29113n0;

    /* JADX INFO: renamed from: o0 */
    public HashMap<String, Float> f29114o0;

    /* JADX INFO: renamed from: p0 */
    public HashMap<String, Float> f29115p0;

    /* JADX INFO: renamed from: q0 */
    public HashMap<String, Float> f29116q0;

    /* JADX INFO: renamed from: r0 */
    public int f29117r0;

    /* JADX INFO: renamed from: s0 */
    public int f29118s0;

    /* JADX INFO: renamed from: t0 */
    public int f29119t0;

    /* JADX INFO: renamed from: u0 */
    public int f29120u0;

    /* JADX INFO: renamed from: v0 */
    public int f29121v0;

    /* JADX INFO: renamed from: w0 */
    public int f29122w0;

    /* JADX INFO: renamed from: x0 */
    public int f29123x0;

    /* JADX INFO: renamed from: y0 */
    public int f29124y0;

    /* JADX INFO: renamed from: z0 */
    public int f29125z0;

    public C8383f(C8047f c8047f, C8047f.d dVar) {
        super(c8047f, dVar);
        this.f29117r0 = 0;
        this.f29118s0 = -1;
        this.f29119t0 = -1;
        this.f29120u0 = -1;
        this.f29121v0 = -1;
        this.f29122w0 = -1;
        this.f29123x0 = -1;
        this.f29124y0 = 2;
        this.f29125z0 = 2;
        this.f29101A0 = 0;
        this.f29102B0 = 0;
        this.f29103C0 = 0;
        this.f29104D0 = 0;
        this.f29105E0 = 0;
        this.f29106F0 = 0;
        this.f29107G0 = -1;
        this.f29108H0 = 0;
        this.f29109I0 = 0.5f;
        this.f29110J0 = 0.5f;
        this.f29111K0 = 0.5f;
        this.f29112L0 = 0.5f;
        if (dVar == C8047f.d.VERTICAL_FLOW) {
            this.f29108H0 = 1;
        }
    }

    @Override // p519Z1.C8045d, p519Z1.C8042a, p519Z1.InterfaceC8046e
    public final void apply() {
        mo10594s();
        mo10565a(this.f29113n0);
        C10113g c10113g = this.f29113n0;
        c10113g.f37079a1 = this.f29108H0;
        c10113g.f37077Y0 = this.f29117r0;
        int i10 = this.f29107G0;
        if (i10 != -1) {
            c10113g.f37078Z0 = i10;
        }
        int i11 = this.f29103C0;
        if (i11 != 0) {
            c10113g.f37115B0 = i11;
        }
        int i12 = this.f29105E0;
        if (i12 != 0) {
            c10113g.f37122x0 = i12;
        }
        int i13 = this.f29104D0;
        if (i13 != 0) {
            c10113g.f37116C0 = i13;
        }
        int i14 = this.f29106F0;
        if (i14 != 0) {
            c10113g.f37123y0 = i14;
        }
        int i15 = this.f29102B0;
        if (i15 != 0) {
            c10113g.f37073U0 = i15;
        }
        int i16 = this.f29101A0;
        if (i16 != 0) {
            c10113g.f37074V0 = i16;
        }
        float f10 = this.f27937h;
        if (f10 != 0.5f) {
            c10113g.f37067O0 = f10;
        }
        float f11 = this.f29111K0;
        if (f11 != 0.5f) {
            c10113g.f37069Q0 = f11;
        }
        float f12 = this.f29112L0;
        if (f12 != 0.5f) {
            c10113g.f37071S0 = f12;
        }
        float f13 = this.f27939i;
        if (f13 != 0.5f) {
            c10113g.f37068P0 = f13;
        }
        float f14 = this.f29109I0;
        if (f14 != 0.5f) {
            c10113g.f37070R0 = f14;
        }
        float f15 = this.f29110J0;
        if (f15 != 0.5f) {
            c10113g.f37072T0 = f15;
        }
        int i17 = this.f29125z0;
        if (i17 != 2) {
            c10113g.f37075W0 = i17;
        }
        int i18 = this.f29124y0;
        if (i18 != 2) {
            c10113g.f37076X0 = i18;
        }
        int i19 = this.f29118s0;
        if (i19 != -1) {
            c10113g.f37062J0 = i19;
        }
        int i20 = this.f29119t0;
        if (i20 != -1) {
            c10113g.f37064L0 = i20;
        }
        int i21 = this.f29120u0;
        if (i21 != -1) {
            c10113g.f37066N0 = i21;
        }
        int i22 = this.f29121v0;
        if (i22 != -1) {
            c10113g.f37061I0 = i22;
        }
        int i23 = this.f29122w0;
        if (i23 != -1) {
            c10113g.f37063K0 = i23;
        }
        int i24 = this.f29123x0;
        if (i24 != -1) {
            c10113g.f37065M0 = i24;
        }
        m10593r();
    }

    @Override // p519Z1.C8045d
    /* JADX INFO: renamed from: s */
    public final C10116j mo10594s() {
        if (this.f29113n0 == null) {
            this.f29113n0 = new C10113g();
        }
        return this.f29113n0;
    }
}
