package Uf;

import J3.C1358q;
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
import p242la.C5335f0;

/* JADX INFO: renamed from: Uf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2492s<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f22861k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object f22862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f22863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Object[] f22864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object[] f22865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f22866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f22867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient c f22868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient a f22869h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient e f22870j;

    /* JADX INFO: renamed from: Uf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C2492s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            C2492s c2492s = C2492s.this;
            Map<K, V> mapC = c2492s.c();
            if (mapC != null) {
                return mapC.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iF = c2492s.f(entry.getKey());
                if (iF != -1 && C5335f0.r(c2492s.o()[iF], entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            C2492s c2492s = C2492s.this;
            Map<K, V> mapC = c2492s.c();
            return mapC != null ? mapC.entrySet().iterator() : new C2491q(c2492s);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            C2492s c2492s = C2492s.this;
            Map<K, V> mapC = c2492s.c();
            if (mapC != null) {
                return mapC.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (c2492s.j()) {
                return false;
            }
            int iD = c2492s.d();
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = c2492s.f22862a;
            Objects.requireNonNull(obj2);
            int iH = F3.m.H(key, value, iD, obj2, c2492s.l(), c2492s.m(), c2492s.o());
            if (iH == -1) {
                return false;
            }
            c2492s.i(iH, iD);
            c2492s.f22867f--;
            c2492s.f22866e += 32;
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C2492s.this.size();
        }
    }

    /* JADX INFO: renamed from: Uf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class b<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22874c;

        public b() {
            this.f22872a = C2492s.this.f22866e;
            this.f22873b = C2492s.this.isEmpty() ? -1 : 0;
            this.f22874c = -1;
        }

        public abstract T a(int i10);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f22873b >= 0;
        }

        @Override // java.util.Iterator
        public final T next() {
            C2492s c2492s = C2492s.this;
            if (c2492s.f22866e != this.f22872a) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f22873b;
            this.f22874c = i10;
            T tA = a(i10);
            int i11 = this.f22873b + 1;
            if (i11 >= c2492s.f22867f) {
                i11 = -1;
            }
            this.f22873b = i11;
            return tA;
        }

        @Override // java.util.Iterator
        public final void remove() {
            C2492s c2492s = C2492s.this;
            if (c2492s.f22866e != this.f22872a) {
                throw new ConcurrentModificationException();
            }
            F3.m.x("no calls to next() since the last call to remove()", this.f22874c >= 0);
            this.f22872a += 32;
            c2492s.remove(c2492s.m()[this.f22874c]);
            this.f22873b--;
            this.f22874c = -1;
        }
    }

    /* JADX INFO: renamed from: Uf.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AbstractSet<K> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C2492s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return C2492s.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            C2492s c2492s = C2492s.this;
            Map<K, V> mapC = c2492s.c();
            return mapC != null ? mapC.keySet().iterator() : new C2490p(c2492s);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            C2492s c2492s = C2492s.this;
            Map<K, V> mapC = c2492s.c();
            if (mapC != null) {
                return mapC.keySet().remove(obj);
            }
            return c2492s.k(obj) != C2492s.f22861k;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C2492s.this.size();
        }
    }

    /* JADX INFO: renamed from: Uf.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d extends AbstractC2483i<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f22877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22878b;

        public d(int i10) {
            Object obj = C2492s.f22861k;
            this.f22877a = (K) C2492s.this.m()[i10];
            this.f22878b = i10;
        }

        public final void a() {
            int i10 = this.f22878b;
            K k10 = this.f22877a;
            C2492s c2492s = C2492s.this;
            if (i10 != -1 && i10 < c2492s.size()) {
                if (C5335f0.r(k10, c2492s.m()[this.f22878b])) {
                    return;
                }
            }
            Object obj = C2492s.f22861k;
            this.f22878b = c2492s.f(k10);
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f22877a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            C2492s c2492s = C2492s.this;
            Map<K, V> mapC = c2492s.c();
            if (mapC != null) {
                return mapC.get(this.f22877a);
            }
            a();
            int i10 = this.f22878b;
            if (i10 == -1) {
                return null;
            }
            return (V) c2492s.o()[i10];
        }

        @Override // Uf.AbstractC2483i, java.util.Map.Entry
        public final V setValue(V v9) {
            C2492s c2492s = C2492s.this;
            Map<K, V> mapC = c2492s.c();
            K k10 = this.f22877a;
            if (mapC != null) {
                return mapC.put(k10, v9);
            }
            a();
            int i10 = this.f22878b;
            if (i10 == -1) {
                c2492s.put(k10, v9);
                return null;
            }
            V v10 = (V) c2492s.o()[i10];
            c2492s.o()[this.f22878b] = v9;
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
            C2492s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            C2492s c2492s = C2492s.this;
            Map<K, V> mapC = c2492s.c();
            return mapC != null ? mapC.values().iterator() : new r(c2492s);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return C2492s.this.size();
        }
    }

    public static <K, V> C2492s<K, V> a() {
        C2492s<K, V> c2492s = new C2492s<>();
        c2492s.h(3);
        return c2492s;
    }

    public static <K, V> C2492s<K, V> b(int i10) {
        C2492s<K, V> c2492s = new C2492s<>();
        c2492s.h(i10);
        return c2492s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(C1358q.b(25, i10, "Invalid size: "));
        }
        h(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Map<K, V> mapC = c();
        Iterator<Map.Entry<K, V>> it = mapC != null ? mapC.entrySet().iterator() : new C2491q(this);
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public final Map<K, V> c() {
        Object obj = this.f22862a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (j()) {
            return;
        }
        this.f22866e += 32;
        Map<K, V> mapC = c();
        if (mapC != null) {
            this.f22866e = Yf.b.j1(size(), 3);
            mapC.clear();
            this.f22862a = null;
            this.f22867f = 0;
            return;
        }
        Arrays.fill(m(), 0, this.f22867f, (Object) null);
        Arrays.fill(o(), 0, this.f22867f, (Object) null);
        Object obj = this.f22862a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(l(), 0, this.f22867f, 0);
        this.f22867f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map<K, V> mapC = c();
        if (mapC != null) {
            return mapC.containsKey(obj);
        }
        return f(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map<K, V> mapC = c();
        if (mapC != null) {
            return mapC.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f22867f; i10++) {
            if (C5335f0.r(obj, o()[i10])) {
                return true;
            }
        }
        return false;
    }

    public final int d() {
        return (1 << (this.f22866e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        a aVar = this.f22869h;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f22869h = aVar2;
        return aVar2;
    }

    public final int f(Object obj) {
        if (j()) {
            return -1;
        }
        int iO = Bd.c.o(obj);
        int iD = d();
        Object obj2 = this.f22862a;
        Objects.requireNonNull(obj2);
        int iJ = F3.m.J(iO & iD, obj2);
        if (iJ == 0) {
            return -1;
        }
        int i10 = ~iD;
        int i11 = iO & i10;
        do {
            int i12 = iJ - 1;
            int i13 = l()[i12];
            if ((i13 & i10) == i11 && C5335f0.r(obj, m()[i12])) {
                return i12;
            }
            iJ = i13 & iD;
        } while (iJ != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Map<K, V> mapC = c();
        if (mapC != null) {
            return mapC.get(obj);
        }
        int iF = f(obj);
        if (iF == -1) {
            return null;
        }
        return (V) o()[iF];
    }

    public final void h(int i10) {
        F3.m.m("Expected size must be >= 0", i10 >= 0);
        this.f22866e = Yf.b.j1(i10, 1);
    }

    public final void i(int i10, int i11) {
        Object obj = this.f22862a;
        Objects.requireNonNull(obj);
        int[] iArrL = l();
        Object[] objArrM = m();
        Object[] objArrO = o();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrM[i10] = null;
            objArrO[i10] = null;
            iArrL[i10] = 0;
            return;
        }
        Object obj2 = objArrM[i12];
        objArrM[i10] = obj2;
        objArrO[i10] = objArrO[i12];
        objArrM[i12] = null;
        objArrO[i12] = null;
        iArrL[i10] = iArrL[i12];
        iArrL[i12] = 0;
        int iO = Bd.c.o(obj2) & i11;
        int iJ = F3.m.J(iO, obj);
        if (iJ == size) {
            F3.m.K(iO, i10 + 1, obj);
            return;
        }
        while (true) {
            int i13 = iJ - 1;
            int i14 = iArrL[i13];
            int i15 = i14 & i11;
            if (i15 == size) {
                iArrL[i13] = F3.m.E(i14, i10 + 1, i11);
                return;
            }
            iJ = i15;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final boolean j() {
        return this.f22862a == null;
    }

    public final Object k(Object obj) {
        boolean zJ = j();
        Object obj2 = f22861k;
        if (!zJ) {
            int iD = d();
            Object obj3 = this.f22862a;
            Objects.requireNonNull(obj3);
            int iH = F3.m.H(obj, null, iD, obj3, l(), m(), null);
            if (iH != -1) {
                Object obj4 = o()[iH];
                i(iH, iD);
                this.f22867f--;
                this.f22866e += 32;
                return obj4;
            }
        }
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        c cVar = this.f22868g;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f22868g = cVar2;
        return cVar2;
    }

    public final int[] l() {
        int[] iArr = this.f22863b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] m() {
        Object[] objArr = this.f22864c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] o() {
        Object[] objArr = this.f22865d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int p(int i10, int i11, int i12, int i13) {
        Object objB = F3.m.B(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            F3.m.K(i12 & i14, i13 + 1, objB);
        }
        Object obj = this.f22862a;
        Objects.requireNonNull(obj);
        int[] iArrL = l();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iJ = F3.m.J(i15, obj);
            while (iJ != 0) {
                int i16 = iJ - 1;
                int i17 = iArrL[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iJ2 = F3.m.J(i19, objB);
                F3.m.K(i19, iJ, objB);
                iArrL[i16] = F3.m.E(i18, iJ2, i14);
                iJ = i17 & i10;
            }
        }
        this.f22862a = objB;
        this.f22866e = F3.m.E(this.f22866e, 32 - Integer.numberOfLeadingZeros(i14), 31);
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
        throw new UnsupportedOperationException("Method not decompiled: Uf.C2492s.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        Map<K, V> mapC = c();
        if (mapC != null) {
            return mapC.remove(obj);
        }
        V v9 = (V) k(obj);
        if (v9 == f22861k) {
            return null;
        }
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> mapC = c();
        return mapC != null ? mapC.size() : this.f22867f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        e eVar = this.f22870j;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        this.f22870j = eVar2;
        return eVar2;
    }
}
