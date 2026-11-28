package p477X;

import kotlin.Unit;
import p457W.AbstractC7348r;
import p457W.C7363y0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: X.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7515C extends AbstractC7348r<C7556s> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21239r<InterfaceC7523K, Integer, InterfaceC25604n, Integer, Unit> f25491a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<Integer, Object> f25492b;

    /* JADX INFO: renamed from: c */
    public final C7363y0 f25493c;

    /* JADX WARN: Multi-variable type inference failed */
    public C7515C(InterfaceC21239r<? super InterfaceC7523K, ? super Integer, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r, InterfaceC21233l<? super Integer, ? extends Object> interfaceC21233l, int i10) {
        this.f25491a = interfaceC21239r;
        this.f25492b = interfaceC21233l;
        C7363y0 c7363y0 = new C7363y0();
        c7363y0.m9805a(i10, new C7556s(interfaceC21233l, interfaceC21239r));
        this.f25493c = c7363y0;
    }

    @Override // p457W.AbstractC7348r
    /* JADX INFO: renamed from: i */
    public final C7363y0 mo8784i() {
        return this.f25493c;
    }
}
