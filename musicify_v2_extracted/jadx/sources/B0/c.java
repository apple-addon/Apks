package B0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.C5262f;
import kotlin.jvm.internal.l;
import p042bi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f757c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements List<T>, p328pi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<T> f758a;

        public a(c<T> cVar) {
            this.f758a = cVar;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T t9) {
            this.f758a.e(t9);
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> collection) {
            c<T> cVar = this.f758a;
            return cVar.h(cVar.f757c, collection);
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            this.f758a.o();
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            return this.f758a.q(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            c<T> cVar = this.f758a;
            cVar.getClass();
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!cVar.q(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final T get(int i10) {
            d.a(i10, this);
            return this.f758a.f755a[i10];
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            return this.f758a.r(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.f758a.f757c == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new C0009c(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            c<T> cVar = this.f758a;
            T[] tArr = cVar.f755a;
            for (int i10 = cVar.f757c - 1; i10 >= 0; i10--) {
                if (l.c(obj, tArr[i10])) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator() {
            return new C0009c(this, 0);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            return this.f758a.s(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            c<T> cVar = this.f758a;
            cVar.getClass();
            if (collection.isEmpty()) {
                return false;
            }
            int i10 = cVar.f757c;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                cVar.s(it.next());
            }
            return i10 != cVar.f757c;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            c<T> cVar = this.f758a;
            int i10 = cVar.f757c;
            for (int i11 = i10 - 1; -1 < i11; i11--) {
                if (!collection.contains(cVar.f755a[i11])) {
                    cVar.t(i11);
                }
            }
            return i10 != cVar.f757c;
        }

        @Override // java.util.List
        public final T set(int i10, T t9) {
            d.a(i10, this);
            T[] tArr = this.f758a.f755a;
            T t10 = tArr[i10];
            tArr[i10] = t9;
            return t10;
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f758a.f757c;
        }

        @Override // java.util.List
        public final List<T> subList(int i10, int i11) {
            d.b(i10, i11, this);
            return new b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return C5262f.a(this);
        }

        @Override // java.util.List
        public final void add(int i10, T t9) {
            this.f758a.d(i10, t9);
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new C0009c(this, i10);
        }

        @Override // java.util.List
        public final T remove(int i10) {
            d.a(i10, this);
            return this.f758a.t(i10);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) C5262f.b(this, tArr);
        }

        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends T> collection) {
            return this.f758a.h(i10, collection);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements List<T>, p328pi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f761c;

        public b(List<T> list, int i10, int i11) {
            this.f759a = list;
            this.f760b = i10;
            this.f761c = i11;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean add(T t9) {
            int i10 = this.f761c;
            this.f761c = i10 + 1;
            this.f759a.add(i10, t9);
            return true;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends T> collection) {
            this.f759a.addAll(i10 + this.f760b, collection);
            int size = collection.size();
            this.f761c += size;
            return size > 0;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final void clear() {
            int i10 = this.f761c - 1;
            int i11 = this.f760b;
            if (i11 <= i10) {
                while (true) {
                    this.f759a.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.f761c = i11;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            int i10 = this.f761c;
            for (int i11 = this.f760b; i11 < i10; i11++) {
                if (l.c(this.f759a.get(i11), obj)) {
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
            d.a(i10, this);
            return (T) this.f759a.get(i10 + this.f760b);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final int indexOf(Object obj) {
            int i10 = this.f761c;
            int i11 = this.f760b;
            for (int i12 = i11; i12 < i10; i12++) {
                if (l.c(this.f759a.get(i12), obj)) {
                    return i12 - i11;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.f761c == this.f760b;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new C0009c(this, 0);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            int i10 = this.f761c - 1;
            int i11 = this.f760b;
            if (i11 > i10) {
                return -1;
            }
            while (!l.c(this.f759a.get(i10), obj)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - i11;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator() {
            return new C0009c(this, 0);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            int i10 = this.f761c;
            for (int i11 = this.f760b; i11 < i10; i11++) {
                ?? r10 = this.f759a;
                if (l.c(r10.get(i11), obj)) {
                    r10.remove(i11);
                    this.f761c--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            int i10 = this.f761c;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i10 != this.f761c;
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            int i10 = this.f761c;
            int i11 = i10 - 1;
            int i12 = this.f760b;
            if (i12 <= i11) {
                while (true) {
                    ?? r10 = this.f759a;
                    if (!collection.contains(r10.get(i11))) {
                        r10.remove(i11);
                        this.f761c--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.f761c;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final T set(int i10, T t9) {
            d.a(i10, this);
            return (T) this.f759a.set(i10 + this.f760b, t9);
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f761c - this.f760b;
        }

        @Override // java.util.List
        public final List<T> subList(int i10, int i11) {
            d.b(i10, i11, this);
            return new b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return C5262f.a(this);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final void add(int i10, T t9) {
            this.f759a.add(i10 + this.f760b, t9);
            this.f761c++;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new C0009c(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) C5262f.b(this, tArr);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> collection) {
            this.f759a.addAll(this.f761c, collection);
            int size = collection.size();
            this.f761c += size;
            return size > 0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final T remove(int i10) {
            d.a(i10, this);
            T t9 = (T) this.f759a.remove(i10 + this.f760b);
            this.f761c--;
            return t9;
        }
    }

    /* JADX INFO: renamed from: B0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0009c<T> implements ListIterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f763b;

        public C0009c(List<T> list, int i10) {
            this.f762a = list;
            this.f763b = i10;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final void add(T t9) {
            this.f762a.add(this.f763b, t9);
            this.f763b++;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f763b < this.f762a.size();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f763b > 0;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            int i10 = this.f763b;
            this.f763b = i10 + 1;
            return (T) this.f762a.get(i10);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f763b;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final T previous() {
            int i10 = this.f763b - 1;
            this.f763b = i10;
            return (T) this.f762a.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f763b - 1;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            int i10 = this.f763b - 1;
            this.f763b = i10;
            this.f762a.remove(i10);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final void set(T t9) {
            this.f762a.set(this.f763b, t9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(int i10, Object[] objArr) {
        this.f755a = objArr;
        this.f757c = i10;
    }

    public final void d(int i10, T t9) {
        int i11 = this.f757c + 1;
        if (this.f755a.length < i11) {
            v(i11);
        }
        T[] tArr = this.f755a;
        int i12 = this.f757c;
        if (i10 != i12) {
            System.arraycopy(tArr, i10, tArr, i10 + 1, i12 - i10);
        }
        tArr[i10] = t9;
        this.f757c++;
    }

    public final void e(Object obj) {
        int i10 = this.f757c + 1;
        if (this.f755a.length < i10) {
            v(i10);
        }
        Object[] objArr = (T[]) this.f755a;
        int i11 = this.f757c;
        objArr[i11] = obj;
        this.f757c = i11 + 1;
    }

    public final void f(int i10, c cVar) {
        int i11 = cVar.f757c;
        if (i11 == 0) {
            return;
        }
        int i12 = this.f757c + i11;
        if (this.f755a.length < i12) {
            v(i12);
        }
        T[] tArr = this.f755a;
        int i13 = this.f757c;
        if (i10 != i13) {
            System.arraycopy(tArr, i10, tArr, i10 + i11, i13 - i10);
        }
        System.arraycopy(cVar.f755a, 0, tArr, i10, i11);
        this.f757c += i11;
    }

    public final void g(int i10, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i11 = this.f757c + size;
        if (this.f755a.length < i11) {
            v(i11);
        }
        Object[] objArr = (T[]) this.f755a;
        int i12 = this.f757c;
        if (i10 != i12) {
            System.arraycopy(objArr, i10, objArr, i10 + size, i12 - i10);
        }
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            objArr[i10 + i13] = list.get(i13);
        }
        this.f757c += size;
    }

    public final boolean h(int i10, Collection<? extends T> collection) {
        int i11 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i12 = this.f757c + size;
        if (this.f755a.length < i12) {
            v(i12);
        }
        T[] tArr = this.f755a;
        int i13 = this.f757c;
        if (i10 != i13) {
            System.arraycopy(tArr, i10, tArr, i10 + size, i13 - i10);
        }
        for (T t9 : collection) {
            int i14 = i11 + 1;
            if (i11 < 0) {
                o.z();
                throw null;
            }
            tArr[i11 + i10] = t9;
            i11 = i14;
        }
        this.f757c += size;
        return true;
    }

    public final List<T> n() {
        a aVar = this.f756b;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this);
        this.f756b = aVar2;
        return aVar2;
    }

    public final void o() {
        T[] tArr = this.f755a;
        int i10 = this.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            tArr[i11] = null;
        }
        this.f757c = 0;
    }

    public final boolean q(T t9) {
        int i10 = this.f757c - 1;
        if (i10 >= 0) {
            for (int i11 = 0; !l.c(this.f755a[i11], t9); i11++) {
                if (i11 != i10) {
                }
            }
            return true;
        }
        return false;
    }

    public final int r(T t9) {
        T[] tArr = this.f755a;
        int i10 = this.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (l.c(t9, tArr[i11])) {
                return i11;
            }
        }
        return -1;
    }

    public final boolean s(T t9) {
        int iR = r(t9);
        if (iR < 0) {
            return false;
        }
        t(iR);
        return true;
    }

    public final T t(int i10) {
        T[] tArr = this.f755a;
        T t9 = tArr[i10];
        int i11 = this.f757c;
        if (i10 != i11 - 1) {
            int i12 = i10 + 1;
            System.arraycopy(tArr, i12, tArr, i10, i11 - i12);
        }
        int i13 = this.f757c - 1;
        this.f757c = i13;
        tArr[i13] = null;
        return t9;
    }

    public final void u(int i10, int i11) {
        if (i11 > i10) {
            int i12 = this.f757c;
            if (i11 < i12) {
                T[] tArr = this.f755a;
                System.arraycopy(tArr, i11, tArr, i10, i12 - i11);
            }
            int i13 = this.f757c;
            int i14 = i13 - (i11 - i10);
            int i15 = i13 - 1;
            if (i14 <= i15) {
                int i16 = i14;
                while (true) {
                    this.f755a[i16] = null;
                    if (i16 == i15) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f757c = i14;
        }
    }

    public final void v(int i10) {
        T[] tArr = this.f755a;
        int length = tArr.length;
        T[] tArr2 = (T[]) new Object[Math.max(i10, length * 2)];
        System.arraycopy(tArr, 0, tArr2, 0, length);
        this.f755a = tArr2;
    }
}
