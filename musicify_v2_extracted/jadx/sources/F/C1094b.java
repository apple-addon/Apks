package F;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p242la.C5335f0;

/* JADX INFO: renamed from: F.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1094b<E> implements Collection<E>, Set<E>, p328pi.b, p328pi.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3584a = G.a.f4525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f3585b = G.a.f4527c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3586c;

    /* JADX INFO: renamed from: F.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC1097e<E> {
        public a() {
            super(C1094b.this.f3586c);
        }

        @Override // F.AbstractC1097e
        public final E a(int i10) {
            return (E) C1094b.this.f3585b[i10];
        }

        @Override // F.AbstractC1097e
        public final void b(int i10) {
            C1094b.this.d(i10);
        }
    }

    public C1094b(Object obj) {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(E e10) {
        int i10;
        int iK;
        int i11 = this.f3586c;
        if (e10 == null) {
            iK = E1.M.k(this, null, 0);
            i10 = 0;
        } else {
            int iHashCode = e10.hashCode();
            i10 = iHashCode;
            iK = E1.M.k(this, e10, iHashCode);
        }
        if (iK >= 0) {
            return false;
        }
        int i12 = ~iK;
        int[] iArr = this.f3584a;
        if (i11 >= iArr.length) {
            int i13 = 8;
            if (i11 >= 8) {
                i13 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.f3585b;
            E1.M.d(this, i13);
            if (i11 != this.f3586c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f3584a;
            if (iArr2.length != 0) {
                C5335f0.k(0, iArr.length, 6, iArr, iArr2);
                C5335f0.l(0, objArr.length, 6, objArr, this.f3585b);
            }
        }
        if (i12 < i11) {
            int[] iArr3 = this.f3584a;
            int i14 = i12 + 1;
            C5335f0.f(i14, i12, i11, iArr3, iArr3);
            Object[] objArr2 = this.f3585b;
            C5335f0.g(i14, i12, i11, objArr2, objArr2);
        }
        int i15 = this.f3586c;
        if (i11 == i15) {
            int[] iArr4 = this.f3584a;
            if (i12 < iArr4.length) {
                iArr4[i12] = i10;
                this.f3585b[i12] = e10;
                this.f3586c = i15 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        int size = elements.size() + this.f3586c;
        int i10 = this.f3586c;
        int[] iArr = this.f3584a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f3585b;
            E1.M.d(this, size);
            int i11 = this.f3586c;
            if (i11 > 0) {
                C5335f0.k(0, i11, 6, iArr, this.f3584a);
                C5335f0.l(0, this.f3586c, 6, objArr, this.f3585b);
            }
        }
        if (this.f3586c != i10) {
            throw new ConcurrentModificationException();
        }
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f3586c != 0) {
            this.f3584a = G.a.f4525a;
            this.f3585b = G.a.f4527c;
            this.f3586c = 0;
        }
        if (this.f3586c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? E1.M.k(this, null, 0) : E1.M.k(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final E d(int i10) {
        int i11 = this.f3586c;
        Object[] objArr = this.f3585b;
        E e10 = (E) objArr[i10];
        if (i11 <= 1) {
            clear();
            return e10;
        }
        int i12 = i11 - 1;
        int[] iArr = this.f3584a;
        if (iArr.length <= 8 || i11 >= iArr.length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                C5335f0.f(i10, i13, i11, iArr, iArr);
                Object[] objArr2 = this.f3585b;
                C5335f0.g(i10, i13, i11, objArr2, objArr2);
            }
            this.f3585b[i12] = null;
        } else {
            E1.M.d(this, i11 > 8 ? i11 + (i11 >> 1) : 8);
            if (i10 > 0) {
                C5335f0.k(0, i10, 6, iArr, this.f3584a);
                C5335f0.l(0, i10, 6, objArr, this.f3585b);
            }
            if (i10 < i12) {
                int i14 = i10 + 1;
                C5335f0.f(i10, i14, i11, iArr, this.f3584a);
                C5335f0.g(i10, i14, i11, objArr, this.f3585b);
            }
        }
        if (i11 != this.f3586c) {
            throw new ConcurrentModificationException();
        }
        this.f3586c = i12;
        return e10;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f3586c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i10 = this.f3586c;
            for (int i11 = 0; i11 < i10; i11++) {
                if (!((Set) obj).contains(this.f3585b[i11])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f3584a;
        int i10 = this.f3586c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f3586c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return new a();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iK = obj == null ? E1.M.k(this, null, 0) : E1.M.k(this, obj, obj.hashCode());
        if (iK < 0) {
            return false;
        }
        d(iK);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.l.g(elements, "elements");
        boolean z10 = false;
        for (int i10 = this.f3586c - 1; -1 < i10; i10--) {
            if (!p042bi.v.T(elements, this.f3585b[i10])) {
                d(i10);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f3586c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return C5335f0.n(this.f3585b, 0, this.f3586c);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3586c * 14);
        sb2.append('{');
        int i10 = this.f3586c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f3585b[i11];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.l.g(array, "array");
        int i10 = this.f3586c;
        if (array.length < i10) {
            array = (T[]) ((Object[]) Array.newInstance(array.getClass().getComponentType(), i10));
        } else if (array.length > i10) {
            array[i10] = null;
        }
        C5335f0.g(0, 0, this.f3586c, this.f3585b, array);
        return array;
    }
}
