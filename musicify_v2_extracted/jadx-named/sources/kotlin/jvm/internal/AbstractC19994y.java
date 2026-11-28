package kotlin.jvm.internal;

import vi.InterfaceC23814c;
import vi.InterfaceC23826o;

/* JADX INFO: renamed from: kotlin.jvm.internal.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19994y extends AbstractC19959A implements InterfaceC23826o {
    @Override // kotlin.jvm.internal.AbstractC19972c
    public final InterfaceC23814c computeReflected() {
        return C19965G.f64588a.mo26500h(this);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        return ((C19995z) this).getGetter().call(obj, obj2);
    }

    @Override // vi.InterfaceC23823l
    public final InterfaceC23826o.a getGetter() {
        return ((InterfaceC23826o) getReflected()).getGetter();
    }
}
