package F;

import J3.C1334e;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.C5262f;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H<E> extends P<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b<E> f3483c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements ListIterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f3484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3485b;

        public a(List<T> list, int i10) {
            this.f3484a = list;
            this.f3485b = i10 - 1;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final void add(T t9) {
            int i10 = this.f3485b + 1;
            this.f3485b = i10;
            this.f3484a.add(i10, t9);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f3485b < this.f3484a.size() - 1;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f3485b >= 0;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            int i10 = this.f3485b + 1;
            this.f3485b = i10;
            return (T) this.f3484a.get(i10);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f3485b + 1;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final T previous() {
            int i10 = this.f3485b;
            this.f3485b = i10 - 1;
            return (T) this.f3484a.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f3485b;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            this.f3484a.remove(this.f3485b);
            this.f3485b--;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final void set(T t9) {
            this.f3484a.set(this.f3485b, t9);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements List<T>, p328pi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final H<T> f3486a;

        public b(H<T> objectList) {
            kotlin.jvm.internal.l.g(objectList, "objectList");
            this.f3486a = objectList;
        }

        @Override // java.util.List
        public final void add(int i10, T t9) {
            int i11;
            H<T> h3 = this.f3486a;
            if (i10 < 0 || i10 > (i11 = h3.f3527b)) {
                h3.getClass();
                E.a.m("Index " + i10 + " must be in 0.." + h3.f3527b);
                throw null;
            }
            int i12 = i11 + 1;
            Object[] objArr = h3.f3526a;
            if (objArr.length < i12) {
                h3.n(i12, objArr);
            }
            Object[] objArr2 = h3.f3526a;
            int i13 = h3.f3527b;
            if (i10 != i13) {
                C5335f0.g(i10 + 1, i10, i13, objArr2, objArr2);
            }
            objArr2[i10] = t9;
            h3.f3527b++;
        }

        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends T> elements) {
            kotlin.jvm.internal.l.g(elements, "elements");
            H<T> h3 = this.f3486a;
            h3.getClass();
            if (i10 < 0 || i10 > h3.f3527b) {
                StringBuilder sbC = C1334e.c(i10, "Index ", " must be in 0..");
                sbC.append(h3.f3527b);
                E.a.m(sbC.toString());
                throw null;
            }
            int i11 = 0;
            if (elements.isEmpty()) {
                return false;
            }
            int size = elements.size() + h3.f3527b;
            Object[] objArr = h3.f3526a;
            if (objArr.length < size) {
                h3.n(size, objArr);
            }
            Object[] objArr2 = h3.f3526a;
            if (i10 != h3.f3527b) {
                C5335f0.g(elements.size() + i10, i10, h3.f3527b, objArr2, objArr2);
            }
            for (T t9 : elements) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                objArr2[i11 + i10] = t9;
                i11 = i12;
            }
            h3.f3527b = elements.size() + h3.f3527b;
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            this.f3486a.j();
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            return this.f3486a.c(obj) >= 0;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<? extends Object> elements) {
            kotlin.jvm.internal.l.g(elements, "elements");
            H<T> h3 = this.f3486a;
            h3.getClass();
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                if (h3.c(it.next()) < 0) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final T get(int i10) {
            Q.a(i10, this);
            return this.f3486a.b(i10);
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            return this.f3486a.c(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.f3486a.d();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            H<T> h3 = this.f3486a;
            if (obj == null) {
                Object[] objArr = h3.f3526a;
                for (int i10 = h3.f3527b - 1; -1 < i10; i10--) {
                    if (objArr[i10] == null) {
                        return i10;
                    }
                }
            } else {
                Object[] objArr2 = h3.f3526a;
                for (int i11 = h3.f3527b - 1; -1 < i11; i11--) {
                    if (obj.equals(objArr2[i11])) {
                        return i11;
                    }
                }
            }
            return -1;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator() {
            return new a(this, 0);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            return this.f3486a.k(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<? extends Object> elements) {
            kotlin.jvm.internal.l.g(elements, "elements");
            H<T> h3 = this.f3486a;
            h3.getClass();
            int i10 = h3.f3527b;
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                h3.k(it.next());
            }
            return i10 != h3.f3527b;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<? extends Object> elements) {
            kotlin.jvm.internal.l.g(elements, "elements");
            H<T> h3 = this.f3486a;
            h3.getClass();
            int i10 = h3.f3527b;
            Object[] objArr = h3.f3526a;
            for (int i11 = i10 - 1; -1 < i11; i11--) {
                if (!elements.contains(objArr[i11])) {
                    h3.l(i11);
                }
            }
            return i10 != h3.f3527b;
        }

        @Override // java.util.List
        public final T set(int i10, T t9) {
            Q.a(i10, this);
            H<T> h3 = this.f3486a;
            if (i10 < 0 || i10 >= h3.f3527b) {
                h3.f(i10);
                throw null;
            }
            Object[] objArr = h3.f3526a;
            T t10 = (T) objArr[i10];
            objArr[i10] = t9;
            return t10;
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f3486a.f3527b;
        }

        @Override // java.util.List
        public final List<T> subList(int i10, int i11) {
            Q.b(i10, i11, this);
            return new c(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return C5262f.a(this);
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new a(this, i10);
        }

        @Override // java.util.List
        public final T remove(int i10) {
            Q.a(i10, this);
            return this.f3486a.l(i10);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] array) {
            kotlin.jvm.internal.l.g(array, "array");
            return (T[]) C5262f.b(this, array);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T t9) {
            this.f3486a.g(t9);
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> elements) {
            kotlin.jvm.internal.l.g(elements, "elements");
            H<T> h3 = this.f3486a;
            h3.getClass();
            int i10 = h3.f3527b;
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                h3.g(it.next());
            }
            return i10 != h3.f3527b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements List<T>, p328pi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f3487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3489c;

        public c(List<T> list, int i10, int i11) {
            this.f3487a = list;
            this.f3488b = i10;
            this.f3489c = i11;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean add(T t9) {
            int i10 = this.f3489c;
            this.f3489c = i10 + 1;
            this.f3487a.add(i10, t9);
            return true;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends T> elements) {
            kotlin.jvm.internal.l.g(elements, "elements");
            this.f3487a.addAll(i10 + this.f3488b, elements);
            this.f3489c = elements.size() + this.f3489c;
            return elements.size() > 0;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final void clear() {
            int i10 = this.f3489c - 1;
            int i11 = this.f3488b;
            if (i11 <= i10) {
                while (true) {
                    this.f3487a.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.f3489c = i11;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            int i10 = this.f3489c;
            for (int i11 = this.f3488b; i11 < i10; i11++) {
                if (kotlin.jvm.internal.l.c(this.f3487a.get(i11), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<? extends Object> elements) {
            kotlin.jvm.internal.l.g(elements, "elements");
            Iterator<T> it = elements.iterator();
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
            Q.a(i10, this);
            return (T) this.f3487a.get(i10 + this.f3488b);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final int indexOf(Object obj) {
            int i10 = this.f3489c;
            int i11 = this.f3488b;
            for (int i12 = i11; i12 < i10; i12++) {
                if (kotlin.jvm.internal.l.c(this.f3487a.get(i12), obj)) {
                    return i12 - i11;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.f3489c == this.f3488b;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new a(this, 0);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            int i10 = this.f3489c - 1;
            int i11 = this.f3488b;
            if (i11 > i10) {
                return -1;
            }
            while (!kotlin.jvm.internal.l.c(this.f3487a.get(i10), obj)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - i11;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator() {
            return new a(this, 0);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            int i10 = this.f3489c;
            for (int i11 = this.f3488b; i11 < i10; i11++) {
                ?? r10 = this.f3487a;
                if (kotlin.jvm.internal.l.c(r10.get(i11), obj)) {
                    r10.remove(i11);
                    this.f3489c--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<? extends Object> elements) {
            kotlin.jvm.internal.l.g(elements, "elements");
            int i10 = this.f3489c;
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i10 != this.f3489c;
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<? extends Object> elements) {
            kotlin.jvm.internal.l.g(elements, "elements");
            int i10 = this.f3489c;
            int i11 = i10 - 1;
            int i12 = this.f3488b;
            if (i12 <= i11) {
                while (true) {
                    ?? r10 = this.f3487a;
                    if (!elements.contains(r10.get(i11))) {
                        r10.remove(i11);
                        this.f3489c--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.f3489c;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final T set(int i10, T t9) {
            Q.a(i10, this);
            return (T) this.f3487a.set(i10 + this.f3488b, t9);
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f3489c - this.f3488b;
        }

        @Override // java.util.List
        public final List<T> subList(int i10, int i11) {
            Q.b(i10, i11, this);
            return new c(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return C5262f.a(this);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final void add(int i10, T t9) {
            this.f3487a.add(i10 + this.f3488b, t9);
            this.f3489c++;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new a(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] array) {
            kotlin.jvm.internal.l.g(array, "array");
            return (T[]) C5262f.b(this, array);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> elements) {
            kotlin.jvm.internal.l.g(elements, "elements");
            this.f3487a.addAll(this.f3489c, elements);
            this.f3489c = elements.size() + this.f3489c;
            return elements.size() > 0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final T remove(int i10) {
            Q.a(i10, this);
            T t9 = (T) this.f3487a.remove(i10 + this.f3488b);
            this.f3489c--;
            return t9;
        }
    }

    public H() {
        this((Object) null);
    }

    public final void g(Object obj) {
        int i10 = this.f3527b + 1;
        Object[] objArr = this.f3526a;
        if (objArr.length < i10) {
            n(i10, objArr);
        }
        Object[] objArr2 = this.f3526a;
        int i11 = this.f3527b;
        objArr2[i11] = obj;
        this.f3527b = i11 + 1;
    }

    public final void h(P elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        if (elements.d()) {
            return;
        }
        int i10 = this.f3527b + elements.f3527b;
        Object[] objArr = this.f3526a;
        if (objArr.length < i10) {
            n(i10, objArr);
        }
        C5335f0.g(this.f3527b, 0, elements.f3527b, elements.f3526a, this.f3526a);
        this.f3527b += elements.f3527b;
    }

    public final void i(List elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        if (elements.isEmpty()) {
            return;
        }
        int i10 = this.f3527b;
        int size = elements.size() + i10;
        Object[] objArr = this.f3526a;
        if (objArr.length < size) {
            n(size, objArr);
        }
        Object[] objArr2 = this.f3526a;
        int size2 = elements.size();
        for (int i11 = 0; i11 < size2; i11++) {
            objArr2[i11 + i10] = elements.get(i11);
        }
        this.f3527b = elements.size() + this.f3527b;
    }

    public final void j() {
        C5335f0.v(this.f3526a, null, 0, this.f3527b);
        this.f3527b = 0;
    }

    public final boolean k(E e10) {
        int iC = c(e10);
        if (iC < 0) {
            return false;
        }
        l(iC);
        return true;
    }

    public final E l(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f3527b)) {
            f(i10);
            throw null;
        }
        Object[] objArr = this.f3526a;
        E e10 = (E) objArr[i10];
        if (i10 != i11 - 1) {
            C5335f0.g(i10, i10 + 1, i11, objArr, objArr);
        }
        int i12 = this.f3527b - 1;
        this.f3527b = i12;
        objArr[i12] = null;
        return e10;
    }

    public final void m(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f3527b) || i11 < 0 || i11 > i12) {
            StringBuilder sbD = A.e.d("Start (", i10, ") and end (", i11, ") must be in 0..");
            sbD.append(this.f3527b);
            E.a.m(sbD.toString());
            throw null;
        }
        if (i11 < i10) {
            E.a.l("Start (" + i10 + ") is more than end (" + i11 + ')');
            throw null;
        }
        if (i11 != i10) {
            if (i11 < i12) {
                Object[] objArr = this.f3526a;
                C5335f0.g(i10, i11, i12, objArr, objArr);
            }
            int i13 = this.f3527b;
            int i14 = i13 - (i11 - i10);
            C5335f0.v(this.f3526a, null, i14, i13);
            this.f3527b = i14;
        }
    }

    public final void n(int i10, Object[] oldContent) {
        kotlin.jvm.internal.l.g(oldContent, "oldContent");
        int length = oldContent.length;
        Object[] objArr = new Object[Math.max(i10, (length * 3) / 2)];
        C5335f0.g(0, 0, length, oldContent, objArr);
        this.f3526a = objArr;
    }

    public H(int i10) {
        this.f3526a = i10 == 0 ? Q.f3529a : new Object[i10];
    }

    public /* synthetic */ H(Object obj) {
        this(16);
    }
}
