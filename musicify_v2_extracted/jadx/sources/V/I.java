package V;

import Nj.C1699g;
import W.C2659s;
import W.C2665y;
import java.util.List;
import p252m1.y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements InterfaceC2523n, W.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O1.n f23012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f23014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<y0> f23015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f23016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f23017j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final W.A<I> f23018k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f23019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f23020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f23021o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f23022p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f23023q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f23024r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f23025s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f23026t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f23027u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f23028v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f23029x;

    public I() {
        throw null;
    }

    public I(int i10, Object obj, int i11, int i12, O1.n nVar, int i13, int i14, List list, long j10, Object obj2, W.A a10, long j11, int i15, int i16) {
        this.f23008a = i10;
        this.f23009b = obj;
        this.f23010c = true;
        this.f23011d = i11;
        this.f23012e = nVar;
        this.f23013f = i13;
        this.f23014g = i14;
        this.f23015h = list;
        this.f23016i = j10;
        this.f23017j = obj2;
        this.f23018k = a10;
        this.l = j11;
        this.f23019m = i15;
        this.f23020n = i16;
        this.f23023q = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i17 = 0; i17 < size; i17++) {
            y0 y0Var = (y0) list.get(i17);
            iMax = Math.max(iMax, this.f23010c ? y0Var.f65020b : y0Var.f65019a);
        }
        this.f23021o = iMax;
        int i18 = i12 + iMax;
        this.f23022p = i18 >= 0 ? i18 : 0;
        this.f23026t = this.f23010c ? (((long) iMax) & 4294967295L) | (((long) this.f23011d) << 32) : (((long) this.f23011d) & 4294967295L) | (((long) iMax) << 32);
        this.f23027u = 0L;
        this.f23028v = -1;
        this.w = -1;
    }

    @Override // V.InterfaceC2523n
    public final long a() {
        return this.f23026t;
    }

    @Override // W.Y
    public final int b() {
        return this.f23015h.size();
    }

    @Override // W.Y
    public final long c() {
        return this.l;
    }

    @Override // V.InterfaceC2523n
    public final long d() {
        return this.f23027u;
    }

    @Override // W.Y
    public final int e() {
        return this.f23020n;
    }

    @Override // V.InterfaceC2523n
    public final int f() {
        return this.f23028v;
    }

    @Override // W.Y
    public final boolean g() {
        return this.f23010c;
    }

    @Override // V.InterfaceC2523n, W.Y
    public final int getIndex() {
        return this.f23008a;
    }

    @Override // V.InterfaceC2523n, W.Y
    public final Object getKey() {
        return this.f23009b;
    }

    @Override // V.InterfaceC2523n
    public final int h() {
        return this.w;
    }

    @Override // W.Y
    public final void i(int i10, int i11, int i12, int i13) {
        q(i10, i11, i12, i13, -1, -1);
    }

    @Override // W.Y
    public final int j() {
        return this.f23022p;
    }

    @Override // W.Y
    public final Object k(int i10) {
        return this.f23015h.get(i10).d();
    }

    @Override // W.Y
    public final void l() {
        this.f23029x = true;
    }

    @Override // W.Y
    public final long m(int i10) {
        return this.f23027u;
    }

    @Override // W.Y
    public final int n() {
        return this.f23019m;
    }

    public final int o(long j10) {
        return (int) (this.f23010c ? j10 & 4294967295L : j10 >> 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(y0.a aVar, boolean z10) {
        if (this.f23023q == Integer.MIN_VALUE) {
            R.d.a("position() should be called first");
        }
        List<y0> list = this.f23015h;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            y0 y0Var = list.get(i10);
            int i11 = this.f23024r;
            boolean z11 = this.f23010c;
            int i12 = i11 - (z11 ? y0Var.f65020b : y0Var.f65019a);
            int i13 = this.f23025s;
            long j10 = this.f23027u;
            C2659s c2659sA = this.f23018k.a(i10, this.f23009b);
            Y0.e eVar = null;
            if (c2659sA != null) {
                if (z10) {
                    c2659sA.f24596r = j10;
                } else {
                    long jD = O1.j.d(!O1.j.b(c2659sA.f24596r, C2659s.f24578s) ? c2659sA.f24596r : j10, ((O1.j) c2659sA.f24595q.getValue()).f14400a);
                    if (((o(j10) <= i12 && o(jD) <= i12) || (o(j10) >= i13 && o(jD) >= i13)) && ((Boolean) c2659sA.f24587h.getValue()).booleanValue()) {
                        C1699g.c(c2659sA.f24580a, null, null, new C2665y(c2659sA, null), 3);
                    }
                    j10 = jD;
                }
                eVar = c2659sA.f24592n;
            } else {
                list = list;
                size = size;
            }
            long jD2 = O1.j.d(j10, this.f23016i);
            if (!z10 && c2659sA != null) {
                c2659sA.f24591m = jD2;
            }
            if (z11) {
                if (eVar != null) {
                    aVar.getClass();
                    y0.a.b(aVar, y0Var);
                    y0Var.W(O1.j.d(jD2, y0Var.f65023e), 0.0f, eVar);
                } else {
                    y0.a.q(aVar, y0Var, jD2);
                }
            } else if (eVar != null) {
                y0.a.n(aVar, y0Var, jD2, eVar);
            } else {
                y0.a.m(aVar, y0Var, jD2);
            }
            i10++;
            list = list;
            size = size;
        }
    }

    public final void q(int i10, int i11, int i12, int i13, int i14, int i15) {
        long j10;
        long j11;
        boolean z10 = this.f23010c;
        int i16 = z10 ? i13 : i12;
        this.f23023q = i16;
        if (!z10) {
            i12 = i13;
        }
        if (z10 && this.f23012e == O1.n.Rtl) {
            i11 = (i12 - i11) - this.f23011d;
        }
        if (z10) {
            j10 = ((long) i11) << 32;
            j11 = i10;
        } else {
            j10 = ((long) i10) << 32;
            j11 = i11;
        }
        this.f23027u = (j11 & 4294967295L) | j10;
        this.f23028v = i14;
        this.w = i15;
        this.f23024r = -this.f23013f;
        this.f23025s = i16 + this.f23014g;
    }
}
