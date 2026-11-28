package Uf;

import com.google.android.exoplayer2.util.Log;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f22664a = new Object[0];

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<E> extends b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object[] f22665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f22667c;

        public a(int i10) {
            Fi.i.d(i10, "initialCapacity");
            this.f22665a = new Object[i10];
            this.f22666b = 0;
        }

        public final void c(Object obj) {
            obj.getClass();
            f(this.f22666b + 1);
            Object[] objArr = this.f22665a;
            int i10 = this.f22666b;
            this.f22666b = i10 + 1;
            objArr[i10] = obj;
        }

        public final void d(Object... objArr) {
            int length = objArr.length;
            com.apple.android.music.library3.librarypin.q.g(length, objArr);
            f(this.f22666b + length);
            System.arraycopy(objArr, 0, this.f22665a, this.f22666b, length);
            this.f22666b += length;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void e(Iterable iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                f(collection.size() + this.f22666b);
                if (collection instanceof C) {
                    this.f22666b = ((C) collection).e(this.f22666b, this.f22665a);
                    return;
                }
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }

        public final void f(int i10) {
            Object[] objArr = this.f22665a;
            if (objArr.length < i10) {
                this.f22665a = Arrays.copyOf(objArr, b.b(objArr.length, i10));
                this.f22667c = false;
            } else if (this.f22667c) {
                this.f22665a = (Object[]) objArr.clone();
                this.f22667c = false;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<E> {
        public static int b(int i10, int i11) {
            if (i11 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            return iHighestOneBit < 0 ? Log.LOG_LEVEL_OFF : iHighestOneBit;
        }

        public abstract b<E> a(E e10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    public E<E> d() {
        if (isEmpty()) {
            E.b bVar = E.f22670b;
            return l0.f22820e;
        }
        Object[] array = toArray(f22664a);
        E.b bVar2 = E.f22670b;
        return E.s(array.length, array);
    }

    public int e(int i10, Object[] objArr) {
        z0<E> it = iterator();
        while (it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return i10;
    }

    public Object[] f() {
        return null;
    }

    public int g() {
        throw new UnsupportedOperationException();
    }

    public int n() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean q();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public abstract z0<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f22664a);
    }

    public Object writeReplace() {
        return new E.c(toArray(f22664a));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        int size = size();
        if (tArr.length < size) {
            Object[] objArrF = f();
            if (objArrF != null) {
                return (T[]) Arrays.copyOfRange(objArrF, n(), g(), tArr.getClass());
            }
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        e(0, tArr);
        return tArr;
    }
}
