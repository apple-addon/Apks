package p066D0;

import java.util.Arrays;
import java.util.ListIterator;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p899ue.C23512a;
import p984z0.C25535K0;

/* JADX INFO: renamed from: D0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0736f<E> extends AbstractC0733c<E> {

    /* JADX INFO: renamed from: a */
    public final Object[] f2464a;

    /* JADX INFO: renamed from: b */
    public final Object[] f2465b;

    /* JADX INFO: renamed from: c */
    public final int f2466c;

    /* JADX INFO: renamed from: d */
    public final int f2467d;

    public C0736f(Object[] objArr, Object[] objArr2, int i10, int i11) {
        this.f2464a = objArr;
        this.f2465b = objArr2;
        this.f2466c = i10;
        this.f2467d = i11;
        if (!(mo822d() > 32)) {
            C25535K0.m31694a("Trie-based persistent vector should have at least 33 elements, got " + mo822d());
        }
        int length = objArr2.length;
    }

    /* JADX INFO: renamed from: A */
    public static Object[] m1306A(Object[] objArr, int i10, int i11, Object obj, C0735e c0735e) {
        Object[] objArrCopyOf;
        int iM1357h = C0744n.m1357h(i11, i10);
        if (i10 == 0) {
            if (iM1357h == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            }
            C20236f0.m26725g(iM1357h + 1, iM1357h, 31, objArr, objArrCopyOf);
            c0735e.f2463a = objArr[31];
            objArrCopyOf[iM1357h] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        C19981l.m26524f(objArrCopyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        Object obj2 = objArr[iM1357h];
        C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM1357h] = m1306A((Object[]) obj2, i12, i11, obj, c0735e);
        while (true) {
            iM1357h++;
            if (iM1357h >= 32 || objArrCopyOf2[iM1357h] == null) {
                break;
            }
            Object obj3 = objArr[iM1357h];
            C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iM1357h] = m1306A((Object[]) obj3, i12, 0, c0735e.f2463a, c0735e);
        }
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: D */
    public static Object[] m1307D(Object[] objArr, int i10, int i11, C0735e c0735e) {
        Object[] objArrM1307D;
        int iM1357h = C0744n.m1357h(i11, i10);
        if (i10 == 5) {
            c0735e.f2463a = objArr[iM1357h];
            objArrM1307D = null;
        } else {
            Object obj = objArr[iM1357h];
            C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM1307D = m1307D((Object[]) obj, i10 - 5, i11, c0735e);
        }
        if (objArrM1307D == null && iM1357h == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iM1357h] = objArrM1307D;
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: K */
    public static Object[] m1308K(Object[] objArr, int i10, int i11, Object obj) {
        int iM1357h = C0744n.m1357h(i11, i10);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        if (i10 == 0) {
            objArrCopyOf[iM1357h] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iM1357h];
        C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iM1357h] = m1308K((Object[]) obj2, i10 - 5, i11, obj);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: B */
    public final C0736f m1309B(int i10, Object obj, Object[] objArr) {
        int iM1314J = m1314J();
        int i11 = this.f2466c;
        int i12 = i11 - iM1314J;
        Object[] objArr2 = this.f2465b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        if (i12 < 32) {
            C20236f0.m26725g(i10 + 1, i10, i12, objArr2, objArrCopyOf);
            objArrCopyOf[i10] = obj;
            return new C0736f(objArr, objArrCopyOf, i11 + 1, this.f2467d);
        }
        Object obj2 = objArr2[31];
        C20236f0.m26725g(i10 + 1, i10, i12 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i10] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m1310E(objArr, objArrCopyOf, objArr3);
    }

    /* JADX INFO: renamed from: E */
    public final C0736f<E> m1310E(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i10 = this.f2466c;
        int i11 = i10 >> 5;
        int i12 = this.f2467d;
        if (i11 <= (1 << i12)) {
            return new C0736f<>(m1311F(i12, objArr, objArr2), objArr3, i10 + 1, i12);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i13 = i12 + 5;
        return new C0736f<>(m1311F(i13, objArr4, objArr2), objArr3, i10 + 1, i13);
    }

    /* JADX INFO: renamed from: F */
    public final Object[] m1311F(int i10, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iM1357h = C0744n.m1357h(mo822d() - 1, i10);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i10 == 5) {
            objArrCopyOf[iM1357h] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iM1357h] = m1311F(i10 - 5, (Object[]) objArrCopyOf[iM1357h], objArr2);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: H */
    public final Object[] m1312H(Object[] objArr, int i10, int i11, C0735e c0735e) {
        Object[] objArrCopyOf;
        int iM1357h = C0744n.m1357h(i11, i10);
        if (i10 == 0) {
            if (iM1357h == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            }
            C20236f0.m26725g(iM1357h, iM1357h + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = c0735e.f2463a;
            c0735e.f2463a = objArr[iM1357h];
            return objArrCopyOf;
        }
        int iM1357h2 = objArr[31] == null ? C0744n.m1357h(m1314J() - 1, i10) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        C19981l.m26524f(objArrCopyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        int i13 = iM1357h + 1;
        if (i13 <= iM1357h2) {
            while (true) {
                Object obj = objArrCopyOf2[iM1357h2];
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iM1357h2] = m1312H((Object[]) obj, i12, 0, c0735e);
                if (iM1357h2 == i13) {
                    break;
                }
                iM1357h2--;
            }
        }
        Object obj2 = objArrCopyOf2[iM1357h];
        C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM1357h] = m1312H((Object[]) obj2, i12, i11, c0735e);
        return objArrCopyOf2;
    }

    /* JADX INFO: renamed from: I */
    public final AbstractC0733c m1313I(Object[] objArr, int i10, int i11, int i12) {
        int i13 = this.f2466c - i10;
        if (i13 != 1) {
            Object[] objArr2 = this.f2465b;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            C19981l.m26524f(objArrCopyOf, "copyOf(...)");
            int i14 = i13 - 1;
            if (i12 < i14) {
                C20236f0.m26725g(i12, i12 + 1, i13, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i14] = null;
            return new C0736f(objArr, objArrCopyOf, (i10 + i13) - 1, i11);
        }
        if (i11 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                C19981l.m26524f(objArr, "copyOf(...)");
            }
            return new C0742l(objArr);
        }
        C0735e c0735e = new C0735e(null);
        Object[] objArrM1307D = m1307D(objArr, i11, i10 - 1, c0735e);
        C19981l.m26522d(objArrM1307D);
        Object obj = c0735e.f2463a;
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (objArrM1307D[1] != null) {
            return new C0736f(objArrM1307D, objArr3, i10, i11);
        }
        Object obj2 = objArrM1307D[0];
        C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new C0736f((Object[]) obj2, objArr3, i10, i11 - 5);
    }

    /* JADX INFO: renamed from: J */
    public final int m1314J() {
        return (this.f2466c - 1) & (-32);
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f2466c;
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: e */
    public final AbstractC0733c mo1299e(int i10, E e10) {
        int i11 = this.f2466c;
        C23512a.m29825e(i10, i11);
        if (i10 == i11) {
            return mo1300f(e10);
        }
        int iM1314J = m1314J();
        Object[] objArr = this.f2464a;
        if (i10 >= iM1314J) {
            return m1309B(i10 - iM1314J, e10, objArr);
        }
        C0735e c0735e = new C0735e(null);
        return m1309B(0, c0735e.f2463a, m1306A(objArr, this.f2467d, i10, e10, c0735e));
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: f */
    public final AbstractC0733c mo1300f(E e10) {
        int iM1314J = m1314J();
        int i10 = this.f2466c;
        int i11 = i10 - iM1314J;
        Object[] objArr = this.f2464a;
        Object[] objArr2 = this.f2465b;
        if (i11 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = e10;
            return m1310E(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i11] = e10;
        return new C0736f(objArr, objArrCopyOf, i10 + 1, this.f2467d);
    }

    @Override // java.util.List
    public final E get(int i10) {
        Object[] objArr;
        C23512a.m29823c(i10, mo822d());
        if (m1314J() <= i10) {
            objArr = this.f2465b;
        } else {
            Object[] objArr2 = this.f2464a;
            for (int i11 = this.f2467d; i11 > 0; i11 -= 5) {
                Object[] objArr3 = objArr2[C0744n.m1357h(i10, i11)];
                C19981l.m26523e(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return (E) objArr[i10 & 31];
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final ListIterator<E> listIterator(int i10) {
        C23512a.m29825e(i10, this.f2466c);
        return new C0739i(i10, this.f2466c, (this.f2467d / 5) + 1, this.f2464a, this.f2465b);
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: q */
    public final C0738h mo1302q() {
        return new C0738h(this, this.f2464a, this.f2465b, this.f2467d);
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: s */
    public final AbstractC0733c mo1303s(C0732b c0732b) {
        C0738h c0738h = new C0738h(this, this.f2464a, this.f2465b, this.f2467d);
        c0738h.m1332T(c0732b);
        return c0738h.m1341f();
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: u */
    public final AbstractC0733c mo1304u(int i10) {
        C23512a.m29823c(i10, this.f2466c);
        int iM1314J = m1314J();
        Object[] objArr = this.f2464a;
        int i11 = this.f2467d;
        return i10 >= iM1314J ? m1313I(objArr, iM1314J, i11, i10 - iM1314J) : m1313I(m1312H(objArr, i11, i10, new C0735e(this.f2465b[0])), iM1314J, i11, 0);
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: y */
    public final AbstractC0733c mo1305y(int i10, E e10) {
        int i11 = this.f2466c;
        C23512a.m29823c(i10, i11);
        int iM1314J = m1314J();
        Object[] objArr = this.f2464a;
        Object[] objArr2 = this.f2465b;
        int i12 = this.f2467d;
        if (iM1314J > i10) {
            return new C0736f(m1308K(objArr, i12, i10, e10), objArr2, i11, i12);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10 & 31] = e10;
        return new C0736f(objArr, objArrCopyOf, i11, i12);
    }
}
