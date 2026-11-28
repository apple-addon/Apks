package p108F;

import bi.C10083v;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p089E1.C0953M;
import p129G.C1476a;
import p819pi.InterfaceC21666b;
import p819pi.InterfaceC21669e;

/* JADX INFO: renamed from: F.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1201b<E> implements Collection<E>, Set<E>, InterfaceC21666b, InterfaceC21669e {

    /* JADX INFO: renamed from: a */
    public int[] f3594a = C1476a.f4545a;

    /* JADX INFO: renamed from: b */
    public Object[] f3595b = C1476a.f4547c;

    /* JADX INFO: renamed from: c */
    public int f3596c;

    /* JADX INFO: renamed from: F.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC1207e<E> {
        public a() {
            super(C1201b.this.f3596c);
        }

        @Override // p108F.AbstractC1207e
        /* JADX INFO: renamed from: a */
        public final E mo2087a(int i10) {
            return (E) C1201b.this.f3595b[i10];
        }

        @Override // p108F.AbstractC1207e
        /* JADX INFO: renamed from: b */
        public final void mo2088b(int i10) {
            C1201b.this.m2089d(i10);
        }
    }

    public C1201b(Object obj) {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(E e10) {
        int i10;
        int iM1670k;
        int i11 = this.f3596c;
        if (e10 == null) {
            iM1670k = C0953M.m1670k(this, null, 0);
            i10 = 0;
        } else {
            int iHashCode = e10.hashCode();
            i10 = iHashCode;
            iM1670k = C0953M.m1670k(this, e10, iHashCode);
        }
        if (iM1670k >= 0) {
            return false;
        }
        int i12 = ~iM1670k;
        int[] iArr = this.f3594a;
        if (i11 >= iArr.length) {
            int i13 = 8;
            if (i11 >= 8) {
                i13 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.f3595b;
            C0953M.m1663d(this, i13);
            if (i11 != this.f3596c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f3594a;
            if (iArr2.length != 0) {
                C20236f0.m26729k(0, iArr.length, 6, iArr, iArr2);
                C20236f0.m26730l(0, objArr.length, 6, objArr, this.f3595b);
            }
        }
        if (i12 < i11) {
            int[] iArr3 = this.f3594a;
            int i14 = i12 + 1;
            C20236f0.m26724f(i14, i12, i11, iArr3, iArr3);
            Object[] objArr2 = this.f3595b;
            C20236f0.m26725g(i14, i12, i11, objArr2, objArr2);
        }
        int i15 = this.f3596c;
        if (i11 == i15) {
            int[] iArr4 = this.f3594a;
            if (i12 < iArr4.length) {
                iArr4[i12] = i10;
                this.f3595b[i12] = e10;
                this.f3596c = i15 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> elements) {
        C19981l.m26525g(elements, "elements");
        int size = elements.size() + this.f3596c;
        int i10 = this.f3596c;
        int[] iArr = this.f3594a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f3595b;
            C0953M.m1663d(this, size);
            int i11 = this.f3596c;
            if (i11 > 0) {
                C20236f0.m26729k(0, i11, 6, iArr, this.f3594a);
                C20236f0.m26730l(0, this.f3596c, 6, objArr, this.f3595b);
            }
        }
        if (this.f3596c != i10) {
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
        if (this.f3596c != 0) {
            this.f3594a = C1476a.f4545a;
            this.f3595b = C1476a.f4547c;
            this.f3596c = 0;
        }
        if (this.f3596c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? C0953M.m1670k(this, null, 0) : C0953M.m1670k(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final E m2089d(int i10) {
        int i11 = this.f3596c;
        Object[] objArr = this.f3595b;
        E e10 = (E) objArr[i10];
        if (i11 <= 1) {
            clear();
            return e10;
        }
        int i12 = i11 - 1;
        int[] iArr = this.f3594a;
        if (iArr.length <= 8 || i11 >= iArr.length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                C20236f0.m26724f(i10, i13, i11, iArr, iArr);
                Object[] objArr2 = this.f3595b;
                C20236f0.m26725g(i10, i13, i11, objArr2, objArr2);
            }
            this.f3595b[i12] = null;
        } else {
            C0953M.m1663d(this, i11 > 8 ? i11 + (i11 >> 1) : 8);
            if (i10 > 0) {
                C20236f0.m26729k(0, i10, 6, iArr, this.f3594a);
                C20236f0.m26730l(0, i10, 6, objArr, this.f3595b);
            }
            if (i10 < i12) {
                int i14 = i10 + 1;
                C20236f0.m26724f(i10, i14, i11, iArr, this.f3594a);
                C20236f0.m26725g(i10, i14, i11, objArr, this.f3595b);
            }
        }
        if (i11 != this.f3596c) {
            throw new ConcurrentModificationException();
        }
        this.f3596c = i12;
        return e10;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f3596c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i10 = this.f3596c;
            for (int i11 = 0; i11 < i10; i11++) {
                if (!((Set) obj).contains(this.f3595b[i11])) {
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
        int[] iArr = this.f3594a;
        int i10 = this.f3596c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f3596c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return new a();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM1670k = obj == null ? C0953M.m1670k(this, null, 0) : C0953M.m1670k(this, obj, obj.hashCode());
        if (iM1670k < 0) {
            return false;
        }
        m2089d(iM1670k);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        boolean z10 = false;
        for (int i10 = this.f3596c - 1; -1 < i10; i10--) {
            if (!C10083v.m14436T(elements, this.f3595b[i10])) {
                m2089d(i10);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f3596c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return C20236f0.m26732n(this.f3595b, 0, this.f3596c);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3596c * 14);
        sb2.append('{');
        int i10 = this.f3596c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f3595b[i11];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        int i10 = this.f3596c;
        if (array.length < i10) {
            array = (T[]) ((Object[]) Array.newInstance(array.getClass().getComponentType(), i10));
        } else if (array.length > i10) {
            array[i10] = null;
        }
        C20236f0.m26725g(0, 0, this.f3596c, this.f3595b, array);
        return array;
    }
}
