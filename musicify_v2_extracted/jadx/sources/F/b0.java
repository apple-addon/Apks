package F;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f3589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3590c;

    public b0() {
        this(0);
    }

    public final int a(V v9) {
        int i10 = this.f3590c * 2;
        Object[] objArr = this.f3589b;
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

    public final void b(int i10) {
        int i11 = this.f3590c;
        int[] iArr = this.f3588a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            this.f3588a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3589b, i10 * 2);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            this.f3589b = objArrCopyOf;
        }
        if (this.f3590c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i10, Object obj) {
        int i11 = this.f3590c;
        if (i11 == 0) {
            return -1;
        }
        int iA = G.a.a(i11, i10, this.f3588a);
        if (iA < 0 || kotlin.jvm.internal.l.c(obj, this.f3589b[iA << 1])) {
            return iA;
        }
        int i12 = iA + 1;
        while (i12 < i11 && this.f3588a[i12] == i10) {
            if (kotlin.jvm.internal.l.c(obj, this.f3589b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iA - 1; i13 >= 0 && this.f3588a[i13] == i10; i13--) {
            if (kotlin.jvm.internal.l.c(obj, this.f3589b[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    public void clear() {
        if (this.f3590c > 0) {
            this.f3588a = G.a.f4525a;
            this.f3589b = G.a.f4527c;
            this.f3590c = 0;
        }
        if (this.f3590c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(K k10) {
        return d(k10) >= 0;
    }

    public boolean containsValue(V v9) {
        return a(v9) >= 0;
    }

    public final int d(K k10) {
        return k10 == null ? f() : c(k10.hashCode(), k10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof b0) {
                int i10 = this.f3590c;
                if (i10 != ((b0) obj).f3590c) {
                    return false;
                }
                b0 b0Var = (b0) obj;
                for (int i11 = 0; i11 < i10; i11++) {
                    K kH = h(i11);
                    V vL = l(i11);
                    Object obj2 = b0Var.get(kH);
                    if (vL == null) {
                        if (obj2 != null || !b0Var.containsKey(kH)) {
                            return false;
                        }
                    } else if (!vL.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f3590c != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f3590c;
            for (int i13 = 0; i13 < i12; i13++) {
                K kH2 = h(i13);
                V vL2 = l(i13);
                Object obj3 = ((Map) obj).get(kH2);
                if (vL2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(kH2)) {
                        return false;
                    }
                } else if (!vL2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int f() {
        int i10 = this.f3590c;
        if (i10 == 0) {
            return -1;
        }
        int iA = G.a.a(i10, 0, this.f3588a);
        if (iA < 0 || this.f3589b[iA << 1] == null) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f3588a[i11] == 0) {
            if (this.f3589b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f3588a[i12] == 0; i12--) {
            if (this.f3589b[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public V get(K k10) {
        int iD = d(k10);
        if (iD >= 0) {
            return (V) this.f3589b[(iD << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V getOrDefault(Object obj, V v9) {
        int iD = d(obj);
        return iD >= 0 ? (V) this.f3589b[(iD << 1) + 1] : v9;
    }

    public final K h(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f3590c) {
            z10 = true;
        }
        if (z10) {
            return (K) this.f3589b[i10 << 1];
        }
        E.a.l("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public int hashCode() {
        int[] iArr = this.f3588a;
        Object[] objArr = this.f3589b;
        int i10 = this.f3590c;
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

    public void i(C1093a map) {
        kotlin.jvm.internal.l.g(map, "map");
        int i10 = map.f3590c;
        b(this.f3590c + i10);
        if (this.f3590c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(map.h(i11), map.l(i11));
            }
        } else if (i10 > 0) {
            C5335f0.f(0, 0, i10, map.f3588a, this.f3588a);
            C5335f0.g(0, 0, i10 << 1, map.f3589b, this.f3589b);
            this.f3590c = i10;
        }
    }

    public final boolean isEmpty() {
        return this.f3590c <= 0;
    }

    public V j(int i10) {
        if (!(i10 >= 0 && i10 < this.f3590c)) {
            E.a.l("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        Object[] objArr = this.f3589b;
        int i11 = i10 << 1;
        V v9 = (V) objArr[i11 + 1];
        int i12 = this.f3590c;
        if (i12 <= 1) {
            clear();
            return v9;
        }
        int i13 = i12 - 1;
        int[] iArr = this.f3588a;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                C5335f0.f(i10, i14, i12, iArr, iArr);
                Object[] objArr2 = this.f3589b;
                C5335f0.g(i11, i14 << 1, i12 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f3589b;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i16);
            kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            this.f3588a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3589b, i16 << 1);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            this.f3589b = objArrCopyOf;
            if (i12 != this.f3590c) {
                throw new ConcurrentModificationException();
            }
            if (i10 > 0) {
                C5335f0.f(0, 0, i10, iArr, this.f3588a);
                C5335f0.g(0, 0, i11, objArr, this.f3589b);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                C5335f0.f(i10, i17, i12, iArr, this.f3588a);
                C5335f0.g(i11, i17 << 1, i12 << 1, objArr, this.f3589b);
            }
        }
        if (i12 != this.f3590c) {
            throw new ConcurrentModificationException();
        }
        this.f3590c = i13;
        return v9;
    }

    public V k(int i10, V v9) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f3590c) {
            z10 = true;
        }
        if (!z10) {
            E.a.l("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f3589b;
        V v10 = (V) objArr[i11];
        objArr[i11] = v9;
        return v10;
    }

    public final V l(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f3590c) {
            z10 = true;
        }
        if (z10) {
            return (V) this.f3589b[(i10 << 1) + 1];
        }
        E.a.l("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public V put(K k10, V v9) {
        int i10 = this.f3590c;
        int iHashCode = k10 != null ? k10.hashCode() : 0;
        int iC = k10 != null ? c(iHashCode, k10) : f();
        if (iC >= 0) {
            int i11 = (iC << 1) + 1;
            Object[] objArr = this.f3589b;
            V v10 = (V) objArr[i11];
            objArr[i11] = v9;
            return v10;
        }
        int i12 = ~iC;
        int[] iArr = this.f3588a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            this.f3588a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f3589b, i13 << 1);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            this.f3589b = objArrCopyOf;
            if (i10 != this.f3590c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f3588a;
            int i14 = i12 + 1;
            C5335f0.f(i14, i12, i10, iArr2, iArr2);
            Object[] objArr2 = this.f3589b;
            C5335f0.g(i14 << 1, i12 << 1, this.f3590c << 1, objArr2, objArr2);
        }
        int i15 = this.f3590c;
        if (i10 == i15) {
            int[] iArr3 = this.f3588a;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.f3589b;
                int i16 = i12 << 1;
                objArr3[i16] = k10;
                objArr3[i16 + 1] = v9;
                this.f3590c = i15 + 1;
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
        int iD = d(k10);
        if (iD >= 0) {
            return j(iD);
        }
        return null;
    }

    public final V replace(K k10, V v9) {
        int iD = d(k10);
        if (iD >= 0) {
            return k(iD, v9);
        }
        return null;
    }

    public final int size() {
        return this.f3590c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3590c * 28);
        sb2.append('{');
        int i10 = this.f3590c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            K kH = h(i11);
            if (kH != sb2) {
                sb2.append(kH);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            V vL = l(i11);
            if (vL != sb2) {
                sb2.append(vL);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public b0(int i10) {
        this.f3588a = i10 == 0 ? G.a.f4525a : new int[i10];
        this.f3589b = i10 == 0 ? G.a.f4527c : new Object[i10 << 1];
    }

    public final boolean remove(K k10, V v9) {
        int iD = d(k10);
        if (iD < 0 || !kotlin.jvm.internal.l.c(v9, l(iD))) {
            return false;
        }
        j(iD);
        return true;
    }

    public final boolean replace(K k10, V v9, V v10) {
        int iD = d(k10);
        if (iD < 0 || !kotlin.jvm.internal.l.c(v9, l(iD))) {
            return false;
        }
        k(iD, v10);
        return true;
    }
}
