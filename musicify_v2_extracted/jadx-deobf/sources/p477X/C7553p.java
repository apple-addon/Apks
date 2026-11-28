package p477X;

import p293O.InterfaceC4251t;
import p902ui.C23539j;

/* JADX INFO: renamed from: X.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7553p implements InterfaceC4251t {

    /* JADX INFO: renamed from: b */
    public final C7541d f25671b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4251t f25672c;

    public C7553p(C7541d c7541d, InterfaceC4251t interfaceC4251t) {
        this.f25671b = c7541d;
        this.f25672c = interfaceC4251t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p293O.InterfaceC4251t
    /* JADX INFO: renamed from: a */
    public final float mo6419a(float f10, float f11, float f12) {
        float fMo6419a = this.f25672c.mo6419a(f10, f11, f12);
        boolean z10 = false;
        if (f10 <= 0.0f ? f10 + f11 <= 0.0f : f10 + f11 > f12) {
            z10 = true;
        }
        float fAbs = Math.abs(fMo6419a);
        C7541d c7541d = this.f25671b;
        if (fAbs == 0.0f || !z10) {
            if (Math.abs(c7541d.f25575f) < 1.0E-6d) {
                return 0.0f;
            }
            float fM9988q = c7541d.f25575f * (-1.0f);
            if (((Boolean) c7541d.f25568H.getValue()).booleanValue()) {
                fM9988q += c7541d.m9988q();
            }
            return C23539j.m29859g(fM9988q, -f12, f12);
        }
        float fM9988q2 = c7541d.f25575f * (-1);
        while (fMo6419a > 0.0f && fM9988q2 < fMo6419a) {
            fM9988q2 += c7541d.m9988q();
        }
        while (fMo6419a < 0.0f && fM9988q2 > fMo6419a) {
            fM9988q2 -= c7541d.m9988q();
        }
        return fM9988q2;
    }
}
