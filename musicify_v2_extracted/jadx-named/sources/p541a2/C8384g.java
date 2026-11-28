package p541a2;

import p519Z1.C8045d;
import p519Z1.C8047f;
import p560b2.C9757b;
import p573c2.C10116j;

/* JADX INFO: renamed from: a2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8384g extends C8045d {

    /* JADX INFO: renamed from: A0 */
    public String f29126A0;

    /* JADX INFO: renamed from: B0 */
    public int f29127B0;

    /* JADX INFO: renamed from: n0 */
    public C9757b f29128n0;

    /* JADX INFO: renamed from: o0 */
    public int f29129o0;

    /* JADX INFO: renamed from: p0 */
    public int f29130p0;

    /* JADX INFO: renamed from: q0 */
    public int f29131q0;

    /* JADX INFO: renamed from: r0 */
    public int f29132r0;

    /* JADX INFO: renamed from: s0 */
    public int f29133s0;

    /* JADX INFO: renamed from: t0 */
    public int f29134t0;

    /* JADX INFO: renamed from: u0 */
    public int f29135u0;

    /* JADX INFO: renamed from: v0 */
    public float f29136v0;

    /* JADX INFO: renamed from: w0 */
    public float f29137w0;

    /* JADX INFO: renamed from: x0 */
    public String f29138x0;

    /* JADX INFO: renamed from: y0 */
    public String f29139y0;

    /* JADX INFO: renamed from: z0 */
    public String f29140z0;

    public C8384g(C8047f c8047f, C8047f.d dVar) {
        super(c8047f, dVar);
        this.f29129o0 = 0;
        this.f29130p0 = 0;
        this.f29131q0 = 0;
        this.f29132r0 = 0;
        if (dVar == C8047f.d.ROW) {
            this.f29134t0 = 1;
        } else if (dVar == C8047f.d.COLUMN) {
            this.f29135u0 = 1;
        }
    }

    @Override // p519Z1.C8045d, p519Z1.C8042a, p519Z1.InterfaceC8046e
    public final void apply() {
        mo10594s();
        C9757b c9757b = this.f29128n0;
        int i10 = this.f29133s0;
        c9757b.getClass();
        if ((i10 == 0 || i10 == 1) && c9757b.f35537V0 != i10) {
            c9757b.f35537V0 = i10;
        }
        int i11 = this.f29134t0;
        if (i11 != 0) {
            C9757b c9757b2 = this.f29128n0;
            if (i11 > 50) {
                c9757b2.getClass();
            } else if (c9757b2.f35528M0 != i11) {
                c9757b2.f35528M0 = i11;
                c9757b2.m14079m0();
                c9757b2.m14076i0();
            }
        }
        int i12 = this.f29135u0;
        if (i12 != 0) {
            C9757b c9757b3 = this.f29128n0;
            if (i12 > 50) {
                c9757b3.getClass();
            } else if (c9757b3.f35530O0 != i12) {
                c9757b3.f35530O0 = i12;
                c9757b3.m14079m0();
                c9757b3.m14076i0();
            }
        }
        float f10 = this.f29136v0;
        if (f10 != 0.0f) {
            C9757b c9757b4 = this.f29128n0;
            if (f10 < 0.0f) {
                c9757b4.getClass();
            } else if (c9757b4.f35531P0 != f10) {
                c9757b4.f35531P0 = f10;
            }
        }
        float f11 = this.f29137w0;
        if (f11 != 0.0f) {
            C9757b c9757b5 = this.f29128n0;
            if (f11 < 0.0f) {
                c9757b5.getClass();
            } else if (c9757b5.f35532Q0 != f11) {
                c9757b5.f35532Q0 = f11;
            }
        }
        String str = this.f29138x0;
        if (str != null && !str.isEmpty()) {
            C9757b c9757b6 = this.f29128n0;
            String str2 = this.f29138x0;
            String str3 = c9757b6.f35533R0;
            if (str3 == null || !str3.equals(str2)) {
                c9757b6.f35533R0 = str2;
            }
        }
        String str4 = this.f29139y0;
        if (str4 != null && !str4.isEmpty()) {
            C9757b c9757b7 = this.f29128n0;
            String str5 = this.f29139y0;
            String str6 = c9757b7.f35534S0;
            if (str6 == null || !str6.equals(str5)) {
                c9757b7.f35534S0 = str5;
            }
        }
        String str7 = this.f29140z0;
        if (str7 != null && !str7.isEmpty()) {
            C9757b c9757b8 = this.f29128n0;
            String str8 = this.f29140z0;
            String str9 = c9757b8.f35535T0;
            if (str9 == null || !str9.equals(str8.toString())) {
                c9757b8.f35526K0 = false;
                c9757b8.f35535T0 = str8.toString();
            }
        }
        String str10 = this.f29126A0;
        if (str10 != null && !str10.isEmpty()) {
            C9757b c9757b9 = this.f29128n0;
            String str11 = this.f29126A0;
            String str12 = c9757b9.f35536U0;
            if (str12 == null || !str12.equals(str11)) {
                c9757b9.f35526K0 = false;
                c9757b9.f35536U0 = str11;
            }
        }
        C9757b c9757b10 = this.f29128n0;
        c9757b10.f35542a1 = this.f29127B0;
        int i13 = this.f29129o0;
        c9757b10.f37124z0 = i13;
        c9757b10.f37115B0 = i13;
        c9757b10.f37116C0 = i13;
        c9757b10.f37114A0 = this.f29130p0;
        c9757b10.f37122x0 = this.f29131q0;
        c9757b10.f37123y0 = this.f29132r0;
        m10593r();
    }

    @Override // p519Z1.C8045d
    /* JADX INFO: renamed from: s */
    public final C10116j mo10594s() {
        if (this.f29128n0 == null) {
            this.f29128n0 = new C9757b();
        }
        return this.f29128n0;
    }
}
