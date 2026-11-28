package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D implements ei.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f33617a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ei.e.b<D> {
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p308oi.p<? super R, ? super ei.e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> bVar) {
        return (E) ei.e.a.C0675a.a(this, bVar);
    }

    @Override // ei.e.a
    public final ei.e.b<D> getKey() {
        return f33617a;
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> bVar) {
        return ei.e.a.C0675a.b(this, bVar);
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e eVar) {
        return ei.e.a.C0675a.c(this, eVar);
    }
}
