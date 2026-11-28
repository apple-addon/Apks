package com.airbnb.epoxy;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.airbnb.epoxy.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C10407Z extends ArrayList<AbstractC10469w<?>> {

    /* JADX INFO: renamed from: a */
    public boolean f38034a;

    /* JADX INFO: renamed from: b */
    public C10430k.a f38035b;

    /* JADX INFO: renamed from: com.airbnb.epoxy.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<AbstractC10469w<?>> {

        /* JADX INFO: renamed from: a */
        public int f38036a;

        /* JADX INFO: renamed from: b */
        public int f38037b = -1;

        /* JADX INFO: renamed from: c */
        public int f38038c;

        public a() {
            this.f38038c = ((ArrayList) C10407Z.this).modCount;
        }

        /* JADX INFO: renamed from: a */
        public final void m14936a() {
            if (((ArrayList) C10407Z.this).modCount != this.f38038c) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f38036a != C10407Z.this.size();
        }

        @Override // java.util.Iterator
        public final AbstractC10469w<?> next() {
            m14936a();
            int i10 = this.f38036a;
            this.f38036a = i10 + 1;
            this.f38037b = i10;
            return C10407Z.this.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            C10407Z c10407z = C10407Z.this;
            if (this.f38037b < 0) {
                throw new IllegalStateException();
            }
            m14936a();
            try {
                c10407z.remove(this.f38037b);
                this.f38036a = this.f38037b;
                this.f38037b = -1;
                this.f38038c = ((ArrayList) c10407z).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.Z$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends a implements ListIterator<AbstractC10469w<?>> {
        public b(int i10) {
            super();
            this.f38036a = i10;
        }

        @Override // java.util.ListIterator
        public final void add(AbstractC10469w<?> abstractC10469w) {
            AbstractC10469w<?> abstractC10469w2 = abstractC10469w;
            C10407Z c10407z = C10407Z.this;
            m14936a();
            try {
                int i10 = this.f38036a;
                c10407z.add(i10, abstractC10469w2);
                this.f38036a = i10 + 1;
                this.f38037b = -1;
                this.f38038c = ((ArrayList) c10407z).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f38036a != 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f38036a;
        }

        @Override // java.util.ListIterator
        public final AbstractC10469w<?> previous() {
            m14936a();
            int i10 = this.f38036a - 1;
            if (i10 < 0) {
                throw new NoSuchElementException();
            }
            this.f38036a = i10;
            this.f38037b = i10;
            return C10407Z.this.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f38036a - 1;
        }

        @Override // java.util.ListIterator
        public final void set(AbstractC10469w<?> abstractC10469w) {
            AbstractC10469w<?> abstractC10469w2 = abstractC10469w;
            if (this.f38037b < 0) {
                throw new IllegalStateException();
            }
            m14936a();
            try {
                C10407Z.this.set(this.f38037b, abstractC10469w2);
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final void add(int i10, AbstractC10469w<?> abstractC10469w) {
        m14932R();
        super.add(i10, abstractC10469w);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final boolean add(AbstractC10469w<?> abstractC10469w) {
        size();
        m14932R();
        return super.add(abstractC10469w);
    }

    /* JADX INFO: renamed from: R */
    public final void m14932R() {
        if (!this.f38034a && this.f38035b != null) {
            throw new IllegalStateException("Models cannot be changed once they are added to the controller");
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m14933S() {
        if (!this.f38034a && this.f38035b != null) {
            throw new IllegalStateException("Models cannot be changed once they are added to the controller");
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final AbstractC10469w<?> remove(int i10) {
        m14933S();
        return (AbstractC10469w) super.remove(i10);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final AbstractC10469w<?> set(int i10, AbstractC10469w<?> abstractC10469w) {
        AbstractC10469w<?> abstractC10469w2 = (AbstractC10469w) super.set(i10, abstractC10469w);
        if (abstractC10469w2.f38181a != abstractC10469w.f38181a) {
            m14933S();
            m14932R();
        }
        return abstractC10469w2;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends AbstractC10469w<?>> collection) {
        size();
        collection.size();
        m14932R();
        return super.addAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (isEmpty()) {
            return;
        }
        size();
        m14933S();
        super.clear();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<AbstractC10469w<?>> iterator() {
        return new a();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final ListIterator<AbstractC10469w<?>> listIterator() {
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
        m14933S();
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
    public final List<AbstractC10469w<?>> subList(int i10, int i11) {
        if (i10 < 0 || i11 > size()) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 <= i11) {
            return new c(this, i10, i11);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final ListIterator<AbstractC10469w<?>> listIterator(int i10) {
        return new b(i10);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        m14933S();
        super.remove(iIndexOf);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends AbstractC10469w<?>> collection) {
        collection.size();
        m14932R();
        return super.addAll(i10, collection);
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.Z$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractList<AbstractC10469w<?>> {

        /* JADX INFO: renamed from: a */
        public final C10407Z f38041a;

        /* JADX INFO: renamed from: b */
        public final int f38042b;

        /* JADX INFO: renamed from: c */
        public int f38043c;

        /* JADX INFO: renamed from: com.airbnb.epoxy.Z$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements ListIterator<AbstractC10469w<?>> {

            /* JADX INFO: renamed from: a */
            public final c f38044a;

            /* JADX INFO: renamed from: b */
            public final b f38045b;

            /* JADX INFO: renamed from: c */
            public final int f38046c;

            /* JADX INFO: renamed from: d */
            public int f38047d;

            public a(b bVar, c cVar, int i10, int i11) {
                this.f38045b = bVar;
                this.f38044a = cVar;
                this.f38046c = i10;
                this.f38047d = i10 + i11;
            }

            @Override // java.util.ListIterator
            public final void add(AbstractC10469w<?> abstractC10469w) {
                this.f38045b.add(abstractC10469w);
                this.f38044a.m14937d(true);
                this.f38047d++;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.f38045b.f38036a < this.f38047d;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.f38045b.f38036a - 1 >= this.f38046c;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final Object next() {
                b bVar = this.f38045b;
                if (bVar.f38036a < this.f38047d) {
                    return bVar.next();
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return this.f38045b.f38036a - this.f38046c;
            }

            @Override // java.util.ListIterator
            public final AbstractC10469w<?> previous() {
                b bVar = this.f38045b;
                if (bVar.f38036a - 1 >= this.f38046c) {
                    return bVar.previous();
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                int i10 = this.f38045b.f38036a - 1;
                int i11 = this.f38046c;
                if (i10 >= i11) {
                    return i10 - i11;
                }
                return -1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                this.f38045b.remove();
                this.f38044a.m14937d(false);
                this.f38047d--;
            }

            @Override // java.util.ListIterator
            public final void set(AbstractC10469w<?> abstractC10469w) {
                this.f38045b.set(abstractC10469w);
            }
        }

        public c(C10407Z c10407z, int i10, int i11) {
            this.f38041a = c10407z;
            ((AbstractList) this).modCount = ((ArrayList) c10407z).modCount;
            this.f38042b = i10;
            this.f38043c = i11 - i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i10, Object obj) {
            AbstractC10469w<?> abstractC10469w = (AbstractC10469w) obj;
            int i11 = ((AbstractList) this).modCount;
            C10407Z c10407z = this.f38041a;
            if (i11 != ((ArrayList) c10407z).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 > this.f38043c) {
                throw new IndexOutOfBoundsException();
            }
            c10407z.add(i10 + this.f38042b, abstractC10469w);
            this.f38043c++;
            ((AbstractList) this).modCount = ((ArrayList) c10407z).modCount;
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int i10, Collection<? extends AbstractC10469w<?>> collection) {
            int i11 = ((AbstractList) this).modCount;
            C10407Z c10407z = this.f38041a;
            if (i11 != ((ArrayList) c10407z).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 > this.f38043c) {
                throw new IndexOutOfBoundsException();
            }
            boolean zAddAll = c10407z.addAll(i10 + this.f38042b, collection);
            if (zAddAll) {
                this.f38043c = collection.size() + this.f38043c;
                ((AbstractList) this).modCount = ((ArrayList) c10407z).modCount;
            }
            return zAddAll;
        }

        /* JADX INFO: renamed from: d */
        public final void m14937d(boolean z10) {
            if (z10) {
                this.f38043c++;
            } else {
                this.f38043c--;
            }
            ((AbstractList) this).modCount = ((ArrayList) this.f38041a).modCount;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            int i11 = ((AbstractList) this).modCount;
            C10407Z c10407z = this.f38041a;
            if (i11 != ((ArrayList) c10407z).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 >= this.f38043c) {
                throw new IndexOutOfBoundsException();
            }
            return c10407z.get(i10 + this.f38042b);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator<AbstractC10469w<?>> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<AbstractC10469w<?>> listIterator(int i10) {
            int i11 = ((AbstractList) this).modCount;
            C10407Z c10407z = this.f38041a;
            if (i11 != ((ArrayList) c10407z).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 > this.f38043c) {
                throw new IndexOutOfBoundsException();
            }
            int i12 = this.f38042b;
            return new a(c10407z.new b(i10 + i12), this, i12, this.f38043c);
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object remove(int i10) {
            int i11 = ((AbstractList) this).modCount;
            C10407Z c10407z = this.f38041a;
            if (i11 != ((ArrayList) c10407z).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 >= this.f38043c) {
                throw new IndexOutOfBoundsException();
            }
            AbstractC10469w<?> abstractC10469wRemove = c10407z.remove(i10 + this.f38042b);
            this.f38043c--;
            ((AbstractList) this).modCount = ((ArrayList) c10407z).modCount;
            return abstractC10469wRemove;
        }

        @Override // java.util.AbstractList
        public final void removeRange(int i10, int i11) {
            if (i10 != i11) {
                int i12 = ((AbstractList) this).modCount;
                C10407Z c10407z = this.f38041a;
                if (i12 != ((ArrayList) c10407z).modCount) {
                    throw new ConcurrentModificationException();
                }
                int i13 = this.f38042b;
                c10407z.removeRange(i10 + i13, i13 + i11);
                this.f38043c -= i11 - i10;
                ((AbstractList) this).modCount = ((ArrayList) c10407z).modCount;
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i10, Object obj) {
            AbstractC10469w<?> abstractC10469w = (AbstractC10469w) obj;
            int i11 = ((AbstractList) this).modCount;
            C10407Z c10407z = this.f38041a;
            if (i11 != ((ArrayList) c10407z).modCount) {
                throw new ConcurrentModificationException();
            }
            if (i10 < 0 || i10 >= this.f38043c) {
                throw new IndexOutOfBoundsException();
            }
            return c10407z.set(i10 + this.f38042b, abstractC10469w);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            if (((AbstractList) this).modCount == ((ArrayList) this.f38041a).modCount) {
                return this.f38043c;
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(Collection<? extends AbstractC10469w<?>> collection) {
            int i10 = ((AbstractList) this).modCount;
            C10407Z c10407z = this.f38041a;
            if (i10 == ((ArrayList) c10407z).modCount) {
                boolean zAddAll = c10407z.addAll(this.f38042b + this.f38043c, collection);
                if (zAddAll) {
                    this.f38043c = collection.size() + this.f38043c;
                    ((AbstractList) this).modCount = ((ArrayList) c10407z).modCount;
                }
                return zAddAll;
            }
            throw new ConcurrentModificationException();
        }
    }
}
