package hk;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A<T> implements Iterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gk.r f59261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f59262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044bk.c f59263c;

    public A(gk.r json, T t9, p044bk.c deserializer) {
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        this.f59261a = json;
        this.f59262b = t9;
        this.f59263c = deserializer;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f59262b.w() != 10;
    }

    @Override // java.util.Iterator
    public final T next() {
        a0 a0Var = a0.OBJ;
        p044bk.c cVar = this.f59263c;
        p088dk.e descriptor = cVar.getDescriptor();
        return (T) new U(this.f59261a, a0Var, this.f59262b, descriptor, null).a0(cVar);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
