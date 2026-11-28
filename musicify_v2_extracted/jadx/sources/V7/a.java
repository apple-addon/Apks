package V7;

import Bf.f;
import Bf.m;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<Float> f23510d = o.t(Float.valueOf(0.65f), Float.valueOf(0.0f), Float.valueOf(0.6f), Float.valueOf(0.95f));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List<Float> f23511e = o.t(Float.valueOf(0.75f), Float.valueOf(0.0f), Float.valueOf(0.71f), Float.valueOf(0.95f));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f23512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23514c;

    public a(float f10, float f11, boolean z10) {
        this.f23512a = f10;
        this.f23513b = f11;
        this.f23514c = z10;
    }

    @Override // Bf.f
    public final void a(float f10, float f11, float f12, m shapePath) {
        l.g(shapePath, "shapePath");
        float f13 = this.f23513b;
        float f14 = f13 < 0.0f ? f11 : f13;
        boolean z10 = this.f23514c;
        float f15 = z10 ? 1.923f : 1.25f;
        List<Float> list = z10 ? f23511e : f23510d;
        float fFloatValue = list.get(0).floatValue();
        float fFloatValue2 = list.get(1).floatValue();
        float fFloatValue3 = list.get(2).floatValue();
        float fFloatValue4 = list.get(3).floatValue();
        float f16 = this.f23512a;
        float f17 = f14 - (f15 * f16);
        shapePath.e(f17, 0.0f);
        float f18 = (-f16) * f12;
        float f19 = f14 - f17;
        float f20 = f18 - 0.0f;
        float f21 = (fFloatValue2 * f20) + 0.0f;
        float f22 = 0.0f + (fFloatValue4 * f20);
        shapePath.d((fFloatValue * f19) + f17, f21, (f19 * fFloatValue3) + f17, f22, f14, f18);
        float f23 = (f15 * f16) + f14;
        float f24 = f23 - f14;
        shapePath.d((-(fFloatValue3 * f24)) + f23, f22, (-(fFloatValue * f24)) + f23, f21, f23, 0.0f);
        shapePath.e(f10, 0.0f);
    }
}
