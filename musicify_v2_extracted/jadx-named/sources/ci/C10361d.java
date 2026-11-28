package ci;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ci.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10361d<K, V> extends AbstractC10358a<Map.Entry<K, V>, K, V> {

    /* JADX INFO: renamed from: a */
    public final C10360c<K, V> f37921a;

    public C10361d(C10360c<K, V> c10360c) {
        this.f37921a = c10360c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Map.Entry element = (Map.Entry) obj;
        C19981l.m26525g(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends Map.Entry<K, V>> elements) {
        C19981l.m26525g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f37921a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        return this.f37921a.m14845f(elements);
    }

    @Override // bi.AbstractC10070i
    /* JADX INFO: renamed from: d */
    public final int mo1568d() {
        return this.f37921a.f37909j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f37921a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        C10360c<K, V> c10360c = this.f37921a;
        c10360c.getClass();
        return new C10360c.b(c10360c);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        this.f37921a.m14843c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        this.f37921a.m14843c();
        return super.retainAll(elements);
    }
}
