package p437V;

import p151H0.C1852h;
import p457W.AbstractC7348r;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: V.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6937i implements AbstractC7348r.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<Integer, Object> f23435a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21237p<InterfaceC6952x, Integer, C6929c> f23436b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21233l<Integer, Object> f23437c;

    /* JADX INFO: renamed from: d */
    public final C1852h f23438d;

    public C6937i(InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p, InterfaceC21233l interfaceC21233l2, C1852h c1852h) {
        this.f23435a = interfaceC21233l;
        this.f23436b = interfaceC21237p;
        this.f23437c = interfaceC21233l2;
        this.f23438d = c1852h;
    }

    @Override // p457W.AbstractC7348r.a
    public final InterfaceC21233l<Integer, Object> getKey() {
        return this.f23435a;
    }

    @Override // p457W.AbstractC7348r.a
    public final InterfaceC21233l<Integer, Object> getType() {
        return this.f23437c;
    }
}
