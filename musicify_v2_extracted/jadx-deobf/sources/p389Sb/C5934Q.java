package p389Sb;

import bi.C10076o;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p177I6.C2282P;
import p195J3.C2446B;
import p295O1.C4292f;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p438V0.AbstractC6974U;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.InterfaceC6991f0;

/* JADX INFO: renamed from: Sb.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5934Q implements InterfaceC6991f0 {

    /* JADX INFO: renamed from: d */
    public static final List<Float> f19957d = C10076o.m14390t(Float.valueOf(0.65f), Float.valueOf(0.0f), Float.valueOf(0.6f), Float.valueOf(0.95f));

    /* JADX INFO: renamed from: e */
    public static final List<Float> f19958e = C10076o.m14390t(Float.valueOf(0.517f), Float.valueOf(0.0f), Float.valueOf(0.676f), Float.valueOf(1.0f));

    /* JADX INFO: renamed from: f */
    public static final float f19959f = (float) Math.sqrt(2.0f);

    /* JADX INFO: renamed from: a */
    public final float f19960a;

    /* JADX INFO: renamed from: b */
    public final float f19961b;

    /* JADX INFO: renamed from: c */
    public final float f19962c;

    public C5934Q(float f10, float f11, float f12) {
        this.f19960a = f10;
        this.f19961b = f11;
        this.f19962c = f12;
    }

    /* JADX INFO: renamed from: b */
    public static final void m8355b(C7000k c7000k, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        float fM3637a = C2282P.m3637a(f18, f16, f10, f14);
        float fM3637a2 = C2282P.m3637a(f19, f17, f10, f15);
        float f20 = f19959f;
        float f21 = ((f16 + f18) / f20) * f12;
        float f22 = f12 * ((f17 + f19) / f20);
        c7000k.mo9393K(f14 - (f16 * f11), f15 - (f17 * f11), fM3637a - f21, fM3637a2 - f22, fM3637a, fM3637a2);
        c7000k.mo9393K(fM3637a + f21, fM3637a2 + f22, (f11 * f18) + f14, (f11 * f19) + f15, (f13 * f18) + f14, (f13 * f19) + f15);
    }

    @Override // p438V0.InterfaceC6991f0
    /* JADX INFO: renamed from: a */
    public final AbstractC6974U mo4869a(long j10, EnumC4300n layoutDirection, InterfaceC4289c density) {
        C19981l.m26525g(layoutDirection, "layoutDirection");
        C19981l.m26525g(density, "density");
        float fMo6312A1 = density.mo6312A1(this.f19961b);
        float fMo6312A2 = density.mo6312A1(this.f19962c);
        C7000k c7000kM9449a = C7004m.m9449a();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10);
        float f10 = fMo6312A2 * 1.544f;
        float fMin = Math.min(fIntBitsToFloat2, fIntBitsToFloat - fMo6312A1) / 2.0f;
        float f11 = f10 > fMin ? fMin : f10;
        float f12 = f11 * 0.191f;
        float f13 = f11 - (0.446f * f11);
        float f14 = f12 * f19959f;
        C7000k c7000kM9449a2 = C7004m.m9449a();
        c7000kM9449a2.mo9392J(f11, fMo6312A1);
        c7000kM9449a2.mo9395M(fIntBitsToFloat2 - f11, fMo6312A1);
        m8355b(c7000kM9449a2, f12, f13, f14, f11, fIntBitsToFloat2, fMo6312A1, 1.0f, 0.0f, 0.0f, 1.0f);
        c7000kM9449a2.mo9395M(fIntBitsToFloat2, fIntBitsToFloat - f11);
        float f15 = f11;
        m8355b(c7000kM9449a2, f12, f13, f14, f15, fIntBitsToFloat2, fIntBitsToFloat, 0.0f, 1.0f, -1.0f, 0.0f);
        c7000kM9449a2.mo9395M(f11, fIntBitsToFloat);
        m8355b(c7000kM9449a2, f12, f13, f14, f15, 0.0f, fIntBitsToFloat, -1.0f, 0.0f, 0.0f, -1.0f);
        c7000kM9449a2.mo9395M(0.0f, fMo6312A1 + f11);
        m8355b(c7000kM9449a2, f12, f13, f14, f11, 0.0f, fMo6312A1, 0.0f, -1.0f, 1.0f, 0.0f);
        c7000kM9449a2.close();
        List<Float> list = f19958e;
        float fFloatValue = list.get(0).floatValue();
        float fFloatValue2 = list.get(1).floatValue();
        float fFloatValue3 = list.get(2).floatValue();
        float fFloatValue4 = list.get(3).floatValue();
        float f16 = 1.515f * fMo6312A1;
        float fIntBitsToFloat3 = this.f19960a;
        if (fIntBitsToFloat3 < 0.0f) {
            fIntBitsToFloat3 = Float.intBitsToFloat(i10) / 2.0f;
        }
        float f17 = fIntBitsToFloat3;
        float f18 = f17 - f16;
        float f19 = f17 + f16;
        C7000k c7000kM9449a3 = C7004m.m9449a();
        c7000kM9449a3.mo9392J(f18, fMo6312A1);
        float f20 = f17 - f18;
        float f21 = 0.0f - fMo6312A1;
        float f22 = (fFloatValue2 * f21) + fMo6312A1;
        float f23 = (fFloatValue4 * f21) + fMo6312A1;
        c7000kM9449a3.mo9393K((fFloatValue * f20) + f18, f22, (f20 * fFloatValue3) + f18, f23, f17, 0.0f);
        float f24 = f19 - f17;
        c7000kM9449a3.mo9393K((-(fFloatValue3 * f24)) + f19, f23, (-(fFloatValue * f24)) + f19, f22, f19, fMo6312A1);
        c7000kM9449a3.close();
        c7000kM9449a.m9443b(c7000kM9449a2, c7000kM9449a3, 2);
        return new AbstractC6974U.a(c7000kM9449a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5934Q)) {
            return false;
        }
        C5934Q c5934q = (C5934Q) obj;
        return Float.compare(this.f19960a, c5934q.f19960a) == 0 && C4292f.m6472e(this.f19961b, c5934q.f19961b) && C4292f.m6472e(this.f19962c, c5934q.f19962c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + C1361g.m2290b(this.f19962c, C1361g.m2290b(this.f19961b, Float.hashCode(this.f19960a) * 31, 31), 31);
    }

    public final String toString() {
        String strM6473g = C4292f.m6473g(this.f19961b);
        String strM6473g2 = C4292f.m6473g(this.f19962c);
        StringBuilder sb2 = new StringBuilder("BubbleTipPointerShape(pointerCenterXPx=");
        sb2.append(this.f19960a);
        sb2.append(", pointerHeight=");
        sb2.append(strM6473g);
        sb2.append(", cornerRadius=");
        return C2446B.m3847a(sb2, strM6473g2, ", useWidePointer=true)");
    }
}
