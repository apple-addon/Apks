package U;

import Nj.C1699g;
import W.C2659s;
import W.C2665y;
import W.Y;
import java.util.List;
import p252m1.y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements InterfaceC2412l, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<y0> f21560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O0.e.a f21562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O0.e.b f21563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O1.n f21564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f21566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f21568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f21569k;
    public final Object l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final W.A<A> f21570m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f21571n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f21572o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f21573p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f21574q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f21575r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f21576s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f21577t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f21578u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f21579v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f21580x;

    public A() {
        throw null;
    }

    public A(int i10, List list, boolean z10, O0.e.a aVar, O0.e.b bVar, O1.n nVar, int i11, int i12, int i13, long j10, Object obj, Object obj2, W.A a10, long j11) {
        this.f21559a = i10;
        this.f21560b = list;
        this.f21561c = z10;
        this.f21562d = aVar;
        this.f21563e = bVar;
        this.f21564f = nVar;
        this.f21565g = i11;
        this.f21566h = i12;
        this.f21567i = i13;
        this.f21568j = j10;
        this.f21569k = obj;
        this.l = obj2;
        this.f21570m = a10;
        this.f21571n = j11;
        this.f21574q = 1;
        this.f21578u = Integer.MIN_VALUE;
        int size = list.size();
        int i14 = 0;
        int iMax = 0;
        for (int i15 = 0; i15 < size; i15++) {
            y0 y0Var = (y0) list.get(i15);
            boolean z11 = this.f21561c;
            i14 += z11 ? y0Var.f65020b : y0Var.f65019a;
            iMax = Math.max(iMax, !z11 ? y0Var.f65020b : y0Var.f65019a);
        }
        this.f21573p = i14;
        int i16 = i14 + this.f21567i;
        this.f21575r = i16 >= 0 ? i16 : 0;
        this.f21576s = iMax;
        this.f21580x = new int[this.f21560b.size() * 2];
    }

    @Override // U.InterfaceC2412l
    public final int a() {
        return this.f21572o;
    }

    @Override // W.Y
    public final int b() {
        return this.f21560b.size();
    }

    @Override // W.Y
    public final long c() {
        return this.f21571n;
    }

    public final int d(long j10) {
        return (int) (this.f21561c ? j10 & 4294967295L : j10 >> 32);
    }

    @Override // W.Y
    public final int e() {
        return this.f21574q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(y0.a aVar, boolean z10) {
        if (this.f21578u == Integer.MIN_VALUE) {
            R.d.a("position() should be called first");
        }
        List<y0> list = this.f21560b;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            y0 y0Var = list.get(i10);
            int i11 = this.f21579v;
            boolean z11 = this.f21561c;
            int i12 = i11 - (z11 ? y0Var.f65020b : y0Var.f65019a);
            int i13 = this.w;
            long jM = m(i10);
            C2659s c2659sA = this.f21570m.a(i10, this.f21569k);
            Y0.e eVar = null;
            if (c2659sA != null) {
                if (z10) {
                    c2659sA.f24596r = jM;
                } else {
                    if (!O1.j.b(c2659sA.f24596r, C2659s.f24578s)) {
                        jM = c2659sA.f24596r;
                    }
                    long jD = O1.j.d(jM, ((O1.j) c2659sA.f24595q.getValue()).f14400a);
                    if (((d(jM) <= i12 && d(jD) <= i12) || (d(jM) >= i13 && d(jD) >= i13)) && ((Boolean) c2659sA.f24587h.getValue()).booleanValue()) {
                        C1699g.c(c2659sA.f24580a, null, null, new C2665y(c2659sA, null), 3);
                    }
                    jM = jD;
                }
                eVar = c2659sA.f24592n;
            } else {
                list = list;
                size = size;
            }
            long jD2 = O1.j.d(jM, this.f21568j);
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

    @Override // W.Y
    public final boolean g() {
        return this.f21561c;
    }

    @Override // U.InterfaceC2412l, W.Y
    public final int getIndex() {
        return this.f21559a;
    }

    @Override // U.InterfaceC2412l, W.Y
    public final Object getKey() {
        return this.f21569k;
    }

    @Override // U.InterfaceC2412l
    public final int getSize() {
        return this.f21573p;
    }

    public final void h(int i10, int i11, int i12) {
        int i13;
        this.f21572o = i10;
        boolean z10 = this.f21561c;
        this.f21578u = z10 ? i12 : i11;
        List<y0> list = this.f21560b;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            y0 y0Var = list.get(i14);
            int i15 = i14 * 2;
            int[] iArr = this.f21580x;
            if (z10) {
                O0.e.a aVar = this.f21562d;
                if (aVar == null) {
                    R.d.b("null horizontalAlignment when isVertical == true");
                    throw new p020ai.h();
                }
                iArr[i15] = aVar.a(y0Var.f65019a, i11, this.f21564f);
                iArr[i15 + 1] = i10;
                i13 = y0Var.f65020b;
            } else {
                iArr[i15] = i10;
                int i16 = i15 + 1;
                O0.e.b bVar = this.f21563e;
                if (bVar == null) {
                    R.d.b("null verticalAlignment when isVertical == false");
                    throw new p020ai.h();
                }
                iArr[i16] = bVar.a(y0Var.f65020b, i12);
                i13 = y0Var.f65019a;
            }
            i10 += i13;
        }
        this.f21579v = -this.f21565g;
        this.w = this.f21578u + this.f21566h;
    }

    @Override // W.Y
    public final void i(int i10, int i11, int i12, int i13) {
        h(i10, i12, i13);
    }

    @Override // W.Y
    public final int j() {
        return this.f21575r;
    }

    @Override // W.Y
    public final Object k(int i10) {
        return this.f21560b.get(i10).d();
    }

    @Override // W.Y
    public final void l() {
        this.f21577t = true;
    }

    @Override // W.Y
    public final long m(int i10) {
        if (i10 == 0 && this.f21560b.size() == 0) {
            if (!this.f21561c) {
                return (((long) this.f21572o) << 32) | (4294967295L & ((long) 0));
            }
            return (((long) this.f21572o) & 4294967295L) | (((long) 0) << 32);
        }
        int i11 = i10 * 2;
        int[] iArr = this.f21580x;
        int i12 = iArr[i11];
        return (((long) iArr[i11 + 1]) & 4294967295L) | (((long) i12) << 32);
    }

    @Override // W.Y
    public final int n() {
        return 0;
    }
}
