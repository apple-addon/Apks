package Uf;

import J3.C1358q;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class L<E> extends C<E> implements Set<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f22705c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient E<E> f22706b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<E> extends C.a<E> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Uf.C.b
        public /* bridge */ /* synthetic */ C.b a(Object obj) {
            g(obj);
            return this;
        }

        public a<E> g(E e10) {
            e10.getClass();
            c(e10);
            return this;
        }

        public L<E> h() {
            int i10 = this.f22666b;
            if (i10 == 0) {
                int i11 = L.f22705c;
                return o0.f22849k;
            }
            if (i10 != 1) {
                L<E> lU = L.u(i10, this.f22665a);
                this.f22666b = lU.size();
                this.f22667c = true;
                return lU;
            }
            Object obj = this.f22665a[0];
            Objects.requireNonNull(obj);
            int i12 = L.f22705c;
            return new w0(obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object[] f22707a;

        public b(Object[] objArr) {
            this.f22707a = objArr;
        }

        public Object readResolve() {
            int i10 = L.f22705c;
            Object[] objArr = this.f22707a;
            int length = objArr.length;
            if (length != 0) {
                return length != 1 ? L.u(objArr.length, (Object[]) objArr.clone()) : new w0(objArr[0]);
            }
            return o0.f22849k;
        }
    }

    @SafeVarargs
    public static <E> L<E> B(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        F3.m.m("the total number of elements must fit in an int", eArr.length <= 2147483641);
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        objArr[3] = e13;
        objArr[4] = e14;
        objArr[5] = e15;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return u(length, objArr);
    }

    public static int s(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            F3.m.m("collection too large", iMax < 1073741824);
            return com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static <E> L<E> u(int i10, Object... objArr) {
        if (i10 == 0) {
            return o0.f22849k;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new w0(obj);
        }
        int iS = s(i10);
        Object[] objArr2 = new Object[iS];
        int i11 = iS - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            if (obj2 == null) {
                throw new NullPointerException(C1358q.b(20, i14, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iN = Bd.c.n(iHashCode);
            while (true) {
                int i15 = iN & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iN++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new w0(obj4);
        }
        if (s(i13) < iS / 2) {
            return u(i13, objArr);
        }
        int length = objArr.length;
        if (i13 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new o0(i12, i11, i13, objArr, objArr2);
    }

    public static <E> L<E> y(Collection<? extends E> collection) {
        if ((collection instanceof L) && !(collection instanceof SortedSet)) {
            L<E> l = (L) collection;
            if (!l.q()) {
                return l;
            }
        }
        Object[] array = collection.toArray();
        return u(array.length, array);
    }

    public E<E> A() {
        Object[] array = toArray(C.f22664a);
        E.b bVar = E.f22670b;
        return E.s(array.length, array);
    }

    @Override // Uf.C
    public E<E> d() {
        E<E> e10 = this.f22706b;
        if (e10 != null) {
            return e10;
        }
        E<E> eA = A();
        this.f22706b = eA;
        return eA;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof L) && (this instanceof o0)) {
            L l = (L) obj;
            l.getClass();
            if ((l instanceof o0) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return v0.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return v0.c(this);
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // Uf.C
    public Object writeReplace() {
        return new b(toArray(C.f22664a));
    }
}
