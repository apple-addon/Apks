package p064ci;

import com.google.android.exoplayer2.util.Log;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<K, V> implements Map<K, V>, Serializable, p328pi.d {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final c f37318H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K[] f37319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V[] f37320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f37321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f37322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37326h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f37327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p064ci.e<K> f37328k;
    public p064ci.f<V> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p064ci.d<K, V> f37329x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f37330y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<K, V> extends d<K, V> implements Iterator<Map.Entry<K, V>>, p328pi.a {
        @Override // java.util.Iterator
        public final Object next() {
            a();
            int i10 = this.f37335b;
            c<K, V> cVar = this.f37334a;
            if (i10 >= cVar.f37324f) {
                throw new NoSuchElementException();
            }
            this.f37335b = i10 + 1;
            this.f37336c = i10;
            C0455c c0455c = new C0455c(cVar, i10);
            b();
            return c0455c;
        }
    }

    /* JADX INFO: renamed from: ci.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0455c<K, V> implements Map.Entry<K, V>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<K, V> f37331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37332b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f37333c;

        public C0455c(c<K, V> map, int i10) {
            l.g(map, "map");
            this.f37331a = map;
            this.f37332b = i10;
            this.f37333c = map.f37326h;
        }

        public final void a() {
            if (this.f37331a.f37326h != this.f37333c) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return l.c(entry.getKey(), getKey()) && l.c(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            a();
            return this.f37331a.f37319a[this.f37332b];
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            a();
            V[] vArr = this.f37331a.f37320b;
            l.d(vArr);
            return vArr[this.f37332b];
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            a();
            c<K, V> cVar = this.f37331a;
            cVar.c();
            V[] vArr = cVar.f37320b;
            if (vArr == null) {
                int length = cVar.f37319a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                vArr = (V[]) new Object[length];
                cVar.f37320b = vArr;
            }
            int i10 = this.f37332b;
            V v10 = vArr[i10];
            vArr[i10] = v9;
            return v10;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<K, V> f37334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37337d;

        public d(c<K, V> map) {
            l.g(map, "map");
            this.f37334a = map;
            this.f37336c = -1;
            this.f37337d = map.f37326h;
            b();
        }

        public final void a() {
            if (this.f37334a.f37326h != this.f37337d) {
                throw new ConcurrentModificationException();
            }
        }

        public final void b() {
            while (true) {
                int i10 = this.f37335b;
                c<K, V> cVar = this.f37334a;
                if (i10 >= cVar.f37324f || cVar.f37321c[i10] >= 0) {
                    return;
                } else {
                    this.f37335b = i10 + 1;
                }
            }
        }

        public final boolean hasNext() {
            return this.f37335b < this.f37334a.f37324f;
        }

        public final void remove() {
            a();
            if (this.f37336c == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            c<K, V> cVar = this.f37334a;
            cVar.c();
            cVar.o(this.f37336c);
            this.f37336c = -1;
            this.f37337d = cVar.f37326h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<K, V> extends d<K, V> implements Iterator<K>, p328pi.a {
        @Override // java.util.Iterator
        public final K next() {
            a();
            int i10 = this.f37335b;
            c<K, V> cVar = this.f37334a;
            if (i10 >= cVar.f37324f) {
                throw new NoSuchElementException();
            }
            this.f37335b = i10 + 1;
            this.f37336c = i10;
            K k10 = cVar.f37319a[i10];
            b();
            return k10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<K, V> extends d<K, V> implements Iterator<V>, p328pi.a {
        @Override // java.util.Iterator
        public final V next() {
            a();
            int i10 = this.f37335b;
            c<K, V> cVar = this.f37334a;
            if (i10 >= cVar.f37324f) {
                throw new NoSuchElementException();
            }
            this.f37335b = i10 + 1;
            this.f37336c = i10;
            V[] vArr = cVar.f37320b;
            l.d(vArr);
            V v9 = vArr[this.f37336c];
            b();
            return v9;
        }
    }

    static {
        c cVar = new c(0);
        cVar.f37330y = true;
        f37318H = cVar;
    }

    public c() {
        this(8);
    }

    private final Object writeReplace() throws NotSerializableException {
        if (!this.f37330y) {
            throw new NotSerializableException("The map cannot be serialized while it is being built.");
        }
        h hVar = new h();
        hVar.f37343a = this;
        return hVar;
    }

    public final int a(K k10) {
        c();
        while (true) {
            int iL = l(k10);
            int i10 = this.f37323e * 2;
            int length = this.f37322d.length / 2;
            if (i10 > length) {
                i10 = length;
            }
            int i11 = 0;
            while (true) {
                int[] iArr = this.f37322d;
                int i12 = iArr[iL];
                if (i12 <= 0) {
                    int i13 = this.f37324f;
                    K[] kArr = this.f37319a;
                    if (i13 >= kArr.length) {
                        i(1);
                        break;
                    }
                    int i14 = i13 + 1;
                    this.f37324f = i14;
                    kArr[i13] = k10;
                    this.f37321c[i13] = iL;
                    iArr[iL] = i14;
                    this.f37327j++;
                    this.f37326h++;
                    if (i11 > this.f37323e) {
                        this.f37323e = i11;
                    }
                    return i13;
                }
                if (l.c(this.f37319a[i12 - 1], k10)) {
                    return -i12;
                }
                i11++;
                if (i11 > i10) {
                    m(this.f37322d.length * 2);
                    break;
                }
                iL = iL == 0 ? this.f37322d.length - 1 : iL - 1;
            }
        }
    }

    public final c b() {
        c();
        this.f37330y = true;
        if (this.f37327j > 0) {
            return this;
        }
        c cVar = f37318H;
        l.e(cVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return cVar;
    }

    public final void c() {
        if (this.f37330y) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i10 = this.f37324f - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f37321c;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f37322d[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        Ji.e.g(this.f37319a, 0, this.f37324f);
        V[] vArr = this.f37320b;
        if (vArr != null) {
            Ji.e.g(vArr, 0, this.f37324f);
        }
        this.f37327j = 0;
        this.f37324f = 0;
        this.f37326h++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return j(obj) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return k(obj) >= 0;
    }

    public final void d(boolean z10) {
        int i10;
        V[] vArr = this.f37320b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f37324f;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f37321c;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                K[] kArr = this.f37319a;
                kArr[i12] = kArr[i11];
                if (vArr != null) {
                    vArr[i12] = vArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.f37322d[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        Ji.e.g(this.f37319a, i12, i10);
        if (vArr != null) {
            Ji.e.g(vArr, i12, this.f37324f);
        }
        this.f37324f = i12;
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        p064ci.d<K, V> dVar = this.f37329x;
        if (dVar != null) {
            return dVar;
        }
        p064ci.d<K, V> dVar2 = new p064ci.d<>(this);
        this.f37329x = dVar2;
        return dVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f37327j == map.size() && f(map.entrySet());
    }

    public final boolean f(Collection<?> m10) {
        l.g(m10, "m");
        for (Object obj : m10) {
            if (obj != null) {
                try {
                    if (!h((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V get(Object obj) {
        int iJ = j(obj);
        if (iJ < 0) {
            return null;
        }
        V[] vArr = this.f37320b;
        l.d(vArr);
        return vArr[iJ];
    }

    public final boolean h(Map.Entry<? extends K, ? extends V> entry) {
        l.g(entry, "entry");
        int iJ = j(entry.getKey());
        if (iJ < 0) {
            return false;
        }
        V[] vArr = this.f37320b;
        l.d(vArr);
        return l.c(vArr[iJ], entry.getValue());
    }

    @Override // java.util.Map
    public final int hashCode() {
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            int i11 = bVar.f37335b;
            c<K, V> cVar = bVar.f37334a;
            if (i11 >= cVar.f37324f) {
                throw new NoSuchElementException();
            }
            bVar.f37335b = i11 + 1;
            bVar.f37336c = i11;
            K k10 = cVar.f37319a[i11];
            int iHashCode = k10 != null ? k10.hashCode() : 0;
            V[] vArr = cVar.f37320b;
            l.d(vArr);
            V v9 = vArr[bVar.f37336c];
            int iHashCode2 = v9 != null ? v9.hashCode() : 0;
            bVar.b();
            i10 += iHashCode ^ iHashCode2;
        }
        return i10;
    }

    public final void i(int i10) {
        V[] vArr;
        K[] kArr = this.f37319a;
        int length = kArr.length;
        int i11 = this.f37324f;
        int i12 = length - i11;
        int i13 = i11 - this.f37327j;
        if (i12 < i10 && i12 + i13 >= i10 && i13 >= kArr.length / 4) {
            d(true);
            return;
        }
        int i14 = i11 + i10;
        if (i14 < 0) {
            throw new OutOfMemoryError();
        }
        if (i14 > kArr.length) {
            int length2 = kArr.length;
            int i15 = length2 + (length2 >> 1);
            if (i15 - i14 < 0) {
                i15 = i14;
            }
            if (i15 - 2147483639 > 0) {
                i15 = i14 > 2147483639 ? Log.LOG_LEVEL_OFF : 2147483639;
            }
            K[] kArr2 = (K[]) Arrays.copyOf(kArr, i15);
            l.f(kArr2, "copyOf(...)");
            this.f37319a = kArr2;
            V[] vArr2 = this.f37320b;
            if (vArr2 != null) {
                vArr = (V[]) Arrays.copyOf(vArr2, i15);
                l.f(vArr, "copyOf(...)");
            } else {
                vArr = null;
            }
            this.f37320b = vArr;
            int[] iArrCopyOf = Arrays.copyOf(this.f37321c, i15);
            l.f(iArrCopyOf, "copyOf(...)");
            this.f37321c = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i15 >= 1 ? i15 : 1) * 3);
            if (iHighestOneBit > this.f37322d.length) {
                m(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f37327j == 0;
    }

    public final int j(K k10) {
        int iL = l(k10);
        int i10 = this.f37323e;
        while (true) {
            int i11 = this.f37322d[iL];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (l.c(this.f37319a[i12], k10)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iL = iL == 0 ? this.f37322d.length - 1 : iL - 1;
        }
    }

    public final int k(V v9) {
        int i10 = this.f37324f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f37321c[i10] >= 0) {
                V[] vArr = this.f37320b;
                l.d(vArr);
                if (l.c(vArr[i10], v9)) {
                    return i10;
                }
            }
        }
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        p064ci.e<K> eVar = this.f37328k;
        if (eVar != null) {
            return eVar;
        }
        p064ci.e<K> eVar2 = new p064ci.e<>(this);
        this.f37328k = eVar2;
        return eVar2;
    }

    public final int l(K k10) {
        return ((k10 != null ? k10.hashCode() : 0) * (-1640531527)) >>> this.f37325g;
    }

    public final void m(int i10) {
        int[] iArr;
        this.f37326h++;
        int i11 = 0;
        if (this.f37324f > this.f37327j) {
            d(false);
        }
        this.f37322d = new int[i10];
        this.f37325g = Integer.numberOfLeadingZeros(i10) + 1;
        while (i11 < this.f37324f) {
            int i12 = i11 + 1;
            int iL = l(this.f37319a[i11]);
            int i13 = this.f37323e;
            while (true) {
                iArr = this.f37322d;
                if (iArr[iL] == 0) {
                    break;
                }
                i13--;
                if (i13 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iL = iL == 0 ? iArr.length - 1 : iL - 1;
            }
            iArr[iL] = i12;
            this.f37321c[i11] = iL;
            i11 = i12;
        }
    }

    public final void o(int i10) {
        K[] kArr = this.f37319a;
        l.g(kArr, "<this>");
        kArr[i10] = null;
        V[] vArr = this.f37320b;
        if (vArr != null) {
            vArr[i10] = null;
        }
        int length = this.f37321c[i10];
        int i11 = this.f37323e * 2;
        int length2 = this.f37322d.length / 2;
        if (i11 > length2) {
            i11 = length2;
        }
        int i12 = i11;
        int i13 = 0;
        int i14 = length;
        do {
            length = length == 0 ? this.f37322d.length - 1 : length - 1;
            i13++;
            if (i13 > this.f37323e) {
                this.f37322d[i14] = 0;
            } else {
                int[] iArr = this.f37322d;
                int i15 = iArr[length];
                if (i15 == 0) {
                    iArr[i14] = 0;
                } else {
                    if (i15 < 0) {
                        iArr[i14] = -1;
                    } else {
                        int i16 = i15 - 1;
                        int iL = l(this.f37319a[i16]) - length;
                        int[] iArr2 = this.f37322d;
                        if ((iL & (iArr2.length - 1)) >= i13) {
                            iArr2[i14] = i15;
                            this.f37321c[i16] = i14;
                        }
                        i12--;
                    }
                    i14 = length;
                    i13 = 0;
                    i12--;
                }
            }
            this.f37321c[i10] = -1;
            this.f37327j--;
            this.f37326h++;
        } while (i12 >= 0);
        this.f37322d[i14] = -1;
        this.f37321c[i10] = -1;
        this.f37327j--;
        this.f37326h++;
    }

    @Override // java.util.Map
    public final V put(K k10, V v9) {
        c();
        int iA = a(k10);
        V[] vArr = this.f37320b;
        if (vArr == null) {
            int length = this.f37319a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            vArr = (V[]) new Object[length];
            this.f37320b = vArr;
        }
        if (iA >= 0) {
            vArr[iA] = v9;
            return null;
        }
        int i10 = (-iA) - 1;
        V v10 = vArr[i10];
        vArr[i10] = v9;
        return v10;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> from) {
        l.g(from, "from");
        c();
        Set<Map.Entry<? extends K, ? extends V>> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        i(setEntrySet.size());
        for (Map.Entry<? extends K, ? extends V> entry : setEntrySet) {
            int iA = a(entry.getKey());
            V[] vArr = this.f37320b;
            if (vArr == null) {
                int length = this.f37319a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                vArr = (V[]) new Object[length];
                this.f37320b = vArr;
            }
            if (iA >= 0) {
                vArr[iA] = entry.getValue();
            } else {
                int i10 = (-iA) - 1;
                if (!l.c(entry.getValue(), vArr[i10])) {
                    vArr[i10] = entry.getValue();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V remove(Object obj) {
        c();
        int iJ = j(obj);
        if (iJ < 0) {
            return null;
        }
        V[] vArr = this.f37320b;
        l.d(vArr);
        V v9 = vArr[iJ];
        o(iJ);
        return v9;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f37327j;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.f37327j * 3) + 2);
        sb2.append("{");
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            int i11 = bVar.f37335b;
            c<K, V> cVar = bVar.f37334a;
            if (i11 >= cVar.f37324f) {
                throw new NoSuchElementException();
            }
            bVar.f37335b = i11 + 1;
            bVar.f37336c = i11;
            K k10 = cVar.f37319a[i11];
            if (k10 == cVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(k10);
            }
            sb2.append('=');
            V[] vArr = cVar.f37320b;
            l.d(vArr);
            V v9 = vArr[bVar.f37336c];
            if (v9 == cVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(v9);
            }
            bVar.b();
            i10++;
        }
        sb2.append("}");
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        p064ci.f<V> fVar = this.l;
        if (fVar != null) {
            return fVar;
        }
        p064ci.f<V> fVar2 = new p064ci.f<>(this);
        this.l = fVar2;
        return fVar2;
    }

    public c(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        K[] kArr = (K[]) new Object[i10];
        int[] iArr = new int[i10];
        int iHighestOneBit = Integer.highestOneBit((i10 < 1 ? 1 : i10) * 3);
        this.f37319a = kArr;
        this.f37320b = null;
        this.f37321c = iArr;
        this.f37322d = new int[iHighestOneBit];
        this.f37323e = 2;
        this.f37324f = 0;
        this.f37325g = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
