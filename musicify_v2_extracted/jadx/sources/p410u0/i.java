package p410u0;

import kotlin.jvm.internal.C5267k;
import p308oi.l;
import p506z0.C7012z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i extends C5267k implements l<Float, Float> {
    @Override // p308oi.l
    public final Float invoke(Float f10) {
        float fA;
        float fFloatValue = f10.floatValue();
        m mVar = (m) this.receiver;
        float f11 = 0.0f;
        if (!mVar.b()) {
            C7012z0 c7012z0 = mVar.f76383f;
            float fA2 = c7012z0.a() + fFloatValue;
            if (fA2 < 0.0f) {
                fA2 = 0.0f;
            }
            float fA3 = fA2 - c7012z0.a();
            c7012z0.o(fA2);
            float fA4 = mVar.a();
            C7012z0 c7012z1 = mVar.f76384g;
            if (fA4 <= c7012z1.a()) {
                fA = mVar.a();
            } else {
                float fAbs = Math.abs(mVar.a() / c7012z1.a()) - 1.0f;
                f11 = fAbs >= 0.0f ? fAbs : 0.0f;
                if (f11 > 2.0f) {
                    f11 = 2.0f;
                }
                fA = (c7012z1.a() * (f11 - (((float) Math.pow(f11, 2)) / 4))) + c7012z1.a();
            }
            mVar.f76382e.o(fA);
            f11 = fA3;
        }
        return Float.valueOf(f11);
    }
}
