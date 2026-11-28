package ci;

import bi.AbstractC10070i;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ci.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10362e<E> extends AbstractC10070i<E> {

    /* JADX INFO: renamed from: a */
    public final C10360c<E, ?> f37922a;

    public C10362e(C10360c<E, ?> c10360c) {
        this.f37922a = c10360c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> elements) {
        C19981l.m26525g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f37922a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f37922a.containsKey(obj);
    }

    @Override // bi.AbstractC10070i
    /* JADX INFO: renamed from: d */
    public final int mo1568d() {
        return this.f37922a.f37909j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f37922a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        C10360c<E, ?> c10360c = this.f37922a;
        c10360c.getClass();
        return new C10360c.e(c10360c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C10360c<E, ?> c10360c = this.f37922a;
        c10360c.m14843c();
        int iM14848j = c10360c.m14848j(obj);
        if (iM14848j < 0) {
            return false;
        }
        c10360c.m14852o(iM14848j);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        this.f37922a.m14843c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        this.f37922a.m14843c();
        return super.retainAll(elements);
    }
}
