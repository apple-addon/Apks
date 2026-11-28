package p376Rj;

import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rj.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5500o implements InterfaceC18310e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC18310e f18765a;

    /* JADX INFO: renamed from: b */
    public final Throwable f18766b;

    public C5500o(InterfaceC18310e interfaceC18310e, Throwable th2) {
        this.f18765a = interfaceC18310e;
        this.f18766b = th2;
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return (R) this.f18765a.fold(r10, interfaceC21237p);
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) this.f18765a.get(bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return this.f18765a.minusKey(bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return this.f18765a.plus(interfaceC18310e);
    }
}
