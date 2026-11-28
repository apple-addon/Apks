package p477X;

import kotlin.Unit;
import p457W.AbstractC7348r;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: X.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7556s implements AbstractC7348r.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<Integer, Object> f25676a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21239r<InterfaceC7523K, Integer, InterfaceC25604n, Integer, Unit> f25677b;

    /* JADX WARN: Multi-variable type inference failed */
    public C7556s(InterfaceC21233l<? super Integer, ? extends Object> interfaceC21233l, InterfaceC21239r<? super InterfaceC7523K, ? super Integer, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r) {
        this.f25676a = interfaceC21233l;
        this.f25677b = interfaceC21239r;
    }

    @Override // p457W.AbstractC7348r.a
    public final InterfaceC21233l<Integer, Object> getKey() {
        return this.f25676a;
    }
}
