package ci;

import bi.AbstractC10067f;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ci.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10363f<V> extends AbstractC10067f<V> {

    /* JADX INFO: renamed from: a */
    public final C10360c<?, V> f37923a;

    public C10363f(C10360c<?, V> c10360c) {
        this.f37923a = c10360c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(V v9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends V> elements) {
        C19981l.m26525g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f37923a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f37923a.containsValue(obj);
    }

    @Override // bi.AbstractC10067f
    /* JADX INFO: renamed from: d */
    public final int mo1607d() {
        return this.f37923a.f37909j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f37923a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        C10360c<?, V> c10360c = this.f37923a;
        c10360c.getClass();
        return new C10360c.f(c10360c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        C10360c<?, V> c10360c = this.f37923a;
        c10360c.m14843c();
        int iM14849k = c10360c.m14849k(obj);
        if (iM14849k < 0) {
            return false;
        }
        c10360c.m14852o(iM14849k);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        this.f37923a.m14843c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        this.f37923a.m14843c();
        return super.retainAll(elements);
    }
}
