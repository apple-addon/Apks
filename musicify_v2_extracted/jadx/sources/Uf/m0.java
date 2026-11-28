package Uf;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0<K, V> extends G<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m0 f22823g = new m0(0, null, new Object[0]);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f22824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f22825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f22826f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends L<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient G<K, V> f22827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient Object[] f22828e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final transient int f22829f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final transient int f22830g;

        /* JADX INFO: renamed from: Uf.m0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0240a extends E<Map.Entry<K, V>> {
            public C0240a() {
            }

            @Override // java.util.List
            public final Object get(int i10) {
                a aVar = a.this;
                F3.m.s(i10, aVar.f22830g);
                int i11 = i10 * 2;
                int i12 = aVar.f22829f;
                Object[] objArr = aVar.f22828e;
                Object obj = objArr[i11 + i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i11 + (i12 ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // Uf.C
            public final boolean q() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return a.this.f22830g;
            }
        }

        public a(G<K, V> g10, Object[] objArr, int i10, int i11) {
            this.f22827d = g10;
            this.f22828e = objArr;
            this.f22829f = i10;
            this.f22830g = i11;
        }

        @Override // Uf.L
        public final E<Map.Entry<K, V>> A() {
            return new C0240a();
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f22827d.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // Uf.C
        public final int e(int i10, Object[] objArr) {
            return d().e(i10, objArr);
        }

        @Override // Uf.C
        public final boolean q() {
            return true;
        }

        @Override // Uf.L, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: r */
        public final z0<Map.Entry<K, V>> iterator() {
            return d().listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f22830g;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<K> extends L<K> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient G<K, ?> f22832d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient c f22833e;

        public b(G g10, c cVar) {
            this.f22832d = g10;
            this.f22833e = cVar;
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return this.f22832d.get(obj) != null;
        }

        @Override // Uf.L, Uf.C
        public final E<K> d() {
            return this.f22833e;
        }

        @Override // Uf.C
        public final int e(int i10, Object[] objArr) {
            return this.f22833e.e(i10, objArr);
        }

        @Override // Uf.C
        public final boolean q() {
            return true;
        }

        @Override // Uf.L, Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: r */
        public final z0<K> iterator() {
            return this.f22833e.listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f22832d.size();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends E<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient Object[] f22834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient int f22835d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient int f22836e;

        public c(Object[] objArr, int i10, int i11) {
            this.f22834c = objArr;
            this.f22835d = i10;
            this.f22836e = i11;
        }

        @Override // java.util.List
        public final Object get(int i10) {
            F3.m.s(i10, this.f22836e);
            Object obj = this.f22834c[(i10 * 2) + this.f22835d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // Uf.C
        public final boolean q() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f22836e;
        }
    }

    public m0(int i10, Object obj, Object[] objArr) {
        this.f22824d = obj;
        this.f22825e = objArr;
        this.f22826f = i10;
    }

    public static <K, V> m0<K, V> j(int i10, Object[] objArr, G.a<K, V> aVar) {
        if (i10 == 0) {
            return f22823g;
        }
        if (i10 == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            return new m0<>(1, null, objArr);
        }
        F3.m.v(i10, objArr.length >> 1);
        Object objK = k(objArr, i10, L.s(i10), 0);
        if (objK instanceof Object[]) {
            Object[] objArr2 = (Object[]) objK;
            G.a.C0235a c0235a = (G.a.C0235a) objArr2[2];
            if (aVar == null) {
                throw c0235a.a();
            }
            aVar.f22681c = c0235a;
            Object obj = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objK = obj;
            i10 = iIntValue;
        }
        return new m0<>(i10, objK, objArr);
    }

    public static Object k(Object[] objArr, int i10, int i11, int i12) {
        G.a.C0235a c0235a = null;
        if (i10 == 1) {
            Objects.requireNonNull(objArr[i12]);
            Objects.requireNonNull(objArr[i12 ^ 1]);
            return null;
        }
        int i13 = i11 - 1;
        int i14 = 0;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i15 = 0;
            while (i14 < i10) {
                int i16 = (i14 * 2) + i12;
                int i17 = (i15 * 2) + i12;
                Object obj = objArr[i16];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i16 ^ 1];
                Objects.requireNonNull(obj2);
                int iN = Bd.c.n(obj.hashCode());
                while (true) {
                    int i18 = iN & i13;
                    int i19 = bArr[i18] & 255;
                    if (i19 == 255) {
                        bArr[i18] = (byte) i17;
                        if (i15 < i14) {
                            objArr[i17] = obj;
                            objArr[i17 ^ 1] = obj2;
                        }
                        i15++;
                        break;
                    }
                    if (obj.equals(objArr[i19])) {
                        int i20 = i19 ^ 1;
                        Object obj3 = objArr[i20];
                        Objects.requireNonNull(obj3);
                        c0235a = new G.a.C0235a(obj, obj2, obj3);
                        objArr[i20] = obj2;
                        break;
                    }
                    iN = i18 + 1;
                }
                i14++;
            }
            return i15 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i15), c0235a};
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i21 = 0;
            while (i14 < i10) {
                int i22 = (i14 * 2) + i12;
                int i23 = (i21 * 2) + i12;
                Object obj4 = objArr[i22];
                Objects.requireNonNull(obj4);
                Object obj5 = objArr[i22 ^ 1];
                Objects.requireNonNull(obj5);
                int iN2 = Bd.c.n(obj4.hashCode());
                while (true) {
                    int i24 = iN2 & i13;
                    int i25 = sArr[i24] & 65535;
                    if (i25 == 65535) {
                        sArr[i24] = (short) i23;
                        if (i21 < i14) {
                            objArr[i23] = obj4;
                            objArr[i23 ^ 1] = obj5;
                        }
                        i21++;
                        break;
                    }
                    if (obj4.equals(objArr[i25])) {
                        int i26 = i25 ^ 1;
                        Object obj6 = objArr[i26];
                        Objects.requireNonNull(obj6);
                        c0235a = new G.a.C0235a(obj4, obj5, obj6);
                        objArr[i26] = obj5;
                        break;
                    }
                    iN2 = i24 + 1;
                }
                i14++;
            }
            return i21 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i21), c0235a};
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        int i27 = 0;
        while (i14 < i10) {
            int i28 = (i14 * 2) + i12;
            int i29 = (i27 * 2) + i12;
            Object obj7 = objArr[i28];
            Objects.requireNonNull(obj7);
            Object obj8 = objArr[i28 ^ 1];
            Objects.requireNonNull(obj8);
            int iN3 = Bd.c.n(obj7.hashCode());
            while (true) {
                int i30 = iN3 & i13;
                int i31 = iArr[i30];
                if (i31 == -1) {
                    iArr[i30] = i29;
                    if (i27 < i14) {
                        objArr[i29] = obj7;
                        objArr[i29 ^ 1] = obj8;
                    }
                    i27++;
                    break;
                }
                if (obj7.equals(objArr[i31])) {
                    int i32 = i31 ^ 1;
                    Object obj9 = objArr[i32];
                    Objects.requireNonNull(obj9);
                    c0235a = new G.a.C0235a(obj7, obj8, obj9);
                    objArr[i32] = obj8;
                    break;
                }
                iN3 = i30 + 1;
            }
            i14++;
        }
        return i27 == i10 ? iArr : new Object[]{iArr, Integer.valueOf(i27), c0235a};
    }

    public static Object l(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iN = Bd.c.n(obj2.hashCode());
            while (true) {
                int i12 = iN & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iN = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iN2 = Bd.c.n(obj2.hashCode());
            while (true) {
                int i14 = iN2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iN2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iN3 = Bd.c.n(obj2.hashCode());
            while (true) {
                int i16 = iN3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iN3 = i16 + 1;
            }
        }
    }

    @Override // Uf.G
    public final a c() {
        return new a(this, this.f22825e, 0, this.f22826f);
    }

    @Override // Uf.G
    public final b d() {
        return new b(this, new c(this.f22825e, 0, this.f22826f));
    }

    @Override // Uf.G
    public final C<V> f() {
        return new c(this.f22825e, 1, this.f22826f);
    }

    @Override // Uf.G, java.util.Map
    public final V get(Object obj) {
        V v9 = (V) l(this.f22824d, this.f22825e, this.f22826f, 0, obj);
        if (v9 == null) {
            return null;
        }
        return v9;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f22826f;
    }
}
