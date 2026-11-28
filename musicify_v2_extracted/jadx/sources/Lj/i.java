package Lj;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<K, V> implements Iterator<a<V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d<K, V> f11833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11837f;

    public i(Object obj, d<K, V> builder) {
        kotlin.jvm.internal.l.g(builder, "builder");
        this.f11832a = obj;
        this.f11833b = builder;
        this.f11834c = Mj.b.f12592a;
        this.f11836e = builder.f11823d.f11282e;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final a<V> next() {
        d<K, V> dVar = this.f11833b;
        if (dVar.f11823d.f11282e != this.f11836e) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = this.f11832a;
        this.f11834c = obj;
        this.f11835d = true;
        this.f11837f++;
        a<V> aVar = dVar.f11823d.get(obj);
        if (aVar != null) {
            a<V> aVar2 = aVar;
            this.f11832a = aVar2.f11810c;
            return aVar2;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.f11832a + ") has changed after it was added to the persistent map.");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11837f < this.f11833b.c();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f11835d) {
            throw new IllegalStateException();
        }
        Object obj = this.f11834c;
        d<K, V> dVar = this.f11833b;
        J.b(dVar).remove(obj);
        this.f11834c = null;
        this.f11835d = false;
        this.f11836e = dVar.f11823d.f11282e;
        this.f11837f--;
    }
}
