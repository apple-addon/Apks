package p434Uf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import la.C20236f0;
import p035Bd.C0354c;
import p112F3.C1255m;
import p195J3.C2519q;
import p512Yf.C7992b;

/* JADX INFO: renamed from: Uf.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6822s<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: k */
    public static final Object f23153k = new Object();

    /* JADX INFO: renamed from: a */
    public transient Object f23154a;

    /* JADX INFO: renamed from: b */
    public transient int[] f23155b;

    /* JADX INFO: renamed from: c */
    public transient Object[] f23156c;

    /* JADX INFO: renamed from: d */
    public transient Object[] f23157d;

    /* JADX INFO: renamed from: e */
    public transient int f23158e;

    /* JADX INFO: renamed from: f */
    public transient int f23159f;

    /* JADX INFO: renamed from: g */
    public transient c f23160g;

    /* JADX INFO: renamed from: h */
    public transient a f23161h;

    /* JADX INFO: renamed from: j */
    public transient e f23162j;

    /* JADX INFO: renamed from: Uf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C6822s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            C6822s c6822s = C6822s.this;
            Map<K, V> mapM9207c = c6822s.m9207c();
            if (mapM9207c != null) {
                return mapM9207c.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iM9209f = c6822s.m9209f(entry.getKey());
                if (iM9209f != -1 && C20236f0.m26736r(c6822s.m9216o()[iM9209f], entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            C6822s c6822s = C6822s.this;
            Map<K, V> mapM9207c = c6822s.m9207c();
            return mapM9207c != null ? mapM9207c.entrySet().iterator() : new C6818q(c6822s);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            C6822s c6822s = C6822s.this;
            Map<K, V> mapM9207c = c6822s.m9207c();
            if (mapM9207c != null) {
                return mapM9207c.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (c6822s.m9212j()) {
                return false;
            }
            int iM9208d = c6822s.m9208d();
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = c6822s.f23154a;
            Objects.requireNonNull(obj2);
            int iM2183H = C1255m.m2183H(key, value, iM9208d, obj2, c6822s.m9214l(), c6822s.m9215m(), c6822s.m9216o());
            if (iM2183H == -1) {
                return false;
            }
            c6822s.m9211i(iM2183H, iM9208d);
            c6822s.f23159f--;
            c6822s.f23158e += 32;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C6822s.this.size();
        }
    }

    /* JADX INFO: renamed from: Uf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class b<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public int f23164a;

        /* JADX INFO: renamed from: b */
        public int f23165b;

        /* JADX INFO: renamed from: c */
        public int f23166c;

        public b() {
            this.f23164a = C6822s.this.f23158e;
            this.f23165b = C6822s.this.isEmpty() ? -1 : 0;
            this.f23166c = -1;
        }

        /* JADX INFO: renamed from: a */
        public abstract T mo9202a(int i10);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f23165b >= 0;
        }

        @Override // java.util.Iterator
        public final T next() {
            C6822s c6822s = C6822s.this;
            if (c6822s.f23158e != this.f23164a) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f23165b;
            this.f23166c = i10;
            T tMo9202a = mo9202a(i10);
            int i11 = this.f23165b + 1;
            if (i11 >= c6822s.f23159f) {
                i11 = -1;
            }
            this.f23165b = i11;
            return tMo9202a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C6822s c6822s = C6822s.this;
            if (c6822s.f23158e != this.f23164a) {
                throw new ConcurrentModificationException();
            }
            C1255m.m2210x("no calls to next() since the last call to remove()", this.f23166c >= 0);
            this.f23164a += 32;
            c6822s.remove(c6822s.m9215m()[this.f23166c]);
            this.f23165b--;
            this.f23166c = -1;
        }
    }

    /* JADX INFO: renamed from: Uf.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AbstractSet<K> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C6822s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return C6822s.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            C6822s c6822s = C6822s.this;
            Map<K, V> mapM9207c = c6822s.m9207c();
            return mapM9207c != null ? mapM9207c.keySet().iterator() : new C6816p(c6822s);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            C6822s c6822s = C6822s.this;
            Map<K, V> mapM9207c = c6822s.m9207c();
            if (mapM9207c != null) {
                return mapM9207c.keySet().remove(obj);
            }
            return c6822s.m9213k(obj) != C6822s.f23153k;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C6822s.this.size();
        }
    }

    /* JADX INFO: renamed from: Uf.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d extends AbstractC6802i<K, V> {

        /* JADX INFO: renamed from: a */
        public final K f23169a;

        /* JADX INFO: renamed from: b */
        public int f23170b;

        public d(int i10) {
            Object obj = C6822s.f23153k;
            this.f23169a = (K) C6822s.this.m9215m()[i10];
            this.f23170b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m9218a() {
            int i10 = this.f23170b;
            K k10 = this.f23169a;
            C6822s c6822s = C6822s.this;
            if (i10 != -1 && i10 < c6822s.size()) {
                if (C20236f0.m26736r(k10, c6822s.m9215m()[this.f23170b])) {
                    return;
                }
            }
            Object obj = C6822s.f23153k;
            this.f23170b = c6822s.m9209f(k10);
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f23169a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            C6822s c6822s = C6822s.this;
            Map<K, V> mapM9207c = c6822s.m9207c();
            if (mapM9207c != null) {
                return mapM9207c.get(this.f23169a);
            }
            m9218a();
            int i10 = this.f23170b;
            if (i10 == -1) {
                return null;
            }
            return (V) c6822s.m9216o()[i10];
        }

        @Override // p434Uf.AbstractC6802i, java.util.Map.Entry
        public final V setValue(V v9) {
            C6822s c6822s = C6822s.this;
            Map<K, V> mapM9207c = c6822s.m9207c();
            K k10 = this.f23169a;
            if (mapM9207c != null) {
                return mapM9207c.put(k10, v9);
            }
            m9218a();
            int i10 = this.f23170b;
            if (i10 == -1) {
                c6822s.put(k10, v9);
                return null;
            }
            V v10 = (V) c6822s.m9216o()[i10];
            c6822s.m9216o()[this.f23170b] = v9;
            return v10;
        }
    }

    /* JADX INFO: renamed from: Uf.s$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends AbstractCollection<V> {
        public e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            C6822s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            C6822s c6822s = C6822s.this;
            Map<K, V> mapM9207c = c6822s.m9207c();
            return mapM9207c != null ? mapM9207c.values().iterator() : new C6820r(c6822s);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return C6822s.this.size();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> C6822s<K, V> m9205a() {
        C6822s<K, V> c6822s = new C6822s<>();
        c6822s.m9210h(3);
        return c6822s;
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> C6822s<K, V> m9206b(int i10) {
        C6822s<K, V> c6822s = new C6822s<>();
        c6822s.m9210h(i10);
        return c6822s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(C2519q.m4020b(25, i10, "Invalid size: "));
        }
        m9210h(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Map<K, V> mapM9207c = m9207c();
        Iterator<Map.Entry<K, V>> it = mapM9207c != null ? mapM9207c.entrySet().iterator() : new C6818q(this);
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    /* JADX INFO: renamed from: c */
    public final Map<K, V> m9207c() {
        Object obj = this.f23154a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (m9212j()) {
            return;
        }
        this.f23158e += 32;
        Map<K, V> mapM9207c = m9207c();
        if (mapM9207c != null) {
            this.f23158e = C7992b.m10450j1(size(), 3);
            mapM9207c.clear();
            this.f23154a = null;
            this.f23159f = 0;
            return;
        }
        Arrays.fill(m9215m(), 0, this.f23159f, (Object) null);
        Arrays.fill(m9216o(), 0, this.f23159f, (Object) null);
        Object obj = this.f23154a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(m9214l(), 0, this.f23159f, 0);
        this.f23159f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map<K, V> mapM9207c = m9207c();
        if (mapM9207c != null) {
            return mapM9207c.containsKey(obj);
        }
        return m9209f(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map<K, V> mapM9207c = m9207c();
        if (mapM9207c != null) {
            return mapM9207c.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f23159f; i10++) {
            if (C20236f0.m26736r(obj, m9216o()[i10])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final int m9208d() {
        return (1 << (this.f23158e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        a aVar = this.f23161h;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f23161h = aVar2;
        return aVar2;
    }

    /* JADX INFO: renamed from: f */
    public final int m9209f(Object obj) {
        if (m9212j()) {
            return -1;
        }
        int iM571o = C0354c.m571o(obj);
        int iM9208d = m9208d();
        Object obj2 = this.f23154a;
        Objects.requireNonNull(obj2);
        int iM2185J = C1255m.m2185J(iM571o & iM9208d, obj2);
        if (iM2185J == 0) {
            return -1;
        }
        int i10 = ~iM9208d;
        int i11 = iM571o & i10;
        do {
            int i12 = iM2185J - 1;
            int i13 = m9214l()[i12];
            if ((i13 & i10) == i11 && C20236f0.m26736r(obj, m9215m()[i12])) {
                return i12;
            }
            iM2185J = i13 & iM9208d;
        } while (iM2185J != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Map<K, V> mapM9207c = m9207c();
        if (mapM9207c != null) {
            return mapM9207c.get(obj);
        }
        int iM9209f = m9209f(obj);
        if (iM9209f == -1) {
            return null;
        }
        return (V) m9216o()[iM9209f];
    }

    /* JADX INFO: renamed from: h */
    public final void m9210h(int i10) {
        C1255m.m2199m("Expected size must be >= 0", i10 >= 0);
        this.f23158e = C7992b.m10450j1(i10, 1);
    }

    /* JADX INFO: renamed from: i */
    public final void m9211i(int i10, int i11) {
        Object obj = this.f23154a;
        Objects.requireNonNull(obj);
        int[] iArrM9214l = m9214l();
        Object[] objArrM9215m = m9215m();
        Object[] objArrM9216o = m9216o();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrM9215m[i10] = null;
            objArrM9216o[i10] = null;
            iArrM9214l[i10] = 0;
            return;
        }
        Object obj2 = objArrM9215m[i12];
        objArrM9215m[i10] = obj2;
        objArrM9216o[i10] = objArrM9216o[i12];
        objArrM9215m[i12] = null;
        objArrM9216o[i12] = null;
        iArrM9214l[i10] = iArrM9214l[i12];
        iArrM9214l[i12] = 0;
        int iM571o = C0354c.m571o(obj2) & i11;
        int iM2185J = C1255m.m2185J(iM571o, obj);
        if (iM2185J == size) {
            C1255m.m2186K(iM571o, i10 + 1, obj);
            return;
        }
        while (true) {
            int i13 = iM2185J - 1;
            int i14 = iArrM9214l[i13];
            int i15 = i14 & i11;
            if (i15 == size) {
                iArrM9214l[i13] = C1255m.m2180E(i14, i10 + 1, i11);
                return;
            }
            iM2185J = i15;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9212j() {
        return this.f23154a == null;
    }

    /* JADX INFO: renamed from: k */
    public final Object m9213k(Object obj) {
        boolean zM9212j = m9212j();
        Object obj2 = f23153k;
        if (!zM9212j) {
            int iM9208d = m9208d();
            Object obj3 = this.f23154a;
            Objects.requireNonNull(obj3);
            int iM2183H = C1255m.m2183H(obj, null, iM9208d, obj3, m9214l(), m9215m(), null);
            if (iM2183H != -1) {
                Object obj4 = m9216o()[iM2183H];
                m9211i(iM2183H, iM9208d);
                this.f23159f--;
                this.f23158e += 32;
                return obj4;
            }
        }
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        c cVar = this.f23160g;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f23160g = cVar2;
        return cVar2;
    }

    /* JADX INFO: renamed from: l */
    public final int[] m9214l() {
        int[] iArr = this.f23155b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: m */
    public final Object[] m9215m() {
        Object[] objArr = this.f23156c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: o */
    public final Object[] m9216o() {
        Object[] objArr = this.f23157d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: p */
    public final int m9217p(int i10, int i11, int i12, int i13) {
        Object objM2177B = C1255m.m2177B(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            C1255m.m2186K(i12 & i14, i13 + 1, objM2177B);
        }
        Object obj = this.f23154a;
        Objects.requireNonNull(obj);
        int[] iArrM9214l = m9214l();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iM2185J = C1255m.m2185J(i15, obj);
            while (iM2185J != 0) {
                int i16 = iM2185J - 1;
                int i17 = iArrM9214l[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iM2185J2 = C1255m.m2185J(i19, objM2177B);
                C1255m.m2186K(i19, iM2185J, objM2177B);
                iArrM9214l[i16] = C1255m.m2180E(i18, iM2185J2, i14);
                iM2185J = i17 & i10;
            }
        }
        this.f23154a = objM2177B;
        this.f23158e = C1255m.m2180E(this.f23158e, 32 - Integer.numberOfLeadingZeros(i14), 31);
        return i14;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00de  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f1 -> B:34:0x00d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:55:0x00f4
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K r20, V r21) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p434Uf.C6822s.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        Map<K, V> mapM9207c = m9207c();
        if (mapM9207c != null) {
            return mapM9207c.remove(obj);
        }
        V v9 = (V) m9213k(obj);
        if (v9 == f23153k) {
            return null;
        }
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> mapM9207c = m9207c();
        return mapM9207c != null ? mapM9207c.size() : this.f23159f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        e eVar = this.f23162j;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        this.f23162j = eVar2;
        return eVar2;
    }
}
