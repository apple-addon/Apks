package D0;

import java.util.Arrays;
import java.util.ListIterator;
import p242la.C5335f0;
import p506z0.K0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f<E> extends c<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f2465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f2466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2468d;

    public f(Object[] objArr, Object[] objArr2, int i10, int i11) {
        this.f2465a = objArr;
        this.f2466b = objArr2;
        this.f2467c = i10;
        this.f2468d = i11;
        if (!(d() > 32)) {
            K0.a("Trie-based persistent vector should have at least 33 elements, got " + d());
        }
        int length = objArr2.length;
    }

    public static Object[] A(Object[] objArr, int i10, int i11, Object obj, e eVar) {
        Object[] objArrCopyOf;
        int iH = n.h(i11, i10);
        if (i10 == 0) {
            if (iH == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            }
            C5335f0.g(iH + 1, iH, 31, objArr, objArrCopyOf);
            eVar.f2464a = objArr[31];
            objArrCopyOf[iH] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        kotlin.jvm.internal.l.f(objArrCopyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        Object obj2 = objArr[iH];
        kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iH] = A((Object[]) obj2, i12, i11, obj, eVar);
        while (true) {
            iH++;
            if (iH >= 32 || objArrCopyOf2[iH] == null) {
                break;
            }
            Object obj3 = objArr[iH];
            kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iH] = A((Object[]) obj3, i12, 0, eVar.f2464a, eVar);
        }
        return objArrCopyOf2;
    }

    public static Object[] D(Object[] objArr, int i10, int i11, e eVar) {
        Object[] objArrD;
        int iH = n.h(i11, i10);
        if (i10 == 5) {
            eVar.f2464a = objArr[iH];
            objArrD = null;
        } else {
            Object obj = objArr[iH];
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrD = D((Object[]) obj, i10 - 5, i11, eVar);
        }
        if (objArrD == null && iH == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iH] = objArrD;
        return objArrCopyOf;
    }

    public static Object[] K(Object[] objArr, int i10, int i11, Object obj) {
        int iH = n.h(i11, i10);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        if (i10 == 0) {
            objArrCopyOf[iH] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iH];
        kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iH] = K((Object[]) obj2, i10 - 5, i11, obj);
        return objArrCopyOf;
    }

    public final f B(int i10, Object obj, Object[] objArr) {
        int iJ = J();
        int i11 = this.f2467c;
        int i12 = i11 - iJ;
        Object[] objArr2 = this.f2466b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        if (i12 < 32) {
            C5335f0.g(i10 + 1, i10, i12, objArr2, objArrCopyOf);
            objArrCopyOf[i10] = obj;
            return new f(objArr, objArrCopyOf, i11 + 1, this.f2468d);
        }
        Object obj2 = objArr2[31];
        C5335f0.g(i10 + 1, i10, i12 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i10] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return E(objArr, objArrCopyOf, objArr3);
    }

    public final f<E> E(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i10 = this.f2467c;
        int i11 = i10 >> 5;
        int i12 = this.f2468d;
        if (i11 <= (1 << i12)) {
            return new f<>(F(i12, objArr, objArr2), objArr3, i10 + 1, i12);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i13 = i12 + 5;
        return new f<>(F(i13, objArr4, objArr2), objArr3, i10 + 1, i13);
    }

    public final Object[] F(int i10, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iH = n.h(d() - 1, i10);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i10 == 5) {
            objArrCopyOf[iH] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iH] = F(i10 - 5, (Object[]) objArrCopyOf[iH], objArr2);
        return objArrCopyOf;
    }

    public final Object[] H(Object[] objArr, int i10, int i11, e eVar) {
        Object[] objArrCopyOf;
        int iH = n.h(i11, i10);
        if (i10 == 0) {
            if (iH == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            }
            C5335f0.g(iH, iH + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = eVar.f2464a;
            eVar.f2464a = objArr[iH];
            return objArrCopyOf;
        }
        int iH2 = objArr[31] == null ? n.h(J() - 1, i10) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        kotlin.jvm.internal.l.f(objArrCopyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        int i13 = iH + 1;
        if (i13 <= iH2) {
            while (true) {
                Object obj = objArrCopyOf2[iH2];
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iH2] = H((Object[]) obj, i12, 0, eVar);
                if (iH2 == i13) {
                    break;
                }
                iH2--;
            }
        }
        Object obj2 = objArrCopyOf2[iH];
        kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iH] = H((Object[]) obj2, i12, i11, eVar);
        return objArrCopyOf2;
    }

    public final c I(Object[] objArr, int i10, int i11, int i12) {
        int i13 = this.f2467c - i10;
        if (i13 != 1) {
            Object[] objArr2 = this.f2466b;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            int i14 = i13 - 1;
            if (i12 < i14) {
                C5335f0.g(i12, i12 + 1, i13, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i14] = null;
            return new f(objArr, objArrCopyOf, (i10 + i13) - 1, i11);
        }
        if (i11 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                kotlin.jvm.internal.l.f(objArr, "copyOf(...)");
            }
            return new l(objArr);
        }
        e eVar = new e(null);
        Object[] objArrD = D(objArr, i11, i10 - 1, eVar);
        kotlin.jvm.internal.l.d(objArrD);
        Object obj = eVar.f2464a;
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (objArrD[1] != null) {
            return new f(objArrD, objArr3, i10, i11);
        }
        Object obj2 = objArrD[0];
        kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new f((Object[]) obj2, objArr3, i10, i11 - 5);
    }

    public final int J() {
        return (this.f2467c - 1) & (-32);
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f2467c;
    }

    @Override // D0.c
    public final c e(int i10, E e10) {
        int i11 = this.f2467c;
        p423ue.a.e(i10, i11);
        if (i10 == i11) {
            return f(e10);
        }
        int iJ = J();
        Object[] objArr = this.f2465a;
        if (i10 >= iJ) {
            return B(i10 - iJ, e10, objArr);
        }
        e eVar = new e(null);
        return B(0, eVar.f2464a, A(objArr, this.f2468d, i10, e10, eVar));
    }

    @Override // D0.c
    public final c f(E e10) {
        int iJ = J();
        int i10 = this.f2467c;
        int i11 = i10 - iJ;
        Object[] objArr = this.f2465a;
        Object[] objArr2 = this.f2466b;
        if (i11 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = e10;
            return E(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i11] = e10;
        return new f(objArr, objArrCopyOf, i10 + 1, this.f2468d);
    }

    @Override // java.util.List
    public final E get(int i10) {
        Object[] objArr;
        p423ue.a.c(i10, d());
        if (J() <= i10) {
            objArr = this.f2466b;
        } else {
            Object[] objArr2 = this.f2465a;
            for (int i11 = this.f2468d; i11 > 0; i11 -= 5) {
                Object[] objArr3 = objArr2[n.h(i10, i11)];
                kotlin.jvm.internal.l.e(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return (E) objArr[i10 & 31];
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final ListIterator<E> listIterator(int i10) {
        p423ue.a.e(i10, this.f2467c);
        return new i(i10, this.f2467c, (this.f2468d / 5) + 1, this.f2465a, this.f2466b);
    }

    @Override // D0.c
    public final h q() {
        return new h(this, this.f2465a, this.f2466b, this.f2468d);
    }

    @Override // D0.c
    public final c s(b bVar) {
        h hVar = new h(this, this.f2465a, this.f2466b, this.f2468d);
        hVar.T(bVar);
        return hVar.f();
    }

    @Override // D0.c
    public final c u(int i10) {
        p423ue.a.c(i10, this.f2467c);
        int iJ = J();
        Object[] objArr = this.f2465a;
        int i11 = this.f2468d;
        return i10 >= iJ ? I(objArr, iJ, i11, i10 - iJ) : I(H(objArr, i11, i10, new e(this.f2466b[0])), iJ, i11, 0);
    }

    @Override // D0.c
    public final c y(int i10, E e10) {
        int i11 = this.f2467c;
        p423ue.a.c(i10, i11);
        int iJ = J();
        Object[] objArr = this.f2465a;
        Object[] objArr2 = this.f2466b;
        int i12 = this.f2468d;
        if (iJ > i10) {
            return new f(K(objArr, i12, i10, e10), objArr2, i11, i12);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10 & 31] = e10;
        return new f(objArr, objArrCopyOf, i11, i12);
    }
}
