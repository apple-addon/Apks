package p418U;

import p151H0.C1852h;
import p457W.AbstractC7348r;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6522h implements AbstractC7348r.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<Integer, Object> f21936a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<Integer, Object> f21937b;

    /* JADX INFO: renamed from: c */
    public final C1852h f21938c;

    public C6522h(InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, C1852h c1852h) {
        this.f21936a = interfaceC21233l;
        this.f21937b = interfaceC21233l2;
        this.f21938c = c1852h;
    }

    @Override // p457W.AbstractC7348r.a
    public final InterfaceC21233l<Integer, Object> getKey() {
        return this.f21936a;
    }

    @Override // p457W.AbstractC7348r.a
    public final InterfaceC21233l<Integer, Object> getType() {
        return this.f21937b;
    }
}
