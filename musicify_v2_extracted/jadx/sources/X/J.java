package X;

import O.D0;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p252m1.AbstractC5433a;
import p252m1.H0;
import p252m1.InterfaceC5436b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements B, InterfaceC5436b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D0 f25183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f25186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2685l f25187i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2685l f25188j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f25189k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f25190m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final P.o.a f25191n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final InterfaceC5436b0 f25192o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f25193p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List<C2685l> f25194q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List<C2685l> f25195r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Nj.G f25196s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final O1.c f25197t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f25198u;

    public J() {
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ J(int i10, int i11, int i12, D0 d10, int i13, int i14, int i15, P.o.a aVar, InterfaceC5436b0 interfaceC5436b0, Nj.G g10, O1.c cVar, long j10) {
        p042bi.x xVar = p042bi.x.f36258a;
        this(xVar, i10, i11, i12, d10, i13, i14, i15, null, null, 0.0f, 0, false, aVar, interfaceC5436b0, false, xVar, xVar, g10, cVar, j10);
    }

    @Override // X.B
    public final D0 a() {
        return this.f25183e;
    }

    @Override // X.B
    public final boolean b() {
        return false;
    }

    @Override // X.B
    public final long c() {
        InterfaceC5436b0 interfaceC5436b0 = this.f25192o;
        return (((long) interfaceC5436b0.g()) << 32) | (((long) interfaceC5436b0.e()) & 4294967295L);
    }

    @Override // X.B
    public final int d() {
        return -this.f25184f;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int e() {
        return this.f25192o.e();
    }

    @Override // X.B
    public final int f() {
        return this.f25182d;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int g() {
        return this.f25192o.g();
    }

    @Override // X.B
    public final int h() {
        return this.f25180b;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<X.l>] */
    @Override // X.B
    public final List<C2685l> i() {
        return this.f25179a;
    }

    @Override // p252m1.InterfaceC5436b0
    public final Map<AbstractC5433a, Integer> j() {
        return this.f25192o.j();
    }

    @Override // X.B
    public final int k() {
        return this.f25181c;
    }

    @Override // X.B
    public final P.o l() {
        return this.f25191n;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    public final J m(int i10) {
        int i11;
        int i12 = this.f25180b + this.f25181c;
        if (this.f25193p) {
            return null;
        }
        ?? r10 = this.f25179a;
        if (r10.isEmpty() || this.f25187i == null || (i11 = this.l - i10) < 0 || i11 >= i12) {
            return null;
        }
        float f10 = this.f25189k - (i12 != 0 ? i10 / i12 : 0.0f);
        if (this.f25188j == null || f10 >= 0.5f || f10 <= -0.5f) {
            return null;
        }
        C2685l c2685l = (C2685l) p042bi.v.b0(r10);
        C2685l c2685l2 = (C2685l) p042bi.v.l0(r10);
        int i13 = this.f25185g;
        int i14 = this.f25184f;
        if (i10 < 0) {
            if (Math.min((c2685l.f25325k + i12) - i14, (c2685l2.f25325k + i12) - i13) <= (-i10)) {
                return null;
            }
        } else if (Math.min(i14 - c2685l.f25325k, i13 - c2685l2.f25325k) <= i10) {
            return null;
        }
        int size = ((Collection) r10).size();
        for (int i15 = 0; i15 < size; i15++) {
            ((C2685l) r10.get(i15)).b(i10);
        }
        List<C2685l> list = this.f25194q;
        int size2 = list.size();
        for (int i16 = 0; i16 < size2; i16++) {
            list.get(i16).b(i10);
        }
        List<C2685l> list2 = this.f25195r;
        int size3 = list2.size();
        for (int i17 = 0; i17 < size3; i17++) {
            list2.get(i17).b(i10);
        }
        return new J(r10, this.f25180b, this.f25181c, this.f25182d, this.f25183e, this.f25184f, this.f25185g, this.f25186h, this.f25187i, this.f25188j, f10, i11, this.f25190m || i10 > 0, this.f25191n, this.f25192o, this.f25193p, this.f25194q, this.f25195r, this.f25196s, this.f25197t, this.f25198u);
    }

    @Override // p252m1.InterfaceC5436b0
    public final void n() {
        this.f25192o.n();
    }

    @Override // p252m1.InterfaceC5436b0
    public final p308oi.l<H0, Unit> o() {
        return this.f25192o.o();
    }

    public J(List list, int i10, int i11, int i12, D0 d10, int i13, int i14, int i15, C2685l c2685l, C2685l c2685l2, float f10, int i16, boolean z10, P.o.a aVar, InterfaceC5436b0 interfaceC5436b0, boolean z11, List list2, List list3, Nj.G g10, O1.c cVar, long j10) {
        this.f25179a = list;
        this.f25180b = i10;
        this.f25181c = i11;
        this.f25182d = i12;
        this.f25183e = d10;
        this.f25184f = i13;
        this.f25185g = i14;
        this.f25186h = i15;
        this.f25187i = c2685l;
        this.f25188j = c2685l2;
        this.f25189k = f10;
        this.l = i16;
        this.f25190m = z10;
        this.f25191n = aVar;
        this.f25192o = interfaceC5436b0;
        this.f25193p = z11;
        this.f25194q = list2;
        this.f25195r = list3;
        this.f25196s = g10;
        this.f25197t = cVar;
        this.f25198u = j10;
    }
}
