package p108F;

import bi.C10076o;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p000A.C0004e;
import p087E.C0911a;
import p195J3.C2495e;
import p819pi.InterfaceC21665a;
import p819pi.InterfaceC21667c;

/* JADX INFO: renamed from: F.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1181H<E> extends AbstractC1189P<E> {

    /* JADX INFO: renamed from: c */
    public b<E> f3492c;

    /* JADX INFO: renamed from: F.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements ListIterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final Object f3493a;

        /* JADX INFO: renamed from: b */
        public int f3494b;

        public a(List<T> list, int i10) {
            this.f3493a = list;
            this.f3494b = i10 - 1;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final void add(T t9) {
            int i10 = this.f3494b + 1;
            this.f3494b = i10;
            this.f3493a.add(i10, t9);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f3494b < this.f3493a.size() - 1;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f3494b >= 0;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            int i10 = this.f3494b + 1;
            this.f3494b = i10;
            return (T) this.f3493a.get(i10);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f3494b + 1;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final T previous() {
            int i10 = this.f3494b;
            this.f3494b = i10 - 1;
            return (T) this.f3493a.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f3494b;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            this.f3493a.remove(this.f3494b);
            this.f3494b--;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.ListIterator
        public final void set(T t9) {
            this.f3493a.set(this.f3494b, t9);
        }
    }

    /* JADX INFO: renamed from: F.H$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements List<T>, InterfaceC21667c {

        /* JADX INFO: renamed from: a */
        public final C1181H<T> f3495a;

        public b(C1181H<T> objectList) {
            C19981l.m26525g(objectList, "objectList");
            this.f3495a = objectList;
        }

        @Override // java.util.List
        public final void add(int i10, T t9) {
            int i11;
            C1181H<T> c1181h = this.f3495a;
            if (i10 < 0 || i10 > (i11 = c1181h.f3537b)) {
                c1181h.getClass();
                C0911a.m1580m("Index " + i10 + " must be in 0.." + c1181h.f3537b);
                throw null;
            }
            int i12 = i11 + 1;
            Object[] objArr = c1181h.f3536a;
            if (objArr.length < i12) {
                c1181h.m2031n(i12, objArr);
            }
            Object[] objArr2 = c1181h.f3536a;
            int i13 = c1181h.f3537b;
            if (i10 != i13) {
                C20236f0.m26725g(i10 + 1, i10, i13, objArr2, objArr2);
            }
            objArr2[i10] = t9;
            c1181h.f3537b++;
        }

        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends T> elements) {
            C19981l.m26525g(elements, "elements");
            C1181H<T> c1181h = this.f3495a;
            c1181h.getClass();
            if (i10 < 0 || i10 > c1181h.f3537b) {
                StringBuilder sbM3981c = C2495e.m3981c(i10, "Index ", " must be in 0..");
                sbM3981c.append(c1181h.f3537b);
                C0911a.m1580m(sbM3981c.toString());
                throw null;
            }
            int i11 = 0;
            if (elements.isEmpty()) {
                return false;
            }
            int size = elements.size() + c1181h.f3537b;
            Object[] objArr = c1181h.f3536a;
            if (objArr.length < size) {
                c1181h.m2031n(size, objArr);
            }
            Object[] objArr2 = c1181h.f3536a;
            if (i10 != c1181h.f3537b) {
                C20236f0.m26725g(elements.size() + i10, i10, c1181h.f3537b, objArr2, objArr2);
            }
            for (T t9 : elements) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                objArr2[i11 + i10] = t9;
                i11 = i12;
            }
            c1181h.f3537b = elements.size() + c1181h.f3537b;
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            this.f3495a.m2027j();
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            return this.f3495a.m2062c(obj) >= 0;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<? extends Object> elements) {
            C19981l.m26525g(elements, "elements");
            C1181H<T> c1181h = this.f3495a;
            c1181h.getClass();
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                if (c1181h.m2062c(it.next()) < 0) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final T get(int i10) {
            C1190Q.m2066a(i10, this);
            return this.f3495a.m2061b(i10);
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            return this.f3495a.m2062c(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.f3495a.m2063d();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            C1181H<T> c1181h = this.f3495a;
            if (obj == null) {
                Object[] objArr = c1181h.f3536a;
                for (int i10 = c1181h.f3537b - 1; -1 < i10; i10--) {
                    if (objArr[i10] == null) {
                        return i10;
                    }
                }
            } else {
                Object[] objArr2 = c1181h.f3536a;
                for (int i11 = c1181h.f3537b - 1; -1 < i11; i11--) {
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
            return this.f3495a.m2028k(obj);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<? extends Object> elements) {
            C19981l.m26525g(elements, "elements");
            C1181H<T> c1181h = this.f3495a;
            c1181h.getClass();
            int i10 = c1181h.f3537b;
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                c1181h.m2028k(it.next());
            }
            return i10 != c1181h.f3537b;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<? extends Object> elements) {
            C19981l.m26525g(elements, "elements");
            C1181H<T> c1181h = this.f3495a;
            c1181h.getClass();
            int i10 = c1181h.f3537b;
            Object[] objArr = c1181h.f3536a;
            for (int i11 = i10 - 1; -1 < i11; i11--) {
                if (!elements.contains(objArr[i11])) {
                    c1181h.m2029l(i11);
                }
            }
            return i10 != c1181h.f3537b;
        }

        @Override // java.util.List
        public final T set(int i10, T t9) {
            C1190Q.m2066a(i10, this);
            C1181H<T> c1181h = this.f3495a;
            if (i10 < 0 || i10 >= c1181h.f3537b) {
                c1181h.m2065f(i10);
                throw null;
            }
            Object[] objArr = c1181h.f3536a;
            T t10 = (T) objArr[i10];
            objArr[i10] = t9;
            return t10;
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f3495a.f3537b;
        }

        @Override // java.util.List
        public final List<T> subList(int i10, int i11) {
            C1190Q.m2067b(i10, i11, this);
            return new c(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return C19975f.m26517a(this);
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new a(this, i10);
        }

        @Override // java.util.List
        public final T remove(int i10) {
            C1190Q.m2066a(i10, this);
            return this.f3495a.m2029l(i10);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] array) {
            C19981l.m26525g(array, "array");
            return (T[]) C19975f.m26518b(this, array);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T t9) {
            this.f3495a.m2024g(t9);
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> elements) {
            C19981l.m26525g(elements, "elements");
            C1181H<T> c1181h = this.f3495a;
            c1181h.getClass();
            int i10 = c1181h.f3537b;
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                c1181h.m2024g(it.next());
            }
            return i10 != c1181h.f3537b;
        }
    }

    /* JADX INFO: renamed from: F.H$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements List<T>, InterfaceC21667c {

        /* JADX INFO: renamed from: a */
        public final Object f3496a;

        /* JADX INFO: renamed from: b */
        public final int f3497b;

        /* JADX INFO: renamed from: c */
        public int f3498c;

        public c(List<T> list, int i10, int i11) {
            this.f3496a = list;
            this.f3497b = i10;
            this.f3498c = i11;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean add(T t9) {
            int i10 = this.f3498c;
            this.f3498c = i10 + 1;
            this.f3496a.add(i10, t9);
            return true;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends T> elements) {
            C19981l.m26525g(elements, "elements");
            this.f3496a.addAll(i10 + this.f3497b, elements);
            this.f3498c = elements.size() + this.f3498c;
            return elements.size() > 0;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final void clear() {
            int i10 = this.f3498c - 1;
            int i11 = this.f3497b;
            if (i11 <= i10) {
                while (true) {
                    this.f3496a.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.f3498c = i11;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            int i10 = this.f3498c;
            for (int i11 = this.f3497b; i11 < i10; i11++) {
                if (C19981l.m26521c(this.f3496a.get(i11), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<? extends Object> elements) {
            C19981l.m26525g(elements, "elements");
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
            C1190Q.m2066a(i10, this);
            return (T) this.f3496a.get(i10 + this.f3497b);
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final int indexOf(Object obj) {
            int i10 = this.f3498c;
            int i11 = this.f3497b;
            for (int i12 = i11; i12 < i10; i12++) {
                if (C19981l.m26521c(this.f3496a.get(i12), obj)) {
                    return i12 - i11;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.f3498c == this.f3497b;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new a(this, 0);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            int i10 = this.f3498c - 1;
            int i11 = this.f3497b;
            if (i11 > i10) {
                return -1;
            }
            while (!C19981l.m26521c(this.f3496a.get(i10), obj)) {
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
            int i10 = this.f3498c;
            for (int i11 = this.f3497b; i11 < i10; i11++) {
                ?? r10 = this.f3496a;
                if (C19981l.m26521c(r10.get(i11), obj)) {
                    r10.remove(i11);
                    this.f3498c--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<? extends Object> elements) {
            C19981l.m26525g(elements, "elements");
            int i10 = this.f3498c;
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i10 != this.f3498c;
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<? extends Object> elements) {
            C19981l.m26525g(elements, "elements");
            int i10 = this.f3498c;
            int i11 = i10 - 1;
            int i12 = this.f3497b;
            if (i12 <= i11) {
                while (true) {
                    ?? r10 = this.f3496a;
                    if (!elements.contains(r10.get(i11))) {
                        r10.remove(i11);
                        this.f3498c--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.f3498c;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final T set(int i10, T t9) {
            C1190Q.m2066a(i10, this);
            return (T) this.f3496a.set(i10 + this.f3497b, t9);
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f3498c - this.f3497b;
        }

        @Override // java.util.List
        public final List<T> subList(int i10, int i11) {
            C1190Q.m2067b(i10, i11, this);
            return new c(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return C19975f.m26517a(this);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final void add(int i10, T t9) {
            this.f3496a.add(i10 + this.f3497b, t9);
            this.f3498c++;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int i10) {
            return new a(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] array) {
            C19981l.m26525g(array, "array");
            return (T[]) C19975f.m26518b(this, array);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> elements) {
            C19981l.m26525g(elements, "elements");
            this.f3496a.addAll(this.f3498c, elements);
            this.f3498c = elements.size() + this.f3498c;
            return elements.size() > 0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
        @Override // java.util.List
        public final T remove(int i10) {
            C1190Q.m2066a(i10, this);
            T t9 = (T) this.f3496a.remove(i10 + this.f3497b);
            this.f3498c--;
            return t9;
        }
    }

    public C1181H() {
        this((Object) null);
    }

    /* JADX INFO: renamed from: g */
    public final void m2024g(Object obj) {
        int i10 = this.f3537b + 1;
        Object[] objArr = this.f3536a;
        if (objArr.length < i10) {
            m2031n(i10, objArr);
        }
        Object[] objArr2 = this.f3536a;
        int i11 = this.f3537b;
        objArr2[i11] = obj;
        this.f3537b = i11 + 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m2025h(AbstractC1189P elements) {
        C19981l.m26525g(elements, "elements");
        if (elements.m2063d()) {
            return;
        }
        int i10 = this.f3537b + elements.f3537b;
        Object[] objArr = this.f3536a;
        if (objArr.length < i10) {
            m2031n(i10, objArr);
        }
        C20236f0.m26725g(this.f3537b, 0, elements.f3537b, elements.f3536a, this.f3536a);
        this.f3537b += elements.f3537b;
    }

    /* JADX INFO: renamed from: i */
    public final void m2026i(List elements) {
        C19981l.m26525g(elements, "elements");
        if (elements.isEmpty()) {
            return;
        }
        int i10 = this.f3537b;
        int size = elements.size() + i10;
        Object[] objArr = this.f3536a;
        if (objArr.length < size) {
            m2031n(size, objArr);
        }
        Object[] objArr2 = this.f3536a;
        int size2 = elements.size();
        for (int i11 = 0; i11 < size2; i11++) {
            objArr2[i11 + i10] = elements.get(i11);
        }
        this.f3537b = elements.size() + this.f3537b;
    }

    /* JADX INFO: renamed from: j */
    public final void m2027j() {
        C20236f0.m26740v(this.f3536a, null, 0, this.f3537b);
        this.f3537b = 0;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2028k(E e10) {
        int iM2062c = m2062c(e10);
        if (iM2062c < 0) {
            return false;
        }
        m2029l(iM2062c);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final E m2029l(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f3537b)) {
            m2065f(i10);
            throw null;
        }
        Object[] objArr = this.f3536a;
        E e10 = (E) objArr[i10];
        if (i10 != i11 - 1) {
            C20236f0.m26725g(i10, i10 + 1, i11, objArr, objArr);
        }
        int i12 = this.f3537b - 1;
        this.f3537b = i12;
        objArr[i12] = null;
        return e10;
    }

    /* JADX INFO: renamed from: m */
    public final void m2030m(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f3537b) || i11 < 0 || i11 > i12) {
            StringBuilder sbM31d = C0004e.m31d("Start (", i10, ") and end (", i11, ") must be in 0..");
            sbM31d.append(this.f3537b);
            C0911a.m1580m(sbM31d.toString());
            throw null;
        }
        if (i11 < i10) {
            C0911a.m1579l("Start (" + i10 + ") is more than end (" + i11 + ')');
            throw null;
        }
        if (i11 != i10) {
            if (i11 < i12) {
                Object[] objArr = this.f3536a;
                C20236f0.m26725g(i10, i11, i12, objArr, objArr);
            }
            int i13 = this.f3537b;
            int i14 = i13 - (i11 - i10);
            C20236f0.m26740v(this.f3536a, null, i14, i13);
            this.f3537b = i14;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m2031n(int i10, Object[] oldContent) {
        C19981l.m26525g(oldContent, "oldContent");
        int length = oldContent.length;
        Object[] objArr = new Object[Math.max(i10, (length * 3) / 2)];
        C20236f0.m26725g(0, 0, length, oldContent, objArr);
        this.f3536a = objArr;
    }

    public C1181H(int i10) {
        this.f3536a = i10 == 0 ? C1190Q.f3539a : new Object[i10];
    }

    public /* synthetic */ C1181H(Object obj) {
        this(16);
    }
}
