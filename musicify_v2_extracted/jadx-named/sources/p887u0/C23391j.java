package p887u0;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19970a;
import p292Nj.C4101g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25641z0;

/* JADX INFO: renamed from: u0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C23391j extends C19970a implements InterfaceC21237p<Float, Continuation<? super Float>, Object> {
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Float f10, Continuation<? super Float> continuation) {
        float fFloatValue = f10.floatValue();
        C23394m c23394m = (C23394m) this.f64591a;
        float f11 = 0.0f;
        if (!c23394m.m29689b()) {
            if (c23394m.m29688a() > c23394m.f78130g.mo31756a()) {
                ((InterfaceC21222a) c23394m.f78125b.getValue()).invoke();
            }
            C4101g.m6221c(c23394m.f78124a, null, null, new C23393l(c23394m, 0.0f, null), 3);
            C25641z0 c25641z0 = c23394m.f78129f;
            if (c25641z0.mo31756a() == 0.0f || fFloatValue < 0.0f) {
                fFloatValue = 0.0f;
            }
            c25641z0.mo31896o(0.0f);
            f11 = fFloatValue;
        }
        return new Float(f11);
    }
}
