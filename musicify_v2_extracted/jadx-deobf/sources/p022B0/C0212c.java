package p022B0;

import bi.C10076o;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;
import p819pi.InterfaceC21667c;

/* JADX INFO: renamed from: B0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0212c<T> implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public T[] f732a;

    /* JADX INFO: renamed from: b */
    public a f733b;

    /* JADX INFO: renamed from: c */
    public int f734c;

    /* JADX INFO: renamed from: B0.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements List<T>, InterfaceC21667c {

        /* JADX INFO: renamed from: a */
        public final C0212c<T> f735a;

        public a(C0212c<T> c0212c) {
            this.f735a = c0212c;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T t9) {
            this.f735a.m403e(t9);
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> collection) {
            C0212c<T> c0212c = this.f735a;
            return c0212c.m406h(c0212c.f734c, collection);
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            this.f735a.m408o();
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            return this.f735a.m409q(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            C0212c<T> c0212c = this.f735a;
            c0212c.getClass();
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!c0212c.m409q(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final T get(int i10) {
            C0213d.m415a(i10, this);
            return this.f735a.f732a[i10];
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            return this.f735a.m410r(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.f735a.f734c == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            C0212c<T> c0212c = this.f735a;
            T[] tArr = c0212c.f732a;
            for (int i10 = c0212c.f734c - 1; i10 >= 0; i10--) {
                if (C19981l.m26521c(obj, tArr[i10])) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator() {
            return new c(this, 0);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            return this.f735a.m411s(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            C0212c<T> c0212c = this.f735a;
            c0212c.getClass();
            if (collection.isEmpty()) {
                return false;
            }
            int i10 = c0212c.f734c;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                c0212c.m411s(it.next());
            }
            return i10 != c0212c.f734c;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            C0212c<T> c0212c = this.f735a;
            int i10 = c0212c.f734c;
            for (int i11 = i10 - 1; -1 < i11; i11--) {
                if (!collection.contains(c0212c.f732a[i11])) {
                    c0212c.m412t(i11);
                }
            }
            return i10 != c0212c.f734c;
        }

        @Override // java.util.List
        public final T set(int i10, T t9) {
            C0213d.m415a(i10, this);
            T[] tArr = this.f735a.f732a;
            T t10 = tArr[i10];
            tArr[i10] = t9;
            return t10;
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f735a.f734c;
        }

        @Override // java.util.List
        public final List<T> subList(int i10, int i11) {
            C0213d.m416b(i10, i11, this);
            return new b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return C19975f.m26517a(this);
        }

        @Override // java.util.List
        public final void add(int i10, T t9) {
            this.f735a.m402d(i10, t9);
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new c(this, i10);
        }

        @Override // java.util.List
        public final T remove(int i10) {
            C0213d.m415a(i10, this);
            return this.f735a.m412t(i10);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) C19975f.m26518b(this, tArr);
        }

        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends T> collection) {
            return this.f735a.m406h(i10, collection);
        }
    }

    /* JADX INFO: renamed from: B0.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements List<T>, InterfaceC21667c {

        /* JADX INFO: renamed from: a */
        public final Object f736a;

        /* JADX INFO: renamed from: b */
        public final int f737b;

        /* JADX INFO: renamed from: c */
        public int f738c;

        public b(List<T> list, int i10, int i11) {
            this.f736a = list;
            this.f737b = i10;
            this.f738c = i11;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean add(T t9) {
            int i10 = this.f738c;
            this.f738c = i10 + 1;
            this.f736a.add(i10, t9);
            return true;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends T> collection) {
            this.f736a.addAll(i10 + this.f737b, collection);
            int size = collection.size();
            this.f738c += size;
            return size > 0;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final void clear() {
            int i10 = this.f738c - 1;
            int i11 = this.f737b;
            if (i11 <= i10) {
                while (true) {
                    this.f736a.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.f738c = i11;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            int i10 = this.f738c;
            for (int i11 = this.f737b; i11 < i10; i11++) {
                if (C19981l.m26521c(this.f736a.get(i11), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final T get(int i10) {
            C0213d.m415a(i10, this);
            return (T) this.f736a.get(i10 + this.f737b);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final int indexOf(Object obj) {
            int i10 = this.f738c;
            int i11 = this.f737b;
            for (int i12 = i11; i12 < i10; i12++) {
                if (C19981l.m26521c(this.f736a.get(i12), obj)) {
                    return i12 - i11;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.f738c == this.f737b;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new c(this, 0);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            int i10 = this.f738c - 1;
            int i11 = this.f737b;
            if (i11 > i10) {
                return -1;
            }
            while (!C19981l.m26521c(this.f736a.get(i10), obj)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - i11;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator() {
            return new c(this, 0);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            int i10 = this.f738c;
            for (int i11 = this.f737b; i11 < i10; i11++) {
                ?? r10 = this.f736a;
                if (C19981l.m26521c(r10.get(i11), obj)) {
                    r10.remove(i11);
                    this.f738c--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            int i10 = this.f738c;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i10 != this.f738c;
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            int i10 = this.f738c;
            int i11 = i10 - 1;
            int i12 = this.f737b;
            if (i12 <= i11) {
                while (true) {
                    ?? r10 = this.f736a;
                    if (!collection.contains(r10.get(i11))) {
                        r10.remove(i11);
                        this.f738c--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.f738c;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final T set(int i10, T t9) {
            C0213d.m415a(i10, this);
            return (T) this.f736a.set(i10 + this.f737b, t9);
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f738c - this.f737b;
        }

        @Override // java.util.List
        public final List<T> subList(int i10, int i11) {
            C0213d.m416b(i10, i11, this);
            return new b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return C19975f.m26517a(this);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final void add(int i10, T t9) {
            this.f736a.add(i10 + this.f737b, t9);
            this.f738c++;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new c(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) C19975f.m26518b(this, tArr);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> collection) {
            this.f736a.addAll(this.f738c, collection);
            int size = collection.size();
            this.f738c += size;
            return size > 0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final T remove(int i10) {
            C0213d.m415a(i10, this);
            T t9 = (T) this.f736a.remove(i10 + this.f737b);
            this.f738c--;
            return t9;
        }
    }

    /* JADX INFO: renamed from: B0.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements ListIterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final Object f739a;

        /* JADX INFO: renamed from: b */
        public int f740b;

        public c(List<T> list, int i10) {
            this.f739a = list;
            this.f740b = i10;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final void add(T t9) {
            this.f739a.add(this.f740b, t9);
            this.f740b++;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f740b < this.f739a.size();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f740b > 0;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            int i10 = this.f740b;
            this.f740b = i10 + 1;
            return (T) this.f739a.get(i10);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f740b;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final T previous() {
            int i10 = this.f740b - 1;
            this.f740b = i10;
            return (T) this.f739a.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f740b - 1;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            int i10 = this.f740b - 1;
            this.f740b = i10;
            this.f739a.remove(i10);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final void set(T t9) {
            this.f739a.set(this.f740b, t9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0212c(int i10, Object[] objArr) {
        this.f732a = objArr;
        this.f734c = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m402d(int i10, T t9) {
        int i11 = this.f734c + 1;
        if (this.f732a.length < i11) {
            m414v(i11);
        }
        T[] tArr = this.f732a;
        int i12 = this.f734c;
        if (i10 != i12) {
            System.arraycopy(tArr, i10, tArr, i10 + 1, i12 - i10);
        }
        tArr[i10] = t9;
        this.f734c++;
    }

    /* JADX INFO: renamed from: e */
    public final void m403e(Object obj) {
        int i10 = this.f734c + 1;
        if (this.f732a.length < i10) {
            m414v(i10);
        }
        Object[] objArr = (T[]) this.f732a;
        int i11 = this.f734c;
        objArr[i11] = obj;
        this.f734c = i11 + 1;
    }

    /* JADX INFO: renamed from: f */
    public final void m404f(int i10, C0212c c0212c) {
        int i11 = c0212c.f734c;
        if (i11 == 0) {
            return;
        }
        int i12 = this.f734c + i11;
        if (this.f732a.length < i12) {
            m414v(i12);
        }
        T[] tArr = this.f732a;
        int i13 = this.f734c;
        if (i10 != i13) {
            System.arraycopy(tArr, i10, tArr, i10 + i11, i13 - i10);
        }
        System.arraycopy(c0212c.f732a, 0, tArr, i10, i11);
        this.f734c += i11;
    }

    /* JADX INFO: renamed from: g */
    public final void m405g(int i10, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i11 = this.f734c + size;
        if (this.f732a.length < i11) {
            m414v(i11);
        }
        Object[] objArr = (T[]) this.f732a;
        int i12 = this.f734c;
        if (i10 != i12) {
            System.arraycopy(objArr, i10, objArr, i10 + size, i12 - i10);
        }
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            objArr[i10 + i13] = list.get(i13);
        }
        this.f734c += size;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m406h(int i10, Collection<? extends T> collection) {
        int i11 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i12 = this.f734c + size;
        if (this.f732a.length < i12) {
            m414v(i12);
        }
        T[] tArr = this.f732a;
        int i13 = this.f734c;
        if (i10 != i13) {
            System.arraycopy(tArr, i10, tArr, i10 + size, i13 - i10);
        }
        for (T t9 : collection) {
            int i14 = i11 + 1;
            if (i11 < 0) {
                C10076o.m14396z();
                throw null;
            }
            tArr[i11 + i10] = t9;
            i11 = i14;
        }
        this.f734c += size;
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final List<T> m407n() {
        a aVar = this.f733b;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this);
        this.f733b = aVar2;
        return aVar2;
    }

    /* JADX INFO: renamed from: o */
    public final void m408o() {
        T[] tArr = this.f732a;
        int i10 = this.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            tArr[i11] = null;
        }
        this.f734c = 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m409q(T t9) {
        int i10 = this.f734c - 1;
        if (i10 >= 0) {
            for (int i11 = 0; !C19981l.m26521c(this.f732a[i11], t9); i11++) {
                if (i11 != i10) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final int m410r(T t9) {
        T[] tArr = this.f732a;
        int i10 = this.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (C19981l.m26521c(t9, tArr[i11])) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m411s(T t9) {
        int iM410r = m410r(t9);
        if (iM410r < 0) {
            return false;
        }
        m412t(iM410r);
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final T m412t(int i10) {
        T[] tArr = this.f732a;
        T t9 = tArr[i10];
        int i11 = this.f734c;
        if (i10 != i11 - 1) {
            int i12 = i10 + 1;
            System.arraycopy(tArr, i12, tArr, i10, i11 - i12);
        }
        int i13 = this.f734c - 1;
        this.f734c = i13;
        tArr[i13] = null;
        return t9;
    }

    /* JADX INFO: renamed from: u */
    public final void m413u(int i10, int i11) {
        if (i11 > i10) {
            int i12 = this.f734c;
            if (i11 < i12) {
                T[] tArr = this.f732a;
                System.arraycopy(tArr, i11, tArr, i10, i12 - i11);
            }
            int i13 = this.f734c;
            int i14 = i13 - (i11 - i10);
            int i15 = i13 - 1;
            if (i14 <= i15) {
                int i16 = i14;
                while (true) {
                    this.f732a[i16] = null;
                    if (i16 == i15) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f734c = i14;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m414v(int i10) {
        T[] tArr = this.f732a;
        int length = tArr.length;
        T[] tArr2 = (T[]) new Object[Math.max(i10, length * 2)];
        System.arraycopy(tArr, 0, tArr2, 0, length);
        this.f732a = tArr2;
    }
}
