package p434Uf;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import p035Bd.C0354c;
import p112F3.C1255m;

/* JADX INFO: renamed from: Uf.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6811m0<K, V> extends AbstractC6767G<K, V> {

    /* JADX INFO: renamed from: g */
    public static final C6811m0 f23115g = new C6811m0(0, null, new Object[0]);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: d */
    public final transient Object f23116d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f23117e;

    /* JADX INFO: renamed from: f */
    public final transient int f23118f;

    /* JADX INFO: renamed from: Uf.m0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends AbstractC6772L<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: d */
        public final transient AbstractC6767G<K, V> f23119d;

        /* JADX INFO: renamed from: e */
        public final transient Object[] f23120e;

        /* JADX INFO: renamed from: f */
        public final transient int f23121f;

        /* JADX INFO: renamed from: g */
        public final transient int f23122g;

        /* JADX INFO: renamed from: Uf.m0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C26044a extends AbstractC6765E<Map.Entry<K, V>> {
            public C26044a() {
            }

            @Override // java.util.List
            public final Object get(int i10) {
                a aVar = a.this;
                C1255m.m2205s(i10, aVar.f23122g);
                int i11 = i10 * 2;
                int i12 = aVar.f23121f;
                Object[] objArr = aVar.f23120e;
                Object obj = objArr[i11 + i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i11 + (i12 ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // p434Uf.AbstractC6763C
            /* JADX INFO: renamed from: q */
            public final boolean mo9109q() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return a.this.f23122g;
            }
        }

        public a(AbstractC6767G<K, V> abstractC6767G, Object[] objArr, int i10, int i11) {
            this.f23119d = abstractC6767G;
            this.f23120e = objArr;
            this.f23121f = i10;
            this.f23122g = i11;
        }

        @Override // p434Uf.AbstractC6772L
        /* JADX INFO: renamed from: A */
        public final AbstractC6765E<Map.Entry<K, V>> mo9154A() {
            return new C26044a();
        }

        @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f23119d.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: e */
        public final int mo9105e(int i10, Object[] objArr) {
            return mo9104d().mo9105e(i10, objArr);
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: q */
        public final boolean mo9109q() {
            return true;
        }

        @Override // p434Uf.AbstractC6772L, p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: r */
        public final AbstractC6837z0<Map.Entry<K, V>> iterator() {
            return mo9104d().listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f23122g;
        }
    }

    /* JADX INFO: renamed from: Uf.m0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<K> extends AbstractC6772L<K> {

        /* JADX INFO: renamed from: d */
        public final transient AbstractC6767G<K, ?> f23124d;

        /* JADX INFO: renamed from: e */
        public final transient c f23125e;

        public b(AbstractC6767G abstractC6767G, c cVar) {
            this.f23124d = abstractC6767G;
            this.f23125e = cVar;
        }

        @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return this.f23124d.get(obj) != null;
        }

        @Override // p434Uf.AbstractC6772L, p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: d */
        public final AbstractC6765E<K> mo9104d() {
            return this.f23125e;
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: e */
        public final int mo9105e(int i10, Object[] objArr) {
            return this.f23125e.mo9105e(i10, objArr);
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: q */
        public final boolean mo9109q() {
            return true;
        }

        @Override // p434Uf.AbstractC6772L, p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: r */
        public final AbstractC6837z0<K> iterator() {
            return this.f23125e.listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f23124d.size();
        }
    }

    /* JADX INFO: renamed from: Uf.m0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC6765E<Object> {

        /* JADX INFO: renamed from: c */
        public final transient Object[] f23126c;

        /* JADX INFO: renamed from: d */
        public final transient int f23127d;

        /* JADX INFO: renamed from: e */
        public final transient int f23128e;

        public c(Object[] objArr, int i10, int i11) {
            this.f23126c = objArr;
            this.f23127d = i10;
            this.f23128e = i11;
        }

        @Override // java.util.List
        public final Object get(int i10) {
            C1255m.m2205s(i10, this.f23128e);
            Object obj = this.f23126c[(i10 * 2) + this.f23127d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: q */
        public final boolean mo9109q() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f23128e;
        }
    }

    public C6811m0(int i10, Object obj, Object[] objArr) {
        this.f23116d = obj;
        this.f23117e = objArr;
        this.f23118f = i10;
    }

    /* JADX INFO: renamed from: j */
    public static <K, V> C6811m0<K, V> m9199j(int i10, Object[] objArr, AbstractC6767G.a<K, V> aVar) {
        if (i10 == 0) {
            return f23115g;
        }
        if (i10 == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            return new C6811m0<>(1, null, objArr);
        }
        C1255m.m2208v(i10, objArr.length >> 1);
        Object objM9200k = m9200k(objArr, i10, AbstractC6772L.m9151s(i10), 0);
        if (objM9200k instanceof Object[]) {
            Object[] objArr2 = (Object[]) objM9200k;
            AbstractC6767G.a.C26041a c26041a = (AbstractC6767G.a.C26041a) objArr2[2];
            if (aVar == null) {
                throw c26041a.m9137a();
            }
            aVar.f22973c = c26041a;
            Object obj = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objM9200k = obj;
            i10 = iIntValue;
        }
        return new C6811m0<>(i10, objM9200k, objArr);
    }

    /* JADX INFO: renamed from: k */
    public static Object m9200k(Object[] objArr, int i10, int i11, int i12) {
        AbstractC6767G.a.C26041a c26041a = null;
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
                int iM570n = C0354c.m570n(obj.hashCode());
                while (true) {
                    int i18 = iM570n & i13;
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
                        c26041a = new AbstractC6767G.a.C26041a(obj, obj2, obj3);
                        objArr[i20] = obj2;
                        break;
                    }
                    iM570n = i18 + 1;
                }
                i14++;
            }
            return i15 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i15), c26041a};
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
                int iM570n2 = C0354c.m570n(obj4.hashCode());
                while (true) {
                    int i24 = iM570n2 & i13;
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
                        c26041a = new AbstractC6767G.a.C26041a(obj4, obj5, obj6);
                        objArr[i26] = obj5;
                        break;
                    }
                    iM570n2 = i24 + 1;
                }
                i14++;
            }
            return i21 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i21), c26041a};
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
            int iM570n3 = C0354c.m570n(obj7.hashCode());
            while (true) {
                int i30 = iM570n3 & i13;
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
                    c26041a = new AbstractC6767G.a.C26041a(obj7, obj8, obj9);
                    objArr[i32] = obj8;
                    break;
                }
                iM570n3 = i30 + 1;
            }
            i14++;
        }
        return i27 == i10 ? iArr : new Object[]{iArr, Integer.valueOf(i27), c26041a};
    }

    /* JADX INFO: renamed from: l */
    public static Object m9201l(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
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
            int iM570n = C0354c.m570n(obj2.hashCode());
            while (true) {
                int i12 = iM570n & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iM570n = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iM570n2 = C0354c.m570n(obj2.hashCode());
            while (true) {
                int i14 = iM570n2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iM570n2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iM570n3 = C0354c.m570n(obj2.hashCode());
            while (true) {
                int i16 = iM570n3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iM570n3 = i16 + 1;
            }
        }
    }

    @Override // p434Uf.AbstractC6767G
    /* JADX INFO: renamed from: c */
    public final a mo9133c() {
        return new a(this, this.f23117e, 0, this.f23118f);
    }

    @Override // p434Uf.AbstractC6767G
    /* JADX INFO: renamed from: d */
    public final b mo9134d() {
        return new b(this, new c(this.f23117e, 0, this.f23118f));
    }

    @Override // p434Uf.AbstractC6767G
    /* JADX INFO: renamed from: f */
    public final AbstractC6763C<V> mo9093f() {
        return new c(this.f23117e, 1, this.f23118f);
    }

    @Override // p434Uf.AbstractC6767G, java.util.Map
    public final V get(Object obj) {
        V v9 = (V) m9201l(this.f23116d, this.f23117e, this.f23118f, 0, obj);
        if (v9 == null) {
            return null;
        }
        return v9;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f23118f;
    }
}
