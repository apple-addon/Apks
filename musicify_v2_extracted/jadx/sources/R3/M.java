package R3;

import Uf.l0;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import p509z3.C7038a;
import p509z3.C7051n;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends p509z3.M {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Object f16643s = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f16645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f16646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f16647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f16648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f16649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f16650k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f16651m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f16652n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Bd.c f16653o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C7059w f16654p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C7059w.f f16655q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Uf.E<C7051n> f16656r;

    static {
        C7059w.c.a aVar = new C7059w.c.a();
        C7059w.e.a aVar2 = new C7059w.e.a();
        List list = Collections.EMPTY_LIST;
        l0 l0Var = l0.f22820e;
        C7059w.f.a aVar3 = new C7059w.f.a();
        C7059w.h hVar = C7059w.h.f87090d;
        Uri uri = Uri.EMPTY;
        F3.m.y(aVar2.f87052b == null || aVar2.f87051a != null);
        if (uri != null) {
            new C7059w.g(uri, null, aVar2.f87051a != null ? new C7059w.e(aVar2) : null, null, list, null, l0Var, com.google.android.exoplayer2.C.TIME_UNSET);
        }
        new C7059w.d(aVar);
        new C7059w.f(aVar3);
        p509z3.y yVar = p509z3.y.f87122L;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public M(long j10, boolean z10, boolean z11, C7059w c7059w) {
        C7059w.f fVar = z11 ? c7059w.f86991c : null;
        Uf.E.b bVar = Uf.E.f22670b;
        this(com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, j10, j10, 0L, 0L, z10, false, false, null, c7059w, fVar, l0.f22820e);
    }

    @Override // p509z3.M
    public final int b(Object obj) {
        return f16643s.equals(obj) ? 0 : -1;
    }

    @Override // p509z3.M
    public final z3.M.b f(int i10, z3.M.b bVar, boolean z10) {
        F3.m.s(i10, 1);
        Object obj = z10 ? f16643s : null;
        long j10 = -this.f16649j;
        bVar.getClass();
        bVar.i(null, obj, 0, this.f16647h, j10, C7038a.f86695f, false);
        return bVar;
    }

    @Override // p509z3.M
    public final int h() {
        return 1;
    }

    @Override // p509z3.M
    public final Object l(int i10) {
        F3.m.s(i10, 1);
        return f16643s;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r1
      0x002d: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v5 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p509z3.M
    public final z3.M.d m(int i10, z3.M.d dVar, long j10) {
        long j11;
        F3.m.s(i10, 1);
        long j12 = this.f16650k;
        boolean z10 = this.f16651m;
        if (!z10 || this.f16652n || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.f16648i;
            if (j13 != com.google.android.exoplayer2.C.TIME_UNSET) {
                j12 += j10;
                if (j12 <= j13) {
                    j11 = j12;
                }
            }
            j11 = -9223372036854775807L;
        }
        dVar.c(z3.M.d.f86524r, this.f16654p, this.f16653o, this.f16644e, this.f16645f, this.f16646g, this.l, z10, this.f16655q, j11, this.f16648i, 0, 0, this.f16649j, this.f16656r);
        return dVar;
    }

    @Override // p509z3.M
    public final int o() {
        return 1;
    }

    public M(long j10, long j11, long j12, long j13, long j14, long j15, boolean z10, boolean z11, boolean z12, Bd.c cVar, C7059w c7059w, C7059w.f fVar, Uf.E e10) {
        this.f16644e = j10;
        this.f16645f = j11;
        this.f16646g = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f16647h = j12;
        this.f16648i = j13;
        this.f16649j = j14;
        this.f16650k = j15;
        this.l = z10;
        this.f16651m = z11;
        this.f16652n = z12;
        this.f16653o = cVar;
        c7059w.getClass();
        this.f16654p = c7059w;
        this.f16655q = fVar;
        this.f16656r = e10;
    }
}
