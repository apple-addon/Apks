package p116f5;

import kotlin.jvm.internal.l;
import p108ei.e;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0680a f57901b = new C0680a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f57902a;

    /* JADX INFO: renamed from: f5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0680a implements e.b<a> {
    }

    public a(i connectionWrapper) {
        l.g(connectionWrapper, "connectionWrapper");
        this.f57902a = connectionWrapper;
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p<? super R, ? super e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final <E extends e.a> E get(e.b<E> bVar) {
        return (E) e.a.C0675a.a(this, bVar);
    }

    @Override // ei.e.a
    public final e.b<a> getKey() {
        return f57901b;
    }

    @Override // p108ei.e
    public final e minusKey(e.b<?> bVar) {
        return e.a.C0675a.b(this, bVar);
    }

    @Override // p108ei.e
    public final e plus(e eVar) {
        return e.a.C0675a.c(this, eVar);
    }
}
