package androidx.media3.exoplayer;

import C3.InterfaceC1001t;
import F3.m;
import I3.W;
import I3.d0;
import I3.e0;
import J3.InterfaceC1326a;
import R3.InterfaceC1871v;
import Uf.E;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import p509z3.C7038a;
import p509z3.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M.b f31991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M.d f31992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1326a f31993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC1001t f31994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W f31995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f31996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f31997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ExoPlayer.c f31999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d0 f32000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d0 f32001k;
    public d0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d0 f32002m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d0 f32003n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f32004o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object f32005p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f32006q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f32007r;

    public g(InterfaceC1326a interfaceC1326a, InterfaceC1001t interfaceC1001t, W w) {
        ExoPlayer.c cVar = ExoPlayer.c.f31642a;
        this.f31993c = interfaceC1326a;
        this.f31994d = interfaceC1001t;
        this.f31995e = w;
        this.f31999i = cVar;
        this.f31991a = new M.b();
        this.f31992b = new M.d();
        this.f32007r = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[LOOP:0: B:3:0x0013->B:28:0x0062, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x006d A[EDGE_INSN: B:40:0x006d->B:29:0x006d BREAK  A[LOOP:0: B:3:0x0013->B:28:0x0062], SYNTHETIC] */
    public static InterfaceC1871v.b q(M m10, Object obj, long j10, long j11, M.d dVar, M.b bVar) {
        m10.g(obj, bVar);
        m10.n(bVar.f86506c, dVar);
        int iB = m10.b(obj);
        Object obj2 = obj;
        while (true) {
            int i10 = bVar.f86510g.f86701a;
            if (i10 == 0) {
                break;
            }
            if ((i10 == 1 && bVar.g(0)) || !bVar.h(bVar.f86510g.f86704d)) {
                break;
            }
            long j12 = 0;
            if (bVar.c(0L) != -1) {
                break;
            }
            if (bVar.f86507d == 0) {
                if (iB <= dVar.f86546p) {
                    break;
                    break;
                }
                m10.f(iB, bVar, true);
                obj2 = bVar.f86505b;
                obj2.getClass();
                iB++;
            } else {
                int i11 = i10 - (bVar.g(i10 + (-1)) ? 2 : 1);
                for (int i12 = 0; i12 <= i11; i12++) {
                    j12 += bVar.f86510g.a(i12).f86727j;
                }
                if (bVar.f86507d > j12) {
                    break;
                }
                if (iB <= dVar.f86546p) {
                    break;
                }
                m10.f(iB, bVar, true);
                obj2 = bVar.f86505b;
                obj2.getClass();
                iB++;
            }
        }
        m10.g(obj2, bVar);
        int iC = bVar.c(j10);
        return iC == -1 ? new InterfaceC1871v.b(obj2, j11, bVar.b(j10)) : new InterfaceC1871v.b(obj2, iC, bVar.f(iC), j11, -1);
    }

    public final d0 a() {
        d0 d0Var = this.f32000j;
        if (d0Var == null) {
            return null;
        }
        if (d0Var == this.f32001k) {
            this.f32001k = d0Var.f7030m;
        }
        if (d0Var == this.l) {
            this.l = d0Var.f7030m;
        }
        d0Var.i();
        int i10 = this.f32004o - 1;
        this.f32004o = i10;
        if (i10 == 0) {
            this.f32002m = null;
            d0 d0Var2 = this.f32000j;
            this.f32005p = d0Var2.f7020b;
            this.f32006q = d0Var2.f7025g.f7045a.f16828d;
        }
        this.f32000j = this.f32000j.f7030m;
        m();
        return this.f32000j;
    }

    public final void b() {
        if (this.f32004o == 0) {
            return;
        }
        d0 d0Var = this.f32000j;
        d0Var.getClass();
        this.f32005p = d0Var.f7020b;
        this.f32006q = d0Var.f7025g.f7045a.f16828d;
        while (d0Var != null) {
            d0Var.i();
            d0Var = d0Var.f7030m;
        }
        this.f32000j = null;
        this.f32002m = null;
        this.f32001k = null;
        this.l = null;
        this.f32004o = 0;
        m();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    public final e0 c(M m10, d0 d0Var, long j10) {
        Object obj;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long jMax;
        e0 e0Var = d0Var.f7025g;
        InterfaceC1871v.b bVar = e0Var.f7045a;
        int iD = m10.d(m10.b(bVar.f16825a), this.f31991a, this.f31992b, this.f31997g, this.f31998h);
        if (iD == -1) {
            return null;
        }
        M.b bVar2 = this.f31991a;
        boolean z10 = true;
        int i10 = m10.f(iD, bVar2, true).f86506c;
        Object obj2 = bVar2.f86505b;
        obj2.getClass();
        long j16 = bVar.f16828d;
        M.d dVar = this.f31992b;
        if (m10.m(i10, dVar, 0L).f86545o == iD) {
            int i11 = bVar2.f86506c;
            if (bVar2.f86507d != C.TIME_UNSET) {
                jMax = -9223372036854775807L;
            } else {
                m10.n(i11, dVar);
                if (!dVar.f86541j || dVar.l) {
                    jMax = -9223372036854775807L;
                } else {
                    jMax = Math.max(0L, j10);
                }
            }
            Pair<Object, Long> pairJ = m10.j(this.f31992b, this.f31991a, i10, C.TIME_UNSET, jMax);
            if (pairJ == null) {
                return null;
            }
            Object obj3 = pairJ.first;
            long jLongValue = ((Long) pairJ.second).longValue();
            d0 d0Var2 = d0Var.f7030m;
            if (d0Var2 == null || !d0Var2.f7020b.equals(obj3)) {
                long jS = s(obj3);
                if (jS == -1) {
                    jS = this.f31996f;
                    this.f31996f = 1 + jS;
                }
                j16 = jS;
            } else {
                j16 = d0Var2.f7025g.f7045a.f16828d;
            }
            obj = obj3;
            j11 = jLongValue;
            j12 = -9223372036854775807L;
            j13 = jMax;
        } else {
            obj = obj2;
            j11 = 0;
            j12 = 0;
            j13 = -9223372036854775807L;
        }
        InterfaceC1871v.b bVarQ = q(m10, obj, j11, j16, this.f31992b, this.f31991a);
        if (j12 != C.TIME_UNSET) {
            j14 = e0Var.f7048d;
            if (j14 != C.TIME_UNSET) {
                int i12 = m10.g(bVar.f16825a, bVar2).f86510g.f86701a;
                int i13 = bVar2.f86510g.f86704d;
                if (i12 <= 0 || !bVar2.h(i13) || (i12 <= 1 && bVar2.d(i13) == Long.MIN_VALUE)) {
                    z10 = false;
                }
                if (bVarQ.b() && z10) {
                    j14 = j11;
                    j15 = j14;
                } else {
                    if (!z10) {
                        j14 = j11;
                    }
                    j15 = j12;
                }
            } else {
                j14 = j11;
                j15 = j12;
            }
        } else {
            j14 = j11;
            j15 = j12;
        }
        return e(m10, bVarQ, j15, j14, j13);
    }

    public final e0 d(M m10, d0 d0Var, long j10) {
        M m11;
        e0 e0Var = d0Var.f7025g;
        long j11 = (d0Var.f7033p + e0Var.f7050f) - j10;
        if (e0Var.f7053i) {
            return c(m10, d0Var, j11);
        }
        InterfaceC1871v.b bVar = e0Var.f7045a;
        Object obj = bVar.f16825a;
        M.b bVar2 = this.f31991a;
        m10.g(obj, bVar2);
        boolean zB = bVar.b();
        Object obj2 = bVar.f16825a;
        boolean z10 = e0Var.f7052h;
        if (!zB) {
            int i10 = bVar.f16829e;
            if (i10 != -1 && bVar2.g(i10)) {
                return c(m10, d0Var, j11);
            }
            int iF = bVar2.f(i10);
            boolean z11 = bVar2.h(i10) && bVar2.e(i10, iF) == 3;
            if (iF != bVar2.f86510g.a(i10).f86719b && !z11) {
                return f(m10, bVar.f16825a, bVar.f16829e, iF, e0Var.f7050f, bVar.f16828d, z10);
            }
            m10.g(obj2, bVar2);
            long jD = bVar2.d(i10);
            return g(m10, bVar.f16825a, jD == Long.MIN_VALUE ? bVar2.f86507d : bVar2.f86510g.a(i10).f86727j + jD, C.TIME_UNSET, e0Var.f7050f, bVar.f16828d, false);
        }
        C7038a c7038a = bVar2.f86510g;
        int i11 = bVar.f16826b;
        int i12 = c7038a.a(i11).f86719b;
        if (i12 == -1) {
            return null;
        }
        int iA = bVar2.f86510g.a(i11).a(bVar.f16827c);
        if (iA < i12) {
            return f(m10, bVar.f16825a, i11, iA, e0Var.f7048d, bVar.f16828d, z10);
        }
        long jLongValue = e0Var.f7048d;
        long jMax = C.TIME_UNSET;
        if (jLongValue == C.TIME_UNSET) {
            int i13 = bVar2.f86506c;
            if (bVar2.f86507d == C.TIME_UNSET) {
                M.d dVar = this.f31992b;
                m10.n(i13, dVar);
                if (dVar.f86541j && !dVar.l) {
                    jMax = Math.max(0L, j11);
                }
            }
            long j12 = jMax;
            m11 = m10;
            Pair<Object, Long> pairJ = m11.j(this.f31992b, bVar2, bVar2.f86506c, C.TIME_UNSET, j12);
            if (pairJ == null) {
                return null;
            }
            jLongValue = ((Long) pairJ.second).longValue();
            jMax = j12;
        } else {
            m11 = m10;
        }
        m11.g(obj2, bVar2);
        int i14 = bVar.f16826b;
        long jD2 = bVar2.d(i14);
        return g(m11, bVar.f16825a, Math.max(jD2 == Long.MIN_VALUE ? bVar2.f86507d : bVar2.f86510g.a(i14).f86727j + jD2, jLongValue), jMax, e0Var.f7048d, bVar.f16828d, z10);
    }

    public final e0 e(M m10, InterfaceC1871v.b bVar, long j10, long j11, long j12) {
        m10.g(bVar.f16825a, this.f31991a);
        if (bVar.b()) {
            return f(m10, bVar.f16825a, bVar.f16826b, bVar.f16827c, j10, bVar.f16828d, false);
        }
        return g(m10, bVar.f16825a, j11, j12, j10, bVar.f16828d, false);
    }

    public final e0 f(M m10, Object obj, int i10, int i11, long j10, long j11, boolean z10) {
        InterfaceC1871v.b bVar = new InterfaceC1871v.b(obj, i10, i11, j11, -1);
        M.b bVar2 = this.f31991a;
        long jA = m10.g(obj, bVar2).a(i10, i11);
        long jMax = i11 == bVar2.f(i10) ? bVar2.f86510g.f86702b : 0L;
        boolean zH = bVar2.h(i10);
        if (jA != C.TIME_UNSET && jMax >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new e0(bVar, jMax, C.TIME_UNSET, j10, C.TIME_UNSET, jA, z10, zH, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    public final e0 g(M m10, Object obj, long j10, long j11, long j12, long j13, boolean z10) {
        C7038a.C0917a c0917aA;
        int i10;
        boolean z11;
        long j14;
        long jD;
        long j15;
        long jMax;
        M.b bVar = this.f31991a;
        m10.g(obj, bVar);
        int iB = bVar.b(j10);
        int i11 = 1;
        if (iB == -1) {
            C7038a c7038a = bVar.f86510g;
            if (c7038a.f86701a <= 0 || !bVar.h(c7038a.f86704d)) {
                z11 = false;
                break;
            }
            z11 = true;
        } else {
            if (!bVar.h(iB) || bVar.d(iB) != bVar.f86507d || (i10 = (c0917aA = bVar.f86510g.a(iB)).f86719b) == -1) {
                z11 = false;
                break;
            }
            int i12 = 0;
            while (true) {
                if (i12 >= i10) {
                    z11 = true;
                    iB = -1;
                    break;
                }
                int i13 = c0917aA.f86723f[i12];
                if (i13 == 0 || i13 == 1) {
                    z11 = false;
                    break;
                }
                i12++;
            }
        }
        InterfaceC1871v.b bVar2 = new InterfaceC1871v.b(obj, j13, iB);
        boolean z12 = !bVar2.b() && iB == -1;
        boolean zK = k(m10, bVar2);
        boolean zJ = j(m10, bVar2, z12);
        boolean z13 = (iB == -1 || !bVar.h(iB) || bVar.g(iB)) ? false : true;
        boolean z14 = iB != -1 && bVar.g(iB) && bVar.h(iB);
        if (iB == -1 || z14) {
            if (z11) {
                jD = bVar.f86507d;
            } else {
                j14 = -9223372036854775807L;
            }
            if (j14 != C.TIME_UNSET || j14 == Long.MIN_VALUE) {
                j15 = bVar.f86507d;
            } else {
                j15 = j14;
            }
            if (j15 != C.TIME_UNSET || j10 < j15) {
                jMax = j10;
            } else {
                if (!zJ && z11) {
                    i11 = 0;
                }
                jMax = Math.max(0L, j15 - ((long) i11));
            }
            return new e0(bVar2, jMax, j11, j12, j14, j15, z10, z13, z12, zK, zJ);
        }
        jD = bVar.d(iB);
        j14 = jD;
        if (j14 != C.TIME_UNSET) {
            j15 = bVar.f86507d;
        } else {
            j15 = bVar.f86507d;
        }
        if (j15 != C.TIME_UNSET) {
            jMax = j10;
        } else {
            jMax = j10;
        }
        return new e0(bVar2, jMax, j11, j12, j14, j15, z10, z13, z12, zK, zJ);
    }

    public final d0 h() {
        return this.l;
    }

    public final e0 i(M m10, e0 e0Var) {
        long jA;
        boolean z10;
        InterfaceC1871v.b bVar = e0Var.f7045a;
        boolean zB = bVar.b();
        boolean zH = false;
        int i10 = bVar.f16829e;
        boolean z11 = !zB && i10 == -1;
        boolean zK = k(m10, bVar);
        boolean zJ = j(m10, bVar, z11);
        Object obj = bVar.f16825a;
        M.b bVar2 = this.f31991a;
        m10.g(obj, bVar2);
        long jD = (bVar.b() || i10 == -1) ? -9223372036854775807L : bVar2.d(i10);
        boolean zB2 = bVar.b();
        int i11 = bVar.f16826b;
        if (zB2) {
            jA = bVar2.a(i11, bVar.f16827c);
        } else {
            jA = (jD == C.TIME_UNSET || jD == Long.MIN_VALUE) ? bVar2.f86507d : jD;
        }
        if (!bVar.b()) {
            if (i10 != -1 && bVar2.h(i10)) {
                z10 = true;
            }
            return new e0(bVar, e0Var.f7046b, e0Var.f7047c, e0Var.f7048d, jD, jA, e0Var.f7051g, z10, z11, zK, zJ);
        }
        zH = bVar2.h(i11);
        z10 = zH;
        return new e0(bVar, e0Var.f7046b, e0Var.f7047c, e0Var.f7048d, jD, jA, e0Var.f7051g, z10, z11, zK, zJ);
    }

    public final boolean j(M m10, InterfaceC1871v.b bVar, boolean z10) {
        int iB = m10.b(bVar.f16825a);
        if (!m10.m(m10.f(iB, this.f31991a, false).f86506c, this.f31992b, 0L).f86541j) {
            if (m10.d(iB, this.f31991a, this.f31992b, this.f31997g, this.f31998h) == -1 && z10) {
                return true;
            }
        }
        return false;
    }

    public final boolean k(M m10, InterfaceC1871v.b bVar) {
        if (!bVar.b() && bVar.f16829e == -1) {
            Object obj = bVar.f16825a;
            if (m10.m(m10.g(obj, this.f31991a).f86506c, this.f31992b, 0L).f86546p == m10.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void l() {
        d0 d0Var = this.f32003n;
        if (d0Var == null || d0Var.h()) {
            this.f32003n = null;
            for (int i10 = 0; i10 < this.f32007r.size(); i10++) {
                d0 d0Var2 = (d0) this.f32007r.get(i10);
                if (!d0Var2.h()) {
                    this.f32003n = d0Var2;
                    return;
                }
            }
        }
    }

    public final void m() {
        E.b bVar = E.f22670b;
        final E.a aVar = new E.a();
        for (d0 d0Var = this.f32000j; d0Var != null; d0Var = d0Var.f7030m) {
            aVar.c(d0Var.f7025g.f7045a);
        }
        d0 d0Var2 = this.f32001k;
        final InterfaceC1871v.b bVar2 = d0Var2 == null ? null : d0Var2.f7025g.f7045a;
        this.f31994d.post(new Runnable() { // from class: I3.f0
            @Override // java.lang.Runnable
            public final void run() {
                androidx.media3.exoplayer.g gVar = this.f7061a;
                gVar.getClass();
                gVar.f31993c.k(aVar.g(), bVar2);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [R3.K, java.lang.Object] */
    public final void n(long j10) {
        d0 d0Var = this.f32002m;
        if (d0Var != null) {
            m.y(d0Var.f7030m == null);
            if (d0Var.f7023e) {
                d0Var.f7019a.reevaluateBuffer(j10 - d0Var.f7033p);
            }
        }
    }

    public final void o(ArrayList arrayList) {
        for (int i10 = 0; i10 < this.f32007r.size(); i10++) {
            ((d0) this.f32007r.get(i10)).i();
        }
        this.f32007r = arrayList;
        this.f32003n = null;
        l();
    }

    public final int p(d0 d0Var) {
        d0Var.getClass();
        int i10 = 0;
        if (d0Var.equals(this.f32002m)) {
            return 0;
        }
        this.f32002m = d0Var;
        while (true) {
            d0Var = d0Var.f7030m;
            if (d0Var == null) {
                break;
            }
            if (d0Var == this.f32001k) {
                d0 d0Var2 = this.f32000j;
                this.f32001k = d0Var2;
                this.l = d0Var2;
                i10 = 3;
            }
            if (d0Var == this.l) {
                this.l = this.f32001k;
                i10 |= 2;
            }
            d0Var.i();
            this.f32004o--;
        }
        d0 d0Var3 = this.f32002m;
        d0Var3.getClass();
        if (d0Var3.f7030m != null) {
            d0Var3.b();
            d0Var3.f7030m = null;
            d0Var3.c();
        }
        m();
        return i10;
    }

    public final InterfaceC1871v.b r(M m10, Object obj, long j10) {
        long jS;
        int iB;
        Object obj2 = obj;
        M.b bVar = this.f31991a;
        int i10 = m10.g(obj2, bVar).f86506c;
        Object obj3 = this.f32005p;
        if (obj3 == null || (iB = m10.b(obj3)) == -1 || m10.f(iB, bVar, false).f86506c != i10) {
            d0 d0Var = this.f32000j;
            while (true) {
                if (d0Var == null) {
                    d0 d0Var2 = this.f32000j;
                    while (true) {
                        if (d0Var2 == null) {
                            jS = s(obj2);
                            if (jS != -1) {
                                break;
                            }
                            jS = this.f31996f;
                            this.f31996f = 1 + jS;
                            if (this.f32000j != null) {
                                break;
                            }
                            this.f32005p = obj2;
                            this.f32006q = jS;
                            break;
                        }
                        int iB2 = m10.b(d0Var2.f7020b);
                        if (iB2 != -1 && m10.f(iB2, bVar, false).f86506c == i10) {
                            jS = d0Var2.f7025g.f7045a.f16828d;
                            break;
                        }
                        d0Var2 = d0Var2.f7030m;
                    }
                } else {
                    if (d0Var.f7020b.equals(obj2)) {
                        jS = d0Var.f7025g.f7045a.f16828d;
                        break;
                    }
                    d0Var = d0Var.f7030m;
                }
            }
        } else {
            jS = this.f32006q;
        }
        m10.g(obj2, bVar);
        int i11 = bVar.f86506c;
        M.d dVar = this.f31992b;
        m10.n(i11, dVar);
        boolean z10 = false;
        for (int iB3 = m10.b(obj); iB3 >= dVar.f86545o; iB3--) {
            m10.f(iB3, bVar, true);
            boolean z11 = bVar.f86510g.f86701a > 0;
            z10 |= z11;
            if (bVar.c(bVar.f86507d) != -1) {
                obj2 = bVar.f86505b;
                obj2.getClass();
            }
            if (z10 && (!z11 || bVar.f86507d != 0)) {
                break;
            }
        }
        return q(m10, obj2, j10, jS, this.f31992b, this.f31991a);
    }

    public final long s(Object obj) {
        for (int i10 = 0; i10 < this.f32007r.size(); i10++) {
            d0 d0Var = (d0) this.f32007r.get(i10);
            if (d0Var.f7020b.equals(obj)) {
                return d0Var.f7025g.f7045a.f16828d;
            }
        }
        return -1L;
    }

    public final int t(M m10) {
        M m11;
        d0 d0Var;
        d0 d0Var2 = this.f32000j;
        if (d0Var2 == null) {
            return 0;
        }
        int iB = m10.b(d0Var2.f7020b);
        while (true) {
            m11 = m10;
            iB = m11.d(iB, this.f31991a, this.f31992b, this.f31997g, this.f31998h);
            while (true) {
                d0Var2.getClass();
                d0Var = d0Var2.f7030m;
                if (d0Var == null || d0Var2.f7025g.f7053i) {
                    break;
                }
                d0Var2 = d0Var;
            }
            if (iB == -1 || d0Var == null || m11.b(d0Var.f7020b) != iB) {
                break;
            }
            d0Var2 = d0Var;
            m10 = m11;
        }
        int iP = p(d0Var2);
        d0Var2.f7025g = i(m11, d0Var2.f7025g);
        return iP;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    public final int u(M m10, long j10, long j11, long j12) {
        long j13;
        int i10;
        e0 e0VarB;
        int i11;
        d0 d0Var = this.f32000j;
        d0 d0Var2 = null;
        while (d0Var != null) {
            e0 e0Var = d0Var.f7025g;
            if (d0Var2 != null) {
                e0 e0VarD = d(m10, d0Var2, j10);
                if (e0VarD != null && e0Var.f7045a.equals(e0VarD.f7045a)) {
                    long j14 = e0Var.f7046b;
                    long j15 = e0VarD.f7046b;
                    j13 = C.TIME_UNSET;
                    long j16 = e0Var.f7047c;
                    if (j14 == j15) {
                        i10 = 0;
                    } else if (j16 != C.TIME_UNSET) {
                        i10 = 0;
                        long j17 = e0VarD.f7047c;
                        if (j17 != C.TIME_UNSET) {
                            if (Math.abs((j15 - j17) - (j14 - j16)) >= 5000000) {
                            }
                        }
                    }
                    e0VarB = j14 != j15 ? e0VarD.b(j14, j16) : e0VarD;
                }
                return p(d0Var2);
            }
            e0VarB = i(m10, e0Var);
            j13 = C.TIME_UNSET;
            i10 = 0;
            d0Var.f7025g = e0VarB.a(e0Var.f7048d);
            long j18 = e0Var.f7050f;
            long j19 = e0VarB.f7050f;
            if (j18 != j19) {
                d0Var.k();
                long j20 = j19 == j13 ? Long.MAX_VALUE : d0Var.f7033p + j19;
                int i12 = (d0Var != this.f32001k || d0Var.f7025g.f7052h || (j11 != Long.MIN_VALUE && j11 < j20)) ? i10 : 1;
                int i13 = (d0Var != this.l || (j12 != Long.MIN_VALUE && j12 < j20)) ? i10 : 1;
                int iP = p(d0Var);
                if (iP != 0) {
                    return iP;
                }
                if (j18 == j13 && e0Var.f7049e == Long.MIN_VALUE) {
                    long j21 = e0VarB.f7049e;
                    if (j21 == j13 || j21 == Long.MIN_VALUE) {
                        i11 = i10;
                    } else {
                        i11 = 1;
                    }
                } else {
                    i11 = i10;
                }
                int i14 = (i12 == 0 || (j18 == j13 && i11 == 0)) ? i10 : 1;
                return i13 != 0 ? i14 | 2 : i14;
            }
            d0Var2 = d0Var;
            d0Var = d0Var.f7030m;
        }
        return 0;
    }
}
