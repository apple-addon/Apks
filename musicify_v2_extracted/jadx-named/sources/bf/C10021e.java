package bf;

import p037Bf.C0384f;
import p037Bf.C0391m;
import p177I6.C2282P;

/* JADX INFO: renamed from: bf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10021e extends C0384f implements Cloneable {

    /* JADX INFO: renamed from: a */
    public float f36675a;

    /* JADX INFO: renamed from: b */
    public float f36676b;

    /* JADX INFO: renamed from: c */
    public float f36677c;

    /* JADX INFO: renamed from: d */
    public float f36678d;

    /* JADX INFO: renamed from: e */
    public float f36679e;

    /* JADX INFO: renamed from: f */
    public float f36680f;

    @Override // p037Bf.C0384f
    /* JADX INFO: renamed from: a */
    public final void mo655a(float f10, float f11, float f12, C0391m c0391m) {
        float f13;
        float f14;
        float f15 = this.f36677c;
        if (f15 == 0.0f) {
            c0391m.m697e(f10, 0.0f);
            return;
        }
        float f16 = ((this.f36676b * 2.0f) + f15) / 2.0f;
        float f17 = f12 * this.f36675a;
        float f18 = f11 + this.f36679e;
        float fM3637a = C2282P.m3637a(1.0f, f12, f16, this.f36678d * f12);
        if (fM3637a / f16 >= 1.0f) {
            c0391m.m697e(f10, 0.0f);
            return;
        }
        float f19 = this.f36680f;
        float f20 = f19 * f12;
        boolean z10 = f19 == -1.0f || Math.abs((f19 * 2.0f) - f15) < 0.1f;
        if (z10) {
            f13 = fM3637a;
            f14 = 0.0f;
        } else {
            f14 = 1.75f;
            f13 = 0.0f;
        }
        float f21 = f16 + f17;
        float f22 = f13 + f17;
        float fSqrt = (float) Math.sqrt((f21 * f21) - (f22 * f22));
        float f23 = f18 - fSqrt;
        float f24 = f18 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f22));
        float f25 = (90.0f - degrees) + f14;
        c0391m.m697e(f23, 0.0f);
        float f26 = f23 - f17;
        float f27 = f23 + f17;
        float f28 = f17 * 2.0f;
        c0391m.m693a(f26, 0.0f, f27, f28, 270.0f, degrees);
        if (z10) {
            c0391m.m693a(f18 - f16, (-f16) - f13, f18 + f16, f16 - f13, 180.0f - f25, (f25 * 2.0f) - 180.0f);
        } else {
            float f29 = this.f36676b;
            float f30 = f20 * 2.0f;
            float f31 = f29 + f30;
            float f32 = f18 - f16;
            c0391m.m693a(f32, -(f20 + f29), f31 + f32, f29 + f20, 180.0f - f25, ((f25 * 2.0f) - 180.0f) / 2.0f);
            float f33 = f18 + f16;
            float f34 = this.f36676b;
            c0391m.m697e(f33 - ((f34 / 2.0f) + f20), f34 + f20);
            float f35 = this.f36676b;
            c0391m.m693a(f33 - (f30 + f35), -(f20 + f35), f33, f35 + f20, 90.0f, f25 - 90.0f);
        }
        c0391m.m693a(f24 - f17, 0.0f, f24 + f17, f28, 270.0f - degrees, degrees);
        c0391m.m697e(f10, 0.0f);
    }

    /* JADX INFO: renamed from: b */
    public final void m14260b(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f36678d = f10;
    }
}
