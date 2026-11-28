package p064ci;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p042bi.AbstractC3145i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<E> extends AbstractC3145i<E> implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f37344b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<E, ?> f37345a;

    static {
        c cVar = c.f37318H;
        f37344b = new i(c.f37318H);
    }

    public i(c<E, ?> backing) {
        l.g(backing, "backing");
        this.f37345a = backing;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f37345a.f37330y) {
            return new g(1, this);
        }
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E e10) {
        return this.f37345a.a(e10) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> elements) {
        l.g(elements, "elements");
        this.f37345a.c();
        return super.addAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f37345a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f37345a.containsKey(obj);
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
        return this.f37345a.f37327j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f37345a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        c<E, ?> cVar = this.f37345a;
        cVar.getClass();
        return new c.e(cVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        c<E, ?> cVar = this.f37345a;
        cVar.c();
        int iJ = cVar.j(obj);
        if (iJ < 0) {
            return false;
        }
        cVar.o(iJ);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<?> elements) {
        l.g(elements, "elements");
        this.f37345a.c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<?> elements) {
        l.g(elements, "elements");
        this.f37345a.c();
        return super.retainAll(elements);
    }

    public i() {
        this(new c());
    }
}
