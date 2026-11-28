package I3;

import R3.InterfaceC1871v;
import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final InterfaceC1871v.b f7139u = new InterfaceC1871v.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p509z3.M f7140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1871v.b f7141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1290k f7145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final R3.T f7147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U3.w f7148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<p509z3.z> f7149j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC1871v.b f7150k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f7151m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f7152n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p509z3.E f7153o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f7154p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f7155q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f7156r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f7157s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f7158t;

    public s0(p509z3.M m10, InterfaceC1871v.b bVar, long j10, long j11, int i10, C1290k c1290k, boolean z10, R3.T t9, U3.w wVar, List<p509z3.z> list, InterfaceC1871v.b bVar2, boolean z11, int i11, int i12, p509z3.E e10, long j12, long j13, long j14, long j15, boolean z12) {
        this.f7140a = m10;
        this.f7141b = bVar;
        this.f7142c = j10;
        this.f7143d = j11;
        this.f7144e = i10;
        this.f7145f = c1290k;
        this.f7146g = z10;
        this.f7147h = t9;
        this.f7148i = wVar;
        this.f7149j = list;
        this.f7150k = bVar2;
        this.l = z11;
        this.f7151m = i11;
        this.f7152n = i12;
        this.f7153o = e10;
        this.f7155q = j12;
        this.f7156r = j13;
        this.f7157s = j14;
        this.f7158t = j15;
        this.f7154p = z12;
    }

    public static s0 k(U3.w wVar) {
        z3.M.a aVar = p509z3.M.f86495a;
        InterfaceC1871v.b bVar = f7139u;
        return new s0(aVar, bVar, com.google.android.exoplayer2.C.TIME_UNSET, 0L, 1, null, false, R3.T.f16694d, wVar, Uf.l0.f22820e, bVar, false, 1, 0, p509z3.E.f86451d, 0L, 0L, 0L, 0L, false);
    }

    public final s0 a() {
        return new s0(this.f7140a, this.f7141b, this.f7142c, this.f7143d, this.f7144e, this.f7145f, this.f7146g, this.f7147h, this.f7148i, this.f7149j, this.f7150k, this.l, this.f7151m, this.f7152n, this.f7153o, this.f7155q, this.f7156r, l(), SystemClock.elapsedRealtime(), this.f7154p);
    }

    public final s0 b(boolean z10) {
        return new s0(this.f7140a, this.f7141b, this.f7142c, this.f7143d, this.f7144e, this.f7145f, z10, this.f7147h, this.f7148i, this.f7149j, this.f7150k, this.l, this.f7151m, this.f7152n, this.f7153o, this.f7155q, this.f7156r, this.f7157s, this.f7158t, this.f7154p);
    }

    public final s0 c(InterfaceC1871v.b bVar) {
        return new s0(this.f7140a, this.f7141b, this.f7142c, this.f7143d, this.f7144e, this.f7145f, this.f7146g, this.f7147h, this.f7148i, this.f7149j, bVar, this.l, this.f7151m, this.f7152n, this.f7153o, this.f7155q, this.f7156r, this.f7157s, this.f7158t, this.f7154p);
    }

    public final s0 d(InterfaceC1871v.b bVar, long j10, long j11, long j12, long j13, R3.T t9, U3.w wVar, List<p509z3.z> list) {
        return new s0(this.f7140a, bVar, j11, j12, this.f7144e, this.f7145f, this.f7146g, t9, wVar, list, this.f7150k, this.l, this.f7151m, this.f7152n, this.f7153o, this.f7155q, j13, j10, SystemClock.elapsedRealtime(), this.f7154p);
    }

    public final s0 e(int i10, int i11, boolean z10) {
        return new s0(this.f7140a, this.f7141b, this.f7142c, this.f7143d, this.f7144e, this.f7145f, this.f7146g, this.f7147h, this.f7148i, this.f7149j, this.f7150k, z10, i10, i11, this.f7153o, this.f7155q, this.f7156r, this.f7157s, this.f7158t, this.f7154p);
    }

    public final s0 f(C1290k c1290k) {
        return new s0(this.f7140a, this.f7141b, this.f7142c, this.f7143d, this.f7144e, c1290k, this.f7146g, this.f7147h, this.f7148i, this.f7149j, this.f7150k, this.l, this.f7151m, this.f7152n, this.f7153o, this.f7155q, this.f7156r, this.f7157s, this.f7158t, this.f7154p);
    }

    public final s0 g(p509z3.E e10) {
        return new s0(this.f7140a, this.f7141b, this.f7142c, this.f7143d, this.f7144e, this.f7145f, this.f7146g, this.f7147h, this.f7148i, this.f7149j, this.f7150k, this.l, this.f7151m, this.f7152n, e10, this.f7155q, this.f7156r, this.f7157s, this.f7158t, this.f7154p);
    }

    public final s0 h(int i10) {
        return new s0(this.f7140a, this.f7141b, this.f7142c, this.f7143d, i10, this.f7145f, this.f7146g, this.f7147h, this.f7148i, this.f7149j, this.f7150k, this.l, this.f7151m, this.f7152n, this.f7153o, this.f7155q, this.f7156r, this.f7157s, this.f7158t, this.f7154p);
    }

    public final s0 i(boolean z10) {
        return new s0(this.f7140a, this.f7141b, this.f7142c, this.f7143d, this.f7144e, this.f7145f, this.f7146g, this.f7147h, this.f7148i, this.f7149j, this.f7150k, this.l, this.f7151m, this.f7152n, this.f7153o, this.f7155q, this.f7156r, this.f7157s, this.f7158t, z10);
    }

    public final s0 j(p509z3.M m10) {
        return new s0(m10, this.f7141b, this.f7142c, this.f7143d, this.f7144e, this.f7145f, this.f7146g, this.f7147h, this.f7148i, this.f7149j, this.f7150k, this.l, this.f7151m, this.f7152n, this.f7153o, this.f7155q, this.f7156r, this.f7157s, this.f7158t, this.f7154p);
    }

    public final long l() {
        long j10;
        long j11;
        if (!m()) {
            return this.f7157s;
        }
        do {
            j10 = this.f7158t;
            j11 = this.f7157s;
        } while (j10 != this.f7158t);
        return C3.d0.N(C3.d0.e0(j11) + ((long) ((SystemClock.elapsedRealtime() - j10) * this.f7153o.f86454a)));
    }

    public final boolean m() {
        return this.f7144e == 3 && this.l && this.f7152n == 0;
    }
}
