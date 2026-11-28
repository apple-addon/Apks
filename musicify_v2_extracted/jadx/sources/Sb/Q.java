package Sb;

import V0.C2545k;
import V0.C2547m;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q implements V0.f0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<Float> f19703d = p042bi.o.t(Float.valueOf(0.65f), Float.valueOf(0.0f), Float.valueOf(0.6f), Float.valueOf(0.95f));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List<Float> f19704e = p042bi.o.t(Float.valueOf(0.517f), Float.valueOf(0.0f), Float.valueOf(0.676f), Float.valueOf(1.0f));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f19705f = (float) Math.sqrt(2.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f19706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19708c;

    public Q(float f10, float f11, float f12) {
        this.f19706a = f10;
        this.f19707b = f11;
        this.f19708c = f12;
    }

    public static final void b(C2545k c2545k, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        float fA = I6.P.a(f18, f16, f10, f14);
        float fA2 = I6.P.a(f19, f17, f10, f15);
        float f20 = f19705f;
        float f21 = ((f16 + f18) / f20) * f12;
        float f22 = f12 * ((f17 + f19) / f20);
        c2545k.K(f14 - (f16 * f11), f15 - (f17 * f11), fA - f21, fA2 - f22, fA, fA2);
        c2545k.K(fA + f21, fA2 + f22, (f11 * f18) + f14, (f11 * f19) + f15, (f13 * f18) + f14, (f13 * f19) + f15);
    }

    @Override // V0.f0
    public final V0.U a(long j10, O1.n layoutDirection, O1.c density) {
        kotlin.jvm.internal.l.g(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.l.g(density, "density");
        float fA1 = density.A1(this.f19707b);
        float fA2 = density.A1(this.f19708c);
        C2545k c2545kA = C2547m.a();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10);
        float f10 = fA2 * 1.544f;
        float fMin = Math.min(fIntBitsToFloat2, fIntBitsToFloat - fA1) / 2.0f;
        float f11 = f10 > fMin ? fMin : f10;
        float f12 = f11 * 0.191f;
        float f13 = f11 - (0.446f * f11);
        float f14 = f12 * f19705f;
        C2545k c2545kA2 = C2547m.a();
        c2545kA2.J(f11, fA1);
        c2545kA2.M(fIntBitsToFloat2 - f11, fA1);
        b(c2545kA2, f12, f13, f14, f11, fIntBitsToFloat2, fA1, 1.0f, 0.0f, 0.0f, 1.0f);
        c2545kA2.M(fIntBitsToFloat2, fIntBitsToFloat - f11);
        float f15 = f11;
        b(c2545kA2, f12, f13, f14, f15, fIntBitsToFloat2, fIntBitsToFloat, 0.0f, 1.0f, -1.0f, 0.0f);
        c2545kA2.M(f11, fIntBitsToFloat);
        b(c2545kA2, f12, f13, f14, f15, 0.0f, fIntBitsToFloat, -1.0f, 0.0f, 0.0f, -1.0f);
        c2545kA2.M(0.0f, fA1 + f11);
        b(c2545kA2, f12, f13, f14, f11, 0.0f, fA1, 0.0f, -1.0f, 1.0f, 0.0f);
        c2545kA2.close();
        List<Float> list = f19704e;
        float fFloatValue = list.get(0).floatValue();
        float fFloatValue2 = list.get(1).floatValue();
        float fFloatValue3 = list.get(2).floatValue();
        float fFloatValue4 = list.get(3).floatValue();
        float f16 = 1.515f * fA1;
        float fIntBitsToFloat3 = this.f19706a;
        if (fIntBitsToFloat3 < 0.0f) {
            fIntBitsToFloat3 = Float.intBitsToFloat(i10) / 2.0f;
        }
        float f17 = fIntBitsToFloat3;
        float f18 = f17 - f16;
        float f19 = f17 + f16;
        C2545k c2545kA3 = C2547m.a();
        c2545kA3.J(f18, fA1);
        float f20 = f17 - f18;
        float f21 = 0.0f - fA1;
        float f22 = (fFloatValue2 * f21) + fA1;
        float f23 = (fFloatValue4 * f21) + fA1;
        c2545kA3.K((fFloatValue * f20) + f18, f22, (f20 * fFloatValue3) + f18, f23, f17, 0.0f);
        float f24 = f19 - f17;
        c2545kA3.K((-(fFloatValue3 * f24)) + f19, f23, (-(fFloatValue * f24)) + f19, f22, f19, fA1);
        c2545kA3.close();
        c2545kA.b(c2545kA2, c2545kA3, 2);
        return new V0.U.a(c2545kA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q2 = (Q) obj;
        return Float.compare(this.f19706a, q2.f19706a) == 0 && O1.f.e(this.f19707b, q2.f19707b) && O1.f.e(this.f19708c, q2.f19708c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + F9.g.b(this.f19708c, F9.g.b(this.f19707b, Float.hashCode(this.f19706a) * 31, 31), 31);
    }

    public final String toString() {
        String strG = O1.f.g(this.f19707b);
        String strG2 = O1.f.g(this.f19708c);
        StringBuilder sb2 = new StringBuilder("BubbleTipPointerShape(pointerCenterXPx=");
        sb2.append(this.f19706a);
        sb2.append(", pointerHeight=");
        sb2.append(strG);
        sb2.append(", cornerRadius=");
        return J3.B.a(sb2, strG2, ", useWidePointer=true)");
    }
}
