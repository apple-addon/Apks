package p434Uf;

import com.apple.android.music.library3.librarypin.C13019q;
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
import la.C20236f0;
import p112F3.C1255m;
import p127Fi.C1443i;

/* JADX INFO: renamed from: Uf.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6765E<E> extends AbstractC6763C<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: b */
    public static final b f22962b = new b(C6809l0.f23112e, 0);

    /* JADX INFO: renamed from: Uf.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<E> extends AbstractC6763C.a<E> {
        public a() {
            super(4);
        }

        @Override // p434Uf.AbstractC6763C.b
        /* JADX INFO: renamed from: a */
        public final AbstractC6763C.b mo9116a(Object obj) {
            m9111c(obj);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C6809l0 m9128g() {
            this.f22959c = true;
            return AbstractC6765E.m9123s(this.f22958b, this.f22957a);
        }
    }

    /* JADX INFO: renamed from: Uf.E$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<E> extends AbstractC6786a<E> {

        /* JADX INFO: renamed from: c */
        public final AbstractC6765E<E> f22963c;

        public b(AbstractC6765E<E> abstractC6765E, int i10) {
            super(abstractC6765E.size(), i10);
            this.f22963c = abstractC6765E;
        }

        @Override // p434Uf.AbstractC6786a
        /* JADX INFO: renamed from: a */
        public final E mo9129a(int i10) {
            return this.f22963c.get(i10);
        }
    }

    /* JADX INFO: renamed from: Uf.E$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final Object[] f22964a;

        public c(Object[] objArr) {
            this.f22964a = objArr;
        }

        public Object readResolve() {
            return AbstractC6765E.m9117A(this.f22964a);
        }
    }

    /* JADX INFO: renamed from: Uf.E$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends AbstractC6765E<E> {

        /* JADX INFO: renamed from: c */
        public final transient int f22965c;

        /* JADX INFO: renamed from: d */
        public final transient int f22966d;

        public d(int i10, int i11) {
            this.f22965c = i10;
            this.f22966d = i11;
        }

        @Override // p434Uf.AbstractC6765E, java.util.List
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final AbstractC6765E<E> subList(int i10, int i11) {
            C1255m.m2209w(i10, i11, this.f22966d);
            int i12 = this.f22965c;
            return AbstractC6765E.this.subList(i10 + i12, i11 + i12);
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: f */
        public final Object[] mo9106f() {
            return AbstractC6765E.this.mo9106f();
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: g */
        public final int mo9107g() {
            return AbstractC6765E.this.mo9108n() + this.f22965c + this.f22966d;
        }

        @Override // java.util.List
        public final E get(int i10) {
            C1255m.m2205s(i10, this.f22966d);
            return AbstractC6765E.this.get(i10 + this.f22965c);
        }

        @Override // p434Uf.AbstractC6765E, p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return listIterator(0);
        }

        @Override // p434Uf.AbstractC6765E, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: n */
        public final int mo9108n() {
            return AbstractC6765E.this.mo9108n() + this.f22965c;
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: q */
        public final boolean mo9109q() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f22966d;
        }

        @Override // p434Uf.AbstractC6765E, java.util.List
        public final /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return listIterator(i10);
        }
    }

    /* JADX INFO: renamed from: A */
    public static C6809l0 m9117A(Object[] objArr) {
        if (objArr.length == 0) {
            return C6809l0.f23112e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        C13019q.m16759g(objArr2.length, objArr2);
        return m9123s(objArr2.length, objArr2);
    }

    /* JADX INFO: renamed from: D */
    public static C6809l0 m9118D(Long l, Long l10, Long l11, Long l12, Long l13) {
        Object[] objArr = {l, l10, l11, l12, l13};
        C13019q.m16759g(5, objArr);
        return m9123s(5, objArr);
    }

    /* JADX INFO: renamed from: E */
    public static C6809l0 m9119E(Object obj) {
        Object[] objArr = {obj};
        C13019q.m16759g(1, objArr);
        return m9123s(1, objArr);
    }

    /* JADX INFO: renamed from: F */
    public static C6809l0 m9120F(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        C13019q.m16759g(2, objArr);
        return m9123s(2, objArr);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: H */
    public static C6809l0 m9121H(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Object... objArr) {
        C1255m.m2199m("the total number of elements must fit in an int", objArr.length <= 2147483635);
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
        C13019q.m16759g(length, objArr2);
        return m9123s(length, objArr2);
    }

    /* JADX INFO: renamed from: I */
    public static C6809l0 m9122I(Comparator comparator, Collection collection) {
        Collection collection2;
        comparator.getClass();
        Collection collection3 = collection;
        if (collection3 instanceof Collection) {
            collection2 = collection3;
        } else {
            Iterator it = collection3.iterator();
            ArrayList arrayList = new ArrayList();
            C6777Q.m9159a(arrayList, it);
            collection2 = arrayList;
        }
        Object[] array = collection2.toArray();
        C13019q.m16759g(array.length, array);
        Arrays.sort(array, comparator);
        return m9123s(array.length, array);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* JADX INFO: renamed from: s */
    public static C6809l0 m9123s(int i10, Object[] objArr) {
        return i10 == 0 ? C6809l0.f23112e : new C6809l0(i10, objArr);
    }

    /* JADX INFO: renamed from: u */
    public static <E> a<E> m9124u(int i10) {
        C1443i.m2484d(i10, "expectedSize");
        return new a<>(i10);
    }

    /* JADX INFO: renamed from: y */
    public static <E> AbstractC6765E<E> m9125y(Collection<? extends E> collection) {
        if (!(collection instanceof AbstractC6763C)) {
            Object[] array = collection.toArray();
            C13019q.m16759g(array.length, array);
            return m9123s(array.length, array);
        }
        AbstractC6765E<E> abstractC6765EMo9104d = ((AbstractC6763C) collection).mo9104d();
        if (!abstractC6765EMo9104d.mo9109q()) {
            return abstractC6765EMo9104d;
        }
        Object[] array2 = abstractC6765EMo9104d.toArray(AbstractC6763C.f22956a);
        return m9123s(array2.length, array2);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final b listIterator(int i10) {
        C1255m.m2208v(i10, size());
        return isEmpty() ? f22962b : new b(this, i10);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: J */
    public AbstractC6765E<E> subList(int i10, int i11) {
        C1255m.m2209w(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? C6809l0.f23112e : new d(i10, i12);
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

    @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: e */
    public int mo9105e(int i10, Object[] objArr) {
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
                            if (it2.hasNext() && C20236f0.m26736r(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i10 = 0; i10 < size; i10++) {
                        if (C20236f0.m26736r(get(i10), list.get(i10))) {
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

    @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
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

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: r */
    public final AbstractC6837z0<E> iterator() {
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

    @Override // p434Uf.AbstractC6763C
    public Object writeReplace() {
        return new c(toArray(AbstractC6763C.f22956a));
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p434Uf.AbstractC6763C
    @Deprecated
    /* JADX INFO: renamed from: d */
    public final AbstractC6765E<E> mo9104d() {
        return this;
    }
}
