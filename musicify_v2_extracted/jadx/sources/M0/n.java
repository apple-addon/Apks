package M0;

import Ck.I;
import Ck.J;
import F.L;
import I.g1;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Unit;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f11906a = new J(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.p<g> f11907b = new H0.p<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f11908c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static l f11909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static long f11910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f11911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bd.b f11912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Object f11913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Object f11914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C1639a f11915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final H0.a f11916k;

    /* JADX WARN: Type inference failed for: r5v3, types: [int[], java.io.Serializable] */
    static {
        l lVar = l.f11892e;
        f11909d = lVar;
        long j10 = 1;
        f11910e = j10 + j10;
        j jVar = new j();
        jVar.f11887b = new long[16];
        jVar.f11888c = new int[16];
        int[] iArr = new int[16];
        int i10 = 0;
        while (i10 < 16) {
            int i11 = i10 + 1;
            iArr[i10] = i11;
            i10 = i11;
        }
        jVar.f11889d = iArr;
        f11911f = jVar;
        Bd.b bVar = new Bd.b();
        bVar.f1239c = new int[16];
        bVar.f1240d = new H0.t[16];
        f11912g = bVar;
        p042bi.x xVar = p042bi.x.f36258a;
        f11913h = xVar;
        f11914i = xVar;
        long j11 = f11910e;
        f11910e = j10 + j11;
        C1639a c1639a = new C1639a(j11, lVar, null, new g1(1));
        f11909d = f11909d.q(c1639a.f11881b);
        f11915j = c1639a;
        f11916k = new H0.a(0);
    }

    public static final void a() {
        e(f11906a);
    }

    public static final HashMap b(long j10, C1640b c1640b, l lVar) {
        long[] jArr;
        l lVar2;
        long[] jArr2;
        int i10;
        int i11;
        y yVarS;
        L<w> lX = c1640b.x();
        if (lX != null) {
            long jG = c1640b.g();
            l lVarG = c1640b.d().q(jG).g(c1640b.f11871j);
            Object[] objArr = lX.f3555b;
            long[] jArr3 = lX.f3554a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i12 = 0;
                HashMap map = null;
                while (true) {
                    long j11 = jArr3[i12];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8;
                        int i14 = 8 - ((~(i12 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j11 & 255) < 128) {
                                w wVar = (w) objArr[(i12 << 3) + i15];
                                y yVarL = wVar.L();
                                jArr2 = jArr3;
                                i10 = i13;
                                i11 = i15;
                                y yVarS2 = s(yVarL, j10, lVar);
                                if (yVarS2 != null && (yVarS = s(yVarL, jG, lVarG)) != null && !yVarS2.equals(yVarS)) {
                                    y yVarS3 = s(yVarL, jG, c1640b.d());
                                    if (yVarS3 == null) {
                                        r();
                                        throw null;
                                    }
                                    y yVarU = wVar.u(yVarS, yVarS2, yVarS3);
                                    if (yVarU == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(yVarS2, yVarU);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i10 = i13;
                                i11 = i15;
                            }
                            j11 >>= i10;
                            i15 = i11 + 1;
                            i13 = i10;
                            jArr3 = jArr2;
                            lVarG = lVarG;
                        }
                        jArr = jArr3;
                        lVar2 = lVarG;
                        if (i14 != i13) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        lVar2 = lVarG;
                    }
                    if (i12 == length) {
                        return map;
                    }
                    i12++;
                    jArr3 = jArr;
                    lVarG = lVar2;
                }
            }
        }
        return null;
    }

    public static final void c(g gVar) {
        long j10;
        if (f11909d.f(gVar.g())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Snapshot is not open: snapshotId=");
        sb2.append(gVar.g());
        sb2.append(", disposed=");
        sb2.append(gVar.f11882c);
        sb2.append(", applied=");
        C1640b c1640b = gVar instanceof C1640b ? (C1640b) gVar : null;
        sb2.append(c1640b != null ? Boolean.valueOf(c1640b.f11873m) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (f11908c) {
            j jVar = f11911f;
            j10 = jVar.f11886a > 0 ? jVar.f11887b[0] : -1L;
        }
        sb2.append(j10);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static final l d(l lVar, long j10, long j11) {
        while (kotlin.jvm.internal.l.i(j10, j11) < 0) {
            lVar = lVar.q(j10);
            j10 += (long) 1;
        }
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[Catch: all -> 0x008a, LOOP:1: B:31:0x005a->B:43:0x0093, LOOP_END, TryCatch #1 {all -> 0x008a, blocks: (B:26:0x004b, B:28:0x0050, B:31:0x005a, B:33:0x006a, B:35:0x0076, B:37:0x007f, B:40:0x008c, B:43:0x0093, B:44:0x0095), top: B:53:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0095 A[EDGE_INSN: B:59:0x0095->B:44:0x0095 BREAK  A[LOOP:1: B:31:0x005a->B:43:0x0093], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.List] */
    public static final <T> T e(p308oi.l<? super l, ? extends T> lVar) {
        L<w> l;
        T t9;
        C1639a c1639a = f11915j;
        synchronized (f11908c) {
            try {
                l = c1639a.f11869h;
                if (l != null) {
                    f11916k.addAndGet(1);
                }
                t9 = (T) v(c1639a, lVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (l != null) {
            try {
                ?? r10 = f11913h;
                int size = ((Collection) r10).size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((p308oi.p) r10.get(i10)).invoke(new B0.e(l), c1639a);
                }
                f11916k.addAndGet(-1);
            } catch (Throwable th3) {
                f11916k.addAndGet(-1);
                throw th3;
            }
        }
        synchronized (f11908c) {
            try {
                f();
                if (l != null) {
                    Object[] objArr = l.f3555b;
                    long[] jArr = l.f3554a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j10 = jArr[i11];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i11 != length) {
                                    break;
                                    break;
                                }
                                i11++;
                            } else {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((255 & j10) < 128) {
                                        q((w) objArr[(i11 << 3) + i13]);
                                    }
                                    j10 >>= 8;
                                }
                                if (i12 != 8) {
                                    break;
                                }
                                if (i11 != length) {
                                    break;
                                }
                                i11++;
                            }
                        }
                    }
                    Unit unit = Unit.f62964a;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return t9;
    }

    public static final void f() {
        Bd.b bVar = f11912g;
        int i10 = bVar.f1238b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            H0.t tVar = ((H0.t[]) bVar.f1240d)[i11];
            Object obj = tVar != null ? tVar.get() : null;
            if (obj != null && p((w) obj)) {
                if (i12 != i11) {
                    ((H0.t[]) bVar.f1240d)[i12] = tVar;
                    int[] iArr = (int[]) bVar.f1239c;
                    iArr[i12] = iArr[i11];
                }
                i12++;
            }
            i11++;
        }
        for (int i13 = i12; i13 < i10; i13++) {
            ((H0.t[]) bVar.f1240d)[i13] = null;
            ((int[]) bVar.f1239c)[i13] = 0;
        }
        if (i12 != i10) {
            bVar.f1238b = i12;
        }
    }

    public static final g g(g gVar, p308oi.l<Object, Unit> lVar, boolean z10) {
        boolean z11 = gVar instanceof C1640b;
        if (z11 || gVar == null) {
            return new A(z11 ? (C1640b) gVar : null, lVar, null, false, z10);
        }
        return new B(gVar, lVar, false, z10);
    }

    public static final <T extends y> T h(T t9) {
        T t10;
        g gVarJ = j();
        T t11 = (T) s(t9, gVarJ.g(), gVarJ.d());
        if (t11 != null) {
            return t11;
        }
        synchronized (f11908c) {
            g gVarJ2 = j();
            t10 = (T) s(t9, gVarJ2.g(), gVarJ2.d());
        }
        if (t10 != null) {
            return t10;
        }
        r();
        throw null;
    }

    public static final <T extends y> T i(T t9, g gVar) {
        T t10;
        T t11 = (T) s(t9, gVar.g(), gVar.d());
        if (t11 != null) {
            return t11;
        }
        synchronized (f11908c) {
            t10 = (T) s(t9, gVar.g(), gVar.d());
        }
        if (t10 != null) {
            return t10;
        }
        r();
        throw null;
    }

    public static final g j() {
        g gVarA = f11907b.a();
        return gVarA == null ? f11915j : gVarA;
    }

    public static final p308oi.l<Object, Unit> k(p308oi.l<Object, Unit> lVar, p308oi.l<Object, Unit> lVar2, boolean z10) {
        if (!z10) {
            lVar2 = null;
        }
        if (lVar == null || lVar2 == null || lVar == lVar2) {
            return lVar == null ? lVar2 : lVar;
        }
        return new I(lVar, 1, lVar2);
    }

    public static final p308oi.l<Object, Unit> l(p308oi.l<Object, Unit> lVar, p308oi.l<Object, Unit> lVar2) {
        if (lVar == null || lVar2 == null || lVar == lVar2) {
            return lVar == null ? lVar2 : lVar;
        }
        return new m(lVar, 0, lVar2);
    }

    public static final <T extends y> T m(T t9, w wVar) {
        long j10 = f11910e;
        j jVar = f11911f;
        if (jVar.f11886a > 0) {
            j10 = jVar.f11887b[0];
        }
        long j11 = j10 - ((long) 1);
        l lVar = l.f11892e;
        T t10 = null;
        y yVar = null;
        for (y yVarL = wVar.L(); yVarL != null; yVarL = yVarL.f11956b) {
            long j12 = yVarL.f11955a;
            if (j12 != 0) {
                if (j12 != 0 && kotlin.jvm.internal.l.i(j12, j11) <= 0 && !lVar.f(j12)) {
                    if (yVar != null) {
                        if (kotlin.jvm.internal.l.i(yVarL.f11955a, yVar.f11955a) >= 0) {
                            t10 = (T) yVar;
                            break;
                        }
                        break;
                    }
                    yVar = yVarL;
                }
            }
            t10 = (T) yVarL;
            break;
        }
        if (t10 != null) {
            t10.f11955a = Long.MAX_VALUE;
            return t10;
        }
        T t11 = (T) t9.c(Long.MAX_VALUE);
        t11.f11956b = wVar.L();
        wVar.d(t11);
        return t11;
    }

    public static final void n(g gVar, w wVar) {
        gVar.t(gVar.h() + 1);
        p308oi.l<Object, Unit> lVarI = gVar.i();
        if (lVarI != null) {
            lVarI.invoke(wVar);
        }
    }

    public static final y o(y yVar, x xVar, g gVar, y yVar2) {
        y yVarM;
        if (gVar.f()) {
            gVar.n(xVar);
        }
        long jG = gVar.g();
        if (yVar2.f11955a == jG) {
            return yVar2;
        }
        synchronized (f11908c) {
            yVarM = m(yVar, xVar);
        }
        yVarM.f11955a = jG;
        if (yVar2.f11955a != 1) {
            gVar.n(xVar);
        }
        return yVarM;
    }

    public static final boolean p(w wVar) {
        y yVar;
        long j10 = f11910e;
        j jVar = f11911f;
        if (jVar.f11886a > 0) {
            j10 = jVar.f11887b[0];
        }
        y yVar2 = null;
        y yVarL = null;
        int i10 = 0;
        for (y yVarL2 = wVar.L(); yVarL2 != null; yVarL2 = yVarL2.f11956b) {
            long j11 = yVarL2.f11955a;
            if (j11 != 0) {
                if (kotlin.jvm.internal.l.i(j11, j10) >= 0) {
                    i10++;
                } else if (yVar2 == null) {
                    i10++;
                    yVar2 = yVarL2;
                } else {
                    if (kotlin.jvm.internal.l.i(yVarL2.f11955a, yVar2.f11955a) < 0) {
                        yVar = yVar2;
                        yVar2 = yVarL2;
                    } else {
                        yVar = yVarL2;
                    }
                    if (yVarL == null) {
                        yVarL = wVar.L();
                        y yVar3 = yVarL;
                        while (true) {
                            if (yVarL == null) {
                                yVarL = yVar3;
                                break;
                            }
                            if (kotlin.jvm.internal.l.i(yVarL.f11955a, j10) >= 0) {
                                break;
                            }
                            if (kotlin.jvm.internal.l.i(yVar3.f11955a, yVarL.f11955a) < 0) {
                                yVar3 = yVarL;
                            }
                            yVarL = yVarL.f11956b;
                        }
                    }
                    yVar2.f11955a = 0L;
                    yVar2.a(yVarL);
                    yVar2 = yVar;
                }
            }
        }
        return i10 > 1;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [int[], java.io.Serializable] */
    public static final void q(w wVar) {
        if (p(wVar)) {
            Bd.b bVar = f11912g;
            int i10 = bVar.f1238b;
            int iIdentityHashCode = System.identityHashCode(wVar);
            int i11 = -1;
            if (i10 > 0) {
                int i12 = bVar.f1238b - 1;
                int i13 = 0;
                while (true) {
                    if (i13 > i12) {
                        i11 = -(i13 + 1);
                        break;
                    }
                    int i14 = (i13 + i12) >>> 1;
                    int i15 = ((int[]) bVar.f1239c)[i14];
                    if (i15 < iIdentityHashCode) {
                        i13 = i14 + 1;
                    } else if (i15 > iIdentityHashCode) {
                        i12 = i14 - 1;
                    } else {
                        H0.t tVar = ((H0.t[]) bVar.f1240d)[i14];
                        if (wVar == (tVar != null ? tVar.get() : null)) {
                            i11 = i14;
                            break;
                        }
                        int i16 = i14 - 1;
                        while (true) {
                            if (-1 >= i16 || ((int[]) bVar.f1239c)[i16] != iIdentityHashCode) {
                                i14++;
                                int i17 = bVar.f1238b;
                                while (true) {
                                    if (i14 >= i17) {
                                        i11 = -(bVar.f1238b + 1);
                                        break;
                                    }
                                    if (((int[]) bVar.f1239c)[i14] != iIdentityHashCode) {
                                        i11 = -(i14 + 1);
                                        break;
                                    }
                                    H0.t tVar2 = ((H0.t[]) bVar.f1240d)[i14];
                                    if ((tVar2 != null ? tVar2.get() : null) == wVar) {
                                        i11 = i14;
                                        break;
                                    }
                                    i14++;
                                }
                            } else {
                                H0.t tVar3 = ((H0.t[]) bVar.f1240d)[i16];
                                if ((tVar3 != null ? tVar3.get() : null) == wVar) {
                                    i11 = i16;
                                    break;
                                }
                                i16--;
                            }
                        }
                    }
                }
                if (i11 >= 0) {
                    return;
                }
            }
            int i18 = -(i11 + 1);
            H0.t[] tVarArr = (H0.t[]) bVar.f1240d;
            int length = tVarArr.length;
            if (i10 == length) {
                int i19 = length * 2;
                H0.t[] tVarArr2 = new H0.t[i19];
                ?? r10 = new int[i19];
                int i20 = i18 + 1;
                System.arraycopy(tVarArr, i18, tVarArr2, i20, i10 - i18);
                System.arraycopy((H0.t[]) bVar.f1240d, 0, tVarArr2, 0, i18);
                C5335f0.f(i20, i18, i10, (int[]) bVar.f1239c, r10);
                C5335f0.k(0, i18, 6, (int[]) bVar.f1239c, r10);
                bVar.f1240d = tVarArr2;
                bVar.f1239c = r10;
            } else {
                int i21 = i18 + 1;
                System.arraycopy(tVarArr, i18, tVarArr, i21, i10 - i18);
                int[] iArr = (int[]) bVar.f1239c;
                C5335f0.f(i21, i18, i10, iArr, iArr);
            }
            ((H0.t[]) bVar.f1240d)[i18] = new H0.t(wVar);
            ((int[]) bVar.f1239c)[i18] = iIdentityHashCode;
            bVar.f1238b++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final <T extends y> T s(T t9, long j10, l lVar) {
        T t10 = null;
        while (t9 != null) {
            long j11 = t9.f11955a;
            if (j11 != 0 && kotlin.jvm.internal.l.i(j11, j10) <= 0 && !lVar.f(j11) && (t10 == null || kotlin.jvm.internal.l.i(t10.f11955a, t9.f11955a) < 0)) {
                t10 = t9;
            }
            t9 = (T) t9.f11956b;
        }
        if (t10 != null) {
            return t10;
        }
        return null;
    }

    public static final <T extends y> T t(T t9, w wVar) {
        T t10;
        g gVarJ = j();
        p308oi.l<Object, Unit> lVarE = gVarJ.e();
        if (lVarE != null) {
            lVarE.invoke(wVar);
        }
        T t11 = (T) s(t9, gVarJ.g(), gVarJ.d());
        if (t11 != null) {
            return t11;
        }
        synchronized (f11908c) {
            g gVarJ2 = j();
            y yVarL = wVar.L();
            kotlin.jvm.internal.l.e(yVarL, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            t10 = (T) s(yVarL, gVarJ2.g(), gVarJ2.d());
            if (t10 == null) {
                r();
                throw null;
            }
        }
        return t10;
    }

    public static final void u(int i10) {
        j jVar = f11911f;
        int i11 = jVar.f11889d[i10];
        jVar.b(i11, jVar.f11886a - 1);
        jVar.f11886a--;
        long[] jArr = jVar.f11887b;
        long j10 = jArr[i11];
        int i12 = i11;
        while (i12 > 0) {
            int i13 = ((i12 + 1) >> 1) - 1;
            if (kotlin.jvm.internal.l.i(jArr[i13], j10) <= 0) {
                break;
            }
            jVar.b(i13, i12);
            i12 = i13;
        }
        long[] jArr2 = jVar.f11887b;
        int i14 = jVar.f11886a >> 1;
        while (i11 < i14) {
            int i15 = (i11 + 1) << 1;
            int i16 = i15 - 1;
            if (i15 < jVar.f11886a && kotlin.jvm.internal.l.i(jArr2[i15], jArr2[i16]) < 0) {
                if (kotlin.jvm.internal.l.i(jArr2[i15], jArr2[i11]) >= 0) {
                    break;
                }
                jVar.b(i15, i11);
                i11 = i15;
            } else {
                if (kotlin.jvm.internal.l.i(jArr2[i16], jArr2[i11]) >= 0) {
                    break;
                }
                jVar.b(i16, i11);
                i11 = i16;
            }
        }
        jVar.f11889d[i10] = jVar.f11890e;
        jVar.f11890e = i10;
    }

    public static final <T> T v(C1639a c1639a, p308oi.l<? super l, ? extends T> lVar) {
        long j10 = c1639a.f11881b;
        T tInvoke = lVar.invoke(f11909d.e(j10));
        long j11 = f11910e;
        f11910e = ((long) 1) + j11;
        l lVarE = f11909d.e(j10);
        f11909d = lVarE;
        c1639a.f11881b = j11;
        c1639a.f11880a = lVarE;
        c1639a.f11868g = 0;
        c1639a.f11869h = null;
        c1639a.o();
        f11909d = f11909d.q(j11);
        return tInvoke;
    }

    public static final <T extends y> T w(T t9, w wVar, g gVar) {
        T t10;
        if (gVar.f()) {
            gVar.n(wVar);
        }
        long jG = gVar.g();
        T t11 = (T) s(t9, jG, gVar.d());
        if (t11 == null) {
            r();
            throw null;
        }
        if (t11.f11955a == gVar.g()) {
            return t11;
        }
        synchronized (f11908c) {
            t10 = (T) s(wVar.L(), jG, gVar.d());
            if (t10 == null) {
                r();
                throw null;
            }
            if (t10.f11955a != jG) {
                y yVarM = m(t10, wVar);
                yVarM.a(t10);
                yVarM.f11955a = gVar.g();
                t10 = (T) yVarM;
            }
        }
        if (t11.f11955a != 1) {
            gVar.n(wVar);
        }
        return t10;
    }
}
