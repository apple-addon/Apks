package p660gk;

import bi.C10083v;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: gk.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10096h(with = C18811f.class)
public final class C18809d extends AbstractC18817l implements List<AbstractC18817l>, InterfaceC21665a {
    public static final a Companion = new a();

    /* JADX INFO: renamed from: a */
    public final List<AbstractC18817l> f60463a;

    /* JADX INFO: renamed from: gk.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final InterfaceC10091c<C18809d> serializer() {
            return C18811f.f60465a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18809d(List<? extends AbstractC18817l> content) {
        C19981l.m26525g(content, "content");
        this.f60463a = content;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, AbstractC18817l abstractC18817l) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends AbstractC18817l> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof AbstractC18817l)) {
            return false;
        }
        AbstractC18817l element = (AbstractC18817l) obj;
        C19981l.m26525g(element, "element");
        return this.f60463a.contains(element);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        return this.f60463a.containsAll(elements);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        return C19981l.m26521c(this.f60463a, obj);
    }

    @Override // java.util.List
    public final AbstractC18817l get(int i10) {
        return this.f60463a.get(i10);
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return this.f60463a.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC18817l)) {
            return -1;
        }
        AbstractC18817l element = (AbstractC18817l) obj;
        C19981l.m26525g(element, "element");
        return this.f60463a.indexOf(element);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f60463a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<AbstractC18817l> iterator() {
        return this.f60463a.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC18817l)) {
            return -1;
        }
        AbstractC18817l element = (AbstractC18817l) obj;
        C19981l.m26525g(element, "element");
        return this.f60463a.lastIndexOf(element);
    }

    @Override // java.util.List
    public final ListIterator<AbstractC18817l> listIterator() {
        return this.f60463a.listIterator();
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ AbstractC18817l remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator<AbstractC18817l> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ AbstractC18817l set(int i10, AbstractC18817l abstractC18817l) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f60463a.size();
    }

    @Override // java.util.List
    public final void sort(Comparator<? super AbstractC18817l> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List<AbstractC18817l> subList(int i10, int i11) {
        return this.f60463a.subList(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    public final String toString() {
        return C10083v.m14454j0(this.f60463a, ",", "[", "]", null, 56);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends AbstractC18817l> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator<AbstractC18817l> listIterator(int i10) {
        return this.f60463a.listIterator(i10);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        return (T[]) C19975f.m26518b(this, array);
    }
}
