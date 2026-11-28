package M0;

import Ck.J;
import F.L;
import F.Y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import p506z0.K0;

/* JADX INFO: renamed from: M0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1640b extends g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f11865n = new int[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.l<Object, Unit> f11866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.l<Object, Unit> f11867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public L<w> f11869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f11870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l f11871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f11872k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11873m;

    public C1640b(long j10, l lVar, p308oi.l<Object, Unit> lVar2, p308oi.l<Object, Unit> lVar3) {
        super(j10, lVar);
        this.f11866e = lVar2;
        this.f11867f = lVar3;
        this.f11871j = l.f11892e;
        this.f11872k = f11865n;
        this.l = 1;
    }

    public final void A(long j10) {
        synchronized (n.f11908c) {
            this.f11871j = this.f11871j.q(j10);
            Unit unit = Unit.f62964a;
        }
    }

    public void B(L<w> l) {
        this.f11869h = l;
    }

    public C1640b C(p308oi.l<Object, Unit> lVar, p308oi.l<Object, Unit> lVar2) {
        long j10;
        c cVar;
        if (this.f11882c) {
            K0.a("Cannot use a disposed snapshot");
        }
        if (this.f11873m && this.f11883d < 0) {
            K0.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = n.f11908c;
        synchronized (obj) {
            long j11 = n.f11910e;
            j10 = 1;
            n.f11910e = j11 + j10;
            n.f11909d = n.f11909d.q(j11);
            l lVarD = d();
            r(lVarD.q(j11));
            cVar = new c(j11, n.d(lVarD, g() + j10, j11), n.k(lVar, e(), true), n.l(lVar2, i()), this);
        }
        if (this.f11873m || this.f11882c) {
            return cVar;
        }
        long jG = g();
        synchronized (obj) {
            long j12 = n.f11910e;
            n.f11910e = j12 + j10;
            s(j12);
            n.f11909d = n.f11909d.q(g());
            Unit unit = Unit.f62964a;
        }
        r(n.d(d(), jG + j10, g()));
        return cVar;
    }

    @Override // M0.g
    public final void b() {
        n.f11909d = n.f11909d.e(g()).d(this.f11871j);
    }

    @Override // M0.g
    public void c() {
        if (this.f11882c) {
            return;
        }
        super.c();
        l();
    }

    @Override // M0.g
    public boolean f() {
        return false;
    }

    @Override // M0.g
    public int h() {
        return this.f11868g;
    }

    @Override // M0.g
    public p308oi.l<Object, Unit> i() {
        return this.f11867f;
    }

    @Override // M0.g
    public void k() {
        this.l++;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[LOOP:0: B:18:0x0039->B:35:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[EDGE_INSN: B:39:0x0091->B:36:0x0091 BREAK  A[LOOP:0: B:18:0x0039->B:35:0x008e], SYNTHETIC] */
    @Override // M0.g
    public void l() {
        if (this.l <= 0) {
            K0.a("no pending nested snapshots");
        }
        int i10 = this.l - 1;
        this.l = i10;
        if (i10 != 0 || this.f11873m) {
            return;
        }
        L<w> lX = x();
        if (lX != null) {
            if (this.f11873m) {
                K0.b("Unsupported operation on a snapshot that has been applied");
            }
            B(null);
            long jG = g();
            Object[] objArr = lX.f3555b;
            long[] jArr = lX.f3554a;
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
                                for (y yVarL = ((w) objArr[(i11 << 3) + i13]).L(); yVarL != null; yVarL = yVarL.f11956b) {
                                    long j11 = yVarL.f11955a;
                                    if (j11 == jG || p042bi.v.T(this.f11871j, Long.valueOf(j11))) {
                                        J j12 = n.f11906a;
                                        yVarL.f11955a = 0L;
                                    }
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        } else if (i11 != length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // M0.g
    public void m() {
        if (this.f11873m || this.f11882c) {
            return;
        }
        v();
    }

    @Override // M0.g
    public void n(w wVar) {
        L<w> lX = x();
        if (lX == null) {
            lX = Y.a();
            B(lX);
        }
        lX.d(wVar);
    }

    @Override // M0.g
    public final void p() {
        int length = this.f11872k.length;
        for (int i10 = 0; i10 < length; i10++) {
            n.u(this.f11872k[i10]);
        }
        o();
    }

    @Override // M0.g
    public void t(int i10) {
        this.f11868g = i10;
    }

    @Override // M0.g
    public g u(p308oi.l<Object, Unit> lVar) {
        long j10;
        d dVar;
        if (this.f11882c) {
            K0.a("Cannot use a disposed snapshot");
        }
        if (this.f11873m && this.f11883d < 0) {
            K0.b("Unsupported operation on a disposed or applied snapshot");
        }
        long jG = g();
        boolean z10 = this instanceof C1639a;
        A(g());
        Object obj = n.f11908c;
        synchronized (obj) {
            long j11 = n.f11910e;
            j10 = 1;
            n.f11910e = j11 + j10;
            n.f11909d = n.f11909d.q(j11);
            dVar = new d(j11, n.d(d(), jG + j10, j11), n.k(lVar, e(), true), this);
        }
        if (this.f11873m || this.f11882c) {
            return dVar;
        }
        long jG2 = g();
        synchronized (obj) {
            long j12 = n.f11910e;
            n.f11910e = j12 + j10;
            s(j12);
            n.f11909d = n.f11909d.q(g());
            Unit unit = Unit.f62964a;
        }
        r(n.d(d(), jG2 + j10, g()));
        return dVar;
    }

    public final void v() {
        long j10;
        A(g());
        Unit unit = Unit.f62964a;
        if (this.f11873m || this.f11882c) {
            return;
        }
        long jG = g();
        synchronized (n.f11908c) {
            long j11 = n.f11910e;
            j10 = 1;
            n.f11910e = j11 + j10;
            s(j11);
            n.f11909d = n.f11909d.q(g());
        }
        r(n.d(d(), jG + j10, g()));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0151 A[EDGE_INSN: B:102:0x0151->B:77:0x0151 BREAK  A[LOOP:4: B:66:0x0123->B:76:0x014f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x010f A[Catch: all -> 0x0106, LOOP:2: B:48:0x00dd->B:60:0x010f, LOOP_END, TryCatch #0 {all -> 0x0106, blocks: (B:43:0x00c0, B:45:0x00cf, B:48:0x00dd, B:50:0x00ea, B:52:0x00f4, B:54:0x00fa, B:57:0x0108, B:63:0x0119, B:66:0x0123, B:68:0x012e, B:70:0x0138, B:72:0x013e, B:73:0x0148, B:76:0x014f, B:77:0x0151, B:79:0x0155, B:81:0x015c, B:82:0x0167, B:60:0x010f), top: B:90:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    /* JADX WARN: Code duplicated, block: B:75:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x014f A[Catch: all -> 0x0106, LOOP:4: B:66:0x0123->B:76:0x014f, LOOP_END, TryCatch #0 {all -> 0x0106, blocks: (B:43:0x00c0, B:45:0x00cf, B:48:0x00dd, B:50:0x00ea, B:52:0x00f4, B:54:0x00fa, B:57:0x0108, B:63:0x0119, B:66:0x0123, B:68:0x012e, B:70:0x0138, B:72:0x013e, B:73:0x0148, B:76:0x014f, B:77:0x0151, B:79:0x0155, B:81:0x015c, B:82:0x0167, B:60:0x010f), top: B:90:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0117 A[EDGE_INSN: B:97:0x0117->B:62:0x0117 BREAK  A[LOOP:2: B:48:0x00dd->B:60:0x010f], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public i w() {
        HashMap mapB;
        ?? r10;
        L<w> l;
        char c10;
        long j10;
        long j11;
        L<w> lX = x();
        if (lX != null) {
            long j12 = n.f11915j.f11881b;
            mapB = n.b(j12, this, n.f11909d.e(j12));
        } else {
            mapB = null;
        }
        p042bi.x xVar = p042bi.x.f36258a;
        synchronized (n.f11908c) {
            try {
                n.c(this);
                if (lX == null || lX.f3557d == 0) {
                    b();
                    C1639a c1639a = n.f11915j;
                    L<w> l10 = c1639a.f11869h;
                    n.v(c1639a, n.f11906a);
                    if (l10 == null || !l10.c()) {
                        r10 = xVar;
                        l = null;
                    } else {
                        r10 = n.f11913h;
                        l = l10;
                    }
                } else {
                    C1639a c1639a2 = n.f11915j;
                    i iVarZ = z(n.f11910e, lX, mapB, n.f11909d.e(c1639a2.f11881b));
                    if (!kotlin.jvm.internal.l.c(iVarZ, i.b.f11885a)) {
                        return iVarZ;
                    }
                    b();
                    l = c1639a2.f11869h;
                    n.v(c1639a2, n.f11906a);
                    B(null);
                    c1639a2.f11869h = null;
                    r10 = n.f11913h;
                }
                Unit unit = Unit.f62964a;
                this.f11873m = true;
                if (l != null) {
                    B0.e eVar = new B0.e(l);
                    if (!l.b()) {
                        int size = ((Collection) r10).size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ((p308oi.p) r10.get(i10)).invoke(eVar, this);
                        }
                    }
                }
                if (lX != null && lX.c()) {
                    B0.e eVar2 = new B0.e(lX);
                    int size2 = ((Collection) r10).size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        ((p308oi.p) r10.get(i11)).invoke(eVar2, this);
                    }
                }
                synchronized (n.f11908c) {
                    try {
                        p();
                        n.f();
                        if (l != null) {
                            Object[] objArr = l.f3555b;
                            long[] jArr = l.f3554a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i12 = 0;
                                c10 = 7;
                                j10 = 128;
                                while (true) {
                                    long j13 = jArr[i12];
                                    j11 = 255;
                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j13 & 255) < 128) {
                                                n.q((w) objArr[(i12 << 3) + i14]);
                                            }
                                            j13 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        }
                                        if (i12 != length) {
                                            break;
                                        }
                                        i12++;
                                    }
                                }
                            } else {
                                c10 = 7;
                                j10 = 128;
                                j11 = 255;
                            }
                        } else {
                            c10 = 7;
                            j10 = 128;
                            j11 = 255;
                        }
                        if (lX != null) {
                            Object[] objArr2 = lX.f3555b;
                            long[] jArr2 = lX.f3554a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i15 = 0;
                                while (true) {
                                    long j14 = jArr2[i15];
                                    if ((((~j14) << c10) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i15 != length2) {
                                            break;
                                            break;
                                        }
                                        i15++;
                                    } else {
                                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                        for (int i17 = 0; i17 < i16; i17++) {
                                            if ((j14 & j11) < j10) {
                                                n.q((w) objArr2[(i15 << 3) + i17]);
                                            }
                                            j14 >>= 8;
                                        }
                                        if (i16 != 8) {
                                            break;
                                        }
                                        if (i15 != length2) {
                                            break;
                                        }
                                        i15++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.f11870i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i18 = 0; i18 < size3; i18++) {
                                n.q((w) arrayList.get(i18));
                            }
                        }
                        this.f11870i = null;
                        Unit unit2 = Unit.f62964a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return i.b.f11885a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public L<w> x() {
        return this.f11869h;
    }

    @Override // M0.g
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public p308oi.l<Object, Unit> e() {
        return this.f11866e;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x011e A[PHI: r11 r17 r24 r25
      0x011e: PHI (r11v8 java.util.ArrayList) = 
      (r11v5 java.util.ArrayList)
      (r11v5 java.util.ArrayList)
      (r11v5 java.util.ArrayList)
      (r11v6 java.util.ArrayList)
      (r11v9 java.util.ArrayList)
     binds: [B:19:0x0098, B:22:0x00a0, B:33:0x00ca, B:50:0x011b, B:14:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r17v6 int) = (r17v5 int), (r17v5 int), (r17v5 int), (r17v5 int), (r17v7 int) binds: [B:19:0x0098, B:22:0x00a0, B:33:0x00ca, B:50:0x011b, B:14:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r24v3 java.util.ArrayList) = 
      (r24v2 java.util.ArrayList)
      (r24v2 java.util.ArrayList)
      (r24v2 java.util.ArrayList)
      (r24v2 java.util.ArrayList)
      (r24v4 java.util.ArrayList)
     binds: [B:19:0x0098, B:22:0x00a0, B:33:0x00ca, B:50:0x011b, B:14:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r25v7 M0.l) = (r25v5 M0.l), (r25v5 M0.l), (r25v5 M0.l), (r25v5 M0.l), (r25v8 M0.l) binds: [B:19:0x0098, B:22:0x00a0, B:33:0x00ca, B:50:0x011b, B:14:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0175  */
    /* JADX WARN: Code duplicated, block: B:68:0x017f  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b3 A[LOOP:3: B:78:0x01b1->B:79:0x01b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:87:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final i z(long j10, L l, HashMap map, l lVar) throws Throwable {
        ArrayList arrayList;
        ArrayList arrayListU0;
        ArrayList arrayList2;
        int size;
        int i10;
        ArrayList arrayList3;
        int size2;
        int i11;
        w wVar;
        y yVar;
        Object[] objArr;
        long[] jArr;
        Throwable th2;
        l lVar2;
        int i12;
        Object[] objArr2;
        long[] jArr2;
        long j11;
        l lVar3;
        int i13;
        ArrayList arrayList4;
        ArrayList arrayList5;
        y yVarU;
        l lVarG = d().q(g()).g(this.f11871j);
        Object[] objArr3 = l.f3555b;
        long[] jArr3 = l.f3554a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i14 = 0;
            arrayList2 = null;
            arrayListU0 = null;
            Throwable th3 = null;
            while (true) {
                long j12 = jArr3[i14];
                l lVar4 = lVarG;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8;
                    int i16 = 8 - ((~(i14 - length)) >>> 31);
                    th2 = th3;
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j12 & 255) < 128) {
                            i12 = i15;
                            w wVar2 = (w) objArr3[(i14 << 3) + i17];
                            objArr2 = objArr3;
                            y yVarL = wVar2.L();
                            jArr2 = jArr3;
                            j11 = j12;
                            y yVarS = n.s(yVarL, j10, lVar);
                            if (yVarS == null) {
                                arrayList4 = arrayList2;
                                arrayList5 = arrayListU0;
                                lVar3 = lVar4;
                            } else {
                                arrayList4 = arrayList2;
                                arrayList5 = arrayListU0;
                                l lVar5 = lVar4;
                                y yVarS2 = n.s(yVarL, g(), lVar5);
                                if (yVarS2 == null) {
                                    lVar3 = lVar5;
                                } else {
                                    i13 = i17;
                                    lVar3 = lVar5;
                                    if (yVarS2.f11955a == 1 || yVarS.equals(yVarS2)) {
                                        arrayList2 = arrayList4;
                                        arrayListU0 = arrayList5;
                                    } else {
                                        y yVarS3 = n.s(yVarL, g(), d());
                                        if (yVarS3 == null) {
                                            n.r();
                                            throw th2;
                                        }
                                        if (map == null || (yVarU = (y) map.get(yVarS)) == null) {
                                            yVarU = wVar2.u(yVarS2, yVarS, yVarS3);
                                        }
                                        if (yVarU == null) {
                                            return new i.a(this);
                                        }
                                        if (yVarU.equals(yVarS3)) {
                                            arrayList2 = arrayList4;
                                            arrayListU0 = arrayList5;
                                        } else if (yVarU.equals(yVarS)) {
                                            arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayList2.add(new Pair(wVar2, yVarS.c(g())));
                                            arrayListU0 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayListU0.add(wVar2);
                                        } else {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(!yVarU.equals(yVarS2) ? new Pair(wVar2, yVarU) : new Pair(wVar2, yVarS2.c(g())));
                                            arrayList2 = arrayList4;
                                            arrayListU0 = arrayList5;
                                        }
                                    }
                                }
                            }
                            i13 = i17;
                            arrayList2 = arrayList4;
                            arrayListU0 = arrayList5;
                        } else {
                            i12 = i15;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            j11 = j12;
                            lVar3 = lVar4;
                            i13 = i17;
                        }
                        j12 = j11 >> i12;
                        i17 = i13 + 1;
                        objArr3 = objArr2;
                        i15 = i12;
                        jArr3 = jArr2;
                        lVar4 = lVar3;
                    }
                    objArr = objArr3;
                    jArr = jArr3;
                    lVar2 = lVar4;
                    if (i16 != i15) {
                        break;
                    }
                } else {
                    objArr = objArr3;
                    jArr = jArr3;
                    th2 = th3;
                    lVar2 = lVar4;
                }
                if (i14 != length) {
                    i14++;
                    th3 = th2;
                    objArr3 = objArr;
                    jArr3 = jArr;
                    lVarG = lVar2;
                } else {
                    arrayList = arrayList2;
                }
            }
            if (arrayList2 != null) {
                v();
                size2 = arrayList2.size();
                for (i11 = 0; i11 < size2; i11++) {
                    Pair pair = (Pair) arrayList2.get(i11);
                    wVar = (w) pair.component1();
                    yVar = (y) pair.component2();
                    yVar.f11955a = j10;
                    synchronized (n.f11908c) {
                        yVar.f11956b = wVar.L();
                        wVar.d(yVar);
                        Unit unit = Unit.f62964a;
                    }
                }
            }
            if (arrayListU0 != null) {
                size = arrayListU0.size();
                for (i10 = 0; i10 < size; i10++) {
                    l.l((w) arrayListU0.get(i10));
                }
                arrayList3 = this.f11870i;
                if (arrayList3 != null) {
                    arrayListU0 = p042bi.v.u0(arrayListU0, arrayList3);
                }
                this.f11870i = arrayListU0;
            }
            return i.b.f11885a;
        }
        arrayList = null;
        arrayListU0 = null;
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            v();
            size2 = arrayList2.size();
            while (i11 < size2) {
                Pair pair2 = (Pair) arrayList2.get(i11);
                wVar = (w) pair2.component1();
                yVar = (y) pair2.component2();
                yVar.f11955a = j10;
                synchronized (n.f11908c) {
                    yVar.f11956b = wVar.L();
                    wVar.d(yVar);
                    Unit unit2 = Unit.f62964a;
                }
            }
        }
        if (arrayListU0 != null) {
            size = arrayListU0.size();
            while (i10 < size) {
                l.l((w) arrayListU0.get(i10));
            }
            arrayList3 = this.f11870i;
            if (arrayList3 != null) {
                arrayListU0 = p042bi.v.u0(arrayListU0, arrayList3);
            }
            this.f11870i = arrayListU0;
        }
        return i.b.f11885a;
    }
}
