package p436Uj;

import p292Nj.InterfaceC4065M0;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p634f5.C18400i;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Uj.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6869D<T> implements InterfaceC4065M0<T> {

    /* JADX INFO: renamed from: a */
    public final C18400i f23201a;

    /* JADX INFO: renamed from: b */
    public final ThreadLocal<T> f23202b;

    /* JADX INFO: renamed from: c */
    public final C6870E f23203c;

    public C6869D(C18400i c18400i, ThreadLocal threadLocal) {
        this.f23201a = c18400i;
        this.f23202b = threadLocal;
        this.f23203c = new C6870E(threadLocal);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p292Nj.InterfaceC4065M0
    /* JADX INFO: renamed from: f0 */
    public final T mo6168f0(InterfaceC18310e interfaceC18310e) {
        ThreadLocal<T> threadLocal = this.f23202b;
        T t9 = threadLocal.get();
        threadLocal.set((T) this.f23201a);
        return t9;
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke(r10, this);
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        if (this.f23203c.equals(bVar)) {
            return this;
        }
        return null;
    }

    @Override // p625ei.InterfaceC18310e.a
    public final InterfaceC18310e.b<?> getKey() {
        return this.f23203c;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return this.f23203c.equals(bVar) ? C18311f.f58862a : this;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f23201a + ", threadLocal = " + this.f23202b + ')';
    }

    @Override // p292Nj.InterfaceC4065M0
    /* JADX INFO: renamed from: v */
    public final void mo6169v(Object obj) {
        this.f23202b.set(obj);
    }
}
