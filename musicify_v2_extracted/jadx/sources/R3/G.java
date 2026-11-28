package R3;

import C3.d0;
import J3.R0;
import Z3.C2803k;
import android.os.Looper;
import java.util.Objects;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends AbstractC1851a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F3.f.a f16574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A6.k f16575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.k f16576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final V3.i f16577k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p509z3.r f16578m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16579n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f16580o = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f16581p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f16582q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f16583r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public F3.C f16584s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C7059w f16585t;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC1865o {
        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.b f(int i10, z3.M.b bVar, boolean z10) {
            super.f(i10, bVar, z10);
            bVar.f86509f = true;
            return bVar;
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.d m(int i10, z3.M.d dVar, long j10) {
            super.m(i10, dVar, j10);
            dVar.l = true;
            return dVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC1871v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F3.f.a f16586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final A6.k f16587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.exoplayer.drm.d f16588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V3.h f16589d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f16590e;

        public b(F3.f.a aVar, C2803k c2803k) {
            A6.k kVar = new A6.k(c2803k);
            androidx.media3.exoplayer.drm.d dVar = new androidx.media3.exoplayer.drm.d();
            V3.h hVar = new V3.h(-1);
            this.f16586a = aVar;
            this.f16587b = kVar;
            this.f16588c = dVar;
            this.f16589d = hVar;
            this.f16590e = 1048576;
        }

        @Override // R3.InterfaceC1871v.a
        public final InterfaceC1871v b(C7059w c7059w) {
            c7059w.f86990b.getClass();
            androidx.media3.exoplayer.drm.k kVar = this.f16588c.get(c7059w);
            V3.h hVar = this.f16589d;
            return new G(c7059w, this.f16586a, this.f16587b, kVar, hVar, this.f16590e, null);
        }
    }

    public G(C7059w c7059w, F3.f.a aVar, A6.k kVar, androidx.media3.exoplayer.drm.k kVar2, V3.i iVar, int i10, p509z3.r rVar) {
        this.f16585t = c7059w;
        this.f16574h = aVar;
        this.f16575i = kVar;
        this.f16576j = kVar2;
        this.f16577k = iVar;
        this.l = i10;
        this.f16578m = rVar;
    }

    @Override // R3.InterfaceC1871v
    public final synchronized C7059w b() {
        return this.f16585t;
    }

    @Override // R3.InterfaceC1871v
    public final boolean g(C7059w c7059w) {
        C7059w.g gVar = b().f86990b;
        gVar.getClass();
        C7059w.g gVar2 = c7059w.f86990b;
        return gVar2 != null && gVar2.f87082a.equals(gVar.f87082a) && gVar2.f87089h == gVar.f87089h && Objects.equals(gVar2.f87087f, gVar.f87087f);
    }

    @Override // R3.InterfaceC1871v
    public final InterfaceC1870u h(InterfaceC1871v.b bVar, V3.b bVar2, long j10) {
        F3.f fVarCreateDataSource = this.f16574h.createDataSource();
        F3.C c10 = this.f16584s;
        if (c10 != null) {
            fVarCreateDataSource.a(c10);
        }
        C7059w.g gVar = b().f86990b;
        gVar.getClass();
        this.f16707g.getClass();
        C1853c c1853c = new C1853c((Z3.r) this.f16575i.f344a);
        androidx.media3.exoplayer.drm.j.a aVar = new androidx.media3.exoplayer.drm.j.a(this.f16704d.f31943c, 0, bVar);
        z.a aVar2 = new z.a(this.f16703c.f16844c, 0, bVar);
        long jN = d0.N(gVar.f87089h);
        return new F(gVar.f87082a, fVarCreateDataSource, c1853c, this.f16576j, aVar, this.f16577k, aVar2, this, bVar2, gVar.f87087f, this.l, this.f16578m, jN, null);
    }

    @Override // R3.InterfaceC1871v
    public final synchronized void i(C7059w c7059w) {
        this.f16585t = c7059w;
    }

    @Override // R3.InterfaceC1871v
    public final void j(InterfaceC1870u interfaceC1870u) {
        F f10 = (F) interfaceC1870u;
        if (f10.f16520a0) {
            for (I i10 : f10.f16516X) {
                i10.j();
                androidx.media3.exoplayer.drm.f fVar = i10.f16618h;
                if (fVar != null) {
                    fVar.d(i10.f16615e);
                    i10.f16618h = null;
                    i10.f16617g = null;
                }
            }
        }
        f10.f16550y.c(f10);
        f10.f16512T.removeCallbacksAndMessages(null);
        f10.f16513U = null;
        f10.f16548t0 = true;
    }

    @Override // R3.AbstractC1851a
    public final void r(F3.C c10) {
        this.f16584s = c10;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        R0 r10 = this.f16707g;
        r10.getClass();
        androidx.media3.exoplayer.drm.k kVar = this.f16576j;
        kVar.d(looperMyLooper, r10);
        kVar.prepare();
        u();
    }

    @Override // R3.AbstractC1851a
    public final void t() {
        this.f16576j.release();
    }

    public final void u() {
        p509z3.M m10 = new M(this.f16580o, this.f16581p, this.f16582q, b());
        if (this.f16579n) {
            m10 = new a(m10);
        }
        s(m10);
    }

    public final void v(long j10, Z3.F f10, boolean z10) {
        if (this.f16583r && f10.a()) {
            return;
        }
        this.f16583r = !f10.a();
        if (j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
            j10 = this.f16580o;
        }
        boolean zIsSeekable = f10.isSeekable();
        if (!this.f16579n && this.f16580o == j10 && this.f16581p == zIsSeekable && this.f16582q == z10) {
            return;
        }
        this.f16580o = j10;
        this.f16581p = zIsSeekable;
        this.f16582q = z10;
        this.f16579n = false;
        u();
    }

    @Override // R3.InterfaceC1871v
    public final void maybeThrowSourceInfoRefreshError() {
    }
}
