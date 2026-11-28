package N0;

import java.util.List;
import p506z0.C6994q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements f, A0.e, ei.e.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12650b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6994q f12651a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ei.e.b<h> {
        public final String toString() {
            return "CompositionErrorContext";
        }
    }

    public h(C6994q c6994q) {
        this.f12651a = c6994q;
    }

    @Override // A0.e
    public final List<d> d(Integer num) {
        return this.f12651a.l0();
    }

    @Override // N0.f
    public final boolean e(Object obj, Throwable th2) {
        return G.b.o(th2, new g(this, 0, obj));
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p308oi.p<? super R, ? super ei.e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final /* bridge */ <E extends ei.e.a> E get(ei.e.b<E> bVar) {
        return (E) ei.e.a.C0675a.a(this, bVar);
    }

    @Override // ei.e.a
    public final ei.e.b<?> getKey() {
        return f12650b;
    }

    @Override // p108ei.e
    public final /* bridge */ p108ei.e minusKey(ei.e.b<?> bVar) {
        return ei.e.a.C0675a.b(this, bVar);
    }

    @Override // p108ei.e
    public final /* bridge */ p108ei.e plus(p108ei.e eVar) {
        return ei.e.a.C0675a.c(this, eVar);
    }
}
