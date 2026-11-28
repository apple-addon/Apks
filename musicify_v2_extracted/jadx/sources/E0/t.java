package E0;

import java.util.Arrays;
import p242la.C5335f0;
import p506z0.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f3036e = new t(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bh.b f3039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f3040d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public t<K, V> f3041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3042b;

        public a(t<K, V> tVar, int i10) {
            this.f3041a = tVar;
            this.f3042b = i10;
        }
    }

    public t(int i10, int i11, Object[] objArr, Bh.b bVar) {
        this.f3037a = i10;
        this.f3038b = i11;
        this.f3039c = bVar;
        this.f3040d = objArr;
    }

    public static t j(int i10, Object obj, Object obj2, int i11, Object obj3, Object obj4, int i12, Bh.b bVar) {
        if (i12 > 30) {
            return new t(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int iO = x.o(i10, i12);
        int iO2 = x.o(i11, i12);
        if (iO != iO2) {
            return new t((1 << iO) | (1 << iO2), 0, iO < iO2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, bVar);
        }
        return new t(0, 1 << iO, new Object[]{j(i10, obj, obj2, i11, obj3, obj4, i12 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i10, int i11, int i12, K k10, V v9, int i13, Bh.b bVar) {
        Object obj = this.f3040d[i10];
        t tVarJ = j(obj != null ? obj.hashCode() : 0, obj, x(i10), i12, k10, v9, i13 + 5, bVar);
        int iT = t(i11);
        int i14 = iT + 1;
        Object[] objArr = this.f3040d;
        Object[] objArr2 = new Object[objArr.length - 1];
        C5335f0.l(0, i10, 6, objArr, objArr2);
        C5335f0.g(i10, i10 + 2, i14, objArr, objArr2);
        objArr2[iT - 1] = tVarJ;
        C5335f0.g(iT, i14, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.f3038b == 0) {
            return this.f3040d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f3037a);
        int length = this.f3040d.length;
        for (int i10 = iBitCount * 2; i10 < length; i10++) {
            iBitCount += s(i10).b();
        }
        return iBitCount;
    }

    public final boolean c(K k10) {
        p425ui.d dVarM = p425ui.j.m(2, p425ui.j.n(0, this.f3040d.length));
        int i10 = dVarM.f76976a;
        int i11 = dVarM.f76977b;
        int i12 = dVarM.f76978c;
        if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
            while (!kotlin.jvm.internal.l.c(k10, this.f3040d[i10])) {
                if (i10 != i11) {
                    i10 += i12;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(int i10, int i11, Object obj) {
        int iO = 1 << x.o(i10, i11);
        if (h(iO)) {
            return kotlin.jvm.internal.l.c(obj, this.f3040d[f(iO)]);
        }
        if (!i(iO)) {
            return false;
        }
        t<K, V> tVarS = s(t(iO));
        return i11 == 30 ? tVarS.c(obj) : tVarS.d(i10, i11 + 5, obj);
    }

    public final boolean e(t<K, V> tVar) {
        if (this == tVar) {
            return true;
        }
        if (this.f3038b != tVar.f3038b || this.f3037a != tVar.f3037a) {
            return false;
        }
        int length = this.f3040d.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f3040d[i10] != tVar.f3040d[i10]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i10) {
        return Integer.bitCount(this.f3037a & (i10 - 1)) * 2;
    }

    public final Object g(int i10, int i11, Object obj) {
        int iO = 1 << x.o(i10, i11);
        if (h(iO)) {
            int iF = f(iO);
            if (kotlin.jvm.internal.l.c(obj, this.f3040d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iO)) {
            return null;
        }
        t<K, V> tVarS = s(t(iO));
        if (i11 != 30) {
            return tVarS.g(i10, i11 + 5, obj);
        }
        p425ui.d dVarM = p425ui.j.m(2, p425ui.j.n(0, tVarS.f3040d.length));
        int i12 = dVarM.f76976a;
        int i13 = dVarM.f76977b;
        int i14 = dVarM.f76978c;
        if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
            return null;
        }
        while (!kotlin.jvm.internal.l.c(obj, tVarS.f3040d[i12])) {
            if (i12 == i13) {
                return null;
            }
            i12 += i14;
        }
        return tVarS.x(i12);
    }

    public final boolean h(int i10) {
        return (this.f3037a & i10) != 0;
    }

    public final boolean i(int i10) {
        return (this.f3038b & i10) != 0;
    }

    public final t<K, V> k(int i10, f<K, V> fVar) {
        fVar.h(fVar.f3024f - 1);
        fVar.f3022d = x(i10);
        Object[] objArr = this.f3040d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f3039c != fVar.f3020b) {
            return new t<>(0, 0, x.i(i10, objArr), fVar.f3020b);
        }
        this.f3040d = x.i(i10, objArr);
        return this;
    }

    public final t<K, V> l(int i10, K k10, V v9, int i11, f<K, V> fVar) {
        f<K, V> fVar2;
        t<K, V> tVarL;
        int iO = 1 << x.o(i10, i11);
        boolean zH = h(iO);
        Bh.b bVar = this.f3039c;
        if (zH) {
            int iF = f(iO);
            if (!kotlin.jvm.internal.l.c(k10, this.f3040d[iF])) {
                fVar.h(fVar.f3024f + 1);
                Bh.b bVar2 = fVar.f3020b;
                if (bVar != bVar2) {
                    return new t<>(this.f3037a ^ iO, this.f3038b | iO, a(iF, iO, i10, k10, v9, i11, bVar2), bVar2);
                }
                this.f3040d = a(iF, iO, i10, k10, v9, i11, bVar2);
                this.f3037a ^= iO;
                this.f3038b |= iO;
                return this;
            }
            fVar.f3022d = x(iF);
            if (x(iF) == v9) {
                return this;
            }
            if (bVar == fVar.f3020b) {
                this.f3040d[iF + 1] = v9;
                return this;
            }
            fVar.f3023e++;
            Object[] objArr = this.f3040d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iF + 1] = v9;
            return new t<>(this.f3037a, this.f3038b, objArrCopyOf, fVar.f3020b);
        }
        if (!i(iO)) {
            fVar.h(fVar.f3024f + 1);
            Bh.b bVar3 = fVar.f3020b;
            int iF2 = f(iO);
            if (bVar != bVar3) {
                return new t<>(this.f3037a | iO, this.f3038b, x.h(this.f3040d, iF2, k10, v9), bVar3);
            }
            this.f3040d = x.h(this.f3040d, iF2, k10, v9);
            this.f3037a |= iO;
            return this;
        }
        int iT = t(iO);
        t<K, V> tVarS = s(iT);
        if (i11 == 30) {
            p425ui.d dVarM = p425ui.j.m(2, p425ui.j.n(0, tVarS.f3040d.length));
            int i12 = dVarM.f76976a;
            int i13 = dVarM.f76977b;
            int i14 = dVarM.f76978c;
            if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                while (true) {
                    if (!kotlin.jvm.internal.l.c(k10, tVarS.f3040d[i12])) {
                        if (i12 == i13) {
                            fVar.h(fVar.f3024f + 1);
                            tVarL = new t<>(0, 0, x.h(tVarS.f3040d, 0, k10, v9), fVar.f3020b);
                            break;
                        }
                        i12 += i14;
                    } else {
                        fVar.f3022d = tVarS.x(i12);
                        if (tVarS.f3039c != fVar.f3020b) {
                            fVar.f3023e++;
                            Object[] objArr2 = tVarS.f3040d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            kotlin.jvm.internal.l.f(objArrCopyOf2, "copyOf(...)");
                            objArrCopyOf2[i12 + 1] = v9;
                            tVarL = new t<>(0, 0, objArrCopyOf2, fVar.f3020b);
                            break;
                        }
                        tVarS.f3040d[i12 + 1] = v9;
                        tVarL = tVarS;
                        break;
                    }
                }
            } else {
                fVar.h(fVar.f3024f + 1);
                tVarL = new t<>(0, 0, x.h(tVarS.f3040d, 0, k10, v9), fVar.f3020b);
                break;
            }
            fVar2 = fVar;
        } else {
            fVar2 = fVar;
            tVarL = tVarS.l(i10, k10, v9, i11 + 5, fVar2);
        }
        return tVarS == tVarL ? this : r(iT, tVarL, fVar2.f3020b);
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
    public final E0.t<K, V> m(E0.t<K, V> r28, int r29, G0.a r30, E0.f<K, V> r31) {
        /*
            Method dump skipped, instruction units count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.t.m(E0.t, int, G0.a, E0.f):E0.t");
    }

    public final t<K, V> n(int i10, K k10, int i11, f<K, V> fVar) {
        t<K, V> tVarN;
        int iO = 1 << x.o(i10, i11);
        if (h(iO)) {
            int iF = f(iO);
            if (kotlin.jvm.internal.l.c(k10, this.f3040d[iF])) {
                return p(iF, iO, fVar);
            }
        } else if (i(iO)) {
            int iT = t(iO);
            t<K, V> tVarS = s(iT);
            if (i11 == 30) {
                p425ui.d dVarM = p425ui.j.m(2, p425ui.j.n(0, tVarS.f3040d.length));
                int i12 = dVarM.f76976a;
                int i13 = dVarM.f76977b;
                int i14 = dVarM.f76978c;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (true) {
                        if (!kotlin.jvm.internal.l.c(k10, tVarS.f3040d[i12])) {
                            if (i12 == i13) {
                                tVarN = tVarS;
                                break;
                            }
                            i12 += i14;
                        } else {
                            tVarN = tVarS.k(i12, fVar);
                            break;
                        }
                    }
                } else {
                    tVarN = tVarS;
                    break;
                }
            } else {
                tVarN = tVarS.n(i10, k10, i11 + 5, fVar);
            }
            return q(tVarS, tVarN, iT, iO, fVar.f3020b);
        }
        return this;
    }

    public final t<K, V> o(int i10, K k10, V v9, int i11, f<K, V> fVar) {
        f<K, V> fVar2;
        t<K, V> tVarO;
        int iO = 1 << x.o(i10, i11);
        if (h(iO)) {
            int iF = f(iO);
            return (kotlin.jvm.internal.l.c(k10, this.f3040d[iF]) && kotlin.jvm.internal.l.c(v9, x(iF))) ? p(iF, iO, fVar) : this;
        }
        if (!i(iO)) {
            return this;
        }
        int iT = t(iO);
        t<K, V> tVarS = s(iT);
        if (i11 == 30) {
            p425ui.d dVarM = p425ui.j.m(2, p425ui.j.n(0, tVarS.f3040d.length));
            int i12 = dVarM.f76976a;
            int i13 = dVarM.f76977b;
            int i14 = dVarM.f76978c;
            if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                while (true) {
                    if (!kotlin.jvm.internal.l.c(k10, tVarS.f3040d[i12]) || !kotlin.jvm.internal.l.c(v9, tVarS.x(i12))) {
                        if (i12 == i13) {
                            tVarO = tVarS;
                            break;
                        }
                        i12 += i14;
                    } else {
                        tVarO = tVarS.k(i12, fVar);
                        break;
                    }
                }
            } else {
                tVarO = tVarS;
                break;
            }
            fVar2 = fVar;
        } else {
            fVar2 = fVar;
            tVarO = tVarS.o(i10, k10, v9, i11 + 5, fVar2);
        }
        return q(tVarS, tVarO, iT, iO, fVar2.f3020b);
    }

    public final t<K, V> p(int i10, int i11, f<K, V> fVar) {
        fVar.h(fVar.f3024f - 1);
        fVar.f3022d = x(i10);
        Object[] objArr = this.f3040d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f3039c != fVar.f3020b) {
            return new t<>(i11 ^ this.f3037a, this.f3038b, x.i(i10, objArr), fVar.f3020b);
        }
        this.f3040d = x.i(i10, objArr);
        this.f3037a ^= i11;
        return this;
    }

    public final t<K, V> q(t<K, V> tVar, t<K, V> tVar2, int i10, int i11, Bh.b bVar) {
        Bh.b bVar2 = this.f3039c;
        if (tVar2 != null) {
            return (bVar2 == bVar || tVar != tVar2) ? r(i10, tVar2, bVar) : this;
        }
        Object[] objArr = this.f3040d;
        if (objArr.length == 1) {
            return null;
        }
        if (bVar2 != bVar) {
            return new t<>(this.f3037a, this.f3038b ^ i11, x.j(i10, objArr), bVar);
        }
        this.f3040d = x.j(i10, objArr);
        this.f3038b ^= i11;
        return this;
    }

    public final t<K, V> r(int i10, t<K, V> tVar, Bh.b bVar) {
        Object[] objArr = this.f3040d;
        if (objArr.length == 1 && tVar.f3040d.length == 2 && tVar.f3038b == 0) {
            tVar.f3037a = this.f3038b;
            return tVar;
        }
        if (this.f3039c == bVar) {
            objArr[i10] = tVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = tVar;
        return new t<>(this.f3037a, this.f3038b, objArrCopyOf, bVar);
    }

    public final t<K, V> s(int i10) {
        Object obj = this.f3040d[i10];
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (t) obj;
    }

    public final int t(int i10) {
        return (this.f3040d.length - 1) - Integer.bitCount(this.f3038b & (i10 - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d0, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d9, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        r13.f3041a = w(r11, r4, r13.f3041a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e4, code lost:
    
        return r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final E0.t.a u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.t.u(int, int, java.lang.Object, java.lang.Object):E0.t$a");
    }

    public final t v(int i10, U0.c cVar, int i11) {
        t<K, V> tVarV;
        int iO = 1 << x.o(i10, i11);
        if (h(iO)) {
            int iF = f(iO);
            if (!kotlin.jvm.internal.l.c(cVar, this.f3040d[iF])) {
                return this;
            }
            Object[] objArr = this.f3040d;
            if (objArr.length != 2) {
                return new t(this.f3037a ^ iO, this.f3038b, x.i(iF, objArr), null);
            }
        } else {
            if (!i(iO)) {
                return this;
            }
            int iT = t(iO);
            t<K, V> tVarS = s(iT);
            if (i11 == 30) {
                p425ui.d dVarM = p425ui.j.m(2, p425ui.j.n(0, tVarS.f3040d.length));
                int i12 = dVarM.f76976a;
                int i13 = dVarM.f76977b;
                int i14 = dVarM.f76978c;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (true) {
                        if (!kotlin.jvm.internal.l.c(cVar, tVarS.f3040d[i12])) {
                            if (i12 == i13) {
                                tVarV = tVarS;
                                break;
                            }
                            i12 += i14;
                        } else {
                            Object[] objArr2 = tVarS.f3040d;
                            if (objArr2.length != 2) {
                                tVarV = new t<>(0, 0, x.i(i12, objArr2), null);
                                break;
                            }
                            tVarV = null;
                            break;
                        }
                    }
                } else {
                    tVarV = tVarS;
                    break;
                }
            } else {
                tVarV = tVarS.v(i10, cVar, i11 + 5);
            }
            if (tVarV != null) {
                return tVarS != tVarV ? w(iT, iO, tVarV) : this;
            }
            Object[] objArr3 = this.f3040d;
            if (objArr3.length != 1) {
                return new t(this.f3037a, this.f3038b ^ iO, x.j(iT, objArr3), null);
            }
        }
        return null;
    }

    public final t<K, V> w(int i10, int i11, t<K, V> tVar) {
        Object[] objArr = tVar.f3040d;
        if (objArr.length != 2 || tVar.f3038b != 0) {
            Object[] objArr2 = this.f3040d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[i10] = tVar;
            return new t<>(this.f3037a, this.f3038b, objArrCopyOf, null);
        }
        if (this.f3040d.length == 1) {
            tVar.f3037a = this.f3038b;
            return tVar;
        }
        int iF = f(i11);
        Object[] objArr3 = this.f3040d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        kotlin.jvm.internal.l.f(objArrCopyOf2, "copyOf(...)");
        C5335f0.g(i10 + 2, i10 + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        C5335f0.g(iF + 2, iF, i10, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new t<>(this.f3037a ^ i11, this.f3038b ^ i11, objArrCopyOf2, null);
    }

    public final V x(int i10) {
        return (V) this.f3040d[i10 + 1];
    }
}
