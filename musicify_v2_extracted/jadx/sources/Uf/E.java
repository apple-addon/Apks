package Uf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class E<E> extends C<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f22670b = new b(l0.f22820e, 0);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<E> extends C.a<E> {
        public a() {
            super(4);
        }

        @Override // Uf.C.b
        public final C.b a(Object obj) {
            c(obj);
            return this;
        }

        public final l0 g() {
            this.f22667c = true;
            return E.s(this.f22666b, this.f22665a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<E> extends AbstractC2475a<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final E<E> f22671c;

        public b(E<E> e10, int i10) {
            super(e10.size(), i10);
            this.f22671c = e10;
        }

        @Override // Uf.AbstractC2475a
        public final E a(int i10) {
            return this.f22671c.get(i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object[] f22672a;

        public c(Object[] objArr) {
            this.f22672a = objArr;
        }

        public Object readResolve() {
            return E.A(this.f22672a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends E<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient int f22673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient int f22674d;

        public d(int i10, int i11) {
            this.f22673c = i10;
            this.f22674d = i11;
        }

        @Override // Uf.E, java.util.List
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final E<E> subList(int i10, int i11) {
            F3.m.w(i10, i11, this.f22674d);
            int i12 = this.f22673c;
            return E.this.subList(i10 + i12, i11 + i12);
        }

        @Override // Uf.C
        public final Object[] f() {
            return E.this.f();
        }

        @Override // Uf.C
        public final int g() {
            return E.this.n() + this.f22673c + this.f22674d;
        }

        @Override // java.util.List
        public final E get(int i10) {
            F3.m.s(i10, this.f22674d);
            return E.this.get(i10 + this.f22673c);
        }

        @Override // Uf.E, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return listIterator(0);
        }

        @Override // Uf.E, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // Uf.C
        public final int n() {
            return E.this.n() + this.f22673c;
        }

        @Override // Uf.C
        public final boolean q() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f22674d;
        }

        @Override // Uf.E, java.util.List
        public final /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return listIterator(i10);
        }
    }

    public static l0 A(Object[] objArr) {
        if (objArr.length == 0) {
            return l0.f22820e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        com.apple.android.music.library3.librarypin.q.g(objArr2.length, objArr2);
        return s(objArr2.length, objArr2);
    }

    public static l0 D(Long l, Long l10, Long l11, Long l12, Long l13) {
        Object[] objArr = {l, l10, l11, l12, l13};
        com.apple.android.music.library3.librarypin.q.g(5, objArr);
        return s(5, objArr);
    }

    public static l0 E(Object obj) {
        Object[] objArr = {obj};
        com.apple.android.music.library3.librarypin.q.g(1, objArr);
        return s(1, objArr);
    }

    public static l0 F(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        com.apple.android.music.library3.librarypin.q.g(2, objArr);
        return s(2, objArr);
    }

    @SafeVarargs
    public static l0 H(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Object... objArr) {
        F3.m.m("the total number of elements must fit in an int", objArr.length <= 2147483635);
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = str;
        objArr2[1] = str2;
        objArr2[2] = str3;
        objArr2[3] = str4;
        objArr2[4] = str5;
        objArr2[5] = str6;
        objArr2[6] = str7;
        objArr2[7] = str8;
        objArr2[8] = str9;
        objArr2[9] = str10;
        objArr2[10] = str11;
        objArr2[11] = str12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        com.apple.android.music.library3.librarypin.q.g(length, objArr2);
        return s(length, objArr2);
    }

    public static l0 I(Comparator comparator, Collection collection) {
        Collection collection2;
        comparator.getClass();
        Collection collection3 = collection;
        if (collection3 instanceof Collection) {
            collection2 = collection3;
        } else {
            Iterator it = collection3.iterator();
            ArrayList arrayList = new ArrayList();
            Q.a(arrayList, it);
            collection2 = arrayList;
        }
        Object[] array = collection2.toArray();
        com.apple.android.music.library3.librarypin.q.g(array.length, array);
        Arrays.sort(array, comparator);
        return s(array.length, array);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static l0 s(int i10, Object[] objArr) {
        return i10 == 0 ? l0.f22820e : new l0(i10, objArr);
    }

    public static <E> a<E> u(int i10) {
        Fi.i.d(i10, "expectedSize");
        return new a<>(i10);
    }

    public static <E> E<E> y(Collection<? extends E> collection) {
        if (!(collection instanceof C)) {
            Object[] array = collection.toArray();
            com.apple.android.music.library3.librarypin.q.g(array.length, array);
            return s(array.length, array);
        }
        E<E> eD = ((C) collection).d();
        if (!eD.q()) {
            return eD;
        }
        Object[] array2 = eD.toArray(C.f22664a);
        return s(array2.length, array2);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final b listIterator(int i10) {
        F3.m.v(i10, size());
        return isEmpty() ? f22670b : new b(this, i10);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: J */
    public E<E> subList(int i10, int i11) {
        F3.m.w(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? l0.f22820e : new d(i10, i12);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // Uf.C
    public int e(int i10, Object[] objArr) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator<E> it = iterator();
                        Iterator<E> it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && C5335f0.r(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i10 = 0; i10 < size; i10++) {
                        if (C5335f0.r(get(i10), list.get(i10))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~(get(i11).hashCode() + (i10 * 31)));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // Uf.C
    /* JADX INFO: renamed from: r */
    public final z0<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i10, E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // Uf.C
    public Object writeReplace() {
        return new c(toArray(C.f22664a));
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // Uf.C
    @Deprecated
    public final E<E> d() {
        return this;
    }
}
