package p434Uf;

import com.google.android.exoplayer2.C16311C;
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
import la.C20236f0;
import p035Bd.C0354c;
import p112F3.C1255m;
import p195J3.C2519q;
import p512Yf.C7992b;

/* JADX INFO: renamed from: Uf.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6824t<E> extends AbstractSet<E> implements Serializable {

    /* JADX INFO: renamed from: a */
    public transient Object f23173a;

    /* JADX INFO: renamed from: b */
    public transient int[] f23174b;

    /* JADX INFO: renamed from: c */
    public transient Object[] f23175c;

    /* JADX INFO: renamed from: d */
    public transient int f23176d;

    /* JADX INFO: renamed from: e */
    public transient int f23177e;

    /* JADX INFO: renamed from: Uf.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<E> {

        /* JADX INFO: renamed from: a */
        public int f23178a;

        /* JADX INFO: renamed from: b */
        public int f23179b;

        /* JADX INFO: renamed from: c */
        public int f23180c;

        public a() {
            this.f23178a = C6824t.this.f23176d;
            this.f23179b = C6824t.this.isEmpty() ? -1 : 0;
            this.f23180c = -1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f23179b >= 0;
        }

        @Override // java.util.Iterator
        public final E next() {
            C6824t c6824t = C6824t.this;
            if (c6824t.f23176d != this.f23178a) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f23179b;
            this.f23180c = i10;
            E e10 = (E) c6824t.m9223n()[i10];
            int i11 = this.f23179b + 1;
            if (i11 >= c6824t.f23177e) {
                i11 = -1;
            }
            this.f23179b = i11;
            return e10;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C6824t c6824t = C6824t.this;
            if (c6824t.f23176d != this.f23178a) {
                throw new ConcurrentModificationException();
            }
            C1255m.m2210x("no calls to next() since the last call to remove()", this.f23180c >= 0);
            this.f23178a += 32;
            c6824t.remove(c6824t.m9223n()[this.f23180c]);
            this.f23179b--;
            this.f23180c = -1;
        }
    }

    /* JADX INFO: renamed from: d */
    public static <E> C6824t<E> m9219d(int i10) {
        C6824t<E> c6824t = new C6824t<>();
        c6824t.m9221f(i10);
        return c6824t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(C2519q.m4020b(25, i10, "Invalid size: "));
        }
        m9221f(i10);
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
        if (m9222g()) {
            C1255m.m2210x("Arrays already allocated", m9222g());
            int i10 = this.f23176d;
            int iMax = Math.max(i10 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > ((int) (1.0d * ((double) iHighestOneBit))) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
                iHighestOneBit = C16311C.BUFFER_FLAG_ENCRYPTED;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f23173a = C1255m.m2177B(iMax2);
            this.f23176d = C1255m.m2180E(this.f23176d, 32 - Integer.numberOfLeadingZeros(iMax2 - 1), 31);
            this.f23174b = new int[i10];
            this.f23175c = new Object[i10];
        }
        Set<E> setM9220e = m9220e();
        if (setM9220e != null) {
            return setM9220e.add(e10);
        }
        int[] iArrM9224q = m9224q();
        Object[] objArrM9223n = m9223n();
        int i11 = this.f23177e;
        int i12 = i11 + 1;
        int iM571o = C0354c.m571o(e10);
        int iM9225r = (1 << (this.f23176d & 31)) - 1;
        int i13 = iM571o & iM9225r;
        Object obj = this.f23173a;
        Objects.requireNonNull(obj);
        int iM2185J = C1255m.m2185J(i13, obj);
        if (iM2185J != 0) {
            int i14 = ~iM9225r;
            int i15 = iM571o & i14;
            int i16 = 0;
            while (true) {
                int i17 = iM2185J - 1;
                int i18 = iArrM9224q[i17];
                char c11 = c10;
                if ((i18 & i14) == i15 && C20236f0.m26736r(e10, objArrM9223n[i17])) {
                    return false;
                }
                int i19 = i18 & iM9225r;
                i16++;
                if (i19 == 0) {
                    if (i16 < 9) {
                        if (i12 <= iM9225r) {
                            iArrM9224q[i17] = C1255m.m2180E(i18, i12, iM9225r);
                            break;
                        }
                        iM9225r = m9225r(iM9225r, C1255m.m2181F(iM9225r), iM571o, i11);
                        break;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet(1 << (this.f23176d & 31), 1.0f);
                    int i20 = isEmpty() ? -1 : 0;
                    while (i20 >= 0) {
                        linkedHashSet.add(m9223n()[i20]);
                        i20++;
                        if (i20 >= this.f23177e) {
                            i20 = -1;
                        }
                    }
                    this.f23173a = linkedHashSet;
                    this.f23174b = null;
                    this.f23175c = null;
                    this.f23176d += 32;
                    return linkedHashSet.add(e10);
                }
                iM2185J = i19;
                c10 = c11;
            }
        } else if (i12 > iM9225r) {
            iM9225r = m9225r(iM9225r, C1255m.m2181F(iM9225r), iM571o, i11);
        } else {
            Object obj2 = this.f23173a;
            Objects.requireNonNull(obj2);
            C1255m.m2186K(i13, i12, obj2);
        }
        int length = m9224q().length;
        if (i12 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f23174b = Arrays.copyOf(m9224q(), iMin);
            this.f23175c = Arrays.copyOf(m9223n(), iMin);
        }
        m9224q()[i11] = C1255m.m2180E(iM571o, 0, iM9225r);
        m9223n()[i11] = e10;
        this.f23177e = i12;
        this.f23176d += 32;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (m9222g()) {
            return;
        }
        this.f23176d += 32;
        Set<E> setM9220e = m9220e();
        if (setM9220e != null) {
            this.f23176d = C7992b.m10450j1(size(), 3);
            setM9220e.clear();
            this.f23173a = null;
            this.f23177e = 0;
            return;
        }
        Arrays.fill(m9223n(), 0, this.f23177e, (Object) null);
        Object obj = this.f23173a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(m9224q(), 0, this.f23177e, 0);
        this.f23177e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (m9222g()) {
            return false;
        }
        Set<E> setM9220e = m9220e();
        if (setM9220e != null) {
            return setM9220e.contains(obj);
        }
        int iM571o = C0354c.m571o(obj);
        int i10 = (1 << (this.f23176d & 31)) - 1;
        Object obj2 = this.f23173a;
        Objects.requireNonNull(obj2);
        int iM2185J = C1255m.m2185J(iM571o & i10, obj2);
        if (iM2185J == 0) {
            return false;
        }
        int i11 = ~i10;
        int i12 = iM571o & i11;
        do {
            int i13 = iM2185J - 1;
            int i14 = m9224q()[i13];
            if ((i14 & i11) == i12 && C20236f0.m26736r(obj, m9223n()[i13])) {
                return true;
            }
            iM2185J = i14 & i10;
        } while (iM2185J != 0);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final Set<E> m9220e() {
        Object obj = this.f23173a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m9221f(int i10) {
        C1255m.m2199m("Expected size must be >= 0", i10 >= 0);
        this.f23176d = C7992b.m10450j1(i10, 1);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m9222g() {
        return this.f23173a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        Set<E> setM9220e = m9220e();
        return setM9220e != null ? setM9220e.iterator() : new a();
    }

    /* JADX INFO: renamed from: n */
    public final Object[] m9223n() {
        Object[] objArr = this.f23175c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: q */
    public final int[] m9224q() {
        int[] iArr = this.f23174b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: r */
    public final int m9225r(int i10, int i11, int i12, int i13) {
        Object objM2177B = C1255m.m2177B(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            C1255m.m2186K(i12 & i14, i13 + 1, objM2177B);
        }
        Object obj = this.f23173a;
        Objects.requireNonNull(obj);
        int[] iArrM9224q = m9224q();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iM2185J = C1255m.m2185J(i15, obj);
            while (iM2185J != 0) {
                int i16 = iM2185J - 1;
                int i17 = iArrM9224q[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iM2185J2 = C1255m.m2185J(i19, objM2177B);
                C1255m.m2186K(i19, iM2185J, objM2177B);
                iArrM9224q[i16] = C1255m.m2180E(i18, iM2185J2, i14);
                iM2185J = i17 & i10;
            }
        }
        this.f23173a = objM2177B;
        this.f23176d = C1255m.m2180E(this.f23176d, 32 - Integer.numberOfLeadingZeros(i14), 31);
        return i14;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i10;
        int i11;
        if (!m9222g()) {
            Set<E> setM9220e = m9220e();
            if (setM9220e != null) {
                return setM9220e.remove(obj);
            }
            int i12 = (1 << (this.f23176d & 31)) - 1;
            Object obj2 = this.f23173a;
            Objects.requireNonNull(obj2);
            int iM2183H = C1255m.m2183H(obj, null, i12, obj2, m9224q(), m9223n(), null);
            if (iM2183H != -1) {
                Object obj3 = this.f23173a;
                Objects.requireNonNull(obj3);
                int[] iArrM9224q = m9224q();
                Object[] objArrM9223n = m9223n();
                int size = size();
                int i13 = size - 1;
                if (iM2183H < i13) {
                    Object obj4 = objArrM9223n[i13];
                    objArrM9223n[iM2183H] = obj4;
                    objArrM9223n[i13] = null;
                    iArrM9224q[iM2183H] = iArrM9224q[i13];
                    iArrM9224q[i13] = 0;
                    int iM571o = C0354c.m571o(obj4) & i12;
                    int iM2185J = C1255m.m2185J(iM571o, obj3);
                    if (iM2185J == size) {
                        C1255m.m2186K(iM571o, iM2183H + 1, obj3);
                    } else {
                        while (true) {
                            i10 = iM2185J - 1;
                            i11 = iArrM9224q[i10];
                            int i14 = i11 & i12;
                            if (i14 == size) {
                                break;
                            }
                            iM2185J = i14;
                        }
                        iArrM9224q[i10] = C1255m.m2180E(i11, iM2183H + 1, i12);
                    }
                } else {
                    objArrM9223n[iM2183H] = null;
                    iArrM9224q[iM2183H] = 0;
                }
                this.f23177e--;
                this.f23176d += 32;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Set<E> setM9220e = m9220e();
        return setM9220e != null ? setM9220e.size() : this.f23177e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        if (m9222g()) {
            return new Object[0];
        }
        Set<E> setM9220e = m9220e();
        return setM9220e != null ? setM9220e.toArray() : Arrays.copyOf(m9223n(), this.f23177e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] tArr) {
        if (m9222g()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setM9220e = m9220e();
        if (setM9220e != null) {
            return (T[]) setM9220e.toArray(tArr);
        }
        Object[] objArrM9223n = m9223n();
        int i10 = this.f23177e;
        C1255m.m2209w(0, i10, objArrM9223n.length);
        if (tArr.length < i10) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
        } else if (tArr.length > i10) {
            tArr[i10] = null;
        }
        System.arraycopy(objArrM9223n, 0, tArr, 0, i10);
        return tArr;
    }
}
