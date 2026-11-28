package p232Kj;

import bi.AbstractC10052D;
import com.apple.android.music.library3.C12947Q0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p152H1.C1878n;
import p272Mj.C3768a;
import p803oi.InterfaceC21237p;
import p902ui.C23533d;
import p902ui.C23534e;
import p902ui.C23539j;

/* JADX INFO: renamed from: Kj.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3400s<K, V> {

    /* JADX INFO: renamed from: e */
    public static final C3400s f11425e = new C3400s(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a */
    public int f11426a;

    /* JADX INFO: renamed from: b */
    public int f11427b;

    /* JADX INFO: renamed from: c */
    public final C1878n f11428c;

    /* JADX INFO: renamed from: d */
    public Object[] f11429d;

    /* JADX INFO: renamed from: Kj.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K, V> {

        /* JADX INFO: renamed from: a */
        public C3400s<K, V> f11430a;

        /* JADX INFO: renamed from: b */
        public final int f11431b;

        public a(C3400s<K, V> node, int i10) {
            C19981l.m26525g(node, "node");
            this.f11430a = node;
            this.f11431b = i10;
        }
    }

    public C3400s(int i10, int i11, Object[] objArr, C1878n c1878n) {
        this.f11426a = i10;
        this.f11427b = i11;
        this.f11428c = c1878n;
        this.f11429d = objArr;
    }

    /* JADX INFO: renamed from: k */
    public static C3400s m5274k(int i10, Object obj, Object obj2, int i11, Object obj3, Object obj4, int i12, C1878n c1878n) {
        if (i12 > 30) {
            return new C3400s(0, 0, new Object[]{obj, obj2, obj3, obj4}, c1878n);
        }
        int iM16663A = C12947Q0.m16663A(i10, i12);
        int iM16663A2 = C12947Q0.m16663A(i11, i12);
        if (iM16663A != iM16663A2) {
            return new C3400s((1 << iM16663A) | (1 << iM16663A2), 0, iM16663A < iM16663A2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c1878n);
        }
        return new C3400s(0, 1 << iM16663A, new Object[]{m5274k(i10, obj, obj2, i11, obj3, obj4, i12 + 5, c1878n)}, c1878n);
    }

    /* JADX INFO: renamed from: a */
    public final Object[] m5275a(int i10, int i11, int i12, K k10, V v9, int i13, C1878n c1878n) {
        Object obj = this.f11429d[i10];
        C3400s c3400sM5274k = m5274k(obj != null ? obj.hashCode() : 0, obj, m5296w(i10), i12, k10, v9, i13 + 5, c1878n);
        int iM5294u = m5294u(i11);
        int i14 = iM5294u + 1;
        Object[] objArr = this.f11429d;
        Object[] objArr2 = new Object[objArr.length - 1];
        C20236f0.m26730l(0, i10, 6, objArr, objArr2);
        C20236f0.m26725g(i10, i10 + 2, i14, objArr, objArr2);
        objArr2[iM5294u - 1] = c3400sM5274k;
        C20236f0.m26725g(iM5294u, i14, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: b */
    public final int m5276b() {
        if (this.f11427b == 0) {
            return this.f11429d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f11426a);
        int length = this.f11429d.length;
        for (int i10 = iBitCount * 2; i10 < length; i10++) {
            iBitCount += m5293t(i10).m5276b();
        }
        return iBitCount;
    }

    /* JADX INFO: renamed from: c */
    public final int m5277c(Object obj) {
        C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, this.f11429d.length));
        int i10 = c23533dM29865m.f78732a;
        int i11 = c23533dM29865m.f78733b;
        int i12 = c23533dM29865m.f78734c;
        if ((i12 <= 0 || i10 > i11) && (i12 >= 0 || i11 > i10)) {
            return -1;
        }
        while (!C19981l.m26521c(obj, this.f11429d[i10])) {
            if (i10 == i11) {
                return -1;
            }
            i10 += i12;
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5278d(int i10, int i11, Object obj) {
        int iM16663A = 1 << C12947Q0.m16663A(i10, i11);
        if (m5283i(iM16663A)) {
            return C19981l.m26521c(obj, this.f11429d[m5280f(iM16663A)]);
        }
        if (!m5284j(iM16663A)) {
            return false;
        }
        C3400s<K, V> c3400sM5293t = m5293t(m5294u(iM16663A));
        if (i11 == 30) {
            return c3400sM5293t.m5277c(obj) != -1;
        }
        return c3400sM5293t.m5278d(i10, i11 + 5, obj);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5279e(C3400s<K, V> c3400s) {
        if (this == c3400s) {
            return true;
        }
        if (this.f11427b != c3400s.f11427b || this.f11426a != c3400s.f11426a) {
            return false;
        }
        int length = this.f11429d.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f11429d[i10] != c3400s.f11429d[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final int m5280f(int i10) {
        return Integer.bitCount(this.f11426a & (i10 - 1)) * 2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf A[LOOP:2: B:44:0x00be->B:48:0x00cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4 A[EDGE_INSN: B:62:0x00d4->B:51:0x00d4 BREAK  A[LOOP:1: B:35:0x0093->B:42:0x00b9], SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public final <K1, V1> boolean m5281g(C3400s<K1, V1> that, InterfaceC21237p<? super V, ? super V1, Boolean> equalityComparator) {
        int i10;
        int length;
        C19981l.m26525g(that, "that");
        C19981l.m26525g(equalityComparator, "equalityComparator");
        if (this == that) {
            return true;
        }
        int i11 = this.f11426a;
        if (i11 == that.f11426a && (i10 = this.f11427b) == that.f11427b) {
            if (i11 == 0 && i10 == 0) {
                Object[] objArr = this.f11429d;
                if (objArr.length == that.f11429d.length) {
                    Iterable iterableM29865m = C23539j.m29865m(2, C23539j.m29866n(0, objArr.length));
                    if ((iterableM29865m instanceof Collection) && ((Collection) iterableM29865m).isEmpty()) {
                        return true;
                    }
                    Iterator<Integer> it = iterableM29865m.iterator();
                    while (((C23534e) it).f78737c) {
                        int iMo2110a = ((AbstractC10052D) it).mo2110a();
                        Object obj = that.f11429d[iMo2110a];
                        V1 v1M5296w = that.m5296w(iMo2110a);
                        int iM5277c = m5277c(obj);
                        if (!(iM5277c != -1 ? equalityComparator.invoke(m5296w(iM5277c), v1M5296w).booleanValue() : false)) {
                        }
                    }
                    return true;
                }
            } else {
                int iBitCount = Integer.bitCount(i11) * 2;
                C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, iBitCount));
                int i12 = c23533dM29865m.f78732a;
                int i13 = c23533dM29865m.f78733b;
                int i14 = c23533dM29865m.f78734c;
                if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
                    length = this.f11429d.length;
                    while (iBitCount < length) {
                        if (!m5293t(iBitCount).m5281g(that.m5293t(iBitCount), equalityComparator)) {
                            break;
                        }
                        iBitCount++;
                    }
                    return true;
                }
                while (C19981l.m26521c(this.f11429d[i12], that.f11429d[i12]) && equalityComparator.invoke(m5296w(i12), that.m5296w(i12)).booleanValue()) {
                    if (i12 == i13) {
                        length = this.f11429d.length;
                        while (iBitCount < length) {
                            if (!m5293t(iBitCount).m5281g(that.m5293t(iBitCount), equalityComparator)) {
                                break;
                                break;
                            }
                            iBitCount++;
                        }
                        return true;
                    }
                    i12 += i14;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final Object m5282h(int i10, int i11, Object obj) {
        int iM16663A = 1 << C12947Q0.m16663A(i10, i11);
        if (m5283i(iM16663A)) {
            int iM5280f = m5280f(iM16663A);
            if (C19981l.m26521c(obj, this.f11429d[iM5280f])) {
                return m5296w(iM5280f);
            }
            return null;
        }
        if (!m5284j(iM16663A)) {
            return null;
        }
        C3400s<K, V> c3400sM5293t = m5293t(m5294u(iM16663A));
        if (i11 != 30) {
            return c3400sM5293t.m5282h(i10, i11 + 5, obj);
        }
        int iM5277c = c3400sM5293t.m5277c(obj);
        if (iM5277c != -1) {
            return c3400sM5293t.m5296w(iM5277c);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m5283i(int i10) {
        return (this.f11426a & i10) != 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m5284j(int i10) {
        return (this.f11427b & i10) != 0;
    }

    /* JADX INFO: renamed from: l */
    public final C3400s<K, V> m5285l(int i10, C3386e<K, V> c3386e) {
        c3386e.m5272i(c3386e.f11409f - 1);
        c3386e.f11407d = m5296w(i10);
        Object[] objArr = this.f11429d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f11428c != c3386e.f11405b) {
            return new C3400s<>(0, 0, C12947Q0.m16674d(i10, objArr), c3386e.f11405b);
        }
        this.f11429d = C12947Q0.m16674d(i10, objArr);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final C3400s<K, V> m5286m(int i10, K k10, V v9, int i11, C3386e<K, V> c3386e) {
        C3386e<K, V> c3386e2;
        C3400s<K, V> c3400sM5286m;
        int iM16663A = 1 << C12947Q0.m16663A(i10, i11);
        boolean zM5283i = m5283i(iM16663A);
        C1878n c1878n = this.f11428c;
        if (zM5283i) {
            int iM5280f = m5280f(iM16663A);
            if (!C19981l.m26521c(k10, this.f11429d[iM5280f])) {
                c3386e.m5272i(c3386e.f11409f + 1);
                C1878n c1878n2 = c3386e.f11405b;
                if (c1878n != c1878n2) {
                    return new C3400s<>(this.f11426a ^ iM16663A, this.f11427b | iM16663A, m5275a(iM5280f, iM16663A, i10, k10, v9, i11, c1878n2), c1878n2);
                }
                this.f11429d = m5275a(iM5280f, iM16663A, i10, k10, v9, i11, c1878n2);
                this.f11426a ^= iM16663A;
                this.f11427b |= iM16663A;
                return this;
            }
            c3386e.f11407d = m5296w(iM5280f);
            if (m5296w(iM5280f) == v9) {
                return this;
            }
            if (c1878n == c3386e.f11405b) {
                this.f11429d[iM5280f + 1] = v9;
                return this;
            }
            c3386e.f11408e++;
            Object[] objArr = this.f11429d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iM5280f + 1] = v9;
            return new C3400s<>(this.f11426a, this.f11427b, objArrCopyOf, c3386e.f11405b);
        }
        if (!m5284j(iM16663A)) {
            c3386e.m5272i(c3386e.f11409f + 1);
            C1878n c1878n3 = c3386e.f11405b;
            int iM5280f2 = m5280f(iM16663A);
            if (c1878n != c1878n3) {
                return new C3400s<>(this.f11426a | iM16663A, this.f11427b, C12947Q0.m16673b(this.f11429d, iM5280f2, k10, v9), c1878n3);
            }
            this.f11429d = C12947Q0.m16673b(this.f11429d, iM5280f2, k10, v9);
            this.f11426a |= iM16663A;
            return this;
        }
        int iM5294u = m5294u(iM16663A);
        C3400s<K, V> c3400sM5293t = m5293t(iM5294u);
        if (i11 == 30) {
            int iM5277c = c3400sM5293t.m5277c(k10);
            if (iM5277c != -1) {
                c3386e.f11407d = c3400sM5293t.m5296w(iM5277c);
                if (c3400sM5293t.f11428c == c3386e.f11405b) {
                    c3400sM5293t.f11429d[iM5277c + 1] = v9;
                    c3400sM5286m = c3400sM5293t;
                } else {
                    c3386e.f11408e++;
                    Object[] objArr2 = c3400sM5293t.f11429d;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    C19981l.m26524f(objArrCopyOf2, "copyOf(...)");
                    objArrCopyOf2[iM5277c + 1] = v9;
                    c3400sM5286m = new C3400s<>(0, 0, objArrCopyOf2, c3386e.f11405b);
                }
            } else {
                c3386e.m5272i(c3386e.f11409f + 1);
                c3400sM5286m = new C3400s<>(0, 0, C12947Q0.m16673b(c3400sM5293t.f11429d, 0, k10, v9), c3386e.f11405b);
            }
            c3386e2 = c3386e;
        } else {
            c3386e2 = c3386e;
            c3400sM5286m = c3400sM5293t.m5286m(i10, k10, v9, i11 + 5, c3386e2);
        }
        return c3400sM5293t == c3400sM5286m ? this : m5292s(iM5294u, c3400sM5286m, c3386e2.f11405b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r5v14, types: [Kj.s] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v20, types: [Kj.s] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v26, types: [Kj.s] */
    /* JADX WARN: Type inference failed for: r5v28, types: [Kj.s] */
    /* JADX WARN: Type inference failed for: r5v29, types: [Kj.s] */
    /* JADX INFO: renamed from: n */
    public final C3400s<K, V> m5287n(C3400s<K, V> otherNode, int i10, C3768a c3768a, C3386e<K, V> c3386e) {
        C3400s<K, V> c3400s;
        ?? r17;
        C3400s<K, V> c3400sM5286m;
        C19981l.m26525g(otherNode, "otherNode");
        if (this == otherNode) {
            c3768a.f12744a += m5276b();
            return this;
        }
        int i11 = 0;
        if (i10 > 30) {
            C1878n c1878n = c3386e.f11405b;
            Object[] objArr = this.f11429d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + otherNode.f11429d.length);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            int length = this.f11429d.length;
            C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, otherNode.f11429d.length));
            int i12 = c23533dM29865m.f78732a;
            int i13 = c23533dM29865m.f78733b;
            int i14 = c23533dM29865m.f78734c;
            if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                while (true) {
                    if (m5277c(otherNode.f11429d[i12]) != -1) {
                        c3768a.f12744a++;
                    } else {
                        Object[] objArr2 = otherNode.f11429d;
                        objArrCopyOf[length] = objArr2[i12];
                        objArrCopyOf[length + 1] = objArr2[i12 + 1];
                        length += 2;
                    }
                    if (i12 == i13) {
                        break;
                    }
                    i12 += i14;
                }
            }
            if (length != this.f11429d.length) {
                if (length != otherNode.f11429d.length) {
                    if (length == objArrCopyOf.length) {
                        return new C3400s<>(0, 0, objArrCopyOf, c1878n);
                    }
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
                    C19981l.m26524f(objArrCopyOf2, "copyOf(...)");
                    return new C3400s<>(0, 0, objArrCopyOf2, c1878n);
                }
            }
            return this;
        }
        int i15 = this.f11427b | otherNode.f11427b;
        int i16 = this.f11426a;
        int i17 = otherNode.f11426a;
        int i18 = (i16 ^ i17) & (~i15);
        int i19 = i16 & i17;
        int i20 = i18;
        while (i19 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i19);
            if (C19981l.m26521c(this.f11429d[m5280f(iLowestOneBit)], otherNode.f11429d[otherNode.m5280f(iLowestOneBit)])) {
                i20 |= iLowestOneBit;
            } else {
                i15 |= iLowestOneBit;
            }
            i19 ^= iLowestOneBit;
        }
        if ((i15 & i20) != 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (C19981l.m26521c(this.f11428c, c3386e.f11405b) && this.f11426a == i20 && this.f11427b == i15) {
            c3400s = this;
        } else {
            c3400s = new C3400s<>(i20, i15, new Object[Integer.bitCount(i15) + (Integer.bitCount(i20) * 2)], null);
        }
        int i21 = i15;
        int i22 = 0;
        while (i21 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i21);
            Object[] objArr3 = c3400s.f11429d;
            int length2 = (objArr3.length - 1) - i22;
            if (m5284j(iLowestOneBit2)) {
                c3400sM5286m = m5293t(m5294u(iLowestOneBit2));
                if (otherNode.m5284j(iLowestOneBit2)) {
                    c3400sM5286m = (C3400s<K, V>) c3400sM5286m.m5287n(otherNode.m5293t(otherNode.m5294u(iLowestOneBit2)), i10 + 5, c3768a, c3386e);
                    r17 = objArr3;
                } else if (otherNode.m5283i(iLowestOneBit2)) {
                    int iM5280f = otherNode.m5280f(iLowestOneBit2);
                    Object obj = otherNode.f11429d[iM5280f];
                    V vM5296w = otherNode.m5296w(iM5280f);
                    int i23 = c3386e.f11409f;
                    r17 = objArr3;
                    c3400sM5286m = (C3400s<K, V>) c3400sM5286m.m5286m(obj != null ? obj.hashCode() : i11, obj, vM5296w, i10 + 5, c3386e);
                    if (c3386e.f11409f == i23) {
                        c3768a.f12744a++;
                    }
                } else {
                    r17 = objArr3;
                }
            } else {
                r17 = objArr3;
                if (otherNode.m5284j(iLowestOneBit2)) {
                    C3400s<K, V> c3400sM5293t = otherNode.m5293t(otherNode.m5294u(iLowestOneBit2));
                    if (m5283i(iLowestOneBit2)) {
                        int iM5280f2 = m5280f(iLowestOneBit2);
                        Object obj2 = this.f11429d[iM5280f2];
                        int i24 = i10 + 5;
                        if (c3400sM5293t.m5278d(obj2 != null ? obj2.hashCode() : 0, i24, obj2)) {
                            c3768a.f12744a++;
                            c3400sM5286m = c3400sM5293t;
                        } else {
                            c3400sM5286m = c3400sM5293t.m5286m(obj2 != null ? obj2.hashCode() : 0, obj2, m5296w(iM5280f2), i24, c3386e);
                        }
                    } else {
                        c3400sM5286m = c3400sM5293t;
                    }
                } else {
                    int iM5280f3 = m5280f(iLowestOneBit2);
                    Object obj3 = this.f11429d[iM5280f3];
                    V vM5296w2 = m5296w(iM5280f3);
                    int iM5280f4 = otherNode.m5280f(iLowestOneBit2);
                    Object obj4 = otherNode.f11429d[iM5280f4];
                    c3400sM5286m = (C3400s<K, V>) m5274k(obj3 != null ? obj3.hashCode() : 0, obj3, vM5296w2, obj4 != null ? obj4.hashCode() : 0, obj4, otherNode.m5296w(iM5280f4), i10 + 5, c3386e.f11405b);
                }
            }
            r17[length2] = c3400sM5286m;
            i22++;
            i21 ^= iLowestOneBit2;
            i11 = 0;
        }
        int i25 = 0;
        while (i20 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i20);
            int i26 = i25 * 2;
            if (otherNode.m5283i(iLowestOneBit3)) {
                int iM5280f5 = otherNode.m5280f(iLowestOneBit3);
                Object[] objArr4 = c3400s.f11429d;
                objArr4[i26] = otherNode.f11429d[iM5280f5];
                objArr4[i26 + 1] = otherNode.m5296w(iM5280f5);
                if (m5283i(iLowestOneBit3)) {
                    c3768a.f12744a++;
                }
            } else {
                int iM5280f6 = m5280f(iLowestOneBit3);
                Object[] objArr5 = c3400s.f11429d;
                objArr5[i26] = this.f11429d[iM5280f6];
                objArr5[i26 + 1] = m5296w(iM5280f6);
            }
            i25++;
            i20 ^= iLowestOneBit3;
        }
        if (!m5279e(c3400s)) {
            return otherNode.m5279e(c3400s) ? otherNode : c3400s;
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final C3400s<K, V> m5288o(int i10, K k10, int i11, C3386e<K, V> c3386e) {
        C3400s<K, V> c3400sM5288o;
        int iM16663A = 1 << C12947Q0.m16663A(i10, i11);
        if (m5283i(iM16663A)) {
            int iM5280f = m5280f(iM16663A);
            if (C19981l.m26521c(k10, this.f11429d[iM5280f])) {
                return m5290q(iM5280f, iM16663A, c3386e);
            }
        } else if (m5284j(iM16663A)) {
            int iM5294u = m5294u(iM16663A);
            C3400s<K, V> c3400sM5293t = m5293t(iM5294u);
            if (i11 == 30) {
                int iM5277c = c3400sM5293t.m5277c(k10);
                c3400sM5288o = iM5277c != -1 ? c3400sM5293t.m5285l(iM5277c, c3386e) : c3400sM5293t;
            } else {
                c3400sM5288o = c3400sM5293t.m5288o(i10, k10, i11 + 5, c3386e);
            }
            return m5291r(c3400sM5293t, c3400sM5288o, iM5294u, iM16663A, c3386e.f11405b);
        }
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final C3400s<K, V> m5289p(int i10, K k10, V v9, int i11, C3386e<K, V> c3386e) {
        C3386e<K, V> c3386e2;
        C3400s<K, V> c3400sM5289p;
        int iM16663A = 1 << C12947Q0.m16663A(i10, i11);
        if (m5283i(iM16663A)) {
            int iM5280f = m5280f(iM16663A);
            return (C19981l.m26521c(k10, this.f11429d[iM5280f]) && C19981l.m26521c(v9, m5296w(iM5280f))) ? m5290q(iM5280f, iM16663A, c3386e) : this;
        }
        if (!m5284j(iM16663A)) {
            return this;
        }
        int iM5294u = m5294u(iM16663A);
        C3400s<K, V> c3400sM5293t = m5293t(iM5294u);
        if (i11 == 30) {
            int iM5277c = c3400sM5293t.m5277c(k10);
            c3400sM5289p = (iM5277c == -1 || !C19981l.m26521c(v9, c3400sM5293t.m5296w(iM5277c))) ? c3400sM5293t : c3400sM5293t.m5285l(iM5277c, c3386e);
            c3386e2 = c3386e;
        } else {
            c3386e2 = c3386e;
            c3400sM5289p = c3400sM5293t.m5289p(i10, k10, v9, i11 + 5, c3386e2);
        }
        return m5291r(c3400sM5293t, c3400sM5289p, iM5294u, iM16663A, c3386e2.f11405b);
    }

    /* JADX INFO: renamed from: q */
    public final C3400s<K, V> m5290q(int i10, int i11, C3386e<K, V> c3386e) {
        c3386e.m5272i(c3386e.f11409f - 1);
        c3386e.f11407d = m5296w(i10);
        Object[] objArr = this.f11429d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f11428c != c3386e.f11405b) {
            return new C3400s<>(i11 ^ this.f11426a, this.f11427b, C12947Q0.m16674d(i10, objArr), c3386e.f11405b);
        }
        this.f11429d = C12947Q0.m16674d(i10, objArr);
        this.f11426a ^= i11;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final C3400s<K, V> m5291r(C3400s<K, V> c3400s, C3400s<K, V> c3400s2, int i10, int i11, C1878n c1878n) {
        if (c3400s2 != null) {
            return c3400s != c3400s2 ? m5292s(i10, c3400s2, c1878n) : this;
        }
        Object[] objArr = this.f11429d;
        if (objArr.length == 1) {
            return null;
        }
        if (this.f11428c != c1878n) {
            Object[] objArr2 = new Object[objArr.length - 1];
            C20236f0.m26730l(0, i10, 6, objArr, objArr2);
            C20236f0.m26725g(i10, i10 + 1, objArr.length, objArr, objArr2);
            return new C3400s<>(this.f11426a, this.f11427b ^ i11, objArr2, c1878n);
        }
        Object[] objArr3 = new Object[objArr.length - 1];
        C20236f0.m26730l(0, i10, 6, objArr, objArr3);
        C20236f0.m26725g(i10, i10 + 1, objArr.length, objArr, objArr3);
        this.f11429d = objArr3;
        this.f11427b ^= i11;
        return this;
    }

    /* JADX INFO: renamed from: s */
    public final C3400s<K, V> m5292s(int i10, C3400s<K, V> c3400s, C1878n c1878n) {
        C1878n c1878n2 = c3400s.f11428c;
        Object[] objArr = this.f11429d;
        if (objArr.length == 1 && c3400s.f11429d.length == 2 && c3400s.f11427b == 0) {
            c3400s.f11426a = this.f11427b;
            return c3400s;
        }
        if (this.f11428c == c1878n) {
            objArr[i10] = c3400s;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = c3400s;
        return new C3400s<>(this.f11426a, this.f11427b, objArrCopyOf, c1878n);
    }

    /* JADX INFO: renamed from: t */
    public final C3400s<K, V> m5293t(int i10) {
        Object obj = this.f11429d[i10];
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (C3400s) obj;
    }

    /* JADX INFO: renamed from: u */
    public final int m5294u(int i10) {
        return (this.f11429d.length - 1) - Integer.bitCount(this.f11427b & (i10 - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00af, code lost:
    
        if (r13 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b8, code lost:
    
        if (r13 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
    
        r14 = r13.f11430a;
        r15 = r14.f11429d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c1, code lost:
    
        if (r15.length != 2) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c5, code lost:
    
        if (r14.f11427b != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ca, code lost:
    
        if (r11.f11429d.length != 1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cc, code lost:
    
        r14.f11426a = r11.f11427b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d1, code lost:
    
        r14 = m5280f(r4);
        r3 = r11.f11429d;
        r2 = r15[0];
        r15 = r15[1];
        r5 = java.util.Arrays.copyOf(r3, r3.length + 1);
        kotlin.jvm.internal.C19981l.m26524f(r5, "copyOf(...)");
        la.C20236f0.m26725g(r11 + 2, r11 + 1, r3.length, r5, r5);
        la.C20236f0.m26725g(r14 + 2, r14, r11, r5, r5);
        r5[r14] = r2;
        r5[r14 + 1] = r15;
        r14 = new p232Kj.C3400s<>(r11.f11426a ^ r4, r11.f11427b ^ r4, r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0102, code lost:
    
        r15 = r11.f11429d;
        r15 = java.util.Arrays.copyOf(r15, r15.length);
        kotlin.jvm.internal.C19981l.m26524f(r15, "copyOf(...)");
        r15[r11] = r14;
        r14 = new p232Kj.C3400s<>(r11.f11426a, r11.f11427b, r15, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0117, code lost:
    
        r13.f11430a = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0119, code lost:
    
        return r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a m5295v(int i10, int i11, Object obj, Object obj2) {
        a aVarM5295v;
        int iM16663A = 1 << C12947Q0.m16663A(i10, i11);
        if (m5283i(iM16663A)) {
            int iM5280f = m5280f(iM16663A);
            if (!C19981l.m26521c(obj, this.f11429d[iM5280f])) {
                return new a(new C3400s(this.f11426a ^ iM16663A, this.f11427b | iM16663A, m5275a(iM5280f, iM16663A, i10, obj, obj2, i11, null), null), 1);
            }
            if (m5296w(iM5280f) != obj2) {
                Object[] objArr = this.f11429d;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[iM5280f + 1] = obj2;
                return new a(new C3400s(this.f11426a, this.f11427b, objArrCopyOf, null), 0);
            }
        } else {
            if (!m5284j(iM16663A)) {
                return new a(new C3400s(this.f11426a | iM16663A, this.f11427b, C12947Q0.m16673b(this.f11429d, m5280f(iM16663A), obj, obj2), null), 1);
            }
            int iM5294u = m5294u(iM16663A);
            C3400s<K, V> c3400sM5293t = m5293t(iM5294u);
            if (i11 == 30) {
                int iM5277c = c3400sM5293t.m5277c(obj);
                if (iM5277c == -1) {
                    aVarM5295v = new a(new C3400s(0, 0, C12947Q0.m16673b(c3400sM5293t.f11429d, 0, obj, obj2), null), 1);
                } else if (obj2 == c3400sM5293t.m5296w(iM5277c)) {
                    aVarM5295v = null;
                } else {
                    Object[] objArr2 = c3400sM5293t.f11429d;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    C19981l.m26524f(objArrCopyOf2, "copyOf(...)");
                    objArrCopyOf2[iM5277c + 1] = obj2;
                    aVarM5295v = new a(new C3400s(0, 0, objArrCopyOf2, null), 0);
                }
            } else {
                aVarM5295v = c3400sM5293t.m5295v(i10, i11 + 5, obj, obj2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public final V m5296w(int i10) {
        return (V) this.f11429d[i10 + 1];
    }
}
