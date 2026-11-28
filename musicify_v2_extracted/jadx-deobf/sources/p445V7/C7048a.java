package p445V7;

import bi.C10076o;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p037Bf.C0384f;
import p037Bf.C0391m;

/* JADX INFO: renamed from: V7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7048a extends C0384f {

    /* JADX INFO: renamed from: d */
    public static final List<Float> f23814d = C10076o.m14390t(Float.valueOf(0.65f), Float.valueOf(0.0f), Float.valueOf(0.6f), Float.valueOf(0.95f));

    /* JADX INFO: renamed from: e */
    public static final List<Float> f23815e = C10076o.m14390t(Float.valueOf(0.75f), Float.valueOf(0.0f), Float.valueOf(0.71f), Float.valueOf(0.95f));

    /* JADX INFO: renamed from: a */
    public final float f23816a;

    /* JADX INFO: renamed from: b */
    public float f23817b;

    /* JADX INFO: renamed from: c */
    public final boolean f23818c;

    public C7048a(float f10, float f11, boolean z10) {
        this.f23816a = f10;
        this.f23817b = f11;
        this.f23818c = z10;
    }

    @Override // p037Bf.C0384f
    /* JADX INFO: renamed from: a */
    public final void mo655a(float f10, float f11, float f12, C0391m shapePath) {
        C19981l.m26525g(shapePath, "shapePath");
        float f13 = this.f23817b;
        float f14 = f13 < 0.0f ? f11 : f13;
        boolean z10 = this.f23818c;
        float f15 = z10 ? 1.923f : 1.25f;
        List<Float> list = z10 ? f23815e : f23814d;
        float fFloatValue = list.get(0).floatValue();
        float fFloatValue2 = list.get(1).floatValue();
        float fFloatValue3 = list.get(2).floatValue();
        float fFloatValue4 = list.get(3).floatValue();
        float f16 = this.f23816a;
        float f17 = f14 - (f15 * f16);
        shapePath.m697e(f17, 0.0f);
        float f18 = (-f16) * f12;
        float f19 = f14 - f17;
        float f20 = f18 - 0.0f;
        float f21 = (fFloatValue2 * f20) + 0.0f;
        float f22 = 0.0f + (fFloatValue4 * f20);
        shapePath.m696d((fFloatValue * f19) + f17, f21, (f19 * fFloatValue3) + f17, f22, f14, f18);
        float f23 = (f15 * f16) + f14;
        float f24 = f23 - f14;
        shapePath.m696d((-(fFloatValue3 * f24)) + f23, f22, (-(fFloatValue * f24)) + f23, f21, f23, 0.0f);
        shapePath.m697e(f10, 0.0f);
    }
}
