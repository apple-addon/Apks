package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p108ei.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p108ei.e f18524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f18525b;

    public o(p108ei.e eVar, Throwable th2) {
        this.f18524a = eVar;
        this.f18525b = th2;
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p308oi.p<? super R, ? super ei.e.a, ? extends R> pVar) {
        return (R) this.f18524a.fold(r10, pVar);
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> bVar) {
        return (E) this.f18524a.get(bVar);
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> bVar) {
        return this.f18524a.minusKey(bVar);
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e eVar) {
        return this.f18524a.plus(eVar);
    }
}
