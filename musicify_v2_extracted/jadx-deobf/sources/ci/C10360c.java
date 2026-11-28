package ci;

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
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p819pi.InterfaceC21665a;
import p819pi.InterfaceC21668d;

/* JADX INFO: renamed from: ci.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10360c<K, V> implements Map<K, V>, Serializable, InterfaceC21668d {

    /* JADX INFO: renamed from: H */
    public static final C10360c f37900H;

    /* JADX INFO: renamed from: a */
    public K[] f37901a;

    /* JADX INFO: renamed from: b */
    public V[] f37902b;

    /* JADX INFO: renamed from: c */
    public int[] f37903c;

    /* JADX INFO: renamed from: d */
    public int[] f37904d;

    /* JADX INFO: renamed from: e */
    public int f37905e;

    /* JADX INFO: renamed from: f */
    public int f37906f;

    /* JADX INFO: renamed from: g */
    public int f37907g;

    /* JADX INFO: renamed from: h */
    public int f37908h;

    /* JADX INFO: renamed from: j */
    public int f37909j;

    /* JADX INFO: renamed from: k */
    public C10362e<K> f37910k;

    /* JADX INFO: renamed from: l */
    public C10363f<V> f37911l;

    /* JADX INFO: renamed from: x */
    public C10361d<K, V> f37912x;

    /* JADX INFO: renamed from: y */
    public boolean f37913y;

    /* JADX INFO: renamed from: ci.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: ci.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<K, V> extends d<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC21665a {
        @Override // java.util.Iterator
        public final Object next() {
            m14854a();
            int i10 = this.f37918b;
            C10360c<K, V> c10360c = this.f37917a;
            if (i10 >= c10360c.f37906f) {
                throw new NoSuchElementException();
            }
            this.f37918b = i10 + 1;
            this.f37919c = i10;
            c cVar = new c(c10360c, i10);
            m14855b();
            return cVar;
        }
    }

    /* JADX INFO: renamed from: ci.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<K, V> implements Map.Entry<K, V>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final C10360c<K, V> f37914a;

        /* JADX INFO: renamed from: b */
        public final int f37915b;

        /* JADX INFO: renamed from: c */
        public final int f37916c;

        public c(C10360c<K, V> map, int i10) {
            C19981l.m26525g(map, "map");
            this.f37914a = map;
            this.f37915b = i10;
            this.f37916c = map.f37908h;
        }

        /* JADX INFO: renamed from: a */
        public final void m14853a() {
            if (this.f37914a.f37908h != this.f37916c) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C19981l.m26521c(entry.getKey(), getKey()) && C19981l.m26521c(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            m14853a();
            return this.f37914a.f37901a[this.f37915b];
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            m14853a();
            V[] vArr = this.f37914a.f37902b;
            C19981l.m26522d(vArr);
            return vArr[this.f37915b];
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
            m14853a();
            C10360c<K, V> c10360c = this.f37914a;
            c10360c.m14843c();
            V[] vArr = c10360c.f37902b;
            if (vArr == null) {
                int length = c10360c.f37901a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                vArr = (V[]) new Object[length];
                c10360c.f37902b = vArr;
            }
            int i10 = this.f37915b;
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

    /* JADX INFO: renamed from: ci.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d<K, V> {

        /* JADX INFO: renamed from: a */
        public final C10360c<K, V> f37917a;

        /* JADX INFO: renamed from: b */
        public int f37918b;

        /* JADX INFO: renamed from: c */
        public int f37919c;

        /* JADX INFO: renamed from: d */
        public int f37920d;

        public d(C10360c<K, V> map) {
            C19981l.m26525g(map, "map");
            this.f37917a = map;
            this.f37919c = -1;
            this.f37920d = map.f37908h;
            m14855b();
        }

        /* JADX INFO: renamed from: a */
        public final void m14854a() {
            if (this.f37917a.f37908h != this.f37920d) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m14855b() {
            while (true) {
                int i10 = this.f37918b;
                C10360c<K, V> c10360c = this.f37917a;
                if (i10 >= c10360c.f37906f || c10360c.f37903c[i10] >= 0) {
                    return;
                } else {
                    this.f37918b = i10 + 1;
                }
            }
        }

        public final boolean hasNext() {
            return this.f37918b < this.f37917a.f37906f;
        }

        public final void remove() {
            m14854a();
            if (this.f37919c == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            C10360c<K, V> c10360c = this.f37917a;
            c10360c.m14843c();
            c10360c.m14852o(this.f37919c);
            this.f37919c = -1;
            this.f37920d = c10360c.f37908h;
        }
    }

    /* JADX INFO: renamed from: ci.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<K, V> extends d<K, V> implements Iterator<K>, InterfaceC21665a {
        @Override // java.util.Iterator
        public final K next() {
            m14854a();
            int i10 = this.f37918b;
            C10360c<K, V> c10360c = this.f37917a;
            if (i10 >= c10360c.f37906f) {
                throw new NoSuchElementException();
            }
            this.f37918b = i10 + 1;
            this.f37919c = i10;
            K k10 = c10360c.f37901a[i10];
            m14855b();
            return k10;
        }
    }

    /* JADX INFO: renamed from: ci.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<K, V> extends d<K, V> implements Iterator<V>, InterfaceC21665a {
        @Override // java.util.Iterator
        public final V next() {
            m14854a();
            int i10 = this.f37918b;
            C10360c<K, V> c10360c = this.f37917a;
            if (i10 >= c10360c.f37906f) {
                throw new NoSuchElementException();
            }
            this.f37918b = i10 + 1;
            this.f37919c = i10;
            V[] vArr = c10360c.f37902b;
            C19981l.m26522d(vArr);
            V v9 = vArr[this.f37919c];
            m14855b();
            return v9;
        }
    }

    static {
        C10360c c10360c = new C10360c(0);
        c10360c.f37913y = true;
        f37900H = c10360c;
    }

    public C10360c() {
        this(8);
    }

    private final Object writeReplace() throws NotSerializableException {
        if (!this.f37913y) {
            throw new NotSerializableException("The map cannot be serialized while it is being built.");
        }
        C10365h c10365h = new C10365h();
        c10365h.f37926a = this;
        return c10365h;
    }

    /* JADX INFO: renamed from: a */
    public final int m14841a(K k10) {
        m14843c();
        while (true) {
            int iM14850l = m14850l(k10);
            int i10 = this.f37905e * 2;
            int length = this.f37904d.length / 2;
            if (i10 > length) {
                i10 = length;
            }
            int i11 = 0;
            while (true) {
                int[] iArr = this.f37904d;
                int i12 = iArr[iM14850l];
                if (i12 <= 0) {
                    int i13 = this.f37906f;
                    K[] kArr = this.f37901a;
                    if (i13 >= kArr.length) {
                        m14847i(1);
                        break;
                    }
                    int i14 = i13 + 1;
                    this.f37906f = i14;
                    kArr[i13] = k10;
                    this.f37903c[i13] = iM14850l;
                    iArr[iM14850l] = i14;
                    this.f37909j++;
                    this.f37908h++;
                    if (i11 > this.f37905e) {
                        this.f37905e = i11;
                    }
                    return i13;
                }
                if (C19981l.m26521c(this.f37901a[i12 - 1], k10)) {
                    return -i12;
                }
                i11++;
                if (i11 > i10) {
                    m14851m(this.f37904d.length * 2);
                    break;
                }
                iM14850l = iM14850l == 0 ? this.f37904d.length - 1 : iM14850l - 1;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C10360c m14842b() {
        m14843c();
        this.f37913y = true;
        if (this.f37909j > 0) {
            return this;
        }
        C10360c c10360c = f37900H;
        C19981l.m26523e(c10360c, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return c10360c;
    }

    /* JADX INFO: renamed from: c */
    public final void m14843c() {
        if (this.f37913y) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        m14843c();
        int i10 = this.f37906f - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f37903c;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f37904d[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        C2933e.m4761g(this.f37901a, 0, this.f37906f);
        V[] vArr = this.f37902b;
        if (vArr != null) {
            C2933e.m4761g(vArr, 0, this.f37906f);
        }
        this.f37909j = 0;
        this.f37906f = 0;
        this.f37908h++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return m14848j(obj) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m14849k(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m14844d(boolean z10) {
        int i10;
        V[] vArr = this.f37902b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f37906f;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f37903c;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                K[] kArr = this.f37901a;
                kArr[i12] = kArr[i11];
                if (vArr != null) {
                    vArr[i12] = vArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.f37904d[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        C2933e.m4761g(this.f37901a, i12, i10);
        if (vArr != null) {
            C2933e.m4761g(vArr, i12, this.f37906f);
        }
        this.f37906f = i12;
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        C10361d<K, V> c10361d = this.f37912x;
        if (c10361d != null) {
            return c10361d;
        }
        C10361d<K, V> c10361d2 = new C10361d<>(this);
        this.f37912x = c10361d2;
        return c10361d2;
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
        return this.f37909j == map.size() && m14845f(map.entrySet());
    }

    /* JADX INFO: renamed from: f */
    public final boolean m14845f(Collection<?> m10) {
        C19981l.m26525g(m10, "m");
        for (Object obj : m10) {
            if (obj != null) {
                try {
                    if (!m14846h((Map.Entry) obj)) {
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
        int iM14848j = m14848j(obj);
        if (iM14848j < 0) {
            return null;
        }
        V[] vArr = this.f37902b;
        C19981l.m26522d(vArr);
        return vArr[iM14848j];
    }

    /* JADX INFO: renamed from: h */
    public final boolean m14846h(Map.Entry<? extends K, ? extends V> entry) {
        C19981l.m26525g(entry, "entry");
        int iM14848j = m14848j(entry.getKey());
        if (iM14848j < 0) {
            return false;
        }
        V[] vArr = this.f37902b;
        C19981l.m26522d(vArr);
        return C19981l.m26521c(vArr[iM14848j], entry.getValue());
    }

    @Override // java.util.Map
    public final int hashCode() {
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            int i11 = bVar.f37918b;
            C10360c<K, V> c10360c = bVar.f37917a;
            if (i11 >= c10360c.f37906f) {
                throw new NoSuchElementException();
            }
            bVar.f37918b = i11 + 1;
            bVar.f37919c = i11;
            K k10 = c10360c.f37901a[i11];
            int iHashCode = k10 != null ? k10.hashCode() : 0;
            V[] vArr = c10360c.f37902b;
            C19981l.m26522d(vArr);
            V v9 = vArr[bVar.f37919c];
            int iHashCode2 = v9 != null ? v9.hashCode() : 0;
            bVar.m14855b();
            i10 += iHashCode ^ iHashCode2;
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final void m14847i(int i10) {
        V[] vArr;
        K[] kArr = this.f37901a;
        int length = kArr.length;
        int i11 = this.f37906f;
        int i12 = length - i11;
        int i13 = i11 - this.f37909j;
        if (i12 < i10 && i12 + i13 >= i10 && i13 >= kArr.length / 4) {
            m14844d(true);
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
            C19981l.m26524f(kArr2, "copyOf(...)");
            this.f37901a = kArr2;
            V[] vArr2 = this.f37902b;
            if (vArr2 != null) {
                vArr = (V[]) Arrays.copyOf(vArr2, i15);
                C19981l.m26524f(vArr, "copyOf(...)");
            } else {
                vArr = null;
            }
            this.f37902b = vArr;
            int[] iArrCopyOf = Arrays.copyOf(this.f37903c, i15);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f37903c = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i15 >= 1 ? i15 : 1) * 3);
            if (iHighestOneBit > this.f37904d.length) {
                m14851m(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f37909j == 0;
    }

    /* JADX INFO: renamed from: j */
    public final int m14848j(K k10) {
        int iM14850l = m14850l(k10);
        int i10 = this.f37905e;
        while (true) {
            int i11 = this.f37904d[iM14850l];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (C19981l.m26521c(this.f37901a[i12], k10)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iM14850l = iM14850l == 0 ? this.f37904d.length - 1 : iM14850l - 1;
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m14849k(V v9) {
        int i10 = this.f37906f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f37903c[i10] >= 0) {
                V[] vArr = this.f37902b;
                C19981l.m26522d(vArr);
                if (C19981l.m26521c(vArr[i10], v9)) {
                    return i10;
                }
            }
        }
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        C10362e<K> c10362e = this.f37910k;
        if (c10362e != null) {
            return c10362e;
        }
        C10362e<K> c10362e2 = new C10362e<>(this);
        this.f37910k = c10362e2;
        return c10362e2;
    }

    /* JADX INFO: renamed from: l */
    public final int m14850l(K k10) {
        return ((k10 != null ? k10.hashCode() : 0) * (-1640531527)) >>> this.f37907g;
    }

    /* JADX INFO: renamed from: m */
    public final void m14851m(int i10) {
        int[] iArr;
        this.f37908h++;
        int i11 = 0;
        if (this.f37906f > this.f37909j) {
            m14844d(false);
        }
        this.f37904d = new int[i10];
        this.f37907g = Integer.numberOfLeadingZeros(i10) + 1;
        while (i11 < this.f37906f) {
            int i12 = i11 + 1;
            int iM14850l = m14850l(this.f37901a[i11]);
            int i13 = this.f37905e;
            while (true) {
                iArr = this.f37904d;
                if (iArr[iM14850l] == 0) {
                    break;
                }
                i13--;
                if (i13 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iM14850l = iM14850l == 0 ? iArr.length - 1 : iM14850l - 1;
            }
            iArr[iM14850l] = i12;
            this.f37903c[i11] = iM14850l;
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m14852o(int i10) {
        K[] kArr = this.f37901a;
        C19981l.m26525g(kArr, "<this>");
        kArr[i10] = null;
        V[] vArr = this.f37902b;
        if (vArr != null) {
            vArr[i10] = null;
        }
        int length = this.f37903c[i10];
        int i11 = this.f37905e * 2;
        int length2 = this.f37904d.length / 2;
        if (i11 > length2) {
            i11 = length2;
        }
        int i12 = i11;
        int i13 = 0;
        int i14 = length;
        do {
            length = length == 0 ? this.f37904d.length - 1 : length - 1;
            i13++;
            if (i13 > this.f37905e) {
                this.f37904d[i14] = 0;
            } else {
                int[] iArr = this.f37904d;
                int i15 = iArr[length];
                if (i15 == 0) {
                    iArr[i14] = 0;
                } else {
                    if (i15 < 0) {
                        iArr[i14] = -1;
                    } else {
                        int i16 = i15 - 1;
                        int iM14850l = m14850l(this.f37901a[i16]) - length;
                        int[] iArr2 = this.f37904d;
                        if ((iM14850l & (iArr2.length - 1)) >= i13) {
                            iArr2[i14] = i15;
                            this.f37903c[i16] = i14;
                        }
                        i12--;
                    }
                    i14 = length;
                    i13 = 0;
                    i12--;
                }
            }
            this.f37903c[i10] = -1;
            this.f37909j--;
            this.f37908h++;
        } while (i12 >= 0);
        this.f37904d[i14] = -1;
        this.f37903c[i10] = -1;
        this.f37909j--;
        this.f37908h++;
    }

    @Override // java.util.Map
    public final V put(K k10, V v9) {
        m14843c();
        int iM14841a = m14841a(k10);
        V[] vArr = this.f37902b;
        if (vArr == null) {
            int length = this.f37901a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            vArr = (V[]) new Object[length];
            this.f37902b = vArr;
        }
        if (iM14841a >= 0) {
            vArr[iM14841a] = v9;
            return null;
        }
        int i10 = (-iM14841a) - 1;
        V v10 = vArr[i10];
        vArr[i10] = v9;
        return v10;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> from) {
        C19981l.m26525g(from, "from");
        m14843c();
        Set<Map.Entry<? extends K, ? extends V>> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        m14847i(setEntrySet.size());
        for (Map.Entry<? extends K, ? extends V> entry : setEntrySet) {
            int iM14841a = m14841a(entry.getKey());
            V[] vArr = this.f37902b;
            if (vArr == null) {
                int length = this.f37901a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                vArr = (V[]) new Object[length];
                this.f37902b = vArr;
            }
            if (iM14841a >= 0) {
                vArr[iM14841a] = entry.getValue();
            } else {
                int i10 = (-iM14841a) - 1;
                if (!C19981l.m26521c(entry.getValue(), vArr[i10])) {
                    vArr[i10] = entry.getValue();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V remove(Object obj) {
        m14843c();
        int iM14848j = m14848j(obj);
        if (iM14848j < 0) {
            return null;
        }
        V[] vArr = this.f37902b;
        C19981l.m26522d(vArr);
        V v9 = vArr[iM14848j];
        m14852o(iM14848j);
        return v9;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f37909j;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.f37909j * 3) + 2);
        sb2.append("{");
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            int i11 = bVar.f37918b;
            C10360c<K, V> c10360c = bVar.f37917a;
            if (i11 >= c10360c.f37906f) {
                throw new NoSuchElementException();
            }
            bVar.f37918b = i11 + 1;
            bVar.f37919c = i11;
            K k10 = c10360c.f37901a[i11];
            if (k10 == c10360c) {
                sb2.append("(this Map)");
            } else {
                sb2.append(k10);
            }
            sb2.append('=');
            V[] vArr = c10360c.f37902b;
            C19981l.m26522d(vArr);
            V v9 = vArr[bVar.f37919c];
            if (v9 == c10360c) {
                sb2.append("(this Map)");
            } else {
                sb2.append(v9);
            }
            bVar.m14855b();
            i10++;
        }
        sb2.append("}");
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        C10363f<V> c10363f = this.f37911l;
        if (c10363f != null) {
            return c10363f;
        }
        C10363f<V> c10363f2 = new C10363f<>(this);
        this.f37911l = c10363f2;
        return c10363f2;
    }

    public C10360c(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        K[] kArr = (K[]) new Object[i10];
        int[] iArr = new int[i10];
        int iHighestOneBit = Integer.highestOneBit((i10 < 1 ? 1 : i10) * 3);
        this.f37901a = kArr;
        this.f37902b = null;
        this.f37903c = iArr;
        this.f37904d = new int[iHighestOneBit];
        this.f37905e = 2;
        this.f37906f = 0;
        this.f37907g = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
