package kotlin.jvm.internal;

import vi.InterfaceC23814c;
import vi.InterfaceC23825n;

/* JADX INFO: renamed from: kotlin.jvm.internal.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19992w extends AbstractC19959A implements InterfaceC23825n {
    public AbstractC19992w() {
    }

    @Override // kotlin.jvm.internal.AbstractC19972c
    public InterfaceC23814c computeReflected() {
        return C19965G.f64588a.mo26499g(this);
    }

    @Override // vi.InterfaceC23825n
    public Object getDelegate(Object obj) {
        return ((InterfaceC23825n) getReflected()).getDelegate(obj);
    }

    @Override // p803oi.InterfaceC21233l
    public Object invoke(Object obj) {
        return get(obj);
    }

    public AbstractC19992w(Object obj) {
        super(obj);
    }

    @Override // vi.InterfaceC23823l
    public InterfaceC23825n.a getGetter() {
        return ((InterfaceC23825n) getReflected()).getGetter();
    }

    public AbstractC19992w(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
