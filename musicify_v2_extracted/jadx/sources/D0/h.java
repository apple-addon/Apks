package D0;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.C5258b;
import p042bi.AbstractC3143g;
import p242la.C5335f0;
import p506z0.K0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h<E> extends AbstractC3143g<E> implements Collection, p328pi.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f2471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f2472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f2473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bh.b f2475e = new Bh.b(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f2476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f2477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2478h;

    public h(c cVar, Object[] objArr, Object[] objArr2, int i10) {
        this.f2471a = cVar;
        this.f2472b = objArr;
        this.f2473c = objArr2;
        this.f2474d = i10;
        this.f2476f = objArr;
        this.f2477g = objArr2;
        this.f2478h = cVar.d();
    }

    public static void g(Object[] objArr, int i10, Iterator it) {
        while (i10 < 32 && it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
    }

    public final boolean A(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f2475e;
    }

    public final a B(int i10) {
        Object[] objArr = this.f2476f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iW = W() >> 5;
        p423ue.a.e(i10, iW);
        int i11 = this.f2474d;
        return i11 == 0 ? new k(objArr, i10) : new m(objArr, i10, iW, i11 / 5);
    }

    public final Object[] D(Object[] objArr) {
        if (objArr == null) {
            return F();
        }
        if (A(objArr)) {
            return objArr;
        }
        Object[] objArrF = F();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        C5335f0.l(0, length, 6, objArr, objArrF);
        return objArrF;
    }

    public final Object[] E(int i10, Object[] objArr) {
        if (A(objArr)) {
            C5335f0.g(i10, 0, 32 - i10, objArr, objArr);
            return objArr;
        }
        Object[] objArrF = F();
        C5335f0.g(i10, 0, 32 - i10, objArr, objArrF);
        return objArrF;
    }

    public final Object[] F() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f2475e;
        return objArr;
    }

    public final Object[] H(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f2475e;
        return objArr;
    }

    public final Object[] I(Object[] objArr, int i10, int i11) {
        if (i11 < 0) {
            K0.a("shift should be positive");
        }
        if (i11 == 0) {
            return objArr;
        }
        int iH = n.h(i10, i11);
        Object obj = objArr[iH];
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objI = I((Object[]) obj, i10, i11 - 5);
        if (iH < 31) {
            int i12 = iH + 1;
            if (objArr[i12] != null) {
                if (A(objArr)) {
                    Arrays.fill(objArr, i12, 32, (Object) null);
                }
                Object[] objArrF = F();
                C5335f0.g(0, 0, i12, objArr, objArrF);
                objArr = objArrF;
            }
        }
        if (objI == objArr[iH]) {
            return objArr;
        }
        Object[] objArrD = D(objArr);
        objArrD[iH] = objI;
        return objArrD;
    }

    public final Object[] J(Object[] objArr, int i10, int i11, e eVar) {
        Object[] objArrJ;
        int iH = n.h(i11 - 1, i10);
        if (i10 == 5) {
            eVar.f2464a = objArr[iH];
            objArrJ = null;
        } else {
            Object obj = objArr[iH];
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrJ = J((Object[]) obj, i10 - 5, i11, eVar);
        }
        if (objArrJ == null && iH == 0) {
            return null;
        }
        Object[] objArrD = D(objArr);
        objArrD[iH] = objArrJ;
        return objArrD;
    }

    public final void K(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            this.f2476f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f2477g = objArr;
            this.f2478h = i10;
            this.f2474d = i11;
            return;
        }
        e eVar = new e(null);
        kotlin.jvm.internal.l.d(objArr);
        Object[] objArrJ = J(objArr, i11, i10, eVar);
        kotlin.jvm.internal.l.d(objArrJ);
        Object obj = eVar.f2464a;
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f2477g = (Object[]) obj;
        this.f2478h = i10;
        if (objArrJ[1] == null) {
            this.f2476f = (Object[]) objArrJ[0];
            this.f2474d = i11 - 5;
        } else {
            this.f2476f = objArrJ;
            this.f2474d = i11;
        }
    }

    public final Object[] L(Object[] objArr, int i10, int i11, Iterator<Object[]> it) {
        if (!it.hasNext()) {
            K0.a("invalid buffersIterator");
        }
        if (!(i11 >= 0)) {
            K0.a("negative shift");
        }
        if (i11 == 0) {
            return it.next();
        }
        Object[] objArrD = D(objArr);
        int iH = n.h(i10, i11);
        int i12 = i11 - 5;
        objArrD[iH] = L((Object[]) objArrD[iH], i10, i12, it);
        while (true) {
            iH++;
            if (iH >= 32 || !it.hasNext()) {
                break;
            }
            objArrD[iH] = L((Object[]) objArrD[iH], 0, i12, it);
        }
        return objArrD;
    }

    public final Object[] M(Object[] objArr, int i10, Object[][] objArr2) {
        C5258b c5258bS = D1.c.s(objArr2);
        int i11 = i10 >> 5;
        int i12 = this.f2474d;
        Object[] objArrL = i11 < (1 << i12) ? L(objArr, i10, i12, c5258bS) : D(objArr);
        while (c5258bS.hasNext()) {
            this.f2474d += 5;
            objArrL = H(objArrL);
            int i13 = this.f2474d;
            L(objArrL, 1 << i13, i13, c5258bS);
        }
        return objArrL;
    }

    public final void N(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i10 = this.f2478h;
        int i11 = i10 >> 5;
        int i12 = this.f2474d;
        if (i11 > (1 << i12)) {
            this.f2476f = O(this.f2474d + 5, H(objArr), objArr2);
            this.f2477g = objArr3;
            this.f2474d += 5;
            this.f2478h++;
            return;
        }
        if (objArr == null) {
            this.f2476f = objArr2;
            this.f2477g = objArr3;
            this.f2478h = i10 + 1;
        } else {
            this.f2476f = O(i12, objArr, objArr2);
            this.f2477g = objArr3;
            this.f2478h++;
        }
    }

    public final Object[] O(int i10, Object[] objArr, Object[] objArr2) {
        int iH = n.h(d() - 1, i10);
        Object[] objArrD = D(objArr);
        if (i10 == 5) {
            objArrD[iH] = objArr2;
            return objArrD;
        }
        objArrD[iH] = O(i10 - 5, (Object[]) objArrD[iH], objArr2);
        return objArrD;
    }

    public final int P(p308oi.l lVar, Object[] objArr, int i10, int i11, e eVar, ArrayList arrayList, ArrayList arrayList2) {
        if (A(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = eVar.f2464a;
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrF = objArr2;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj2 = objArr[i12];
            if (!((Boolean) lVar.invoke(obj2)).booleanValue()) {
                if (i11 == 32) {
                    objArrF = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : F();
                    i11 = 0;
                }
                objArrF[i11] = obj2;
                i11++;
            }
        }
        eVar.f2464a = objArrF;
        if (objArr2 != objArrF) {
            arrayList2.add(objArr2);
        }
        return i11;
    }

    public final int Q(p308oi.l<? super E, Boolean> lVar, Object[] objArr, int i10, e eVar) {
        Object[] objArrD = objArr;
        int i11 = i10;
        boolean z10 = false;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (lVar.invoke(obj).booleanValue()) {
                if (!z10) {
                    objArrD = D(objArr);
                    z10 = true;
                    i11 = i12;
                }
            } else if (z10) {
                objArrD[i11] = obj;
                i11++;
            }
        }
        eVar.f2464a = objArrD;
        return i11;
    }

    public final int R(p308oi.l<? super E, Boolean> lVar, int i10, e eVar) {
        int iQ = Q(lVar, this.f2477g, i10, eVar);
        if (iQ == i10) {
            return i10;
        }
        Object obj = eVar.f2464a;
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iQ, i10, (Object) null);
        this.f2477g = objArr;
        this.f2478h -= i10 - iQ;
        return iQ;
    }

    public final boolean T(p308oi.l<? super E, Boolean> lVar) {
        Object[] objArrL;
        int i10;
        p308oi.l<? super E, Boolean> lVar2 = lVar;
        int iZ = Z();
        Object[] objArrI = null;
        e eVar = new e(null);
        boolean z10 = false;
        if (this.f2476f != null) {
            a aVarB = B(0);
            int iQ = 32;
            while (iQ == 32 && aVarB.hasNext()) {
                iQ = Q(lVar2, (Object[]) aVarB.next(), 32, eVar);
            }
            if (iQ == 32) {
                int iR = R(lVar2, iZ, eVar);
                if (iR == 0) {
                    K(this.f2476f, this.f2478h, this.f2474d);
                }
                if (iR != iZ) {
                }
            } else {
                int i11 = (aVarB.f2459a - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iP = iQ;
                while (aVarB.hasNext()) {
                    iP = P(lVar2, (Object[]) aVarB.next(), 32, iP, eVar, arrayList2, arrayList);
                    lVar2 = lVar;
                }
                int iP2 = P(lVar, this.f2477g, iZ, iP, eVar, arrayList2, arrayList);
                Object obj = eVar.f2464a;
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iP2, 32, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrL = this.f2476f;
                    kotlin.jvm.internal.l.d(objArrL);
                } else {
                    objArrL = L(this.f2476f, i11, this.f2474d, arrayList.iterator());
                }
                int size = i11 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    K0.a("invalid size");
                }
                if (size == 0) {
                    this.f2474d = 0;
                } else {
                    int i12 = size - 1;
                    while (true) {
                        i10 = this.f2474d;
                        if ((i12 >> i10) != 0) {
                            break;
                        }
                        this.f2474d = i10 - 5;
                        Object[] objArr2 = objArrL[0];
                        kotlin.jvm.internal.l.e(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrL = objArr2;
                    }
                    objArrI = I(objArrL, i12, i10);
                }
                this.f2476f = objArrI;
                this.f2477g = objArr;
                this.f2478h = size + iP2;
            }
            z10 = true;
        } else if (R(lVar2, iZ, eVar) != iZ) {
            z10 = true;
        }
        if (z10) {
            ((AbstractList) this).modCount++;
        }
        return z10;
    }

    public final Object[] U(Object[] objArr, int i10, int i11, e eVar) {
        int iH = n.h(i11, i10);
        if (i10 == 0) {
            Object obj = objArr[iH];
            Object[] objArrD = D(objArr);
            C5335f0.g(iH, iH + 1, 32, objArr, objArrD);
            objArrD[31] = eVar.f2464a;
            eVar.f2464a = obj;
            return objArrD;
        }
        int iH2 = objArr[31] == null ? n.h(W() - 1, i10) : 31;
        Object[] objArrD2 = D(objArr);
        int i12 = i10 - 5;
        int i13 = iH + 1;
        if (i13 <= iH2) {
            while (true) {
                Object obj2 = objArrD2[iH2];
                kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrD2[iH2] = U((Object[]) obj2, i12, 0, eVar);
                if (iH2 == i13) {
                    break;
                }
                iH2--;
            }
        }
        Object obj3 = objArrD2[iH];
        kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrD2[iH] = U((Object[]) obj3, i12, i11, eVar);
        return objArrD2;
    }

    public final Object V(Object[] objArr, int i10, int i11, int i12) {
        int i13 = this.f2478h - i10;
        if (i13 == 1) {
            Object obj = this.f2477g[0];
            K(objArr, i10, i11);
            return obj;
        }
        Object[] objArr2 = this.f2477g;
        Object obj2 = objArr2[i12];
        Object[] objArrD = D(objArr2);
        C5335f0.g(i12, i12 + 1, i13, objArr2, objArrD);
        objArrD[i13 - 1] = null;
        this.f2476f = objArr;
        this.f2477g = objArrD;
        this.f2478h = (i10 + i13) - 1;
        this.f2474d = i11;
        return obj2;
    }

    public final int W() {
        int i10 = this.f2478h;
        if (i10 <= 32) {
            return 0;
        }
        return (i10 - 1) & (-32);
    }

    public final Object[] X(Object[] objArr, int i10, int i11, E e10, e eVar) {
        int iH = n.h(i11, i10);
        Object[] objArrD = D(objArr);
        if (i10 != 0) {
            Object obj = objArrD[iH];
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrD[iH] = X((Object[]) obj, i10 - 5, i11, e10, eVar);
            return objArrD;
        }
        if (objArrD != objArr) {
            ((AbstractList) this).modCount++;
        }
        eVar.f2464a = objArrD[iH];
        objArrD[iH] = e10;
        return objArrD;
    }

    public final void Y(Collection<? extends E> collection, int i10, Object[] objArr, int i11, Object[][] objArr2, int i12, Object[] objArr3) {
        Object[] objArrF;
        if (i12 < 1) {
            K0.a("requires at least one nullBuffer");
        }
        Object[] objArrD = D(objArr);
        objArr2[0] = objArrD;
        int i13 = i10 & 31;
        int size = ((collection.size() + i10) - 1) & 31;
        int i14 = (i11 - i13) + size;
        if (i14 < 32) {
            C5335f0.g(size + 1, i13, i11, objArrD, objArr3);
        } else {
            int i15 = i14 - 31;
            if (i12 == 1) {
                objArrF = objArrD;
            } else {
                objArrF = F();
                i12--;
                objArr2[i12] = objArrF;
            }
            int i16 = i11 - i15;
            C5335f0.g(0, i16, i11, objArrD, objArr3);
            C5335f0.g(size + 1, i13, i16, objArrD, objArrF);
            objArr3 = objArrF;
        }
        Iterator<? extends E> it = collection.iterator();
        g(objArrD, i13, it);
        for (int i17 = 1; i17 < i12; i17++) {
            Object[] objArrF2 = F();
            g(objArrF2, 0, it);
            objArr2[i17] = objArrF2;
        }
        g(objArr3, 0, it);
    }

    public final int Z() {
        int i10 = this.f2478h;
        return i10 <= 32 ? i10 : i10 - ((i10 - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        p423ue.a.e(i10, d());
        if (i10 == d()) {
            add(e10);
            return;
        }
        ((AbstractList) this).modCount++;
        int iW = W();
        if (i10 >= iW) {
            y(i10 - iW, e10, this.f2476f);
            return;
        }
        e eVar = new e(null);
        Object[] objArr = this.f2476f;
        kotlin.jvm.internal.l.d(objArr);
        y(0, eVar.f2464a, u(objArr, this.f2474d, i10, e10, eVar));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        Collection<? extends E> collection2;
        Object[] objArrF;
        p423ue.a.e(i10, this.f2478h);
        if (i10 == this.f2478h) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i11 = (i10 >> 5) << 5;
        int size = ((collection.size() + (this.f2478h - i11)) - 1) / 32;
        if (size == 0) {
            int i12 = i10 & 31;
            int size2 = ((collection.size() + i10) - 1) & 31;
            Object[] objArr = this.f2477g;
            Object[] objArrD = D(objArr);
            C5335f0.g(size2 + 1, i12, Z(), objArr, objArrD);
            g(objArrD, i12, collection.iterator());
            this.f2477g = objArrD;
            this.f2478h = collection.size() + this.f2478h;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iZ = Z();
        int size3 = collection.size() + this.f2478h;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i10 >= W()) {
            objArrF = F();
            collection2 = collection;
            Y(collection2, i10, this.f2477g, iZ, objArr2, size, objArrF);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            if (size3 > iZ) {
                int i13 = size3 - iZ;
                Object[] objArrE = E(i13, this.f2477g);
                s(collection2, i10, i13, objArr2, size, objArrE);
                objArr2 = objArr2;
                objArrF = objArrE;
            } else {
                Object[] objArr3 = this.f2477g;
                objArrF = F();
                int i14 = iZ - size3;
                C5335f0.g(0, i14, iZ, objArr3, objArrF);
                int i15 = 32 - i14;
                Object[] objArrE2 = E(i15, this.f2477g);
                int i16 = size - 1;
                objArr2[i16] = objArrE2;
                s(collection2, i10, i15, objArr2, i16, objArrE2);
                collection2 = collection2;
            }
        }
        this.f2476f = M(this.f2476f, i11, objArr2);
        this.f2477g = objArrF;
        this.f2478h = collection2.size() + this.f2478h;
        return true;
    }

    @Override // p042bi.AbstractC3143g
    public final int d() {
        return this.f2478h;
    }

    @Override // p042bi.AbstractC3143g
    public final E e(int i10) {
        p423ue.a.c(i10, d());
        ((AbstractList) this).modCount++;
        int iW = W();
        if (i10 >= iW) {
            return (E) V(this.f2476f, iW, this.f2474d, i10 - iW);
        }
        e eVar = new e(this.f2477g[0]);
        Object[] objArr = this.f2476f;
        kotlin.jvm.internal.l.d(objArr);
        V(U(objArr, this.f2474d, i10, eVar), iW, this.f2474d, 0);
        return (E) eVar.f2464a;
    }

    public final c f() {
        c fVar;
        Object[] objArr = this.f2476f;
        if (objArr == this.f2472b && this.f2477g == this.f2473c) {
            fVar = this.f2471a;
        } else {
            this.f2475e = new Bh.b(1);
            this.f2472b = objArr;
            Object[] objArr2 = this.f2477g;
            this.f2473c = objArr2;
            if (objArr != null) {
                fVar = new f(objArr, objArr2, this.f2478h, this.f2474d);
            } else if (objArr2.length == 0) {
                fVar = l.f2486b;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, this.f2478h);
                kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
                fVar = new l(objArrCopyOf);
            }
        }
        this.f2471a = fVar;
        return fVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        Object[] objArr;
        p423ue.a.c(i10, d());
        if (W() <= i10) {
            objArr = this.f2477g;
        } else {
            Object[] objArr2 = this.f2476f;
            kotlin.jvm.internal.l.d(objArr2);
            for (int i11 = this.f2474d; i11 > 0; i11 -= 5) {
                Object[] objArr3 = objArr2[n.h(i10, i11)];
                kotlin.jvm.internal.l.e(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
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
        p423ue.a.e(i10, this.f2478h);
        return new j(this, i10);
    }

    public final int q() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> collection) {
        return T(new g(collection, 0));
    }

    public final void s(Collection<? extends E> collection, int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        if (this.f2476f == null) {
            throw new IllegalStateException("root is null");
        }
        int i13 = i10 >> 5;
        a aVarB = B(W() >> 5);
        int i14 = i12;
        Object[] objArrE = objArr2;
        while (aVarB.f2459a - 1 != i13) {
            Object[] objArr3 = (Object[]) aVarB.previous();
            C5335f0.g(0, 32 - i11, 32, objArr3, objArrE);
            objArrE = E(i11, objArr3);
            i14--;
            objArr[i14] = objArrE;
        }
        Object[] objArr4 = (Object[]) aVarB.previous();
        int iW = i12 - (((W() >> 5) - 1) - i13);
        if (iW < i12) {
            objArr2 = objArr[iW];
            kotlin.jvm.internal.l.d(objArr2);
        }
        Y(collection, i10, objArr4, 32, objArr, iW, objArr2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        p423ue.a.c(i10, d());
        if (W() > i10) {
            e eVar = new e(null);
            Object[] objArr = this.f2476f;
            kotlin.jvm.internal.l.d(objArr);
            this.f2476f = X(objArr, this.f2474d, i10, e10, eVar);
            return (E) eVar.f2464a;
        }
        Object[] objArrD = D(this.f2477g);
        if (objArrD != this.f2477g) {
            ((AbstractList) this).modCount++;
        }
        int i11 = i10 & 31;
        E e11 = (E) objArrD[i11];
        objArrD[i11] = e10;
        this.f2477g = objArrD;
        return e11;
    }

    public final Object[] u(Object[] objArr, int i10, int i11, Object obj, e eVar) {
        Object obj2;
        int iH = n.h(i11, i10);
        if (i10 == 0) {
            eVar.f2464a = objArr[31];
            Object[] objArrD = D(objArr);
            C5335f0.g(iH + 1, iH, 31, objArr, objArrD);
            objArrD[iH] = obj;
            return objArrD;
        }
        Object[] objArrD2 = D(objArr);
        int i12 = i10 - 5;
        Object obj3 = objArrD2[iH];
        kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrD2[iH] = u((Object[]) obj3, i12, i11, obj, eVar);
        while (true) {
            iH++;
            if (iH >= 32 || (obj2 = objArrD2[iH]) == null) {
                break;
            }
            objArrD2[iH] = u((Object[]) obj2, i12, 0, eVar.f2464a, eVar);
        }
        return objArrD2;
    }

    public final void y(int i10, Object obj, Object[] objArr) {
        int iZ = Z();
        Object[] objArrD = D(this.f2477g);
        if (iZ >= 32) {
            Object[] objArr2 = this.f2477g;
            Object obj2 = objArr2[31];
            C5335f0.g(i10 + 1, i10, 31, objArr2, objArrD);
            objArrD[i10] = obj;
            N(objArr, objArrD, H(obj2));
            return;
        }
        C5335f0.g(i10 + 1, i10, iZ, this.f2477g, objArrD);
        objArrD[i10] = obj;
        this.f2476f = objArr;
        this.f2477g = objArrD;
        this.f2478h++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        ((AbstractList) this).modCount++;
        int iZ = Z();
        if (iZ < 32) {
            Object[] objArrD = D(this.f2477g);
            objArrD[iZ] = e10;
            this.f2477g = objArrD;
            this.f2478h = d() + 1;
        } else {
            N(this.f2476f, this.f2477g, H(e10));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iZ = Z();
        Iterator<? extends E> it = collection.iterator();
        if (32 - iZ >= collection.size()) {
            Object[] objArrD = D(this.f2477g);
            g(objArrD, iZ, it);
            this.f2477g = objArrD;
            this.f2478h = collection.size() + this.f2478h;
            return true;
        }
        int size = ((collection.size() + iZ) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrD2 = D(this.f2477g);
        g(objArrD2, iZ, it);
        objArr[0] = objArrD2;
        for (int i10 = 1; i10 < size; i10++) {
            Object[] objArrF = F();
            g(objArrF, 0, it);
            objArr[i10] = objArrF;
        }
        this.f2476f = M(this.f2476f, W(), objArr);
        Object[] objArrF2 = F();
        g(objArrF2, 0, it);
        this.f2477g = objArrF2;
        this.f2478h = collection.size() + this.f2478h;
        return true;
    }
}
