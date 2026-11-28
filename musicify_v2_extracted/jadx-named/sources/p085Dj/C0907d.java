package p085Dj;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: Dj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0907d<E> extends AbstractList<E> implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public int f2981a;

    /* JADX INFO: renamed from: b */
    public Object f2982b;

    /* JADX INFO: renamed from: Dj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public static final a f2983a = new a();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final T next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: Dj.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends c<E> {

        /* JADX INFO: renamed from: b */
        public final int f2984b;

        public b() {
            this.f2984b = ((AbstractList) C0907d.this).modCount;
        }

        @Override // p085Dj.C0907d.c
        /* JADX INFO: renamed from: a */
        public final void mo1567a() {
            C0907d c0907d = C0907d.this;
            int i10 = ((AbstractList) c0907d).modCount;
            int i11 = this.f2984b;
            if (i10 == i11) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) c0907d).modCount + "; expected: " + i11);
        }

        @Override // java.util.Iterator
        public final void remove() {
            mo1567a();
            C0907d.this.clear();
        }
    }

    /* JADX INFO: renamed from: Dj.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public boolean f2986a;

        /* JADX INFO: renamed from: a */
        public abstract void mo1567a();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f2986a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f2986a) {
                throw new NoSuchElementException();
            }
            this.f2986a = true;
            mo1567a();
            return (T) C0907d.this.f2982b;
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m1563d(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = CarrierLinkQueryParameters.ADAM_ID;
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i10 == 2 || i10 == 3) {
            objArr[1] = "iterator";
        } else if (i10 == 5 || i10 == 6 || i10 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        int i10 = this.f2981a;
        if (i10 == 0) {
            this.f2982b = e10;
        } else if (i10 == 1) {
            this.f2982b = new Object[]{this.f2982b, e10};
        } else {
            Object[] objArr = (Object[]) this.f2982b;
            int length = objArr.length;
            if (i10 >= length) {
                int iM3863a = C2454F.m3863a(length, 3, 2, 1);
                int i11 = i10 + 1;
                if (iM3863a < i11) {
                    iM3863a = i11;
                }
                Object[] objArr2 = new Object[iM3863a];
                this.f2982b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f2981a] = e10;
        }
        this.f2981a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f2982b = null;
        this.f2981a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.f2981a)) {
            return i11 == 1 ? (E) this.f2982b : (E) ((Object[]) this.f2982b)[i10];
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Index: ", ", Size: ");
        sbM3981c.append(this.f2981a);
        throw new IndexOutOfBoundsException(sbM3981c.toString());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        int i10 = this.f2981a;
        if (i10 == 0) {
            return a.f2983a;
        }
        if (i10 == 1) {
            return new b();
        }
        Iterator<E> it = super.iterator();
        if (it != null) {
            return it;
        }
        m1563d(3);
        throw null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i10) {
        int i11;
        E e10;
        if (i10 < 0 || i10 >= (i11 = this.f2981a)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index: ", ", Size: ");
            sbM3981c.append(this.f2981a);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        if (i11 == 1) {
            e10 = (E) this.f2982b;
            this.f2982b = null;
        } else {
            Object[] objArr = (Object[]) this.f2982b;
            Object obj = objArr[i10];
            if (i11 == 2) {
                this.f2982b = objArr[1 - i10];
            } else {
                int i12 = (i11 - i10) - 1;
                if (i12 > 0) {
                    System.arraycopy(objArr, i10 + 1, objArr, i10, i12);
                }
                objArr[this.f2981a - 1] = null;
            }
            e10 = (E) obj;
        }
        this.f2981a--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f2981a)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index: ", ", Size: ");
            sbM3981c.append(this.f2981a);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        if (i11 == 1) {
            E e11 = (E) this.f2982b;
            this.f2982b = e10;
            return e11;
        }
        Object[] objArr = (Object[]) this.f2982b;
        E e12 = (E) objArr[i10];
        objArr[i10] = e10;
        return e12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2981a;
    }

    @Override // java.util.List
    public final void sort(Comparator<? super E> comparator) {
        int i10 = this.f2981a;
        if (i10 >= 2) {
            Arrays.sort((Object[]) this.f2982b, 0, i10, comparator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] tArr) {
        if (tArr == 0) {
            m1563d(4);
            throw null;
        }
        int length = tArr.length;
        int i10 = this.f2981a;
        if (i10 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.f2982b;
                return tArr2;
            }
            tArr[0] = this.f2982b;
        } else {
            if (length < i10) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.f2982b, i10, tArr.getClass());
                if (tArr3 != null) {
                    return tArr3;
                }
                m1563d(6);
                throw null;
            }
            if (i10 != 0) {
                System.arraycopy(this.f2982b, 0, tArr, 0, i10);
            }
        }
        int i11 = this.f2981a;
        if (length > i11) {
            tArr[i11] = 0;
        }
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int i11;
        if (i10 >= 0 && i10 <= (i11 = this.f2981a)) {
            if (i11 == 0) {
                this.f2982b = e10;
            } else if (i11 == 1 && i10 == 0) {
                this.f2982b = new Object[]{e10, this.f2982b};
            } else {
                Object[] objArr = new Object[i11 + 1];
                if (i11 == 1) {
                    objArr[0] = this.f2982b;
                } else {
                    Object[] objArr2 = (Object[]) this.f2982b;
                    System.arraycopy(objArr2, 0, objArr, 0, i10);
                    System.arraycopy(objArr2, i10, objArr, i10 + 1, this.f2981a - i10);
                }
                objArr[i10] = e10;
                this.f2982b = objArr;
            }
            this.f2981a++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Index: ", ", Size: ");
        sbM3981c.append(this.f2981a);
        throw new IndexOutOfBoundsException(sbM3981c.toString());
    }
}
