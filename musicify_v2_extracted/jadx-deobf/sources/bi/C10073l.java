package bi;

import com.google.android.exoplayer2.util.Log;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p118F9.C1357c;
import p195J3.C2521r;

/* JADX INFO: renamed from: bi.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10073l<E> extends AbstractC10068g<E> {

    /* JADX INFO: renamed from: d */
    public static final Object[] f36808d = new Object[0];

    /* JADX INFO: renamed from: a */
    public int f36809a;

    /* JADX INFO: renamed from: b */
    public Object[] f36810b;

    /* JADX INFO: renamed from: c */
    public int f36811c;

    public C10073l() {
        this.f36810b = f36808d;
    }

    /* JADX INFO: renamed from: A */
    public final void m14342A(int i10, int i11) {
        if (i10 < i11) {
            C20236f0.m26740v(this.f36810b, null, i10, i11);
            return;
        }
        Object[] objArr = this.f36810b;
        Arrays.fill(objArr, i10, objArr.length, (Object) null);
        C20236f0.m26740v(this.f36810b, null, 0, i11);
    }

    /* JADX INFO: renamed from: B */
    public final int m14343B(int i10) {
        Object[] objArr = this.f36810b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    /* JADX INFO: renamed from: D */
    public final void m14344D() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int length;
        int i11 = this.f36811c;
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }
        if (i10 == i11) {
            addLast(e10);
            return;
        }
        if (i10 == 0) {
            addFirst(e10);
            return;
        }
        m14344D();
        m14346g(this.f36811c + 1);
        int iM14343B = m14343B(this.f36809a + i10);
        int i12 = this.f36811c;
        if (i10 < ((i12 + 1) >> 1)) {
            if (iM14343B == 0) {
                Object[] objArr = this.f36810b;
                C19981l.m26525g(objArr, "<this>");
                iM14343B = objArr.length;
            }
            int i13 = iM14343B - 1;
            int i14 = this.f36809a;
            if (i14 == 0) {
                Object[] objArr2 = this.f36810b;
                C19981l.m26525g(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i14 - 1;
            }
            int i15 = this.f36809a;
            if (i13 >= i15) {
                Object[] objArr3 = this.f36810b;
                objArr3[length] = objArr3[i15];
                C20236f0.m26725g(i15, i15 + 1, i13 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f36810b;
                C20236f0.m26725g(i15 - 1, i15, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f36810b;
                objArr5[objArr5.length - 1] = objArr5[0];
                C20236f0.m26725g(0, 1, i13 + 1, objArr5, objArr5);
            }
            this.f36810b[i13] = e10;
            this.f36809a = length;
        } else {
            int iM14343B2 = m14343B(i12 + this.f36809a);
            if (iM14343B < iM14343B2) {
                Object[] objArr6 = this.f36810b;
                C20236f0.m26725g(iM14343B + 1, iM14343B, iM14343B2, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f36810b;
                C20236f0.m26725g(1, 0, iM14343B2, objArr7, objArr7);
                Object[] objArr8 = this.f36810b;
                objArr8[0] = objArr8[objArr8.length - 1];
                C20236f0.m26725g(iM14343B + 1, iM14343B, objArr8.length - 1, objArr8, objArr8);
            }
            this.f36810b[iM14343B] = e10;
        }
        this.f36811c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends E> elements) {
        C19981l.m26525g(elements, "elements");
        int i11 = this.f36811c;
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == this.f36811c) {
            return addAll(elements);
        }
        m14344D();
        m14346g(elements.size() + this.f36811c);
        int iM14343B = m14343B(this.f36811c + this.f36809a);
        int iM14343B2 = m14343B(this.f36809a + i10);
        int size = elements.size();
        if (i10 >= ((this.f36811c + 1) >> 1)) {
            int i12 = iM14343B2 + size;
            if (iM14343B2 < iM14343B) {
                int i13 = size + iM14343B;
                Object[] objArr = this.f36810b;
                if (i13 <= objArr.length) {
                    C20236f0.m26725g(i12, iM14343B2, iM14343B, objArr, objArr);
                } else if (i12 >= objArr.length) {
                    C20236f0.m26725g(i12 - objArr.length, iM14343B2, iM14343B, objArr, objArr);
                } else {
                    int length = iM14343B - (i13 - objArr.length);
                    C20236f0.m26725g(0, length, iM14343B, objArr, objArr);
                    Object[] objArr2 = this.f36810b;
                    C20236f0.m26725g(i12, iM14343B2, length, objArr2, objArr2);
                }
            } else {
                Object[] objArr3 = this.f36810b;
                C20236f0.m26725g(size, 0, iM14343B, objArr3, objArr3);
                Object[] objArr4 = this.f36810b;
                if (i12 >= objArr4.length) {
                    C20236f0.m26725g(i12 - objArr4.length, iM14343B2, objArr4.length, objArr4, objArr4);
                } else {
                    C20236f0.m26725g(0, objArr4.length - size, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f36810b;
                    C20236f0.m26725g(i12, iM14343B2, objArr5.length - size, objArr5, objArr5);
                }
            }
            m14345f(iM14343B2, elements);
            return true;
        }
        int i14 = this.f36809a;
        int length2 = i14 - size;
        if (iM14343B2 < i14) {
            Object[] objArr6 = this.f36810b;
            C20236f0.m26725g(length2, i14, objArr6.length, objArr6, objArr6);
            if (size >= iM14343B2) {
                Object[] objArr7 = this.f36810b;
                C20236f0.m26725g(objArr7.length - size, 0, iM14343B2, objArr7, objArr7);
            } else {
                Object[] objArr8 = this.f36810b;
                C20236f0.m26725g(objArr8.length - size, 0, size, objArr8, objArr8);
                Object[] objArr9 = this.f36810b;
                C20236f0.m26725g(0, size, iM14343B2, objArr9, objArr9);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.f36810b;
            C20236f0.m26725g(length2, i14, iM14343B2, objArr10, objArr10);
        } else {
            Object[] objArr11 = this.f36810b;
            length2 += objArr11.length;
            int i15 = iM14343B2 - i14;
            int length3 = objArr11.length - length2;
            if (length3 >= i15) {
                C20236f0.m26725g(length2, i14, iM14343B2, objArr11, objArr11);
            } else {
                C20236f0.m26725g(length2, i14, i14 + length3, objArr11, objArr11);
                Object[] objArr12 = this.f36810b;
                C20236f0.m26725g(0, this.f36809a + length3, iM14343B2, objArr12, objArr12);
            }
        }
        this.f36809a = length2;
        m14345f(m14350y(iM14343B2 - size), elements);
        return true;
    }

    public final void addFirst(E e10) {
        m14344D();
        m14346g(this.f36811c + 1);
        int length = this.f36809a;
        if (length == 0) {
            Object[] objArr = this.f36810b;
            C19981l.m26525g(objArr, "<this>");
            length = objArr.length;
        }
        int i10 = length - 1;
        this.f36809a = i10;
        this.f36810b[i10] = e10;
        this.f36811c++;
    }

    public final void addLast(E e10) {
        m14344D();
        m14346g(mo1339d() + 1);
        this.f36810b[m14343B(mo1339d() + this.f36809a)] = e10;
        this.f36811c = mo1339d() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m14344D();
            m14342A(this.f36809a, m14343B(mo1339d() + this.f36809a));
        }
        this.f36809a = 0;
        this.f36811c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // bi.AbstractC10068g
    /* JADX INFO: renamed from: d */
    public final int mo1339d() {
        return this.f36811c;
    }

    @Override // bi.AbstractC10068g
    /* JADX INFO: renamed from: e */
    public final E mo1340e(int i10) {
        int i11 = this.f36811c;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }
        if (i10 == C10076o.m14389s(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        m14344D();
        int iM14343B = m14343B(this.f36809a + i10);
        Object[] objArr = this.f36810b;
        E e10 = (E) objArr[iM14343B];
        if (i10 < (this.f36811c >> 1)) {
            int i12 = this.f36809a;
            if (iM14343B >= i12) {
                C20236f0.m26725g(i12 + 1, i12, iM14343B, objArr, objArr);
            } else {
                C20236f0.m26725g(1, 0, iM14343B, objArr, objArr);
                Object[] objArr2 = this.f36810b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i13 = this.f36809a;
                C20236f0.m26725g(i13 + 1, i13, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f36810b;
            int i14 = this.f36809a;
            objArr3[i14] = null;
            this.f36809a = m14348s(i14);
        } else {
            int iM14343B2 = m14343B(C10076o.m14389s(this) + this.f36809a);
            if (iM14343B <= iM14343B2) {
                Object[] objArr4 = this.f36810b;
                C20236f0.m26725g(iM14343B, iM14343B + 1, iM14343B2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f36810b;
                C20236f0.m26725g(iM14343B, iM14343B + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f36810b;
                objArr6[objArr6.length - 1] = objArr6[0];
                C20236f0.m26725g(0, 1, iM14343B2 + 1, objArr6, objArr6);
            }
            this.f36810b[iM14343B2] = null;
        }
        this.f36811c--;
        return e10;
    }

    /* JADX INFO: renamed from: f */
    public final void m14345f(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f36810b.length;
        while (i10 < length && it.hasNext()) {
            this.f36810b[i10] = it.next();
            i10++;
        }
        int i11 = this.f36809a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f36810b[i12] = it.next();
        }
        this.f36811c = collection.size() + this.f36811c;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.f36810b[this.f36809a];
    }

    /* JADX INFO: renamed from: g */
    public final void m14346g(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f36810b;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f36808d) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.f36810b = new Object[i10];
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
        C20236f0.m26725g(0, this.f36809a, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f36810b;
        int length2 = objArr3.length;
        int i12 = this.f36809a;
        C20236f0.m26725g(length2 - i12, 0, i12, objArr3, objArr2);
        this.f36809a = 0;
        this.f36810b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        int iMo1339d = mo1339d();
        if (i10 < 0 || i10 >= iMo1339d) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, iMo1339d, "index: ", ", size: "));
        }
        return (E) this.f36810b[m14343B(this.f36809a + i10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i10;
        int iM14343B = m14343B(mo1339d() + this.f36809a);
        int length = this.f36809a;
        if (length < iM14343B) {
            while (length < iM14343B) {
                if (C19981l.m26521c(obj, this.f36810b[length])) {
                    i10 = this.f36809a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM14343B) {
            return -1;
        }
        int length2 = this.f36810b.length;
        while (length < length2) {
            if (C19981l.m26521c(obj, this.f36810b[length])) {
                i10 = this.f36809a;
            } else {
                length++;
            }
        }
        for (int i11 = 0; i11 < iM14343B; i11++) {
            if (C19981l.m26521c(obj, this.f36810b[i11])) {
                length = i11 + this.f36810b.length;
                i10 = this.f36809a;
            }
        }
        return -1;
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo1339d() == 0;
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.f36810b[m14343B(C10076o.m14389s(this) + this.f36809a)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i10;
        int iM14343B = m14343B(this.f36811c + this.f36809a);
        int i11 = this.f36809a;
        if (i11 < iM14343B) {
            length = iM14343B - 1;
            if (i11 <= length) {
                while (!C19981l.m26521c(obj, this.f36810b[length])) {
                    if (length != i11) {
                        length--;
                    }
                }
                i10 = this.f36809a;
                return length - i10;
            }
            return -1;
        }
        if (i11 > iM14343B) {
            for (int i12 = iM14343B - 1; -1 < i12; i12--) {
                if (C19981l.m26521c(obj, this.f36810b[i12])) {
                    length = i12 + this.f36810b.length;
                    i10 = this.f36809a;
                    return length - i10;
                }
            }
            Object[] objArr = this.f36810b;
            C19981l.m26525g(objArr, "<this>");
            length = objArr.length - 1;
            int i13 = this.f36809a;
            if (i13 <= length) {
                while (!C19981l.m26521c(obj, this.f36810b[length])) {
                    if (length != i13) {
                        length--;
                    }
                }
                i10 = this.f36809a;
                return length - i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public final E m14347q() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f36810b[this.f36809a];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        mo1340e(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> elements) {
        int iM14343B;
        C19981l.m26525g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f36810b.length != 0) {
            int iM14343B2 = m14343B(this.f36811c + this.f36809a);
            int i10 = this.f36809a;
            if (i10 < iM14343B2) {
                iM14343B = i10;
                while (i10 < iM14343B2) {
                    Object obj = this.f36810b[i10];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f36810b[iM14343B] = obj;
                        iM14343B++;
                    }
                    i10++;
                }
                C20236f0.m26740v(this.f36810b, null, iM14343B, iM14343B2);
            } else {
                int length = this.f36810b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f36810b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f36810b[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iM14343B = m14343B(i11);
                for (int i12 = 0; i12 < iM14343B2; i12++) {
                    Object[] objArr2 = this.f36810b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f36810b[iM14343B] = obj3;
                        iM14343B = m14348s(iM14343B);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                m14344D();
                this.f36811c = m14350y(iM14343B - this.f36809a);
            }
        }
        return z10;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m14344D();
        Object[] objArr = this.f36810b;
        int i10 = this.f36809a;
        E e10 = (E) objArr[i10];
        objArr[i10] = null;
        this.f36809a = m14348s(i10);
        this.f36811c = mo1339d() - 1;
        return e10;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m14344D();
        int iM14343B = m14343B(C10076o.m14389s(this) + this.f36809a);
        Object[] objArr = this.f36810b;
        E e10 = (E) objArr[iM14343B];
        objArr[iM14343B] = null;
        this.f36811c = mo1339d() - 1;
        return e10;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        AbstractC10064c.a.m14341b(i10, i11, this.f36811c);
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == this.f36811c) {
            clear();
            return;
        }
        if (i12 == 1) {
            mo1340e(i10);
            return;
        }
        m14344D();
        if (i10 < this.f36811c - i11) {
            int iM14343B = m14343B((i10 - 1) + this.f36809a);
            int iM14343B2 = m14343B((i11 - 1) + this.f36809a);
            while (i10 > 0) {
                int i13 = iM14343B + 1;
                int iMin = Math.min(i10, Math.min(i13, iM14343B2 + 1));
                Object[] objArr = this.f36810b;
                int i14 = iM14343B2 - iMin;
                int i15 = iM14343B - iMin;
                C20236f0.m26725g(i14 + 1, i15 + 1, i13, objArr, objArr);
                iM14343B = m14350y(i15);
                iM14343B2 = m14350y(i14);
                i10 -= iMin;
            }
            int iM14343B3 = m14343B(this.f36809a + i12);
            m14342A(this.f36809a, iM14343B3);
            this.f36809a = iM14343B3;
        } else {
            int iM14343B4 = m14343B(this.f36809a + i11);
            int iM14343B5 = m14343B(this.f36809a + i10);
            int i16 = this.f36811c;
            while (true) {
                i16 -= i11;
                if (i16 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f36810b;
                i11 = Math.min(i16, Math.min(objArr2.length - iM14343B4, objArr2.length - iM14343B5));
                Object[] objArr3 = this.f36810b;
                int i17 = iM14343B4 + i11;
                C20236f0.m26725g(iM14343B5, iM14343B4, i17, objArr3, objArr3);
                iM14343B4 = m14343B(i17);
                iM14343B5 = m14343B(iM14343B5 + i11);
            }
            int iM14343B6 = m14343B(this.f36811c + this.f36809a);
            m14342A(m14350y(iM14343B6 - i12), iM14343B6);
        }
        this.f36811c -= i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<?> elements) {
        int iM14343B;
        C19981l.m26525g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f36810b.length != 0) {
            int iM14343B2 = m14343B(this.f36811c + this.f36809a);
            int i10 = this.f36809a;
            if (i10 < iM14343B2) {
                iM14343B = i10;
                while (i10 < iM14343B2) {
                    Object obj = this.f36810b[i10];
                    if (elements.contains(obj)) {
                        this.f36810b[iM14343B] = obj;
                        iM14343B++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                C20236f0.m26740v(this.f36810b, null, iM14343B, iM14343B2);
            } else {
                int length = this.f36810b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f36810b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.f36810b[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iM14343B = m14343B(i11);
                for (int i12 = 0; i12 < iM14343B2; i12++) {
                    Object[] objArr2 = this.f36810b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.f36810b[iM14343B] = obj3;
                        iM14343B = m14348s(iM14343B);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                m14344D();
                this.f36811c = m14350y(iM14343B - this.f36809a);
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: s */
    public final int m14348s(int i10) {
        Object[] objArr = this.f36810b;
        C19981l.m26525g(objArr, "<this>");
        if (i10 == objArr.length - 1) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        int iMo1339d = mo1339d();
        if (i10 < 0 || i10 >= iMo1339d) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, iMo1339d, "index: ", ", size: "));
        }
        int iM14343B = m14343B(this.f36809a + i10);
        Object[] objArr = this.f36810b;
        E e11 = (E) objArr[iM14343B];
        objArr[iM14343B] = e10;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo1339d()]);
    }

    /* JADX INFO: renamed from: u */
    public final E m14349u() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f36810b[m14343B(C10076o.m14389s(this) + this.f36809a)];
    }

    /* JADX INFO: renamed from: y */
    public final int m14350y(int i10) {
        return i10 < 0 ? i10 + this.f36810b.length : i10;
    }

    public C10073l(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = f36808d;
        } else if (i10 > 0) {
            objArr = new Object[i10];
        } else {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "Illegal Capacity: "));
        }
        this.f36810b = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        int length = array.length;
        int i10 = this.f36811c;
        if (length < i10) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), i10);
            C19981l.m26523e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (T[]) ((Object[]) objNewInstance);
        }
        int iM14343B = m14343B(this.f36811c + this.f36809a);
        int i11 = this.f36809a;
        if (i11 < iM14343B) {
            C20236f0.m26730l(i11, iM14343B, 2, this.f36810b, array);
        } else if (!isEmpty()) {
            Object[] objArr = this.f36810b;
            C20236f0.m26725g(0, this.f36809a, objArr.length, objArr, array);
            Object[] objArr2 = this.f36810b;
            C20236f0.m26725g(objArr2.length - this.f36809a, 0, iM14343B, objArr2, array);
        }
        int i12 = this.f36811c;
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
        C19981l.m26525g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m14344D();
        m14346g(elements.size() + mo1339d());
        m14345f(m14343B(mo1339d() + this.f36809a), elements);
        return true;
    }
}
