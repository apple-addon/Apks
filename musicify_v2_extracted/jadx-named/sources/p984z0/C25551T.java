package p984z0;

import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: z0.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25551T<T> extends AbstractC25543O0<T> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC25624t1<T> f87831b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25551T(InterfaceC21222a interfaceC21222a) {
        super(interfaceC21222a);
        C25525G1 c25525g1 = C25525G1.f87792a;
        this.f87831b = c25525g1;
    }

    @Override // p984z0.AbstractC25543O0
    /* JADX INFO: renamed from: b */
    public final C25545P0<T> mo31680b(T t9) {
        return new C25545P0<>(this, t9, t9 == null, this.f87831b, true);
    }
}
