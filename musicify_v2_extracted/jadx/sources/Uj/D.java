package Uj;

import Nj.M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D<T> implements M0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p116f5.i f22909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadLocal<T> f22910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f22911c;

    public D(p116f5.i iVar, ThreadLocal threadLocal) {
        this.f22909a = iVar;
        this.f22910b = threadLocal;
        this.f22911c = new E(threadLocal);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // Nj.M0
    public final T f0(p108ei.e eVar) {
        ThreadLocal<T> threadLocal = this.f22910b;
        T t9 = threadLocal.get();
        threadLocal.set((T) this.f22909a);
        return t9;
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p308oi.p<? super R, ? super ei.e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> bVar) {
        if (this.f22911c.equals(bVar)) {
            return this;
        }
        return null;
    }

    @Override // ei.e.a
    public final ei.e.b<?> getKey() {
        return this.f22911c;
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> bVar) {
        return this.f22911c.equals(bVar) ? p108ei.f.f57341a : this;
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e eVar) {
        return ei.e.a.C0675a.c(this, eVar);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f22909a + ", threadLocal = " + this.f22910b + ')';
    }

    @Override // Nj.M0
    public final void v(Object obj) {
        this.f22910b.set(obj);
    }
}
