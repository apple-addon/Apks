package com.airbnb.epoxy;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Z extends ArrayList<AbstractC3245w<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3234k.a f37447b;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<AbstractC3245w<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37449b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37450c;

        public a() {
            this.f37450c = ((ArrayList) Z.this).modCount;
        }

        public final void a() {
            if (((ArrayList) Z.this).modCount != this.f37450c) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f37448a != Z.this.size();
        }

        @Override // java.util.Iterator
        public final AbstractC3245w<?> next() {
            a();
            int i10 = this.f37448a;
            this.f37448a = i10 + 1;
            this.f37449b = i10;
            return Z.this.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            Z z10 = Z.this;
            if (this.f37449b < 0) {
                throw new IllegalStateException();
            }
            a();
            try {
                z10.remove(this.f37449b);
                this.f37448a = this.f37449b;
                this.f37449b = -1;
                this.f37450c = ((ArrayList) z10).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends a implements ListIterator<AbstractC3245w<?>> {
        public b(int i10) {
            super();
            this.f37448a = i10;
        }

        @Override // java.util.ListIterator
        public final void add(AbstractC3245w<?> abstractC3245w) {
            AbstractC3245w<?> abstractC3245w2 = abstractC3245w;
            Z z10 = Z.this;
            a();
            try {
                int i10 = this.f37448a;
                z10.add(i10, abstractC3245w2);
                this.f37448a = i10 + 1;
                this.f37449b = -1;
                this.f37450c = ((ArrayList) z10).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f37448a != 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f37448a;
        }

        @Override // java.util.ListIterator
        public final AbstractC3245w<?> previous() {
            a();
            int i10 = this.f37448a - 1;
            if (i10 < 0) {
                throw new NoSuchElementException();
            }
            this.f37448a = i10;
            this.f37449b = i10;
            return Z.this.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f37448a - 1;
        }

        @Override // java.util.ListIterator
        public final void set(AbstractC3245w<?> abstractC3245w) {
            AbstractC3245w<?> abstractC3245w2 = abstractC3245w;
            if (this.f37449b < 0) {
                throw new IllegalStateException();
            }
            a();
            try {
                Z.this.set(this.f37449b, abstractC3245w2);
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final void add(int i10, AbstractC3245w<?> abstractC3245w) {
        R();
        super.add(i10, abstractC3245w);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final boolean add(AbstractC3245w<?> abstractC3245w) {
        size();
        R();
        return super.add(abstractC3245w);
    }

    public final void R() {
        if (!this.f37446a && this.f37447b != null) {
            throw new IllegalStateException("Models cannot be changed once they are added to the controller");
        }
    }

    public final void S() {
        if (!this.f37446a && this.f37447b != null) {
            throw new IllegalStateException("Models cannot be changed once they are added to the controller");
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final AbstractC3245w<?> remove(int i10) {
        S();
        return (AbstractC3245w) super.remove(i10);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final AbstractC3245w<?> set(int i10, AbstractC3245w<?> abstractC3245w) {
        AbstractC3245w<?> abstractC3245w2 = (AbstractC3245w) super.set(i10, abstractC3245w);
        if (abstractC3245w2.f37592a != abstractC3245w.f37592a) {
            S();
            R();
        }
        return abstractC3245w2;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends AbstractC3245w<?>> collection) {
        size();
        collection.size();
        R();
        return super.addAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (isEmpty()) {
            return;
        }
        size();
        S();
        super.clear();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<AbstractC3245w<?>> iterator() {
        return new a();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final ListIterator<AbstractC3245w<?>> listIterator() {
        return new b(0);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> collection) {
        a aVar = new a();
        boolean z10 = false;
        while (aVar.hasNext()) {
            if (collection.contains(aVar.next())) {
                aVar.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        S();
        super.removeRange(i10, i11);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<?> collection) {
        a aVar = new a();
        boolean z10 = false;
        while (aVar.hasNext()) {
            if (!collection.contains(aVar.next())) {
                aVar.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final List<AbstractC3245w<?>> subList(int i10, int i11) {
        if (i10 < 0 || i11 > size()) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 <= i11) {
            return new c(this, i10, i11);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final ListIterator<AbstractC3245w<?>> listIterator(int i10) {
        return new b(i10);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        S();
        super.remove(iIndexOf);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends AbstractC3245w<?>> collection) {
        collection.size();
        R();
        return super.addAll(i10, collection);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractList<AbstractC3245w<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z f37453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37455c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements ListIterator<AbstractC3245w<?>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final c f37456a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final b f37457b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f37458c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f37459d;

            public a(b bVar, c cVar, int i10, int i11) {
                this.f37457b = bVar;
                this.f37456a = cVar;
                this.f37458c = i10;
                this.f37459d = i10 + i11;
            }

            @Override // java.util.ListIterator
            public final void add(AbstractC3245w<?> abstractC3245w) {
                this.f37457b.add(abstractC3245w);
                this.f37456a.d(true);
                this.f37459d++;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.f37457b.f37448a < this.f37459d;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.f37457b.f37448a - 1 >= this.f37458c;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final Object next() {
                b bVar = this.f37457b;
                if (bVar.f37448a < this.f37459d) {
                    return bVar.next();
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return this.f37457b.f37448a - this.f37458c;
            }

            @Override // java.util.ListIterator
            public final AbstractC3245w<?> previous() {
                b bVar = this.f37457b;
                if (bVar.f37448a - 1 >= this.f37458c) {
                    return bVar.previous();
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                int i10 = this.f37457b.f37448a - 1;
                int i11 = this.f37458c;
                if (i10 >= i11) {
                    return i10 - i11;
                }
                return -1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                this.f37457b.remove();
                this.f37456a.d(false);
                this.f37459d--;
            }

            @Override // java.util.ListIterator
            public final void set(AbstractC3245w<?> abstractC3245w) {
                this.f37457b.set(abstractC3245w);
            }
        }

        public c(Z z10, int i10, int i11) {
            this.f37453a = z10;
            ((AbstractList) this).modCount = ((ArrayList) z10).modCount;
            this.f37454b = i10;
            this.f37455c = i11 - i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i10, Object obj) {
            AbstractC3245w<?> abstractC3245w = (AbstractC3245w) obj;
            int i11 = ((AbstractList) this).modCount;
            Z z10 = this.f37453a;
            if (i11 != ((ArrayList) z10).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 > this.f37455c) {
                throw new IndexOutOfBoundsException();
            }
            z10.add(i10 + this.f37454b, abstractC3245w);
            this.f37455c++;
            ((AbstractList) this).modCount = ((ArrayList) z10).modCount;
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int i10, Collection<? extends AbstractC3245w<?>> collection) {
            int i11 = ((AbstractList) this).modCount;
            Z z10 = this.f37453a;
            if (i11 != ((ArrayList) z10).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 > this.f37455c) {
                throw new IndexOutOfBoundsException();
            }
            boolean zAddAll = z10.addAll(i10 + this.f37454b, collection);
            if (zAddAll) {
                this.f37455c = collection.size() + this.f37455c;
                ((AbstractList) this).modCount = ((ArrayList) z10).modCount;
            }
            return zAddAll;
        }

        public final void d(boolean z10) {
            if (z10) {
                this.f37455c++;
            } else {
                this.f37455c--;
            }
            ((AbstractList) this).modCount = ((ArrayList) this.f37453a).modCount;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            int i11 = ((AbstractList) this).modCount;
            Z z10 = this.f37453a;
            if (i11 != ((ArrayList) z10).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 >= this.f37455c) {
                throw new IndexOutOfBoundsException();
            }
            return z10.get(i10 + this.f37454b);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator<AbstractC3245w<?>> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<AbstractC3245w<?>> listIterator(int i10) {
            int i11 = ((AbstractList) this).modCount;
            Z z10 = this.f37453a;
            if (i11 != ((ArrayList) z10).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 > this.f37455c) {
                throw new IndexOutOfBoundsException();
            }
            int i12 = this.f37454b;
            return new a(z10.new b(i10 + i12), this, i12, this.f37455c);
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object remove(int i10) {
            int i11 = ((AbstractList) this).modCount;
            Z z10 = this.f37453a;
            if (i11 != ((ArrayList) z10).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 >= this.f37455c) {
                throw new IndexOutOfBoundsException();
            }
            AbstractC3245w<?> abstractC3245wRemove = z10.remove(i10 + this.f37454b);
            this.f37455c--;
            ((AbstractList) this).modCount = ((ArrayList) z10).modCount;
            return abstractC3245wRemove;
        }

        @Override // java.util.AbstractList
        public final void removeRange(int i10, int i11) {
            if (i10 != i11) {
                int i12 = ((AbstractList) this).modCount;
                Z z10 = this.f37453a;
                if (i12 != ((ArrayList) z10).modCount) {
                    throw new ConcurrentModificationException();
                }
                int i13 = this.f37454b;
                z10.removeRange(i10 + i13, i13 + i11);
                this.f37455c -= i11 - i10;
                ((AbstractList) this).modCount = ((ArrayList) z10).modCount;
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i10, Object obj) {
            AbstractC3245w<?> abstractC3245w = (AbstractC3245w) obj;
            int i11 = ((AbstractList) this).modCount;
            Z z10 = this.f37453a;
            if (i11 != ((ArrayList) z10).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 >= this.f37455c) {
                throw new IndexOutOfBoundsException();
            }
            return z10.set(i10 + this.f37454b, abstractC3245w);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            if (((AbstractList) this).modCount == ((ArrayList) this.f37453a).modCount) {
                return this.f37455c;
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(Collection<? extends AbstractC3245w<?>> collection) {
            int i10 = ((AbstractList) this).modCount;
            Z z10 = this.f37453a;
            if (i10 == ((ArrayList) z10).modCount) {
                boolean zAddAll = z10.addAll(this.f37454b + this.f37455c, collection);
                if (zAddAll) {
                    this.f37455c = collection.size() + this.f37455c;
                    ((AbstractList) this).modCount = ((ArrayList) z10).modCount;
                }
                return zAddAll;
            }
            throw new ConcurrentModificationException();
        }
    }
}
