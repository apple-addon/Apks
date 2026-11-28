package p039bf;

import Bf.f;
import Bf.m;
import I6.P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends f implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f36114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f36115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f36116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f36117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f36118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f36119f;

    @Override // Bf.f
    public final void a(float f10, float f11, float f12, m mVar) {
        float f13;
        float f14;
        float f15 = this.f36116c;
        if (f15 == 0.0f) {
            mVar.e(f10, 0.0f);
            return;
        }
        float f16 = ((this.f36115b * 2.0f) + f15) / 2.0f;
        float f17 = f12 * this.f36114a;
        float f18 = f11 + this.f36118e;
        float fA = P.a(1.0f, f12, f16, this.f36117d * f12);
        if (fA / f16 >= 1.0f) {
            mVar.e(f10, 0.0f);
            return;
        }
        float f19 = this.f36119f;
        float f20 = f19 * f12;
        boolean z10 = f19 == -1.0f || Math.abs((f19 * 2.0f) - f15) < 0.1f;
        if (z10) {
            f13 = fA;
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
        mVar.e(f23, 0.0f);
        float f26 = f23 - f17;
        float f27 = f23 + f17;
        float f28 = f17 * 2.0f;
        mVar.a(f26, 0.0f, f27, f28, 270.0f, degrees);
        if (z10) {
            mVar.a(f18 - f16, (-f16) - f13, f18 + f16, f16 - f13, 180.0f - f25, (f25 * 2.0f) - 180.0f);
        } else {
            float f29 = this.f36115b;
            float f30 = f20 * 2.0f;
            float f31 = f29 + f30;
            float f32 = f18 - f16;
            mVar.a(f32, -(f20 + f29), f31 + f32, f29 + f20, 180.0f - f25, ((f25 * 2.0f) - 180.0f) / 2.0f);
            float f33 = f18 + f16;
            float f34 = this.f36115b;
            mVar.e(f33 - ((f34 / 2.0f) + f20), f34 + f20);
            float f35 = this.f36115b;
            mVar.a(f33 - (f30 + f35), -(f20 + f35), f33, f35 + f20, 90.0f, f25 - 90.0f);
        }
        mVar.a(f24 - f17, 0.0f, f24 + f17, f28, 270.0f - degrees, degrees);
        mVar.e(f10, 0.0f);
    }

    public final void b(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f36117d = f10;
    }
}
