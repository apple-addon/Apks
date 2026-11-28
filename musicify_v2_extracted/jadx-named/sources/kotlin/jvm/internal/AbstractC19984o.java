package kotlin.jvm.internal;

import p941x0.C24842v0;
import vi.InterfaceC23814c;
import vi.InterfaceC23820i;
import vi.InterfaceC23824m;

/* JADX INFO: renamed from: kotlin.jvm.internal.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19984o extends AbstractC19988s implements InterfaceC23820i {
    @Override // kotlin.jvm.internal.AbstractC19972c
    public final InterfaceC23814c computeReflected() {
        return C19965G.f64588a.mo26496d(this);
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        return ((C24842v0) this).get();
    }

    @Override // vi.InterfaceC23819h
    /* JADX INFO: renamed from: e */
    public final InterfaceC23820i.a mo26533e() {
        return ((InterfaceC23820i) getReflected()).mo26533e();
    }

    @Override // vi.InterfaceC23823l
    public final InterfaceC23824m.a getGetter() {
        return ((InterfaceC23820i) getReflected()).getGetter();
    }
}
