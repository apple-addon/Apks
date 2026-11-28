package p434Uf;

import com.apple.android.music.library3.librarypin.C13019q;
import com.google.android.exoplayer2.util.Log;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p127Fi.C1443i;

/* JADX INFO: renamed from: Uf.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6763C<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final Object[] f22956a = new Object[0];

    /* JADX INFO: renamed from: Uf.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<E> extends b<E> {

        /* JADX INFO: renamed from: a */
        public Object[] f22957a;

        /* JADX INFO: renamed from: b */
        public int f22958b;

        /* JADX INFO: renamed from: c */
        public boolean f22959c;

        public a(int i10) {
            C1443i.m2484d(i10, "initialCapacity");
            this.f22957a = new Object[i10];
            this.f22958b = 0;
        }

        /* JADX INFO: renamed from: c */
        public final void m9111c(Object obj) {
            obj.getClass();
            m9114f(this.f22958b + 1);
            Object[] objArr = this.f22957a;
            int i10 = this.f22958b;
            this.f22958b = i10 + 1;
            objArr[i10] = obj;
        }

        /* JADX INFO: renamed from: d */
        public final void m9112d(Object... objArr) {
            int length = objArr.length;
            C13019q.m16759g(length, objArr);
            m9114f(this.f22958b + length);
            System.arraycopy(objArr, 0, this.f22957a, this.f22958b, length);
            this.f22958b += length;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: e */
        public final void m9113e(Iterable iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                m9114f(collection.size() + this.f22958b);
                if (collection instanceof AbstractC6763C) {
                    this.f22958b = ((AbstractC6763C) collection).mo9105e(this.f22958b, this.f22957a);
                    return;
                }
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo9116a(it.next());
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m9114f(int i10) {
            Object[] objArr = this.f22957a;
            if (objArr.length < i10) {
                this.f22957a = Arrays.copyOf(objArr, b.m9115b(objArr.length, i10));
                this.f22959c = false;
            } else if (this.f22959c) {
                this.f22957a = (Object[]) objArr.clone();
                this.f22959c = false;
            }
        }
    }

    /* JADX INFO: renamed from: Uf.C$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<E> {
        /* JADX INFO: renamed from: b */
        public static int m9115b(int i10, int i11) {
            if (i11 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            return iHighestOneBit < 0 ? Log.LOG_LEVEL_OFF : iHighestOneBit;
        }

        /* JADX INFO: renamed from: a */
        public abstract b<E> mo9116a(E e10);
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

    /* JADX INFO: renamed from: d */
    public AbstractC6765E<E> mo9104d() {
        if (isEmpty()) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            return C6809l0.f23112e;
        }
        Object[] array = toArray(f22956a);
        AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
        return AbstractC6765E.m9123s(array.length, array);
    }

    /* JADX INFO: renamed from: e */
    public int mo9105e(int i10, Object[] objArr) {
        AbstractC6837z0<E> it = iterator();
        while (it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: f */
    public Object[] mo9106f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public int mo9107g() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: n */
    public int mo9108n() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: q */
    public abstract boolean mo9109q();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC6837z0<E> iterator();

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
        return toArray(f22956a);
    }

    public Object writeReplace() {
        return new AbstractC6765E.c(toArray(f22956a));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        int size = size();
        if (tArr.length < size) {
            Object[] objArrMo9106f = mo9106f();
            if (objArrMo9106f != null) {
                return (T[]) Arrays.copyOfRange(objArrMo9106f, mo9108n(), mo9107g(), tArr.getClass());
            }
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo9105e(0, tArr);
        return tArr;
    }
}
