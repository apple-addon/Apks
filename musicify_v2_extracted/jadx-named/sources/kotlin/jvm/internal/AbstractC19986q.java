package kotlin.jvm.internal;

import vi.InterfaceC23814c;
import vi.InterfaceC23821j;
import vi.InterfaceC23825n;

/* JADX INFO: renamed from: kotlin.jvm.internal.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19986q extends AbstractC19988s implements InterfaceC23821j {
    @Override // kotlin.jvm.internal.AbstractC19972c
    public final InterfaceC23814c computeReflected() {
        return C19965G.f64588a.mo26497e(this);
    }

    @Override // vi.InterfaceC23825n
    public final Object getDelegate(Object obj) {
        return ((InterfaceC23821j) getReflected()).getDelegate(obj);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        return ((C19987r) this).get(obj);
    }

    @Override // vi.InterfaceC23819h
    /* JADX INFO: renamed from: e */
    public final InterfaceC23821j.a mo26533e() {
        return ((InterfaceC23821j) getReflected()).mo26533e();
    }

    @Override // vi.InterfaceC23823l
    public final InterfaceC23825n.a getGetter() {
        return ((InterfaceC23821j) getReflected()).getGetter();
    }
}
