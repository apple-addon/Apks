package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V0 implements ei.e.a, ei.e.b<V0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V0 f13591a = new V0();

    @Override // p108ei.e
    public final <R> R fold(R r10, p308oi.p<? super R, ? super ei.e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> bVar) {
        return (E) ei.e.a.C0675a.a(this, bVar);
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> bVar) {
        return ei.e.a.C0675a.b(this, bVar);
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e eVar) {
        return ei.e.a.C0675a.c(this, eVar);
    }

    @Override // ei.e.a
    public final ei.e.b<?> getKey() {
        return this;
    }
}
