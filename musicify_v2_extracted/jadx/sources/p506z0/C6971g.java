package p506z0;

import p108ei.e;
import p308oi.p;

/* JADX INFO: renamed from: z0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6971g implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f86027a = new a();

    /* JADX INFO: renamed from: z0.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e.b<C6971g> {
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p<? super R, ? super e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final /* bridge */ <E extends e.a> E get(e.b<E> bVar) {
        return (E) e.a.C0675a.a(this, bVar);
    }

    @Override // ei.e.a
    public final e.b<?> getKey() {
        return f86027a;
    }

    @Override // p108ei.e
    public final /* bridge */ e minusKey(e.b<?> bVar) {
        return e.a.C0675a.b(this, bVar);
    }

    @Override // p108ei.e
    public final /* bridge */ e plus(e eVar) {
        return e.a.C0675a.c(this, eVar);
    }
}
