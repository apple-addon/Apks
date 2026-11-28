package p042bi;

import F9.c;
import J3.r;
import com.google.android.exoplayer2.util.Log;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;
import p242la.C5335f0;

/* JADX INFO: renamed from: bi.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3148l<E> extends AbstractC3143g<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f36247d = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f36249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36250c;

    public C3148l() {
        this.f36249b = f36247d;
    }

    public final void A(int i10, int i11) {
        if (i10 < i11) {
            C5335f0.v(this.f36249b, null, i10, i11);
            return;
        }
        Object[] objArr = this.f36249b;
        Arrays.fill(objArr, i10, objArr.length, (Object) null);
        C5335f0.v(this.f36249b, null, 0, i11);
    }

    public final int B(int i10) {
        Object[] objArr = this.f36249b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    public final void D() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int length;
        int i11 = this.f36250c;
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }
        if (i10 == i11) {
            addLast(e10);
            return;
        }
        if (i10 == 0) {
            addFirst(e10);
            return;
        }
        D();
        g(this.f36250c + 1);
        int iB = B(this.f36248a + i10);
        int i12 = this.f36250c;
        if (i10 < ((i12 + 1) >> 1)) {
            if (iB == 0) {
                Object[] objArr = this.f36249b;
                l.g(objArr, "<this>");
                iB = objArr.length;
            }
            int i13 = iB - 1;
            int i14 = this.f36248a;
            if (i14 == 0) {
                Object[] objArr2 = this.f36249b;
                l.g(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i14 - 1;
            }
            int i15 = this.f36248a;
            if (i13 >= i15) {
                Object[] objArr3 = this.f36249b;
                objArr3[length] = objArr3[i15];
                C5335f0.g(i15, i15 + 1, i13 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f36249b;
                C5335f0.g(i15 - 1, i15, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f36249b;
                objArr5[objArr5.length - 1] = objArr5[0];
                C5335f0.g(0, 1, i13 + 1, objArr5, objArr5);
            }
            this.f36249b[i13] = e10;
            this.f36248a = length;
        } else {
            int iB2 = B(i12 + this.f36248a);
            if (iB < iB2) {
                Object[] objArr6 = this.f36249b;
                C5335f0.g(iB + 1, iB, iB2, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f36249b;
                C5335f0.g(1, 0, iB2, objArr7, objArr7);
                Object[] objArr8 = this.f36249b;
                objArr8[0] = objArr8[objArr8.length - 1];
                C5335f0.g(iB + 1, iB, objArr8.length - 1, objArr8, objArr8);
            }
            this.f36249b[iB] = e10;
        }
        this.f36250c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends E> elements) {
        l.g(elements, "elements");
        int i11 = this.f36250c;
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == this.f36250c) {
            return addAll(elements);
        }
        D();
        g(elements.size() + this.f36250c);
        int iB = B(this.f36250c + this.f36248a);
        int iB2 = B(this.f36248a + i10);
        int size = elements.size();
        if (i10 >= ((this.f36250c + 1) >> 1)) {
            int i12 = iB2 + size;
            if (iB2 < iB) {
                int i13 = size + iB;
                Object[] objArr = this.f36249b;
                if (i13 <= objArr.length) {
                    C5335f0.g(i12, iB2, iB, objArr, objArr);
                } else if (i12 >= objArr.length) {
                    C5335f0.g(i12 - objArr.length, iB2, iB, objArr, objArr);
                } else {
                    int length = iB - (i13 - objArr.length);
                    C5335f0.g(0, length, iB, objArr, objArr);
                    Object[] objArr2 = this.f36249b;
                    C5335f0.g(i12, iB2, length, objArr2, objArr2);
                }
            } else {
                Object[] objArr3 = this.f36249b;
                C5335f0.g(size, 0, iB, objArr3, objArr3);
                Object[] objArr4 = this.f36249b;
                if (i12 >= objArr4.length) {
                    C5335f0.g(i12 - objArr4.length, iB2, objArr4.length, objArr4, objArr4);
                } else {
                    C5335f0.g(0, objArr4.length - size, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f36249b;
                    C5335f0.g(i12, iB2, objArr5.length - size, objArr5, objArr5);
                }
            }
            f(iB2, elements);
            return true;
        }
        int i14 = this.f36248a;
        int length2 = i14 - size;
        if (iB2 < i14) {
            Object[] objArr6 = this.f36249b;
            C5335f0.g(length2, i14, objArr6.length, objArr6, objArr6);
            if (size >= iB2) {
                Object[] objArr7 = this.f36249b;
                C5335f0.g(objArr7.length - size, 0, iB2, objArr7, objArr7);
            } else {
                Object[] objArr8 = this.f36249b;
                C5335f0.g(objArr8.length - size, 0, size, objArr8, objArr8);
                Object[] objArr9 = this.f36249b;
                C5335f0.g(0, size, iB2, objArr9, objArr9);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.f36249b;
            C5335f0.g(length2, i14, iB2, objArr10, objArr10);
        } else {
            Object[] objArr11 = this.f36249b;
            length2 += objArr11.length;
            int i15 = iB2 - i14;
            int length3 = objArr11.length - length2;
            if (length3 >= i15) {
                C5335f0.g(length2, i14, iB2, objArr11, objArr11);
            } else {
                C5335f0.g(length2, i14, i14 + length3, objArr11, objArr11);
                Object[] objArr12 = this.f36249b;
                C5335f0.g(0, this.f36248a + length3, iB2, objArr12, objArr12);
            }
        }
        this.f36248a = length2;
        f(y(iB2 - size), elements);
        return true;
    }

    public final void addFirst(E e10) {
        D();
        g(this.f36250c + 1);
        int length = this.f36248a;
        if (length == 0) {
            Object[] objArr = this.f36249b;
            l.g(objArr, "<this>");
            length = objArr.length;
        }
        int i10 = length - 1;
        this.f36248a = i10;
        this.f36249b[i10] = e10;
        this.f36250c++;
    }

    public final void addLast(E e10) {
        D();
        g(d() + 1);
        this.f36249b[B(d() + this.f36248a)] = e10;
        this.f36250c = d() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            D();
            A(this.f36248a, B(d() + this.f36248a));
        }
        this.f36248a = 0;
        this.f36250c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p042bi.AbstractC3143g
    public final int d() {
        return this.f36250c;
    }

    @Override // p042bi.AbstractC3143g
    public final E e(int i10) {
        int i11 = this.f36250c;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }
        if (i10 == o.s(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        D();
        int iB = B(this.f36248a + i10);
        Object[] objArr = this.f36249b;
        E e10 = (E) objArr[iB];
        if (i10 < (this.f36250c >> 1)) {
            int i12 = this.f36248a;
            if (iB >= i12) {
                C5335f0.g(i12 + 1, i12, iB, objArr, objArr);
            } else {
                C5335f0.g(1, 0, iB, objArr, objArr);
                Object[] objArr2 = this.f36249b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i13 = this.f36248a;
                C5335f0.g(i13 + 1, i13, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f36249b;
            int i14 = this.f36248a;
            objArr3[i14] = null;
            this.f36248a = s(i14);
        } else {
            int iB2 = B(o.s(this) + this.f36248a);
            if (iB <= iB2) {
                Object[] objArr4 = this.f36249b;
                C5335f0.g(iB, iB + 1, iB2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f36249b;
                C5335f0.g(iB, iB + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f36249b;
                objArr6[objArr6.length - 1] = objArr6[0];
                C5335f0.g(0, 1, iB2 + 1, objArr6, objArr6);
            }
            this.f36249b[iB2] = null;
        }
        this.f36250c--;
        return e10;
    }

    public final void f(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f36249b.length;
        while (i10 < length && it.hasNext()) {
            this.f36249b[i10] = it.next();
            i10++;
        }
        int i11 = this.f36248a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f36249b[i12] = it.next();
        }
        this.f36250c = collection.size() + this.f36250c;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.f36249b[this.f36248a];
    }

    public final void g(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f36249b;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f36247d) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.f36249b = new Object[i10];
            return;
        }
        int length = objArr.length;
        int i11 = length + (length >> 1);
        if (i11 - i10 < 0) {
            i11 = i10;
        }
        if (i11 - 2147483639 > 0) {
            i11 = i10 > 2147483639 ? Log.LOG_LEVEL_OFF : 2147483639;
        }
        Object[] objArr2 = new Object[i11];
        C5335f0.g(0, this.f36248a, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f36249b;
        int length2 = objArr3.length;
        int i12 = this.f36248a;
        C5335f0.g(length2 - i12, 0, i12, objArr3, objArr2);
        this.f36248a = 0;
        this.f36249b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        int iD = d();
        if (i10 < 0 || i10 >= iD) {
            throw new IndexOutOfBoundsException(r.d(i10, iD, "index: ", ", size: "));
        }
        return (E) this.f36249b[B(this.f36248a + i10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i10;
        int iB = B(d() + this.f36248a);
        int length = this.f36248a;
        if (length < iB) {
            while (length < iB) {
                if (l.c(obj, this.f36249b[length])) {
                    i10 = this.f36248a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iB) {
            return -1;
        }
        int length2 = this.f36249b.length;
        while (length < length2) {
            if (l.c(obj, this.f36249b[length])) {
                i10 = this.f36248a;
            } else {
                length++;
            }
        }
        for (int i11 = 0; i11 < iB; i11++) {
            if (l.c(obj, this.f36249b[i11])) {
                length = i11 + this.f36249b.length;
                i10 = this.f36248a;
            }
        }
        return -1;
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return d() == 0;
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.f36249b[B(o.s(this) + this.f36248a)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i10;
        int iB = B(this.f36250c + this.f36248a);
        int i11 = this.f36248a;
        if (i11 < iB) {
            length = iB - 1;
            if (i11 <= length) {
                while (!l.c(obj, this.f36249b[length])) {
                    if (length != i11) {
                        length--;
                    }
                }
                i10 = this.f36248a;
                return length - i10;
            }
            return -1;
        }
        if (i11 > iB) {
            for (int i12 = iB - 1; -1 < i12; i12--) {
                if (l.c(obj, this.f36249b[i12])) {
                    length = i12 + this.f36249b.length;
                    i10 = this.f36248a;
                    return length - i10;
                }
            }
            Object[] objArr = this.f36249b;
            l.g(objArr, "<this>");
            length = objArr.length - 1;
            int i13 = this.f36248a;
            if (i13 <= length) {
                while (!l.c(obj, this.f36249b[length])) {
                    if (length != i13) {
                        length--;
                    }
                }
                i10 = this.f36248a;
                return length - i10;
            }
        }
        return -1;
    }

    public final E q() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f36249b[this.f36248a];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> elements) {
        int iB;
        l.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f36249b.length != 0) {
            int iB2 = B(this.f36250c + this.f36248a);
            int i10 = this.f36248a;
            if (i10 < iB2) {
                iB = i10;
                while (i10 < iB2) {
                    Object obj = this.f36249b[i10];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f36249b[iB] = obj;
                        iB++;
                    }
                    i10++;
                }
                C5335f0.v(this.f36249b, null, iB, iB2);
            } else {
                int length = this.f36249b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f36249b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f36249b[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iB = B(i11);
                for (int i12 = 0; i12 < iB2; i12++) {
                    Object[] objArr2 = this.f36249b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f36249b[iB] = obj3;
                        iB = s(iB);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                D();
                this.f36250c = y(iB - this.f36248a);
            }
        }
        return z10;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        D();
        Object[] objArr = this.f36249b;
        int i10 = this.f36248a;
        E e10 = (E) objArr[i10];
        objArr[i10] = null;
        this.f36248a = s(i10);
        this.f36250c = d() - 1;
        return e10;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        D();
        int iB = B(o.s(this) + this.f36248a);
        Object[] objArr = this.f36249b;
        E e10 = (E) objArr[iB];
        objArr[iB] = null;
        this.f36250c = d() - 1;
        return e10;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        AbstractC3139c.a.b(i10, i11, this.f36250c);
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == this.f36250c) {
            clear();
            return;
        }
        if (i12 == 1) {
            e(i10);
            return;
        }
        D();
        if (i10 < this.f36250c - i11) {
            int iB = B((i10 - 1) + this.f36248a);
            int iB2 = B((i11 - 1) + this.f36248a);
            while (i10 > 0) {
                int i13 = iB + 1;
                int iMin = Math.min(i10, Math.min(i13, iB2 + 1));
                Object[] objArr = this.f36249b;
                int i14 = iB2 - iMin;
                int i15 = iB - iMin;
                C5335f0.g(i14 + 1, i15 + 1, i13, objArr, objArr);
                iB = y(i15);
                iB2 = y(i14);
                i10 -= iMin;
            }
            int iB3 = B(this.f36248a + i12);
            A(this.f36248a, iB3);
            this.f36248a = iB3;
        } else {
            int iB4 = B(this.f36248a + i11);
            int iB5 = B(this.f36248a + i10);
            int i16 = this.f36250c;
            while (true) {
                i16 -= i11;
                if (i16 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f36249b;
                i11 = Math.min(i16, Math.min(objArr2.length - iB4, objArr2.length - iB5));
                Object[] objArr3 = this.f36249b;
                int i17 = iB4 + i11;
                C5335f0.g(iB5, iB4, i17, objArr3, objArr3);
                iB4 = B(i17);
                iB5 = B(iB5 + i11);
            }
            int iB6 = B(this.f36250c + this.f36248a);
            A(y(iB6 - i12), iB6);
        }
        this.f36250c -= i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<?> elements) {
        int iB;
        l.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f36249b.length != 0) {
            int iB2 = B(this.f36250c + this.f36248a);
            int i10 = this.f36248a;
            if (i10 < iB2) {
                iB = i10;
                while (i10 < iB2) {
                    Object obj = this.f36249b[i10];
                    if (elements.contains(obj)) {
                        this.f36249b[iB] = obj;
                        iB++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                C5335f0.v(this.f36249b, null, iB, iB2);
            } else {
                int length = this.f36249b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f36249b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.f36249b[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iB = B(i11);
                for (int i12 = 0; i12 < iB2; i12++) {
                    Object[] objArr2 = this.f36249b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.f36249b[iB] = obj3;
                        iB = s(iB);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                D();
                this.f36250c = y(iB - this.f36248a);
            }
        }
        return z10;
    }

    public final int s(int i10) {
        Object[] objArr = this.f36249b;
        l.g(objArr, "<this>");
        if (i10 == objArr.length - 1) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        int iD = d();
        if (i10 < 0 || i10 >= iD) {
            throw new IndexOutOfBoundsException(r.d(i10, iD, "index: ", ", size: "));
        }
        int iB = B(this.f36248a + i10);
        Object[] objArr = this.f36249b;
        E e11 = (E) objArr[iB];
        objArr[iB] = e10;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }

    public final E u() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f36249b[B(o.s(this) + this.f36248a)];
    }

    public final int y(int i10) {
        return i10 < 0 ? i10 + this.f36249b.length : i10;
    }

    public C3148l(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = f36247d;
        } else if (i10 > 0) {
            objArr = new Object[i10];
        } else {
            throw new IllegalArgumentException(c.a(i10, "Illegal Capacity: "));
        }
        this.f36249b = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] array) {
        l.g(array, "array");
        int length = array.length;
        int i10 = this.f36250c;
        if (length < i10) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), i10);
            l.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (T[]) ((Object[]) objNewInstance);
        }
        int iB = B(this.f36250c + this.f36248a);
        int i11 = this.f36248a;
        if (i11 < iB) {
            C5335f0.l(i11, iB, 2, this.f36249b, array);
        } else if (!isEmpty()) {
            Object[] objArr = this.f36249b;
            C5335f0.g(0, this.f36248a, objArr.length, objArr, array);
            Object[] objArr2 = this.f36249b;
            C5335f0.g(objArr2.length - this.f36248a, 0, iB, objArr2, array);
        }
        int i12 = this.f36250c;
        if (i12 < array.length) {
            array[i12] = null;
        }
        return array;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        addLast(e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> elements) {
        l.g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        D();
        g(elements.size() + d());
        f(B(d() + this.f36248a), elements);
        return true;
    }
}
