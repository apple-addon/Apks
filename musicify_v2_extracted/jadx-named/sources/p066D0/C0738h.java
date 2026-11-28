package p066D0;

import bi.AbstractC10068g;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p039Bh.C0404b;
import p067D1.C0748c;
import p803oi.InterfaceC21233l;
import p819pi.InterfaceC21666b;
import p899ue.C23512a;
import p984z0.C25535K0;

/* JADX INFO: renamed from: D0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0738h<E> extends AbstractC10068g<E> implements Collection, InterfaceC21666b {

    /* JADX INFO: renamed from: a */
    public AbstractC0733c f2470a;

    /* JADX INFO: renamed from: b */
    public Object[] f2471b;

    /* JADX INFO: renamed from: c */
    public Object[] f2472c;

    /* JADX INFO: renamed from: d */
    public int f2473d;

    /* JADX INFO: renamed from: e */
    public C0404b f2474e = new C0404b(1);

    /* JADX INFO: renamed from: f */
    public Object[] f2475f;

    /* JADX INFO: renamed from: g */
    public Object[] f2476g;

    /* JADX INFO: renamed from: h */
    public int f2477h;

    public C0738h(AbstractC0733c abstractC0733c, Object[] objArr, Object[] objArr2, int i10) {
        this.f2470a = abstractC0733c;
        this.f2471b = objArr;
        this.f2472c = objArr2;
        this.f2473d = i10;
        this.f2475f = objArr;
        this.f2476g = objArr2;
        this.f2477h = abstractC0733c.mo822d();
    }

    /* JADX INFO: renamed from: g */
    public static void m1315g(Object[] objArr, int i10, Iterator it) {
        while (i10 < 32 && it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m1316A(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f2474e;
    }

    /* JADX INFO: renamed from: B */
    public final AbstractC0731a m1317B(int i10) {
        Object[] objArr = this.f2475f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iM1335W = m1335W() >> 5;
        C23512a.m29825e(i10, iM1335W);
        int i11 = this.f2473d;
        return i11 == 0 ? new C0741k(objArr, i10) : new C0743m(objArr, i10, iM1335W, i11 / 5);
    }

    /* JADX INFO: renamed from: D */
    public final Object[] m1318D(Object[] objArr) {
        if (objArr == null) {
            return m1320F();
        }
        if (m1316A(objArr)) {
            return objArr;
        }
        Object[] objArrM1320F = m1320F();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        C20236f0.m26730l(0, length, 6, objArr, objArrM1320F);
        return objArrM1320F;
    }

    /* JADX INFO: renamed from: E */
    public final Object[] m1319E(int i10, Object[] objArr) {
        if (m1316A(objArr)) {
            C20236f0.m26725g(i10, 0, 32 - i10, objArr, objArr);
            return objArr;
        }
        Object[] objArrM1320F = m1320F();
        C20236f0.m26725g(i10, 0, 32 - i10, objArr, objArrM1320F);
        return objArrM1320F;
    }

    /* JADX INFO: renamed from: F */
    public final Object[] m1320F() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f2474e;
        return objArr;
    }

    /* JADX INFO: renamed from: H */
    public final Object[] m1321H(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f2474e;
        return objArr;
    }

    /* JADX INFO: renamed from: I */
    public final Object[] m1322I(Object[] objArr, int i10, int i11) {
        if (i11 < 0) {
            C25535K0.m31694a("shift should be positive");
        }
        if (i11 == 0) {
            return objArr;
        }
        int iM1357h = C0744n.m1357h(i10, i11);
        Object obj = objArr[iM1357h];
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objM1322I = m1322I((Object[]) obj, i10, i11 - 5);
        if (iM1357h < 31) {
            int i12 = iM1357h + 1;
            if (objArr[i12] != null) {
                if (m1316A(objArr)) {
                    Arrays.fill(objArr, i12, 32, (Object) null);
                }
                Object[] objArrM1320F = m1320F();
                C20236f0.m26725g(0, 0, i12, objArr, objArrM1320F);
                objArr = objArrM1320F;
            }
        }
        if (objM1322I == objArr[iM1357h]) {
            return objArr;
        }
        Object[] objArrM1318D = m1318D(objArr);
        objArrM1318D[iM1357h] = objM1322I;
        return objArrM1318D;
    }

    /* JADX INFO: renamed from: J */
    public final Object[] m1323J(Object[] objArr, int i10, int i11, C0735e c0735e) {
        Object[] objArrM1323J;
        int iM1357h = C0744n.m1357h(i11 - 1, i10);
        if (i10 == 5) {
            c0735e.f2463a = objArr[iM1357h];
            objArrM1323J = null;
        } else {
            Object obj = objArr[iM1357h];
            C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM1323J = m1323J((Object[]) obj, i10 - 5, i11, c0735e);
        }
        if (objArrM1323J == null && iM1357h == 0) {
            return null;
        }
        Object[] objArrM1318D = m1318D(objArr);
        objArrM1318D[iM1357h] = objArrM1323J;
        return objArrM1318D;
    }

    /* JADX INFO: renamed from: K */
    public final void m1324K(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            this.f2475f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f2476g = objArr;
            this.f2477h = i10;
            this.f2473d = i11;
            return;
        }
        C0735e c0735e = new C0735e(null);
        C19981l.m26522d(objArr);
        Object[] objArrM1323J = m1323J(objArr, i11, i10, c0735e);
        C19981l.m26522d(objArrM1323J);
        Object obj = c0735e.f2463a;
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f2476g = (Object[]) obj;
        this.f2477h = i10;
        if (objArrM1323J[1] == null) {
            this.f2475f = (Object[]) objArrM1323J[0];
            this.f2473d = i11 - 5;
        } else {
            this.f2475f = objArrM1323J;
            this.f2473d = i11;
        }
    }

    /* JADX INFO: renamed from: L */
    public final Object[] m1325L(Object[] objArr, int i10, int i11, Iterator<Object[]> it) {
        if (!it.hasNext()) {
            C25535K0.m31694a("invalid buffersIterator");
        }
        if (!(i11 >= 0)) {
            C25535K0.m31694a("negative shift");
        }
        if (i11 == 0) {
            return it.next();
        }
        Object[] objArrM1318D = m1318D(objArr);
        int iM1357h = C0744n.m1357h(i10, i11);
        int i12 = i11 - 5;
        objArrM1318D[iM1357h] = m1325L((Object[]) objArrM1318D[iM1357h], i10, i12, it);
        while (true) {
            iM1357h++;
            if (iM1357h >= 32 || !it.hasNext()) {
                break;
            }
            objArrM1318D[iM1357h] = m1325L((Object[]) objArrM1318D[iM1357h], 0, i12, it);
        }
        return objArrM1318D;
    }

    /* JADX INFO: renamed from: M */
    public final Object[] m1326M(Object[] objArr, int i10, Object[][] objArr2) {
        C19971b c19971bM1378s = C0748c.m1378s(objArr2);
        int i11 = i10 >> 5;
        int i12 = this.f2473d;
        Object[] objArrM1325L = i11 < (1 << i12) ? m1325L(objArr, i10, i12, c19971bM1378s) : m1318D(objArr);
        while (c19971bM1378s.hasNext()) {
            this.f2473d += 5;
            objArrM1325L = m1321H(objArrM1325L);
            int i13 = this.f2473d;
            m1325L(objArrM1325L, 1 << i13, i13, c19971bM1378s);
        }
        return objArrM1325L;
    }

    /* JADX INFO: renamed from: N */
    public final void m1327N(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i10 = this.f2477h;
        int i11 = i10 >> 5;
        int i12 = this.f2473d;
        if (i11 > (1 << i12)) {
            this.f2475f = m1328O(this.f2473d + 5, m1321H(objArr), objArr2);
            this.f2476g = objArr3;
            this.f2473d += 5;
            this.f2477h++;
            return;
        }
        if (objArr == null) {
            this.f2475f = objArr2;
            this.f2476g = objArr3;
            this.f2477h = i10 + 1;
        } else {
            this.f2475f = m1328O(i12, objArr, objArr2);
            this.f2476g = objArr3;
            this.f2477h++;
        }
    }

    /* JADX INFO: renamed from: O */
    public final Object[] m1328O(int i10, Object[] objArr, Object[] objArr2) {
        int iM1357h = C0744n.m1357h(mo1339d() - 1, i10);
        Object[] objArrM1318D = m1318D(objArr);
        if (i10 == 5) {
            objArrM1318D[iM1357h] = objArr2;
            return objArrM1318D;
        }
        objArrM1318D[iM1357h] = m1328O(i10 - 5, (Object[]) objArrM1318D[iM1357h], objArr2);
        return objArrM1318D;
    }

    /* JADX INFO: renamed from: P */
    public final int m1329P(InterfaceC21233l interfaceC21233l, Object[] objArr, int i10, int i11, C0735e c0735e, ArrayList arrayList, ArrayList arrayList2) {
        if (m1316A(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = c0735e.f2463a;
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM1320F = objArr2;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj2 = objArr[i12];
            if (!((Boolean) interfaceC21233l.invoke(obj2)).booleanValue()) {
                if (i11 == 32) {
                    objArrM1320F = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m1320F();
                    i11 = 0;
                }
                objArrM1320F[i11] = obj2;
                i11++;
            }
        }
        c0735e.f2463a = objArrM1320F;
        if (objArr2 != objArrM1320F) {
            arrayList2.add(objArr2);
        }
        return i11;
    }

    /* JADX INFO: renamed from: Q */
    public final int m1330Q(InterfaceC21233l<? super E, Boolean> interfaceC21233l, Object[] objArr, int i10, C0735e c0735e) {
        Object[] objArrM1318D = objArr;
        int i11 = i10;
        boolean z10 = false;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (interfaceC21233l.invoke(obj).booleanValue()) {
                if (!z10) {
                    objArrM1318D = m1318D(objArr);
                    z10 = true;
                    i11 = i12;
                }
            } else if (z10) {
                objArrM1318D[i11] = obj;
                i11++;
            }
        }
        c0735e.f2463a = objArrM1318D;
        return i11;
    }

    /* JADX INFO: renamed from: R */
    public final int m1331R(InterfaceC21233l<? super E, Boolean> interfaceC21233l, int i10, C0735e c0735e) {
        int iM1330Q = m1330Q(interfaceC21233l, this.f2476g, i10, c0735e);
        if (iM1330Q == i10) {
            return i10;
        }
        Object obj = c0735e.f2463a;
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iM1330Q, i10, (Object) null);
        this.f2476g = objArr;
        this.f2477h -= i10 - iM1330Q;
        return iM1330Q;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m1332T(InterfaceC21233l<? super E, Boolean> interfaceC21233l) {
        Object[] objArrM1325L;
        int i10;
        InterfaceC21233l<? super E, Boolean> interfaceC21233l2 = interfaceC21233l;
        int iM1338Z = m1338Z();
        Object[] objArrM1322I = null;
        C0735e c0735e = new C0735e(null);
        boolean z10 = false;
        if (this.f2475f != null) {
            AbstractC0731a abstractC0731aM1317B = m1317B(0);
            int iM1330Q = 32;
            while (iM1330Q == 32 && abstractC0731aM1317B.hasNext()) {
                iM1330Q = m1330Q(interfaceC21233l2, (Object[]) abstractC0731aM1317B.next(), 32, c0735e);
            }
            if (iM1330Q == 32) {
                int iM1331R = m1331R(interfaceC21233l2, iM1338Z, c0735e);
                if (iM1331R == 0) {
                    m1324K(this.f2475f, this.f2477h, this.f2473d);
                }
                if (iM1331R != iM1338Z) {
                }
            } else {
                int i11 = (abstractC0731aM1317B.f2458a - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iM1329P = iM1330Q;
                while (abstractC0731aM1317B.hasNext()) {
                    iM1329P = m1329P(interfaceC21233l2, (Object[]) abstractC0731aM1317B.next(), 32, iM1329P, c0735e, arrayList2, arrayList);
                    interfaceC21233l2 = interfaceC21233l;
                }
                int iM1329P2 = m1329P(interfaceC21233l, this.f2476g, iM1338Z, iM1329P, c0735e, arrayList2, arrayList);
                Object obj = c0735e.f2463a;
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iM1329P2, 32, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrM1325L = this.f2475f;
                    C19981l.m26522d(objArrM1325L);
                } else {
                    objArrM1325L = m1325L(this.f2475f, i11, this.f2473d, arrayList.iterator());
                }
                int size = i11 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    C25535K0.m31694a("invalid size");
                }
                if (size == 0) {
                    this.f2473d = 0;
                } else {
                    int i12 = size - 1;
                    while (true) {
                        i10 = this.f2473d;
                        if ((i12 >> i10) != 0) {
                            break;
                        }
                        this.f2473d = i10 - 5;
                        Object[] objArr2 = objArrM1325L[0];
                        C19981l.m26523e(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrM1325L = objArr2;
                    }
                    objArrM1322I = m1322I(objArrM1325L, i12, i10);
                }
                this.f2475f = objArrM1322I;
                this.f2476g = objArr;
                this.f2477h = size + iM1329P2;
            }
            z10 = true;
        } else if (m1331R(interfaceC21233l2, iM1338Z, c0735e) != iM1338Z) {
            z10 = true;
        }
        if (z10) {
            ((AbstractList) this).modCount++;
        }
        return z10;
    }

    /* JADX INFO: renamed from: U */
    public final Object[] m1333U(Object[] objArr, int i10, int i11, C0735e c0735e) {
        int iM1357h = C0744n.m1357h(i11, i10);
        if (i10 == 0) {
            Object obj = objArr[iM1357h];
            Object[] objArrM1318D = m1318D(objArr);
            C20236f0.m26725g(iM1357h, iM1357h + 1, 32, objArr, objArrM1318D);
            objArrM1318D[31] = c0735e.f2463a;
            c0735e.f2463a = obj;
            return objArrM1318D;
        }
        int iM1357h2 = objArr[31] == null ? C0744n.m1357h(m1335W() - 1, i10) : 31;
        Object[] objArrM1318D2 = m1318D(objArr);
        int i12 = i10 - 5;
        int i13 = iM1357h + 1;
        if (i13 <= iM1357h2) {
            while (true) {
                Object obj2 = objArrM1318D2[iM1357h2];
                C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrM1318D2[iM1357h2] = m1333U((Object[]) obj2, i12, 0, c0735e);
                if (iM1357h2 == i13) {
                    break;
                }
                iM1357h2--;
            }
        }
        Object obj3 = objArrM1318D2[iM1357h];
        C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM1318D2[iM1357h] = m1333U((Object[]) obj3, i12, i11, c0735e);
        return objArrM1318D2;
    }

    /* JADX INFO: renamed from: V */
    public final Object m1334V(Object[] objArr, int i10, int i11, int i12) {
        int i13 = this.f2477h - i10;
        if (i13 == 1) {
            Object obj = this.f2476g[0];
            m1324K(objArr, i10, i11);
            return obj;
        }
        Object[] objArr2 = this.f2476g;
        Object obj2 = objArr2[i12];
        Object[] objArrM1318D = m1318D(objArr2);
        C20236f0.m26725g(i12, i12 + 1, i13, objArr2, objArrM1318D);
        objArrM1318D[i13 - 1] = null;
        this.f2475f = objArr;
        this.f2476g = objArrM1318D;
        this.f2477h = (i10 + i13) - 1;
        this.f2473d = i11;
        return obj2;
    }

    /* JADX INFO: renamed from: W */
    public final int m1335W() {
        int i10 = this.f2477h;
        if (i10 <= 32) {
            return 0;
        }
        return (i10 - 1) & (-32);
    }

    /* JADX INFO: renamed from: X */
    public final Object[] m1336X(Object[] objArr, int i10, int i11, E e10, C0735e c0735e) {
        int iM1357h = C0744n.m1357h(i11, i10);
        Object[] objArrM1318D = m1318D(objArr);
        if (i10 != 0) {
            Object obj = objArrM1318D[iM1357h];
            C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM1318D[iM1357h] = m1336X((Object[]) obj, i10 - 5, i11, e10, c0735e);
            return objArrM1318D;
        }
        if (objArrM1318D != objArr) {
            ((AbstractList) this).modCount++;
        }
        c0735e.f2463a = objArrM1318D[iM1357h];
        objArrM1318D[iM1357h] = e10;
        return objArrM1318D;
    }

    /* JADX INFO: renamed from: Y */
    public final void m1337Y(Collection<? extends E> collection, int i10, Object[] objArr, int i11, Object[][] objArr2, int i12, Object[] objArr3) {
        Object[] objArrM1320F;
        if (i12 < 1) {
            C25535K0.m31694a("requires at least one nullBuffer");
        }
        Object[] objArrM1318D = m1318D(objArr);
        objArr2[0] = objArrM1318D;
        int i13 = i10 & 31;
        int size = ((collection.size() + i10) - 1) & 31;
        int i14 = (i11 - i13) + size;
        if (i14 < 32) {
            C20236f0.m26725g(size + 1, i13, i11, objArrM1318D, objArr3);
        } else {
            int i15 = i14 - 31;
            if (i12 == 1) {
                objArrM1320F = objArrM1318D;
            } else {
                objArrM1320F = m1320F();
                i12--;
                objArr2[i12] = objArrM1320F;
            }
            int i16 = i11 - i15;
            C20236f0.m26725g(0, i16, i11, objArrM1318D, objArr3);
            C20236f0.m26725g(size + 1, i13, i16, objArrM1318D, objArrM1320F);
            objArr3 = objArrM1320F;
        }
        Iterator<? extends E> it = collection.iterator();
        m1315g(objArrM1318D, i13, it);
        for (int i17 = 1; i17 < i12; i17++) {
            Object[] objArrM1320F2 = m1320F();
            m1315g(objArrM1320F2, 0, it);
            objArr2[i17] = objArrM1320F2;
        }
        m1315g(objArr3, 0, it);
    }

    /* JADX INFO: renamed from: Z */
    public final int m1338Z() {
        int i10 = this.f2477h;
        return i10 <= 32 ? i10 : i10 - ((i10 - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        C23512a.m29825e(i10, mo1339d());
        if (i10 == mo1339d()) {
            add(e10);
            return;
        }
        ((AbstractList) this).modCount++;
        int iM1335W = m1335W();
        if (i10 >= iM1335W) {
            m1345y(i10 - iM1335W, e10, this.f2475f);
            return;
        }
        C0735e c0735e = new C0735e(null);
        Object[] objArr = this.f2475f;
        C19981l.m26522d(objArr);
        m1345y(0, c0735e.f2463a, m1344u(objArr, this.f2473d, i10, e10, c0735e));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        Collection<? extends E> collection2;
        Object[] objArrM1320F;
        C23512a.m29825e(i10, this.f2477h);
        if (i10 == this.f2477h) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i11 = (i10 >> 5) << 5;
        int size = ((collection.size() + (this.f2477h - i11)) - 1) / 32;
        if (size == 0) {
            int i12 = i10 & 31;
            int size2 = ((collection.size() + i10) - 1) & 31;
            Object[] objArr = this.f2476g;
            Object[] objArrM1318D = m1318D(objArr);
            C20236f0.m26725g(size2 + 1, i12, m1338Z(), objArr, objArrM1318D);
            m1315g(objArrM1318D, i12, collection.iterator());
            this.f2476g = objArrM1318D;
            this.f2477h = collection.size() + this.f2477h;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iM1338Z = m1338Z();
        int size3 = collection.size() + this.f2477h;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i10 >= m1335W()) {
            objArrM1320F = m1320F();
            collection2 = collection;
            m1337Y(collection2, i10, this.f2476g, iM1338Z, objArr2, size, objArrM1320F);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            if (size3 > iM1338Z) {
                int i13 = size3 - iM1338Z;
                Object[] objArrM1319E = m1319E(i13, this.f2476g);
                m1343s(collection2, i10, i13, objArr2, size, objArrM1319E);
                objArr2 = objArr2;
                objArrM1320F = objArrM1319E;
            } else {
                Object[] objArr3 = this.f2476g;
                objArrM1320F = m1320F();
                int i14 = iM1338Z - size3;
                C20236f0.m26725g(0, i14, iM1338Z, objArr3, objArrM1320F);
                int i15 = 32 - i14;
                Object[] objArrM1319E2 = m1319E(i15, this.f2476g);
                int i16 = size - 1;
                objArr2[i16] = objArrM1319E2;
                m1343s(collection2, i10, i15, objArr2, i16, objArrM1319E2);
                collection2 = collection2;
            }
        }
        this.f2475f = m1326M(this.f2475f, i11, objArr2);
        this.f2476g = objArrM1320F;
        this.f2477h = collection2.size() + this.f2477h;
        return true;
    }

    @Override // bi.AbstractC10068g
    /* JADX INFO: renamed from: d */
    public final int mo1339d() {
        return this.f2477h;
    }

    @Override // bi.AbstractC10068g
    /* JADX INFO: renamed from: e */
    public final E mo1340e(int i10) {
        C23512a.m29823c(i10, mo1339d());
        ((AbstractList) this).modCount++;
        int iM1335W = m1335W();
        if (i10 >= iM1335W) {
            return (E) m1334V(this.f2475f, iM1335W, this.f2473d, i10 - iM1335W);
        }
        C0735e c0735e = new C0735e(this.f2476g[0]);
        Object[] objArr = this.f2475f;
        C19981l.m26522d(objArr);
        m1334V(m1333U(objArr, this.f2473d, i10, c0735e), iM1335W, this.f2473d, 0);
        return (E) c0735e.f2463a;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC0733c m1341f() {
        AbstractC0733c c0736f;
        Object[] objArr = this.f2475f;
        if (objArr == this.f2471b && this.f2476g == this.f2472c) {
            c0736f = this.f2470a;
        } else {
            this.f2474e = new C0404b(1);
            this.f2471b = objArr;
            Object[] objArr2 = this.f2476g;
            this.f2472c = objArr2;
            if (objArr != null) {
                c0736f = new C0736f(objArr, objArr2, this.f2477h, this.f2473d);
            } else if (objArr2.length == 0) {
                c0736f = C0742l.f2485b;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, this.f2477h);
                C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                c0736f = new C0742l(objArrCopyOf);
            }
        }
        this.f2470a = c0736f;
        return c0736f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        Object[] objArr;
        C23512a.m29823c(i10, mo1339d());
        if (m1335W() <= i10) {
            objArr = this.f2476g;
        } else {
            Object[] objArr2 = this.f2475f;
            C19981l.m26522d(objArr2);
            for (int i11 = this.f2473d; i11 > 0; i11 -= 5) {
                Object[] objArr3 = objArr2[C0744n.m1357h(i10, i11)];
                C19981l.m26523e(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return (E) objArr[i10 & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int i10) {
        C23512a.m29825e(i10, this.f2477h);
        return new C0740j(this, i10);
    }

    /* JADX INFO: renamed from: q */
    public final int m1342q() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> collection) {
        return m1332T(new C0737g(collection, 0));
    }

    /* JADX INFO: renamed from: s */
    public final void m1343s(Collection<? extends E> collection, int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        if (this.f2475f == null) {
            throw new IllegalStateException("root is null");
        }
        int i13 = i10 >> 5;
        AbstractC0731a abstractC0731aM1317B = m1317B(m1335W() >> 5);
        int i14 = i12;
        Object[] objArrM1319E = objArr2;
        while (abstractC0731aM1317B.f2458a - 1 != i13) {
            Object[] objArr3 = (Object[]) abstractC0731aM1317B.previous();
            C20236f0.m26725g(0, 32 - i11, 32, objArr3, objArrM1319E);
            objArrM1319E = m1319E(i11, objArr3);
            i14--;
            objArr[i14] = objArrM1319E;
        }
        Object[] objArr4 = (Object[]) abstractC0731aM1317B.previous();
        int iM1335W = i12 - (((m1335W() >> 5) - 1) - i13);
        if (iM1335W < i12) {
            objArr2 = objArr[iM1335W];
            C19981l.m26522d(objArr2);
        }
        m1337Y(collection, i10, objArr4, 32, objArr, iM1335W, objArr2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        C23512a.m29823c(i10, mo1339d());
        if (m1335W() > i10) {
            C0735e c0735e = new C0735e(null);
            Object[] objArr = this.f2475f;
            C19981l.m26522d(objArr);
            this.f2475f = m1336X(objArr, this.f2473d, i10, e10, c0735e);
            return (E) c0735e.f2463a;
        }
        Object[] objArrM1318D = m1318D(this.f2476g);
        if (objArrM1318D != this.f2476g) {
            ((AbstractList) this).modCount++;
        }
        int i11 = i10 & 31;
        E e11 = (E) objArrM1318D[i11];
        objArrM1318D[i11] = e10;
        this.f2476g = objArrM1318D;
        return e11;
    }

    /* JADX INFO: renamed from: u */
    public final Object[] m1344u(Object[] objArr, int i10, int i11, Object obj, C0735e c0735e) {
        Object obj2;
        int iM1357h = C0744n.m1357h(i11, i10);
        if (i10 == 0) {
            c0735e.f2463a = objArr[31];
            Object[] objArrM1318D = m1318D(objArr);
            C20236f0.m26725g(iM1357h + 1, iM1357h, 31, objArr, objArrM1318D);
            objArrM1318D[iM1357h] = obj;
            return objArrM1318D;
        }
        Object[] objArrM1318D2 = m1318D(objArr);
        int i12 = i10 - 5;
        Object obj3 = objArrM1318D2[iM1357h];
        C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM1318D2[iM1357h] = m1344u((Object[]) obj3, i12, i11, obj, c0735e);
        while (true) {
            iM1357h++;
            if (iM1357h >= 32 || (obj2 = objArrM1318D2[iM1357h]) == null) {
                break;
            }
            objArrM1318D2[iM1357h] = m1344u((Object[]) obj2, i12, 0, c0735e.f2463a, c0735e);
        }
        return objArrM1318D2;
    }

    /* JADX INFO: renamed from: y */
    public final void m1345y(int i10, Object obj, Object[] objArr) {
        int iM1338Z = m1338Z();
        Object[] objArrM1318D = m1318D(this.f2476g);
        if (iM1338Z >= 32) {
            Object[] objArr2 = this.f2476g;
            Object obj2 = objArr2[31];
            C20236f0.m26725g(i10 + 1, i10, 31, objArr2, objArrM1318D);
            objArrM1318D[i10] = obj;
            m1327N(objArr, objArrM1318D, m1321H(obj2));
            return;
        }
        C20236f0.m26725g(i10 + 1, i10, iM1338Z, this.f2476g, objArrM1318D);
        objArrM1318D[i10] = obj;
        this.f2475f = objArr;
        this.f2476g = objArrM1318D;
        this.f2477h++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        ((AbstractList) this).modCount++;
        int iM1338Z = m1338Z();
        if (iM1338Z < 32) {
            Object[] objArrM1318D = m1318D(this.f2476g);
            objArrM1318D[iM1338Z] = e10;
            this.f2476g = objArrM1318D;
            this.f2477h = mo1339d() + 1;
        } else {
            m1327N(this.f2475f, this.f2476g, m1321H(e10));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iM1338Z = m1338Z();
        Iterator<? extends E> it = collection.iterator();
        if (32 - iM1338Z >= collection.size()) {
            Object[] objArrM1318D = m1318D(this.f2476g);
            m1315g(objArrM1318D, iM1338Z, it);
            this.f2476g = objArrM1318D;
            this.f2477h = collection.size() + this.f2477h;
            return true;
        }
        int size = ((collection.size() + iM1338Z) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrM1318D2 = m1318D(this.f2476g);
        m1315g(objArrM1318D2, iM1338Z, it);
        objArr[0] = objArrM1318D2;
        for (int i10 = 1; i10 < size; i10++) {
            Object[] objArrM1320F = m1320F();
            m1315g(objArrM1320F, 0, it);
            objArr[i10] = objArrM1320F;
        }
        this.f2475f = m1326M(this.f2475f, m1335W(), objArr);
        Object[] objArrM1320F2 = m1320F();
        m1315g(objArrM1320F2, 0, it);
        this.f2476g = objArrM1320F2;
        this.f2477h = collection.size() + this.f2477h;
        return true;
    }
}
