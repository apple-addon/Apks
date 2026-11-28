package p131G1;

import bi.C10085x;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: G1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1483c implements Collection<C1482b>, InterfaceC21665a {

    /* JADX INFO: renamed from: c */
    public static final C1483c f4557c = new C1483c(C10085x.f36819a);

    /* JADX INFO: renamed from: a */
    public final List<C1482b> f4558a;

    /* JADX INFO: renamed from: b */
    public final int f4559b;

    public C1483c(List<C1482b> list) {
        this.f4558a = list;
        this.f4559b = list.size();
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(C1482b c1482b) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends C1482b> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof C1482b)) {
            return false;
        }
        return this.f4558a.contains((C1482b) obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        return this.f4558a.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1483c) {
            return C19981l.m26521c(this.f4558a, ((C1483c) obj).f4558a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.f4558a.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f4558a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<C1482b> iterator() {
        return this.f4558a.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate<? super C1482b> predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f4559b;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.f4558a + ')';
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) C19975f.m26518b(this, tArr);
    }
}
