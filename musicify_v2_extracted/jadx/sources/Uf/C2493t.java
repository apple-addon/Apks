package Uf;

import J3.C1358q;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import p242la.C5335f0;

/* JADX INFO: renamed from: Uf.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2493t<E> extends AbstractSet<E> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object f22881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f22882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Object[] f22883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient int f22884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f22885e;

    /* JADX INFO: renamed from: Uf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22888c;

        public a() {
            this.f22886a = C2493t.this.f22884d;
            this.f22887b = C2493t.this.isEmpty() ? -1 : 0;
            this.f22888c = -1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f22887b >= 0;
        }

        @Override // java.util.Iterator
        public final E next() {
            C2493t c2493t = C2493t.this;
            if (c2493t.f22884d != this.f22886a) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f22887b;
            this.f22888c = i10;
            E e10 = (E) c2493t.n()[i10];
            int i11 = this.f22887b + 1;
            if (i11 >= c2493t.f22885e) {
                i11 = -1;
            }
            this.f22887b = i11;
            return e10;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C2493t c2493t = C2493t.this;
            if (c2493t.f22884d != this.f22886a) {
                throw new ConcurrentModificationException();
            }
            F3.m.x("no calls to next() since the last call to remove()", this.f22888c >= 0);
            this.f22886a += 32;
            c2493t.remove(c2493t.n()[this.f22888c]);
            this.f22887b--;
            this.f22888c = -1;
        }
    }

    public static <E> C2493t<E> d(int i10) {
        C2493t<E> c2493t = new C2493t<>();
        c2493t.f(i10);
        return c2493t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(C1358q.b(25, i10, "Invalid size: "));
        }
        f(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            add(objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E e10) {
        int iMin;
        char c10 = 31;
        if (g()) {
            F3.m.x("Arrays already allocated", g());
            int i10 = this.f22884d;
            int iMax = Math.max(i10 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > ((int) (1.0d * ((double) iHighestOneBit))) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
                iHighestOneBit = com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f22881a = F3.m.B(iMax2);
            this.f22884d = F3.m.E(this.f22884d, 32 - Integer.numberOfLeadingZeros(iMax2 - 1), 31);
            this.f22882b = new int[i10];
            this.f22883c = new Object[i10];
        }
        Set<E> setE = e();
        if (setE != null) {
            return setE.add(e10);
        }
        int[] iArrQ = q();
        Object[] objArrN = n();
        int i11 = this.f22885e;
        int i12 = i11 + 1;
        int iO = Bd.c.o(e10);
        int iR = (1 << (this.f22884d & 31)) - 1;
        int i13 = iO & iR;
        Object obj = this.f22881a;
        Objects.requireNonNull(obj);
        int iJ = F3.m.J(i13, obj);
        if (iJ != 0) {
            int i14 = ~iR;
            int i15 = iO & i14;
            int i16 = 0;
            while (true) {
                int i17 = iJ - 1;
                int i18 = iArrQ[i17];
                char c11 = c10;
                if ((i18 & i14) == i15 && C5335f0.r(e10, objArrN[i17])) {
                    return false;
                }
                int i19 = i18 & iR;
                i16++;
                if (i19 == 0) {
                    if (i16 < 9) {
                        if (i12 <= iR) {
                            iArrQ[i17] = F3.m.E(i18, i12, iR);
                            break;
                        }
                        iR = r(iR, F3.m.F(iR), iO, i11);
                        break;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet(1 << (this.f22884d & 31), 1.0f);
                    int i20 = isEmpty() ? -1 : 0;
                    while (i20 >= 0) {
                        linkedHashSet.add(n()[i20]);
                        i20++;
                        if (i20 >= this.f22885e) {
                            i20 = -1;
                        }
                    }
                    this.f22881a = linkedHashSet;
                    this.f22882b = null;
                    this.f22883c = null;
                    this.f22884d += 32;
                    return linkedHashSet.add(e10);
                }
                iJ = i19;
                c10 = c11;
            }
        } else if (i12 > iR) {
            iR = r(iR, F3.m.F(iR), iO, i11);
        } else {
            Object obj2 = this.f22881a;
            Objects.requireNonNull(obj2);
            F3.m.K(i13, i12, obj2);
        }
        int length = q().length;
        if (i12 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f22882b = Arrays.copyOf(q(), iMin);
            this.f22883c = Arrays.copyOf(n(), iMin);
        }
        q()[i11] = F3.m.E(iO, 0, iR);
        n()[i11] = e10;
        this.f22885e = i12;
        this.f22884d += 32;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (g()) {
            return;
        }
        this.f22884d += 32;
        Set<E> setE = e();
        if (setE != null) {
            this.f22884d = Yf.b.j1(size(), 3);
            setE.clear();
            this.f22881a = null;
            this.f22885e = 0;
            return;
        }
        Arrays.fill(n(), 0, this.f22885e, (Object) null);
        Object obj = this.f22881a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(q(), 0, this.f22885e, 0);
        this.f22885e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (g()) {
            return false;
        }
        Set<E> setE = e();
        if (setE != null) {
            return setE.contains(obj);
        }
        int iO = Bd.c.o(obj);
        int i10 = (1 << (this.f22884d & 31)) - 1;
        Object obj2 = this.f22881a;
        Objects.requireNonNull(obj2);
        int iJ = F3.m.J(iO & i10, obj2);
        if (iJ == 0) {
            return false;
        }
        int i11 = ~i10;
        int i12 = iO & i11;
        do {
            int i13 = iJ - 1;
            int i14 = q()[i13];
            if ((i14 & i11) == i12 && C5335f0.r(obj, n()[i13])) {
                return true;
            }
            iJ = i14 & i10;
        } while (iJ != 0);
        return false;
    }

    public final Set<E> e() {
        Object obj = this.f22881a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public final void f(int i10) {
        F3.m.m("Expected size must be >= 0", i10 >= 0);
        this.f22884d = Yf.b.j1(i10, 1);
    }

    public final boolean g() {
        return this.f22881a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        Set<E> setE = e();
        return setE != null ? setE.iterator() : new a();
    }

    public final Object[] n() {
        Object[] objArr = this.f22883c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] q() {
        int[] iArr = this.f22882b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final int r(int i10, int i11, int i12, int i13) {
        Object objB = F3.m.B(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            F3.m.K(i12 & i14, i13 + 1, objB);
        }
        Object obj = this.f22881a;
        Objects.requireNonNull(obj);
        int[] iArrQ = q();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iJ = F3.m.J(i15, obj);
            while (iJ != 0) {
                int i16 = iJ - 1;
                int i17 = iArrQ[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iJ2 = F3.m.J(i19, objB);
                F3.m.K(i19, iJ, objB);
                iArrQ[i16] = F3.m.E(i18, iJ2, i14);
                iJ = i17 & i10;
            }
        }
        this.f22881a = objB;
        this.f22884d = F3.m.E(this.f22884d, 32 - Integer.numberOfLeadingZeros(i14), 31);
        return i14;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i10;
        int i11;
        if (!g()) {
            Set<E> setE = e();
            if (setE != null) {
                return setE.remove(obj);
            }
            int i12 = (1 << (this.f22884d & 31)) - 1;
            Object obj2 = this.f22881a;
            Objects.requireNonNull(obj2);
            int iH = F3.m.H(obj, null, i12, obj2, q(), n(), null);
            if (iH != -1) {
                Object obj3 = this.f22881a;
                Objects.requireNonNull(obj3);
                int[] iArrQ = q();
                Object[] objArrN = n();
                int size = size();
                int i13 = size - 1;
                if (iH < i13) {
                    Object obj4 = objArrN[i13];
                    objArrN[iH] = obj4;
                    objArrN[i13] = null;
                    iArrQ[iH] = iArrQ[i13];
                    iArrQ[i13] = 0;
                    int iO = Bd.c.o(obj4) & i12;
                    int iJ = F3.m.J(iO, obj3);
                    if (iJ == size) {
                        F3.m.K(iO, iH + 1, obj3);
                    } else {
                        while (true) {
                            i10 = iJ - 1;
                            i11 = iArrQ[i10];
                            int i14 = i11 & i12;
                            if (i14 == size) {
                                break;
                            }
                            iJ = i14;
                        }
                        iArrQ[i10] = F3.m.E(i11, iH + 1, i12);
                    }
                } else {
                    objArrN[iH] = null;
                    iArrQ[iH] = 0;
                }
                this.f22885e--;
                this.f22884d += 32;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Set<E> setE = e();
        return setE != null ? setE.size() : this.f22885e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        if (g()) {
            return new Object[0];
        }
        Set<E> setE = e();
        return setE != null ? setE.toArray() : Arrays.copyOf(n(), this.f22885e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] tArr) {
        if (g()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setE = e();
        if (setE != null) {
            return (T[]) setE.toArray(tArr);
        }
        Object[] objArrN = n();
        int i10 = this.f22885e;
        F3.m.w(0, i10, objArrN.length);
        if (tArr.length < i10) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
        } else if (tArr.length > i10) {
            tArr[i10] = null;
        }
        System.arraycopy(objArrN, 0, tArr, 0, i10);
        return tArr;
    }
}
