package X;

import O.InterfaceC1775t;

/* JADX INFO: renamed from: X.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2689p implements InterfaceC1775t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2677d f25329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1775t f25330c;

    public C2689p(C2677d c2677d, InterfaceC1775t interfaceC1775t) {
        this.f25329b = c2677d;
        this.f25330c = interfaceC1775t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // O.InterfaceC1775t
    public final float a(float f10, float f11, float f12) {
        float fA = this.f25330c.a(f10, f11, f12);
        boolean z10 = false;
        if (f10 <= 0.0f ? f10 + f11 <= 0.0f : f10 + f11 > f12) {
            z10 = true;
        }
        float fAbs = Math.abs(fA);
        C2677d c2677d = this.f25329b;
        if (fAbs == 0.0f || !z10) {
            if (Math.abs(c2677d.f25237f) < 1.0E-6d) {
                return 0.0f;
            }
            float fQ = c2677d.f25237f * (-1.0f);
            if (((Boolean) c2677d.f25230H.getValue()).booleanValue()) {
                fQ += c2677d.q();
            }
            return p425ui.j.g(fQ, -f12, f12);
        }
        float fQ2 = c2677d.f25237f * (-1);
        while (fA > 0.0f && fQ2 < fA) {
            fQ2 += c2677d.q();
        }
        while (fA < 0.0f && fQ2 > fA) {
            fQ2 -= c2677d.q();
        }
        return fQ2;
    }
}
