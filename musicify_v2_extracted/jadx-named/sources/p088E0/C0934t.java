package p088E0;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p039Bh.C0404b;
import p902ui.C23533d;
import p902ui.C23539j;
import p984z0.C25554U0;

/* JADX INFO: renamed from: E0.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0934t<K, V> {

    /* JADX INFO: renamed from: e */
    public static final C0934t f3039e = new C0934t(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a */
    public int f3040a;

    /* JADX INFO: renamed from: b */
    public int f3041b;

    /* JADX INFO: renamed from: c */
    public final C0404b f3042c;

    /* JADX INFO: renamed from: d */
    public Object[] f3043d;

    /* JADX INFO: renamed from: E0.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K, V> {

        /* JADX INFO: renamed from: a */
        public C0934t<K, V> f3044a;

        /* JADX INFO: renamed from: b */
        public final int f3045b;

        public a(C0934t<K, V> c0934t, int i10) {
            this.f3044a = c0934t;
            this.f3045b = i10;
        }
    }

    public C0934t(int i10, int i11, Object[] objArr, C0404b c0404b) {
        this.f3040a = i10;
        this.f3041b = i11;
        this.f3042c = c0404b;
        this.f3043d = objArr;
    }

    /* JADX INFO: renamed from: j */
    public static C0934t m1608j(int i10, Object obj, Object obj2, int i11, Object obj3, Object obj4, int i12, C0404b c0404b) {
        if (i12 > 30) {
            return new C0934t(0, 0, new Object[]{obj, obj2, obj3, obj4}, c0404b);
        }
        int iM1641o = C0938x.m1641o(i10, i12);
        int iM1641o2 = C0938x.m1641o(i11, i12);
        if (iM1641o != iM1641o2) {
            return new C0934t((1 << iM1641o) | (1 << iM1641o2), 0, iM1641o < iM1641o2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c0404b);
        }
        return new C0934t(0, 1 << iM1641o, new Object[]{m1608j(i10, obj, obj2, i11, obj3, obj4, i12 + 5, c0404b)}, c0404b);
    }

    /* JADX INFO: renamed from: a */
    public final Object[] m1609a(int i10, int i11, int i12, K k10, V v9, int i13, C0404b c0404b) {
        Object obj = this.f3043d[i10];
        C0934t c0934tM1608j = m1608j(obj != null ? obj.hashCode() : 0, obj, m1631x(i10), i12, k10, v9, i13 + 5, c0404b);
        int iM1627t = m1627t(i11);
        int i14 = iM1627t + 1;
        Object[] objArr = this.f3043d;
        Object[] objArr2 = new Object[objArr.length - 1];
        C20236f0.m26730l(0, i10, 6, objArr, objArr2);
        C20236f0.m26725g(i10, i10 + 2, i14, objArr, objArr2);
        objArr2[iM1627t - 1] = c0934tM1608j;
        C20236f0.m26725g(iM1627t, i14, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: b */
    public final int m1610b() {
        if (this.f3041b == 0) {
            return this.f3043d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f3040a);
        int length = this.f3043d.length;
        for (int i10 = iBitCount * 2; i10 < length; i10++) {
            iBitCount += m1626s(i10).m1610b();
        }
        return iBitCount;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1611c(K k10) {
        C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, this.f3043d.length));
        int i10 = c23533dM29865m.f78732a;
        int i11 = c23533dM29865m.f78733b;
        int i12 = c23533dM29865m.f78734c;
        if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
            while (!C19981l.m26521c(k10, this.f3043d[i10])) {
                if (i10 != i11) {
                    i10 += i12;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final boolean m1612d(int i10, int i11, Object obj) {
        int iM1641o = 1 << C0938x.m1641o(i10, i11);
        if (m1616h(iM1641o)) {
            return C19981l.m26521c(obj, this.f3043d[m1614f(iM1641o)]);
        }
        if (!m1617i(iM1641o)) {
            return false;
        }
        C0934t<K, V> c0934tM1626s = m1626s(m1627t(iM1641o));
        return i11 == 30 ? c0934tM1626s.m1611c(obj) : c0934tM1626s.m1612d(i10, i11 + 5, obj);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1613e(C0934t<K, V> c0934t) {
        if (this == c0934t) {
            return true;
        }
        if (this.f3041b != c0934t.f3041b || this.f3040a != c0934t.f3040a) {
            return false;
        }
        int length = this.f3043d.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f3043d[i10] != c0934t.f3043d[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final int m1614f(int i10) {
        return Integer.bitCount(this.f3040a & (i10 - 1)) * 2;
    }

    /* JADX INFO: renamed from: g */
    public final Object m1615g(int i10, int i11, Object obj) {
        int iM1641o = 1 << C0938x.m1641o(i10, i11);
        if (m1616h(iM1641o)) {
            int iM1614f = m1614f(iM1641o);
            if (C19981l.m26521c(obj, this.f3043d[iM1614f])) {
                return m1631x(iM1614f);
            }
            return null;
        }
        if (!m1617i(iM1641o)) {
            return null;
        }
        C0934t<K, V> c0934tM1626s = m1626s(m1627t(iM1641o));
        if (i11 != 30) {
            return c0934tM1626s.m1615g(i10, i11 + 5, obj);
        }
        C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, c0934tM1626s.f3043d.length));
        int i12 = c23533dM29865m.f78732a;
        int i13 = c23533dM29865m.f78733b;
        int i14 = c23533dM29865m.f78734c;
        if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
            return null;
        }
        while (!C19981l.m26521c(obj, c0934tM1626s.f3043d[i12])) {
            if (i12 == i13) {
                return null;
            }
            i12 += i14;
        }
        return c0934tM1626s.m1631x(i12);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1616h(int i10) {
        return (this.f3040a & i10) != 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m1617i(int i10) {
        return (this.f3041b & i10) != 0;
    }

    /* JADX INFO: renamed from: k */
    public final C0934t<K, V> m1618k(int i10, C0920f<K, V> c0920f) {
        c0920f.m1605h(c0920f.f3027f - 1);
        c0920f.f3025d = m1631x(i10);
        Object[] objArr = this.f3043d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f3042c != c0920f.f3023b) {
            return new C0934t<>(0, 0, C0938x.m1635i(i10, objArr), c0920f.f3023b);
        }
        this.f3043d = C0938x.m1635i(i10, objArr);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final C0934t<K, V> m1619l(int i10, K k10, V v9, int i11, C0920f<K, V> c0920f) {
        C0920f<K, V> c0920f2;
        C0934t<K, V> c0934tM1619l;
        int iM1641o = 1 << C0938x.m1641o(i10, i11);
        boolean zM1616h = m1616h(iM1641o);
        C0404b c0404b = this.f3042c;
        if (zM1616h) {
            int iM1614f = m1614f(iM1641o);
            if (!C19981l.m26521c(k10, this.f3043d[iM1614f])) {
                c0920f.m1605h(c0920f.f3027f + 1);
                C0404b c0404b2 = c0920f.f3023b;
                if (c0404b != c0404b2) {
                    return new C0934t<>(this.f3040a ^ iM1641o, this.f3041b | iM1641o, m1609a(iM1614f, iM1641o, i10, k10, v9, i11, c0404b2), c0404b2);
                }
                this.f3043d = m1609a(iM1614f, iM1641o, i10, k10, v9, i11, c0404b2);
                this.f3040a ^= iM1641o;
                this.f3041b |= iM1641o;
                return this;
            }
            c0920f.f3025d = m1631x(iM1614f);
            if (m1631x(iM1614f) == v9) {
                return this;
            }
            if (c0404b == c0920f.f3023b) {
                this.f3043d[iM1614f + 1] = v9;
                return this;
            }
            c0920f.f3026e++;
            Object[] objArr = this.f3043d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iM1614f + 1] = v9;
            return new C0934t<>(this.f3040a, this.f3041b, objArrCopyOf, c0920f.f3023b);
        }
        if (!m1617i(iM1641o)) {
            c0920f.m1605h(c0920f.f3027f + 1);
            C0404b c0404b3 = c0920f.f3023b;
            int iM1614f2 = m1614f(iM1641o);
            if (c0404b != c0404b3) {
                return new C0934t<>(this.f3040a | iM1641o, this.f3041b, C0938x.m1634h(this.f3043d, iM1614f2, k10, v9), c0404b3);
            }
            this.f3043d = C0938x.m1634h(this.f3043d, iM1614f2, k10, v9);
            this.f3040a |= iM1641o;
            return this;
        }
        int iM1627t = m1627t(iM1641o);
        C0934t<K, V> c0934tM1626s = m1626s(iM1627t);
        if (i11 == 30) {
            C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, c0934tM1626s.f3043d.length));
            int i12 = c23533dM29865m.f78732a;
            int i13 = c23533dM29865m.f78733b;
            int i14 = c23533dM29865m.f78734c;
            if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                while (true) {
                    if (!C19981l.m26521c(k10, c0934tM1626s.f3043d[i12])) {
                        if (i12 == i13) {
                            c0920f.m1605h(c0920f.f3027f + 1);
                            c0934tM1619l = new C0934t<>(0, 0, C0938x.m1634h(c0934tM1626s.f3043d, 0, k10, v9), c0920f.f3023b);
                            break;
                        }
                        i12 += i14;
                    } else {
                        c0920f.f3025d = c0934tM1626s.m1631x(i12);
                        if (c0934tM1626s.f3042c != c0920f.f3023b) {
                            c0920f.f3026e++;
                            Object[] objArr2 = c0934tM1626s.f3043d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            C19981l.m26524f(objArrCopyOf2, "copyOf(...)");
                            objArrCopyOf2[i12 + 1] = v9;
                            c0934tM1619l = new C0934t<>(0, 0, objArrCopyOf2, c0920f.f3023b);
                            break;
                        }
                        c0934tM1626s.f3043d[i12 + 1] = v9;
                        c0934tM1619l = c0934tM1626s;
                        break;
                    }
                }
            } else {
                c0920f.m1605h(c0920f.f3027f + 1);
                c0934tM1619l = new C0934t<>(0, 0, C0938x.m1634h(c0934tM1626s.f3043d, 0, k10, v9), c0920f.f3023b);
                break;
            }
            c0920f2 = c0920f;
        } else {
            c0920f2 = c0920f;
            c0934tM1619l = c0934tM1626s.m1619l(i10, k10, v9, i11 + 5, c0920f2);
        }
        return c0934tM1626s == c0934tM1619l ? this : m1625r(iM1627t, c0934tM1619l, c0920f2.f3023b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r27v0, types: [E0.t, E0.t<K, V>] */
    /* JADX WARN: Type inference failed for: r4v18, types: [E0.t] */
    /* JADX WARN: Type inference failed for: r5v14, types: [E0.t] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v20, types: [E0.t] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v26, types: [E0.t] */
    /* JADX WARN: Type inference failed for: r5v28, types: [E0.t] */
    /* JADX WARN: Type inference failed for: r5v29, types: [E0.t] */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type E0.t<K, V> to ?? for r27v0 'this'  ??
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:139)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.inline(CodeShrinkVisitor.java:212)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:73)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:48)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:39)
        */
    /* JADX INFO: renamed from: m */
    public final p088E0.C0934t<K, V> m1620m(p088E0.C0934t<K, V> r28, int r29, p130G0.C1479a r30, p088E0.C0920f<K, V> r31) {
        /*
            Method dump skipped, instruction units count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p088E0.C0934t.m1620m(E0.t, int, G0.a, E0.f):E0.t");
    }

    /* JADX INFO: renamed from: n */
    public final C0934t<K, V> m1621n(int i10, K k10, int i11, C0920f<K, V> c0920f) {
        C0934t<K, V> c0934tM1621n;
        int iM1641o = 1 << C0938x.m1641o(i10, i11);
        if (m1616h(iM1641o)) {
            int iM1614f = m1614f(iM1641o);
            if (C19981l.m26521c(k10, this.f3043d[iM1614f])) {
                return m1623p(iM1614f, iM1641o, c0920f);
            }
        } else if (m1617i(iM1641o)) {
            int iM1627t = m1627t(iM1641o);
            C0934t<K, V> c0934tM1626s = m1626s(iM1627t);
            if (i11 == 30) {
                C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, c0934tM1626s.f3043d.length));
                int i12 = c23533dM29865m.f78732a;
                int i13 = c23533dM29865m.f78733b;
                int i14 = c23533dM29865m.f78734c;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (true) {
                        if (!C19981l.m26521c(k10, c0934tM1626s.f3043d[i12])) {
                            if (i12 == i13) {
                                c0934tM1621n = c0934tM1626s;
                                break;
                            }
                            i12 += i14;
                        } else {
                            c0934tM1621n = c0934tM1626s.m1618k(i12, c0920f);
                            break;
                        }
                    }
                } else {
                    c0934tM1621n = c0934tM1626s;
                    break;
                }
            } else {
                c0934tM1621n = c0934tM1626s.m1621n(i10, k10, i11 + 5, c0920f);
            }
            return m1624q(c0934tM1626s, c0934tM1621n, iM1627t, iM1641o, c0920f.f3023b);
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final C0934t<K, V> m1622o(int i10, K k10, V v9, int i11, C0920f<K, V> c0920f) {
        C0920f<K, V> c0920f2;
        C0934t<K, V> c0934tM1622o;
        int iM1641o = 1 << C0938x.m1641o(i10, i11);
        if (m1616h(iM1641o)) {
            int iM1614f = m1614f(iM1641o);
            return (C19981l.m26521c(k10, this.f3043d[iM1614f]) && C19981l.m26521c(v9, m1631x(iM1614f))) ? m1623p(iM1614f, iM1641o, c0920f) : this;
        }
        if (!m1617i(iM1641o)) {
            return this;
        }
        int iM1627t = m1627t(iM1641o);
        C0934t<K, V> c0934tM1626s = m1626s(iM1627t);
        if (i11 == 30) {
            C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, c0934tM1626s.f3043d.length));
            int i12 = c23533dM29865m.f78732a;
            int i13 = c23533dM29865m.f78733b;
            int i14 = c23533dM29865m.f78734c;
            if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                while (true) {
                    if (!C19981l.m26521c(k10, c0934tM1626s.f3043d[i12]) || !C19981l.m26521c(v9, c0934tM1626s.m1631x(i12))) {
                        if (i12 == i13) {
                            c0934tM1622o = c0934tM1626s;
                            break;
                        }
                        i12 += i14;
                    } else {
                        c0934tM1622o = c0934tM1626s.m1618k(i12, c0920f);
                        break;
                    }
                }
            } else {
                c0934tM1622o = c0934tM1626s;
                break;
            }
            c0920f2 = c0920f;
        } else {
            c0920f2 = c0920f;
            c0934tM1622o = c0934tM1626s.m1622o(i10, k10, v9, i11 + 5, c0920f2);
        }
        return m1624q(c0934tM1626s, c0934tM1622o, iM1627t, iM1641o, c0920f2.f3023b);
    }

    /* JADX INFO: renamed from: p */
    public final C0934t<K, V> m1623p(int i10, int i11, C0920f<K, V> c0920f) {
        c0920f.m1605h(c0920f.f3027f - 1);
        c0920f.f3025d = m1631x(i10);
        Object[] objArr = this.f3043d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f3042c != c0920f.f3023b) {
            return new C0934t<>(i11 ^ this.f3040a, this.f3041b, C0938x.m1635i(i10, objArr), c0920f.f3023b);
        }
        this.f3043d = C0938x.m1635i(i10, objArr);
        this.f3040a ^= i11;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final C0934t<K, V> m1624q(C0934t<K, V> c0934t, C0934t<K, V> c0934t2, int i10, int i11, C0404b c0404b) {
        C0404b c0404b2 = this.f3042c;
        if (c0934t2 != null) {
            return (c0404b2 == c0404b || c0934t != c0934t2) ? m1625r(i10, c0934t2, c0404b) : this;
        }
        Object[] objArr = this.f3043d;
        if (objArr.length == 1) {
            return null;
        }
        if (c0404b2 != c0404b) {
            return new C0934t<>(this.f3040a, this.f3041b ^ i11, C0938x.m1636j(i10, objArr), c0404b);
        }
        this.f3043d = C0938x.m1636j(i10, objArr);
        this.f3041b ^= i11;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final C0934t<K, V> m1625r(int i10, C0934t<K, V> c0934t, C0404b c0404b) {
        Object[] objArr = this.f3043d;
        if (objArr.length == 1 && c0934t.f3043d.length == 2 && c0934t.f3041b == 0) {
            c0934t.f3040a = this.f3041b;
            return c0934t;
        }
        if (this.f3042c == c0404b) {
            objArr[i10] = c0934t;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = c0934t;
        return new C0934t<>(this.f3040a, this.f3041b, objArrCopyOf, c0404b);
    }

    /* JADX INFO: renamed from: s */
    public final C0934t<K, V> m1626s(int i10) {
        Object obj = this.f3043d[i10];
        C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (C0934t) obj;
    }

    /* JADX INFO: renamed from: t */
    public final int m1627t(int i10) {
        return (this.f3043d.length - 1) - Integer.bitCount(this.f3041b & (i10 - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d0, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d9, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        r13.f3044a = m1630w(r11, r4, r13.f3044a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e4, code lost:
    
        return r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a m1628u(int i10, int i11, Object obj, Object obj2) {
        a aVarM1628u;
        int iM1641o = 1 << C0938x.m1641o(i10, i11);
        if (m1616h(iM1641o)) {
            int iM1614f = m1614f(iM1641o);
            if (!C19981l.m26521c(obj, this.f3043d[iM1614f])) {
                return new a(new C0934t(this.f3040a ^ iM1641o, this.f3041b | iM1641o, m1609a(iM1614f, iM1641o, i10, obj, obj2, i11, null), null), 1);
            }
            if (m1631x(iM1614f) != obj2) {
                Object[] objArr = this.f3043d;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[iM1614f + 1] = obj2;
                return new a(new C0934t(this.f3040a, this.f3041b, objArrCopyOf, null), 0);
            }
        } else {
            if (!m1617i(iM1641o)) {
                return new a(new C0934t(this.f3040a | iM1641o, this.f3041b, C0938x.m1634h(this.f3043d, m1614f(iM1641o), obj, obj2), null), 1);
            }
            int iM1627t = m1627t(iM1641o);
            C0934t<K, V> c0934tM1626s = m1626s(iM1627t);
            if (i11 == 30) {
                C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, c0934tM1626s.f3043d.length));
                int i12 = c23533dM29865m.f78732a;
                int i13 = c23533dM29865m.f78733b;
                int i14 = c23533dM29865m.f78734c;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (true) {
                        if (!C19981l.m26521c(obj, c0934tM1626s.f3043d[i12])) {
                            if (i12 == i13) {
                                aVarM1628u = new a(new C0934t(0, 0, C0938x.m1634h(c0934tM1626s.f3043d, 0, obj, obj2), null), 1);
                                break;
                            }
                            i12 += i14;
                        } else {
                            if (obj2 != c0934tM1626s.m1631x(i12)) {
                                Object[] objArr2 = c0934tM1626s.f3043d;
                                Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                                C19981l.m26524f(objArrCopyOf2, "copyOf(...)");
                                objArrCopyOf2[i12 + 1] = obj2;
                                aVarM1628u = new a(new C0934t(0, 0, objArrCopyOf2, null), 0);
                                break;
                            }
                            aVarM1628u = null;
                            break;
                        }
                    }
                } else {
                    aVarM1628u = new a(new C0934t(0, 0, C0938x.m1634h(c0934tM1626s.f3043d, 0, obj, obj2), null), 1);
                    break;
                }
            } else {
                aVarM1628u = c0934tM1626s.m1628u(i10, i11 + 5, obj, obj2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final C0934t m1629v(int i10, C25554U0.c cVar, int i11) {
        C0934t<K, V> c0934tM1629v;
        int iM1641o = 1 << C0938x.m1641o(i10, i11);
        if (m1616h(iM1641o)) {
            int iM1614f = m1614f(iM1641o);
            if (!C19981l.m26521c(cVar, this.f3043d[iM1614f])) {
                return this;
            }
            Object[] objArr = this.f3043d;
            if (objArr.length != 2) {
                return new C0934t(this.f3040a ^ iM1641o, this.f3041b, C0938x.m1635i(iM1614f, objArr), null);
            }
        } else {
            if (!m1617i(iM1641o)) {
                return this;
            }
            int iM1627t = m1627t(iM1641o);
            C0934t<K, V> c0934tM1626s = m1626s(iM1627t);
            if (i11 == 30) {
                C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, c0934tM1626s.f3043d.length));
                int i12 = c23533dM29865m.f78732a;
                int i13 = c23533dM29865m.f78733b;
                int i14 = c23533dM29865m.f78734c;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (true) {
                        if (!C19981l.m26521c(cVar, c0934tM1626s.f3043d[i12])) {
                            if (i12 == i13) {
                                c0934tM1629v = c0934tM1626s;
                                break;
                            }
                            i12 += i14;
                        } else {
                            Object[] objArr2 = c0934tM1626s.f3043d;
                            if (objArr2.length != 2) {
                                c0934tM1629v = new C0934t<>(0, 0, C0938x.m1635i(i12, objArr2), null);
                                break;
                            }
                            c0934tM1629v = null;
                            break;
                        }
                    }
                } else {
                    c0934tM1629v = c0934tM1626s;
                    break;
                }
            } else {
                c0934tM1629v = c0934tM1626s.m1629v(i10, cVar, i11 + 5);
            }
            if (c0934tM1629v != null) {
                return c0934tM1626s != c0934tM1629v ? m1630w(iM1627t, iM1641o, c0934tM1629v) : this;
            }
            Object[] objArr3 = this.f3043d;
            if (objArr3.length != 1) {
                return new C0934t(this.f3040a, this.f3041b ^ iM1641o, C0938x.m1636j(iM1627t, objArr3), null);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public final C0934t<K, V> m1630w(int i10, int i11, C0934t<K, V> c0934t) {
        Object[] objArr = c0934t.f3043d;
        if (objArr.length != 2 || c0934t.f3041b != 0) {
            Object[] objArr2 = this.f3043d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[i10] = c0934t;
            return new C0934t<>(this.f3040a, this.f3041b, objArrCopyOf, null);
        }
        if (this.f3043d.length == 1) {
            c0934t.f3040a = this.f3041b;
            return c0934t;
        }
        int iM1614f = m1614f(i11);
        Object[] objArr3 = this.f3043d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        C19981l.m26524f(objArrCopyOf2, "copyOf(...)");
        C20236f0.m26725g(i10 + 2, i10 + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        C20236f0.m26725g(iM1614f + 2, iM1614f, i10, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iM1614f] = obj;
        objArrCopyOf2[iM1614f + 1] = obj2;
        return new C0934t<>(this.f3040a ^ i11, this.f3041b ^ i11, objArrCopyOf2, null);
    }

    /* JADX INFO: renamed from: x */
    public final V m1631x(int i10) {
        return (V) this.f3043d[i10 + 1];
    }
}
