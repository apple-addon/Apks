package p808p1;

import p294O0.InterfaceC4282k;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p984z0.C25641z0;

/* JADX INFO: renamed from: p1.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21398K0 implements InterfaceC4282k {

    /* JADX INFO: renamed from: a */
    public final C25641z0 f69498a = new C25641z0(1.0f);

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke(r10, this);
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
    }

    @Override // p294O0.InterfaceC4282k
    /* JADX INFO: renamed from: m */
    public final float mo6328m() {
        return this.f69498a.mo31756a();
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }
}
