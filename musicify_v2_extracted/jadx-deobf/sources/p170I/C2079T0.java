package p170I;

import p170I.AbstractC2146s;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2079T0<T, V extends AbstractC2146s> implements InterfaceC2077S0<T, V> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<T, V> f6744a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<V, T> f6745b;

    /* JADX WARN: Multi-variable type inference failed */
    public C2079T0(InterfaceC21233l<? super T, ? extends V> interfaceC21233l, InterfaceC21233l<? super V, ? extends T> interfaceC21233l2) {
        this.f6744a = interfaceC21233l;
        this.f6745b = interfaceC21233l2;
    }

    @Override // p170I.InterfaceC2077S0
    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<T, V> mo3465a() {
        return this.f6744a;
    }

    @Override // p170I.InterfaceC2077S0
    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<V, T> mo3466b() {
        return this.f6745b;
    }
}
