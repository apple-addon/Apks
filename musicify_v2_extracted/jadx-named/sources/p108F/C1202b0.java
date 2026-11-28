package p108F;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p087E.C0911a;
import p129G.C1476a;

/* JADX INFO: renamed from: F.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1202b0<K, V> {

    /* JADX INFO: renamed from: a */
    public int[] f3598a;

    /* JADX INFO: renamed from: b */
    public Object[] f3599b;

    /* JADX INFO: renamed from: c */
    public int f3600c;

    public C1202b0() {
        this(0);
    }

    /* JADX INFO: renamed from: a */
    public final int m2090a(V v9) {
        int i10 = this.f3600c * 2;
        Object[] objArr = this.f3599b;
        if (v9 == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (v9.equals(objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public final void m2091b(int i10) {
        int i11 = this.f3600c;
        int[] iArr = this.f3598a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f3598a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3599b, i10 * 2);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            this.f3599b = objArrCopyOf;
        }
        if (this.f3600c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m2092c(int i10, Object obj) {
        int i11 = this.f3600c;
        if (i11 == 0) {
            return -1;
        }
        int iM2526a = C1476a.m2526a(i11, i10, this.f3598a);
        if (iM2526a < 0 || C19981l.m26521c(obj, this.f3599b[iM2526a << 1])) {
            return iM2526a;
        }
        int i12 = iM2526a + 1;
        while (i12 < i11 && this.f3598a[i12] == i10) {
            if (C19981l.m26521c(obj, this.f3599b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iM2526a - 1; i13 >= 0 && this.f3598a[i13] == i10; i13--) {
            if (C19981l.m26521c(obj, this.f3599b[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    public void clear() {
        if (this.f3600c > 0) {
            this.f3598a = C1476a.f4545a;
            this.f3599b = C1476a.f4547c;
            this.f3600c = 0;
        }
        if (this.f3600c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(K k10) {
        return m2093d(k10) >= 0;
    }

    public boolean containsValue(V v9) {
        return m2090a(v9) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m2093d(K k10) {
        return k10 == null ? m2094f() : m2092c(k10.hashCode(), k10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C1202b0) {
                int i10 = this.f3600c;
                if (i10 != ((C1202b0) obj).f3600c) {
                    return false;
                }
                C1202b0 c1202b0 = (C1202b0) obj;
                for (int i11 = 0; i11 < i10; i11++) {
                    K kM2095h = m2095h(i11);
                    V vM2099l = m2099l(i11);
                    Object obj2 = c1202b0.get(kM2095h);
                    if (vM2099l == null) {
                        if (obj2 != null || !c1202b0.containsKey(kM2095h)) {
                            return false;
                        }
                    } else if (!vM2099l.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f3600c != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f3600c;
            for (int i13 = 0; i13 < i12; i13++) {
                K kM2095h2 = m2095h(i13);
                V vM2099l2 = m2099l(i13);
                Object obj3 = ((Map) obj).get(kM2095h2);
                if (vM2099l2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(kM2095h2)) {
                        return false;
                    }
                } else if (!vM2099l2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m2094f() {
        int i10 = this.f3600c;
        if (i10 == 0) {
            return -1;
        }
        int iM2526a = C1476a.m2526a(i10, 0, this.f3598a);
        if (iM2526a < 0 || this.f3599b[iM2526a << 1] == null) {
            return iM2526a;
        }
        int i11 = iM2526a + 1;
        while (i11 < i10 && this.f3598a[i11] == 0) {
            if (this.f3599b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iM2526a - 1; i12 >= 0 && this.f3598a[i12] == 0; i12--) {
            if (this.f3599b[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public V get(K k10) {
        int iM2093d = m2093d(k10);
        if (iM2093d >= 0) {
            return (V) this.f3599b[(iM2093d << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V getOrDefault(Object obj, V v9) {
        int iM2093d = m2093d(obj);
        return iM2093d >= 0 ? (V) this.f3599b[(iM2093d << 1) + 1] : v9;
    }

    /* JADX INFO: renamed from: h */
    public final K m2095h(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f3600c) {
            z10 = true;
        }
        if (z10) {
            return (K) this.f3599b[i10 << 1];
        }
        C0911a.m1579l("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public int hashCode() {
        int[] iArr = this.f3598a;
        Object[] objArr = this.f3599b;
        int i10 = this.f3600c;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public void mo2096i(C1199a map) {
        C19981l.m26525g(map, "map");
        int i10 = map.f3600c;
        m2091b(this.f3600c + i10);
        if (this.f3600c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(map.m2095h(i11), map.m2099l(i11));
            }
        } else if (i10 > 0) {
            C20236f0.m26724f(0, 0, i10, map.f3598a, this.f3598a);
            C20236f0.m26725g(0, 0, i10 << 1, map.f3599b, this.f3599b);
            this.f3600c = i10;
        }
    }

    public final boolean isEmpty() {
        return this.f3600c <= 0;
    }

    /* JADX INFO: renamed from: j */
    public V mo2097j(int i10) {
        if (!(i10 >= 0 && i10 < this.f3600c)) {
            C0911a.m1579l("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        Object[] objArr = this.f3599b;
        int i11 = i10 << 1;
        V v9 = (V) objArr[i11 + 1];
        int i12 = this.f3600c;
        if (i12 <= 1) {
            clear();
            return v9;
        }
        int i13 = i12 - 1;
        int[] iArr = this.f3598a;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                C20236f0.m26724f(i10, i14, i12, iArr, iArr);
                Object[] objArr2 = this.f3599b;
                C20236f0.m26725g(i11, i14 << 1, i12 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f3599b;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i16);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f3598a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3599b, i16 << 1);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            this.f3599b = objArrCopyOf;
            if (i12 != this.f3600c) {
                throw new ConcurrentModificationException();
            }
            if (i10 > 0) {
                C20236f0.m26724f(0, 0, i10, iArr, this.f3598a);
                C20236f0.m26725g(0, 0, i11, objArr, this.f3599b);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                C20236f0.m26724f(i10, i17, i12, iArr, this.f3598a);
                C20236f0.m26725g(i11, i17 << 1, i12 << 1, objArr, this.f3599b);
            }
        }
        if (i12 != this.f3600c) {
            throw new ConcurrentModificationException();
        }
        this.f3600c = i13;
        return v9;
    }

    /* JADX INFO: renamed from: k */
    public V mo2098k(int i10, V v9) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f3600c) {
            z10 = true;
        }
        if (!z10) {
            C0911a.m1579l("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f3599b;
        V v10 = (V) objArr[i11];
        objArr[i11] = v9;
        return v10;
    }

    /* JADX INFO: renamed from: l */
    public final V m2099l(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f3600c) {
            z10 = true;
        }
        if (z10) {
            return (V) this.f3599b[(i10 << 1) + 1];
        }
        C0911a.m1579l("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public V put(K k10, V v9) {
        int i10 = this.f3600c;
        int iHashCode = k10 != null ? k10.hashCode() : 0;
        int iM2092c = k10 != null ? m2092c(iHashCode, k10) : m2094f();
        if (iM2092c >= 0) {
            int i11 = (iM2092c << 1) + 1;
            Object[] objArr = this.f3599b;
            V v10 = (V) objArr[i11];
            objArr[i11] = v9;
            return v10;
        }
        int i12 = ~iM2092c;
        int[] iArr = this.f3598a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            this.f3598a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3599b, i13 << 1);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            this.f3599b = objArrCopyOf;
            if (i10 != this.f3600c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f3598a;
            int i14 = i12 + 1;
            C20236f0.m26724f(i14, i12, i10, iArr2, iArr2);
            Object[] objArr2 = this.f3599b;
            C20236f0.m26725g(i14 << 1, i12 << 1, this.f3600c << 1, objArr2, objArr2);
        }
        int i15 = this.f3600c;
        if (i10 == i15) {
            int[] iArr3 = this.f3598a;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.f3599b;
                int i16 = i12 << 1;
                objArr3[i16] = k10;
                objArr3[i16 + 1] = v9;
                this.f3600c = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final V putIfAbsent(K k10, V v9) {
        V v10 = get(k10);
        return v10 == null ? put(k10, v9) : v10;
    }

    public V remove(K k10) {
        int iM2093d = m2093d(k10);
        if (iM2093d >= 0) {
            return mo2097j(iM2093d);
        }
        return null;
    }

    public final V replace(K k10, V v9) {
        int iM2093d = m2093d(k10);
        if (iM2093d >= 0) {
            return mo2098k(iM2093d, v9);
        }
        return null;
    }

    public final int size() {
        return this.f3600c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3600c * 28);
        sb2.append('{');
        int i10 = this.f3600c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            K kM2095h = m2095h(i11);
            if (kM2095h != sb2) {
                sb2.append(kM2095h);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            V vM2099l = m2099l(i11);
            if (vM2099l != sb2) {
                sb2.append(vM2099l);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    public C1202b0(int i10) {
        this.f3598a = i10 == 0 ? C1476a.f4545a : new int[i10];
        this.f3599b = i10 == 0 ? C1476a.f4547c : new Object[i10 << 1];
    }

    public final boolean remove(K k10, V v9) {
        int iM2093d = m2093d(k10);
        if (iM2093d < 0 || !C19981l.m26521c(v9, m2099l(iM2093d))) {
            return false;
        }
        mo2097j(iM2093d);
        return true;
    }

    public final boolean replace(K k10, V v9, V v10) {
        int iM2093d = m2093d(k10);
        if (iM2093d < 0 || !C19981l.m26521c(v9, m2099l(iM2093d))) {
            return false;
        }
        mo2098k(iM2093d, v10);
        return true;
    }
}
