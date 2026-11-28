package Kj;

import com.apple.android.music.library3.Q0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p042bi.D;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f11299e = new s(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H1.n f11302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f11303d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s<K, V> f11304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11305b;

        public a(s<K, V> node, int i10) {
            kotlin.jvm.internal.l.g(node, "node");
            this.f11304a = node;
            this.f11305b = i10;
        }
    }

    public s(int i10, int i11, Object[] objArr, H1.n nVar) {
        this.f11300a = i10;
        this.f11301b = i11;
        this.f11302c = nVar;
        this.f11303d = objArr;
    }

    public static s k(int i10, Object obj, Object obj2, int i11, Object obj3, Object obj4, int i12, H1.n nVar) {
        if (i12 > 30) {
            return new s(0, 0, new Object[]{obj, obj2, obj3, obj4}, nVar);
        }
        int iA = Q0.A(i10, i12);
        int iA2 = Q0.A(i11, i12);
        if (iA != iA2) {
            return new s((1 << iA) | (1 << iA2), 0, iA < iA2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, nVar);
        }
        return new s(0, 1 << iA, new Object[]{k(i10, obj, obj2, i11, obj3, obj4, i12 + 5, nVar)}, nVar);
    }

    public final Object[] a(int i10, int i11, int i12, K k10, V v9, int i13, H1.n nVar) {
        Object obj = this.f11303d[i10];
        s sVarK = k(obj != null ? obj.hashCode() : 0, obj, w(i10), i12, k10, v9, i13 + 5, nVar);
        int iU = u(i11);
        int i14 = iU + 1;
        Object[] objArr = this.f11303d;
        Object[] objArr2 = new Object[objArr.length - 1];
        C5335f0.l(0, i10, 6, objArr, objArr2);
        C5335f0.g(i10, i10 + 2, i14, objArr, objArr2);
        objArr2[iU - 1] = sVarK;
        C5335f0.g(iU, i14, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.f11301b == 0) {
            return this.f11303d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f11300a);
        int length = this.f11303d.length;
        for (int i10 = iBitCount * 2; i10 < length; i10++) {
            iBitCount += t(i10).b();
        }
        return iBitCount;
    }

    public final int c(Object obj) {
        p425ui.d dVarM = p425ui.j.m(2, p425ui.j.n(0, this.f11303d.length));
        int i10 = dVarM.f76976a;
        int i11 = dVarM.f76977b;
        int i12 = dVarM.f76978c;
        if ((i12 <= 0 || i10 > i11) && (i12 >= 0 || i11 > i10)) {
            return -1;
        }
        while (!kotlin.jvm.internal.l.c(obj, this.f11303d[i10])) {
            if (i10 == i11) {
                return -1;
            }
            i10 += i12;
        }
        return i10;
    }

    public final boolean d(int i10, int i11, Object obj) {
        int iA = 1 << Q0.A(i10, i11);
        if (i(iA)) {
            return kotlin.jvm.internal.l.c(obj, this.f11303d[f(iA)]);
        }
        if (!j(iA)) {
            return false;
        }
        s<K, V> sVarT = t(u(iA));
        if (i11 == 30) {
            return sVarT.c(obj) != -1;
        }
        return sVarT.d(i10, i11 + 5, obj);
    }

    public final boolean e(s<K, V> sVar) {
        if (this == sVar) {
            return true;
        }
        if (this.f11301b != sVar.f11301b || this.f11300a != sVar.f11300a) {
            return false;
        }
        int length = this.f11303d.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f11303d[i10] != sVar.f11303d[i10]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i10) {
        return Integer.bitCount(this.f11300a & (i10 - 1)) * 2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf A[LOOP:2: B:44:0x00be->B:48:0x00cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4 A[EDGE_INSN: B:62:0x00d4->B:51:0x00d4 BREAK  A[LOOP:1: B:35:0x0093->B:42:0x00b9], SYNTHETIC] */
    public final <K1, V1> boolean g(s<K1, V1> that, p308oi.p<? super V, ? super V1, Boolean> equalityComparator) {
        int i10;
        int length;
        kotlin.jvm.internal.l.g(that, "that");
        kotlin.jvm.internal.l.g(equalityComparator, "equalityComparator");
        if (this == that) {
            return true;
        }
        int i11 = this.f11300a;
        if (i11 == that.f11300a && (i10 = this.f11301b) == that.f11301b) {
            if (i11 == 0 && i10 == 0) {
                Object[] objArr = this.f11303d;
                if (objArr.length == that.f11303d.length) {
                    Iterable iterableM = p425ui.j.m(2, p425ui.j.n(0, objArr.length));
                    if ((iterableM instanceof Collection) && ((Collection) iterableM).isEmpty()) {
                        return true;
                    }
                    Iterator<Integer> it = iterableM.iterator();
                    while (((p425ui.e) it).f76981c) {
                        int iA = ((D) it).a();
                        Object obj = that.f11303d[iA];
                        V1 v1W = that.w(iA);
                        int iC = c(obj);
                        if (!(iC != -1 ? equalityComparator.invoke(w(iC), v1W).booleanValue() : false)) {
                        }
                    }
                    return true;
                }
            } else {
                int iBitCount = Integer.bitCount(i11) * 2;
                p425ui.d dVarM = p425ui.j.m(2, p425ui.j.n(0, iBitCount));
                int i12 = dVarM.f76976a;
                int i13 = dVarM.f76977b;
                int i14 = dVarM.f76978c;
                if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
                    length = this.f11303d.length;
                    while (iBitCount < length) {
                        if (!t(iBitCount).g(that.t(iBitCount), equalityComparator)) {
                            break;
                        }
                        iBitCount++;
                    }
                    return true;
                }
                while (kotlin.jvm.internal.l.c(this.f11303d[i12], that.f11303d[i12]) && equalityComparator.invoke(w(i12), that.w(i12)).booleanValue()) {
                    if (i12 == i13) {
                        length = this.f11303d.length;
                        while (iBitCount < length) {
                            if (!t(iBitCount).g(that.t(iBitCount), equalityComparator)) {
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

    public final Object h(int i10, int i11, Object obj) {
        int iA = 1 << Q0.A(i10, i11);
        if (i(iA)) {
            int iF = f(iA);
            if (kotlin.jvm.internal.l.c(obj, this.f11303d[iF])) {
                return w(iF);
            }
            return null;
        }
        if (!j(iA)) {
            return null;
        }
        s<K, V> sVarT = t(u(iA));
        if (i11 != 30) {
            return sVarT.h(i10, i11 + 5, obj);
        }
        int iC = sVarT.c(obj);
        if (iC != -1) {
            return sVarT.w(iC);
        }
        return null;
    }

    public final boolean i(int i10) {
        return (this.f11300a & i10) != 0;
    }

    public final boolean j(int i10) {
        return (this.f11301b & i10) != 0;
    }

    public final s<K, V> l(int i10, e<K, V> eVar) {
        eVar.i(eVar.f11283f - 1);
        eVar.f11281d = w(i10);
        Object[] objArr = this.f11303d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f11302c != eVar.f11279b) {
            return new s<>(0, 0, Q0.d(i10, objArr), eVar.f11279b);
        }
        this.f11303d = Q0.d(i10, objArr);
        return this;
    }

    public final s<K, V> m(int i10, K k10, V v9, int i11, e<K, V> eVar) {
        e<K, V> eVar2;
        s<K, V> sVarM;
        int iA = 1 << Q0.A(i10, i11);
        boolean zI = i(iA);
        H1.n nVar = this.f11302c;
        if (zI) {
            int iF = f(iA);
            if (!kotlin.jvm.internal.l.c(k10, this.f11303d[iF])) {
                eVar.i(eVar.f11283f + 1);
                H1.n nVar2 = eVar.f11279b;
                if (nVar != nVar2) {
                    return new s<>(this.f11300a ^ iA, this.f11301b | iA, a(iF, iA, i10, k10, v9, i11, nVar2), nVar2);
                }
                this.f11303d = a(iF, iA, i10, k10, v9, i11, nVar2);
                this.f11300a ^= iA;
                this.f11301b |= iA;
                return this;
            }
            eVar.f11281d = w(iF);
            if (w(iF) == v9) {
                return this;
            }
            if (nVar == eVar.f11279b) {
                this.f11303d[iF + 1] = v9;
                return this;
            }
            eVar.f11282e++;
            Object[] objArr = this.f11303d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iF + 1] = v9;
            return new s<>(this.f11300a, this.f11301b, objArrCopyOf, eVar.f11279b);
        }
        if (!j(iA)) {
            eVar.i(eVar.f11283f + 1);
            H1.n nVar3 = eVar.f11279b;
            int iF2 = f(iA);
            if (nVar != nVar3) {
                return new s<>(this.f11300a | iA, this.f11301b, Q0.b(this.f11303d, iF2, k10, v9), nVar3);
            }
            this.f11303d = Q0.b(this.f11303d, iF2, k10, v9);
            this.f11300a |= iA;
            return this;
        }
        int iU = u(iA);
        s<K, V> sVarT = t(iU);
        if (i11 == 30) {
            int iC = sVarT.c(k10);
            if (iC != -1) {
                eVar.f11281d = sVarT.w(iC);
                if (sVarT.f11302c == eVar.f11279b) {
                    sVarT.f11303d[iC + 1] = v9;
                    sVarM = sVarT;
                } else {
                    eVar.f11282e++;
                    Object[] objArr2 = sVarT.f11303d;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    kotlin.jvm.internal.l.f(objArrCopyOf2, "copyOf(...)");
                    objArrCopyOf2[iC + 1] = v9;
                    sVarM = new s<>(0, 0, objArrCopyOf2, eVar.f11279b);
                }
            } else {
                eVar.i(eVar.f11283f + 1);
                sVarM = new s<>(0, 0, Q0.b(sVarT.f11303d, 0, k10, v9), eVar.f11279b);
            }
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            sVarM = sVarT.m(i10, k10, v9, i11 + 5, eVar2);
        }
        return sVarT == sVarM ? this : s(iU, sVarM, eVar2.f11279b);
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
    public final s<K, V> n(s<K, V> otherNode, int i10, Mj.a aVar, e<K, V> eVar) {
        s<K, V> sVar;
        ?? r17;
        s<K, V> sVarM;
        kotlin.jvm.internal.l.g(otherNode, "otherNode");
        if (this == otherNode) {
            aVar.f12591a += b();
            return this;
        }
        int i11 = 0;
        if (i10 > 30) {
            H1.n nVar = eVar.f11279b;
            Object[] objArr = this.f11303d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + otherNode.f11303d.length);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            int length = this.f11303d.length;
            p425ui.d dVarM = p425ui.j.m(2, p425ui.j.n(0, otherNode.f11303d.length));
            int i12 = dVarM.f76976a;
            int i13 = dVarM.f76977b;
            int i14 = dVarM.f76978c;
            if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                while (true) {
                    if (c(otherNode.f11303d[i12]) != -1) {
                        aVar.f12591a++;
                    } else {
                        Object[] objArr2 = otherNode.f11303d;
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
            if (length != this.f11303d.length) {
                if (length != otherNode.f11303d.length) {
                    if (length == objArrCopyOf.length) {
                        return new s<>(0, 0, objArrCopyOf, nVar);
                    }
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
                    kotlin.jvm.internal.l.f(objArrCopyOf2, "copyOf(...)");
                    return new s<>(0, 0, objArrCopyOf2, nVar);
                }
            }
            return this;
        }
        int i15 = this.f11301b | otherNode.f11301b;
        int i16 = this.f11300a;
        int i17 = otherNode.f11300a;
        int i18 = (i16 ^ i17) & (~i15);
        int i19 = i16 & i17;
        int i20 = i18;
        while (i19 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i19);
            if (kotlin.jvm.internal.l.c(this.f11303d[f(iLowestOneBit)], otherNode.f11303d[otherNode.f(iLowestOneBit)])) {
                i20 |= iLowestOneBit;
            } else {
                i15 |= iLowestOneBit;
            }
            i19 ^= iLowestOneBit;
        }
        if ((i15 & i20) != 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (kotlin.jvm.internal.l.c(this.f11302c, eVar.f11279b) && this.f11300a == i20 && this.f11301b == i15) {
            sVar = this;
        } else {
            sVar = new s<>(i20, i15, new Object[Integer.bitCount(i15) + (Integer.bitCount(i20) * 2)], null);
        }
        int i21 = i15;
        int i22 = 0;
        while (i21 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i21);
            Object[] objArr3 = sVar.f11303d;
            int length2 = (objArr3.length - 1) - i22;
            if (j(iLowestOneBit2)) {
                sVarM = t(u(iLowestOneBit2));
                if (otherNode.j(iLowestOneBit2)) {
                    sVarM = (s<K, V>) sVarM.n(otherNode.t(otherNode.u(iLowestOneBit2)), i10 + 5, aVar, eVar);
                    r17 = objArr3;
                } else if (otherNode.i(iLowestOneBit2)) {
                    int iF = otherNode.f(iLowestOneBit2);
                    Object obj = otherNode.f11303d[iF];
                    V vW = otherNode.w(iF);
                    int i23 = eVar.f11283f;
                    r17 = objArr3;
                    sVarM = (s<K, V>) sVarM.m(obj != null ? obj.hashCode() : i11, obj, vW, i10 + 5, eVar);
                    if (eVar.f11283f == i23) {
                        aVar.f12591a++;
                    }
                } else {
                    r17 = objArr3;
                }
            } else {
                r17 = objArr3;
                if (otherNode.j(iLowestOneBit2)) {
                    s<K, V> sVarT = otherNode.t(otherNode.u(iLowestOneBit2));
                    if (i(iLowestOneBit2)) {
                        int iF2 = f(iLowestOneBit2);
                        Object obj2 = this.f11303d[iF2];
                        int i24 = i10 + 5;
                        if (sVarT.d(obj2 != null ? obj2.hashCode() : 0, i24, obj2)) {
                            aVar.f12591a++;
                            sVarM = sVarT;
                        } else {
                            sVarM = sVarT.m(obj2 != null ? obj2.hashCode() : 0, obj2, w(iF2), i24, eVar);
                        }
                    } else {
                        sVarM = sVarT;
                    }
                } else {
                    int iF3 = f(iLowestOneBit2);
                    Object obj3 = this.f11303d[iF3];
                    V vW2 = w(iF3);
                    int iF4 = otherNode.f(iLowestOneBit2);
                    Object obj4 = otherNode.f11303d[iF4];
                    sVarM = (s<K, V>) k(obj3 != null ? obj3.hashCode() : 0, obj3, vW2, obj4 != null ? obj4.hashCode() : 0, obj4, otherNode.w(iF4), i10 + 5, eVar.f11279b);
                }
            }
            r17[length2] = sVarM;
            i22++;
            i21 ^= iLowestOneBit2;
            i11 = 0;
        }
        int i25 = 0;
        while (i20 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i20);
            int i26 = i25 * 2;
            if (otherNode.i(iLowestOneBit3)) {
                int iF5 = otherNode.f(iLowestOneBit3);
                Object[] objArr4 = sVar.f11303d;
                objArr4[i26] = otherNode.f11303d[iF5];
                objArr4[i26 + 1] = otherNode.w(iF5);
                if (i(iLowestOneBit3)) {
                    aVar.f12591a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr5 = sVar.f11303d;
                objArr5[i26] = this.f11303d[iF6];
                objArr5[i26 + 1] = w(iF6);
            }
            i25++;
            i20 ^= iLowestOneBit3;
        }
        if (!e(sVar)) {
            return otherNode.e(sVar) ? otherNode : sVar;
        }
        return this;
    }

    public final s<K, V> o(int i10, K k10, int i11, e<K, V> eVar) {
        s<K, V> sVarO;
        int iA = 1 << Q0.A(i10, i11);
        if (i(iA)) {
            int iF = f(iA);
            if (kotlin.jvm.internal.l.c(k10, this.f11303d[iF])) {
                return q(iF, iA, eVar);
            }
        } else if (j(iA)) {
            int iU = u(iA);
            s<K, V> sVarT = t(iU);
            if (i11 == 30) {
                int iC = sVarT.c(k10);
                sVarO = iC != -1 ? sVarT.l(iC, eVar) : sVarT;
            } else {
                sVarO = sVarT.o(i10, k10, i11 + 5, eVar);
            }
            return r(sVarT, sVarO, iU, iA, eVar.f11279b);
        }
        return this;
    }

    public final s<K, V> p(int i10, K k10, V v9, int i11, e<K, V> eVar) {
        e<K, V> eVar2;
        s<K, V> sVarP;
        int iA = 1 << Q0.A(i10, i11);
        if (i(iA)) {
            int iF = f(iA);
            return (kotlin.jvm.internal.l.c(k10, this.f11303d[iF]) && kotlin.jvm.internal.l.c(v9, w(iF))) ? q(iF, iA, eVar) : this;
        }
        if (!j(iA)) {
            return this;
        }
        int iU = u(iA);
        s<K, V> sVarT = t(iU);
        if (i11 == 30) {
            int iC = sVarT.c(k10);
            sVarP = (iC == -1 || !kotlin.jvm.internal.l.c(v9, sVarT.w(iC))) ? sVarT : sVarT.l(iC, eVar);
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            sVarP = sVarT.p(i10, k10, v9, i11 + 5, eVar2);
        }
        return r(sVarT, sVarP, iU, iA, eVar2.f11279b);
    }

    public final s<K, V> q(int i10, int i11, e<K, V> eVar) {
        eVar.i(eVar.f11283f - 1);
        eVar.f11281d = w(i10);
        Object[] objArr = this.f11303d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f11302c != eVar.f11279b) {
            return new s<>(i11 ^ this.f11300a, this.f11301b, Q0.d(i10, objArr), eVar.f11279b);
        }
        this.f11303d = Q0.d(i10, objArr);
        this.f11300a ^= i11;
        return this;
    }

    public final s<K, V> r(s<K, V> sVar, s<K, V> sVar2, int i10, int i11, H1.n nVar) {
        if (sVar2 != null) {
            return sVar != sVar2 ? s(i10, sVar2, nVar) : this;
        }
        Object[] objArr = this.f11303d;
        if (objArr.length == 1) {
            return null;
        }
        if (this.f11302c != nVar) {
            Object[] objArr2 = new Object[objArr.length - 1];
            C5335f0.l(0, i10, 6, objArr, objArr2);
            C5335f0.g(i10, i10 + 1, objArr.length, objArr, objArr2);
            return new s<>(this.f11300a, this.f11301b ^ i11, objArr2, nVar);
        }
        Object[] objArr3 = new Object[objArr.length - 1];
        C5335f0.l(0, i10, 6, objArr, objArr3);
        C5335f0.g(i10, i10 + 1, objArr.length, objArr, objArr3);
        this.f11303d = objArr3;
        this.f11301b ^= i11;
        return this;
    }

    public final s<K, V> s(int i10, s<K, V> sVar, H1.n nVar) {
        H1.n nVar2 = sVar.f11302c;
        Object[] objArr = this.f11303d;
        if (objArr.length == 1 && sVar.f11303d.length == 2 && sVar.f11301b == 0) {
            sVar.f11300a = this.f11301b;
            return sVar;
        }
        if (this.f11302c == nVar) {
            objArr[i10] = sVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = sVar;
        return new s<>(this.f11300a, this.f11301b, objArrCopyOf, nVar);
    }

    public final s<K, V> t(int i10) {
        Object obj = this.f11303d[i10];
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (s) obj;
    }

    public final int u(int i10) {
        return (this.f11303d.length - 1) - Integer.bitCount(this.f11301b & (i10 - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00af, code lost:
    
        if (r13 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b8, code lost:
    
        if (r13 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
    
        r14 = r13.f11304a;
        r15 = r14.f11303d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c1, code lost:
    
        if (r15.length != 2) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c5, code lost:
    
        if (r14.f11301b != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ca, code lost:
    
        if (r11.f11303d.length != 1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cc, code lost:
    
        r14.f11300a = r11.f11301b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d1, code lost:
    
        r14 = f(r4);
        r3 = r11.f11303d;
        r2 = r15[0];
        r15 = r15[1];
        r5 = java.util.Arrays.copyOf(r3, r3.length + 1);
        kotlin.jvm.internal.l.f(r5, "copyOf(...)");
        p242la.C5335f0.g(r11 + 2, r11 + 1, r3.length, r5, r5);
        p242la.C5335f0.g(r14 + 2, r14, r11, r5, r5);
        r5[r14] = r2;
        r5[r14 + 1] = r15;
        r14 = new Kj.s<>(r11.f11300a ^ r4, r11.f11301b ^ r4, r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0102, code lost:
    
        r15 = r11.f11303d;
        r15 = java.util.Arrays.copyOf(r15, r15.length);
        kotlin.jvm.internal.l.f(r15, "copyOf(...)");
        r15[r11] = r14;
        r14 = new Kj.s<>(r11.f11300a, r11.f11301b, r15, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0117, code lost:
    
        r13.f11304a = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0119, code lost:
    
        return r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Kj.s.a v(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Kj.s.v(int, int, java.lang.Object, java.lang.Object):Kj.s$a");
    }

    public final V w(int i10) {
        return (V) this.f11303d[i10 + 1];
    }
}
