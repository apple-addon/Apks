package p174I3;

import android.os.SystemClock;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import p047C3.C0519d0;
import p360R3.C4975T;
import p360R3.InterfaceC4999v;
import p422U3.C6606w;
import p434Uf.C6809l0;
import p987z3.AbstractC25712M;
import p987z3.C25704E;
import p987z3.C25747z;

/* JADX INFO: renamed from: I3.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2243s0 {

    /* JADX INFO: renamed from: u */
    public static final InterfaceC4999v.b f7211u = new InterfaceC4999v.b(new Object());

    /* JADX INFO: renamed from: a */
    public final AbstractC25712M f7212a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4999v.b f7213b;

    /* JADX INFO: renamed from: c */
    public final long f7214c;

    /* JADX INFO: renamed from: d */
    public final long f7215d;

    /* JADX INFO: renamed from: e */
    public final int f7216e;

    /* JADX INFO: renamed from: f */
    public final C2226k f7217f;

    /* JADX INFO: renamed from: g */
    public final boolean f7218g;

    /* JADX INFO: renamed from: h */
    public final C4975T f7219h;

    /* JADX INFO: renamed from: i */
    public final C6606w f7220i;

    /* JADX INFO: renamed from: j */
    public final List<C25747z> f7221j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC4999v.b f7222k;

    /* JADX INFO: renamed from: l */
    public final boolean f7223l;

    /* JADX INFO: renamed from: m */
    public final int f7224m;

    /* JADX INFO: renamed from: n */
    public final int f7225n;

    /* JADX INFO: renamed from: o */
    public final C25704E f7226o;

    /* JADX INFO: renamed from: p */
    public final boolean f7227p;

    /* JADX INFO: renamed from: q */
    public volatile long f7228q;

    /* JADX INFO: renamed from: r */
    public volatile long f7229r;

    /* JADX INFO: renamed from: s */
    public volatile long f7230s;

    /* JADX INFO: renamed from: t */
    public volatile long f7231t;

    public C2243s0(AbstractC25712M abstractC25712M, InterfaceC4999v.b bVar, long j10, long j11, int i10, C2226k c2226k, boolean z10, C4975T c4975t, C6606w c6606w, List<C25747z> list, InterfaceC4999v.b bVar2, boolean z11, int i11, int i12, C25704E c25704e, long j12, long j13, long j14, long j15, boolean z12) {
        this.f7212a = abstractC25712M;
        this.f7213b = bVar;
        this.f7214c = j10;
        this.f7215d = j11;
        this.f7216e = i10;
        this.f7217f = c2226k;
        this.f7218g = z10;
        this.f7219h = c4975t;
        this.f7220i = c6606w;
        this.f7221j = list;
        this.f7222k = bVar2;
        this.f7223l = z11;
        this.f7224m = i11;
        this.f7225n = i12;
        this.f7226o = c25704e;
        this.f7228q = j12;
        this.f7229r = j13;
        this.f7230s = j14;
        this.f7231t = j15;
        this.f7227p = z12;
    }

    /* JADX INFO: renamed from: k */
    public static C2243s0 m3602k(C6606w c6606w) {
        AbstractC25712M.a aVar = AbstractC25712M.f88414a;
        InterfaceC4999v.b bVar = f7211u;
        return new C2243s0(aVar, bVar, C16311C.TIME_UNSET, 0L, 1, null, false, C4975T.f16904d, c6606w, C6809l0.f23112e, bVar, false, 1, 0, C25704E.f88369d, 0L, 0L, 0L, 0L, false);
    }

    /* JADX INFO: renamed from: a */
    public final C2243s0 m3603a() {
        return new C2243s0(this.f7212a, this.f7213b, this.f7214c, this.f7215d, this.f7216e, this.f7217f, this.f7218g, this.f7219h, this.f7220i, this.f7221j, this.f7222k, this.f7223l, this.f7224m, this.f7225n, this.f7226o, this.f7228q, this.f7229r, m3613l(), SystemClock.elapsedRealtime(), this.f7227p);
    }

    /* JADX INFO: renamed from: b */
    public final C2243s0 m3604b(boolean z10) {
        return new C2243s0(this.f7212a, this.f7213b, this.f7214c, this.f7215d, this.f7216e, this.f7217f, z10, this.f7219h, this.f7220i, this.f7221j, this.f7222k, this.f7223l, this.f7224m, this.f7225n, this.f7226o, this.f7228q, this.f7229r, this.f7230s, this.f7231t, this.f7227p);
    }

    /* JADX INFO: renamed from: c */
    public final C2243s0 m3605c(InterfaceC4999v.b bVar) {
        return new C2243s0(this.f7212a, this.f7213b, this.f7214c, this.f7215d, this.f7216e, this.f7217f, this.f7218g, this.f7219h, this.f7220i, this.f7221j, bVar, this.f7223l, this.f7224m, this.f7225n, this.f7226o, this.f7228q, this.f7229r, this.f7230s, this.f7231t, this.f7227p);
    }

    /* JADX INFO: renamed from: d */
    public final C2243s0 m3606d(InterfaceC4999v.b bVar, long j10, long j11, long j12, long j13, C4975T c4975t, C6606w c6606w, List<C25747z> list) {
        return new C2243s0(this.f7212a, bVar, j11, j12, this.f7216e, this.f7217f, this.f7218g, c4975t, c6606w, list, this.f7222k, this.f7223l, this.f7224m, this.f7225n, this.f7226o, this.f7228q, j13, j10, SystemClock.elapsedRealtime(), this.f7227p);
    }

    /* JADX INFO: renamed from: e */
    public final C2243s0 m3607e(int i10, int i11, boolean z10) {
        return new C2243s0(this.f7212a, this.f7213b, this.f7214c, this.f7215d, this.f7216e, this.f7217f, this.f7218g, this.f7219h, this.f7220i, this.f7221j, this.f7222k, z10, i10, i11, this.f7226o, this.f7228q, this.f7229r, this.f7230s, this.f7231t, this.f7227p);
    }

    /* JADX INFO: renamed from: f */
    public final C2243s0 m3608f(C2226k c2226k) {
        return new C2243s0(this.f7212a, this.f7213b, this.f7214c, this.f7215d, this.f7216e, c2226k, this.f7218g, this.f7219h, this.f7220i, this.f7221j, this.f7222k, this.f7223l, this.f7224m, this.f7225n, this.f7226o, this.f7228q, this.f7229r, this.f7230s, this.f7231t, this.f7227p);
    }

    /* JADX INFO: renamed from: g */
    public final C2243s0 m3609g(C25704E c25704e) {
        return new C2243s0(this.f7212a, this.f7213b, this.f7214c, this.f7215d, this.f7216e, this.f7217f, this.f7218g, this.f7219h, this.f7220i, this.f7221j, this.f7222k, this.f7223l, this.f7224m, this.f7225n, c25704e, this.f7228q, this.f7229r, this.f7230s, this.f7231t, this.f7227p);
    }

    /* JADX INFO: renamed from: h */
    public final C2243s0 m3610h(int i10) {
        return new C2243s0(this.f7212a, this.f7213b, this.f7214c, this.f7215d, i10, this.f7217f, this.f7218g, this.f7219h, this.f7220i, this.f7221j, this.f7222k, this.f7223l, this.f7224m, this.f7225n, this.f7226o, this.f7228q, this.f7229r, this.f7230s, this.f7231t, this.f7227p);
    }

    /* JADX INFO: renamed from: i */
    public final C2243s0 m3611i(boolean z10) {
        return new C2243s0(this.f7212a, this.f7213b, this.f7214c, this.f7215d, this.f7216e, this.f7217f, this.f7218g, this.f7219h, this.f7220i, this.f7221j, this.f7222k, this.f7223l, this.f7224m, this.f7225n, this.f7226o, this.f7228q, this.f7229r, this.f7230s, this.f7231t, z10);
    }

    /* JADX INFO: renamed from: j */
    public final C2243s0 m3612j(AbstractC25712M abstractC25712M) {
        return new C2243s0(abstractC25712M, this.f7213b, this.f7214c, this.f7215d, this.f7216e, this.f7217f, this.f7218g, this.f7219h, this.f7220i, this.f7221j, this.f7222k, this.f7223l, this.f7224m, this.f7225n, this.f7226o, this.f7228q, this.f7229r, this.f7230s, this.f7231t, this.f7227p);
    }

    /* JADX INFO: renamed from: l */
    public final long m3613l() {
        long j10;
        long j11;
        if (!m3614m()) {
            return this.f7230s;
        }
        do {
            j10 = this.f7231t;
            j11 = this.f7230s;
        } while (j10 != this.f7231t);
        return C0519d0.m969N(C0519d0.m991e0(j11) + ((long) ((SystemClock.elapsedRealtime() - j10) * this.f7226o.f88372a)));
    }

    /* JADX INFO: renamed from: m */
    public final boolean m3614m() {
        return this.f7216e == 3 && this.f7223l && this.f7225n == 0;
    }
}
