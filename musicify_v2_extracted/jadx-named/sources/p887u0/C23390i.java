package p887u0;

import kotlin.jvm.internal.C19980k;
import p803oi.InterfaceC21233l;
import p984z0.C25641z0;

/* JADX INFO: renamed from: u0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C23390i extends C19980k implements InterfaceC21233l<Float, Float> {
    @Override // p803oi.InterfaceC21233l
    public final Float invoke(Float f10) {
        float fMo31756a;
        float fFloatValue = f10.floatValue();
        C23394m c23394m = (C23394m) this.receiver;
        float f11 = 0.0f;
        if (!c23394m.m29689b()) {
            C25641z0 c25641z0 = c23394m.f78129f;
            float fMo31756a2 = c25641z0.mo31756a() + fFloatValue;
            if (fMo31756a2 < 0.0f) {
                fMo31756a2 = 0.0f;
            }
            float fMo31756a3 = fMo31756a2 - c25641z0.mo31756a();
            c25641z0.mo31896o(fMo31756a2);
            float fM29688a = c23394m.m29688a();
            C25641z0 c25641z1 = c23394m.f78130g;
            if (fM29688a <= c25641z1.mo31756a()) {
                fMo31756a = c23394m.m29688a();
            } else {
                float fAbs = Math.abs(c23394m.m29688a() / c25641z1.mo31756a()) - 1.0f;
                f11 = fAbs >= 0.0f ? fAbs : 0.0f;
                if (f11 > 2.0f) {
                    f11 = 2.0f;
                }
                fMo31756a = (c25641z1.mo31756a() * (f11 - (((float) Math.pow(f11, 2)) / 4))) + c25641z1.mo31756a();
            }
            c23394m.f78128e.mo31896o(fMo31756a);
            f11 = fMo31756a3;
        }
        return Float.valueOf(f11);
    }
}
