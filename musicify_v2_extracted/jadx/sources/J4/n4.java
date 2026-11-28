package J4;

import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.List;
import p509z3.C7038a;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7055s;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n4 extends C7055s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p509z3.M {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Object f8834j = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C7059w f8835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f8836f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f8837g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final C7059w.f f8838h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f8839i;

        public a(n4 n4Var) {
            this.f8835e = n4Var.c();
            this.f8836f = n4Var.k();
            this.f8837g = n4Var.i();
            this.f8838h = n4Var.l0() ? C7059w.f.f87059f : null;
            this.f8839i = C3.d0.N(n4Var.getContentDuration());
        }

        @Override // p509z3.M
        public final int b(Object obj) {
            return f8834j.equals(obj) ? 0 : -1;
        }

        @Override // p509z3.M
        public final z3.M.b f(int i10, z3.M.b bVar, boolean z10) {
            Object obj = f8834j;
            bVar.getClass();
            bVar.i(obj, obj, 0, this.f8839i, 0L, C7038a.f86695f, false);
            bVar.f86509f = false;
            return bVar;
        }

        @Override // p509z3.M
        public final int h() {
            return 1;
        }

        @Override // p509z3.M
        public final Object l(int i10) {
            return f8834j;
        }

        @Override // p509z3.M
        public final z3.M.d m(int i10, z3.M.d dVar, long j10) {
            dVar.b(f8834j, this.f8835e, null, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, this.f8836f, this.f8837g, this.f8838h, 0L, this.f8839i, 0, 0, 0L);
            dVar.l = false;
            return dVar;
        }

        @Override // p509z3.M
        public final int o() {
            return 1;
        }
    }

    @Override // p509z3.F
    public final p509z3.Q A() {
        q0();
        return this.f86971a.A();
    }

    @Override // p509z3.F
    public final boolean B() {
        q0();
        return this.f86971a.B();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final B3.c C() {
        q0();
        return super.C();
    }

    @Override // p509z3.C7055s, p509z3.F
    @Deprecated
    public final void D(boolean z10) {
        q0();
        super.D(z10);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void E(p509z3.y yVar) {
        q0();
        super.E(yVar);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void F() {
        q0();
        super.F();
    }

    @Override // p509z3.C7055s, p509z3.F
    @Deprecated
    public final void G() {
        q0();
        super.G();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final p509z3.P H() {
        q0();
        return super.H();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void I() {
        q0();
        super.I();
    }

    @Override // p509z3.F
    public final int J() {
        q0();
        return this.f86971a.J();
    }

    @Override // p509z3.F
    public final long K() {
        q0();
        return this.f86971a.K();
    }

    @Override // p509z3.F
    public final z3.F.a L() {
        q0();
        return this.f86971a.L();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void M(p509z3.P p8) {
        q0();
        super.M(p8);
    }

    @Override // p509z3.F
    public final long N() {
        q0();
        return this.f86971a.N();
    }

    @Override // p509z3.F
    public final p509z3.W O() {
        q0();
        return this.f86971a.O();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void P(C7059w c7059w, int i10) {
        q0();
        super.P(c7059w, i10);
    }

    @Override // p509z3.F
    public final C7052o Q() {
        q0();
        return this.f86971a.Q();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void R(int i10, int i11) {
        q0();
        super.R(i10, i11);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void S(C7059w c7059w) {
        q0();
        super.S(c7059w);
    }

    @Override // p509z3.F
    public final void T(List<C7059w> list, int i10, long j10) {
        q0();
        this.f86971a.T(list, i10, j10);
    }

    @Override // p509z3.F
    public final long U() {
        q0();
        return this.f86971a.U();
    }

    @Override // p509z3.F
    public final void V(int i10, List<C7059w> list) {
        q0();
        this.f86971a.V(i10, list);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void W(C7059w c7059w, long j10) {
        q0();
        super.W(c7059w, j10);
    }

    @Override // p509z3.F
    public final p509z3.y X() {
        q0();
        return this.f86971a.X();
    }

    @Override // p509z3.F
    public final void Y(z3.F.c cVar) {
        q0();
        synchronized (this.f86972b) {
            try {
                C7055s.a aVar = this.f86972b.get(cVar);
                if (aVar == null) {
                    aVar = new C7055s.a(this, cVar);
                }
                this.f86971a.Y(aVar);
                this.f86972b.put(cVar, aVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p509z3.F
    public final int Z() {
        q0();
        return this.f86971a.Z();
    }

    @Override // p509z3.F
    public final p509z3.D a() {
        q0();
        return this.f86971a.a();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void a0(int i10, int i11) {
        q0();
        super.a0(i10, i11);
    }

    @Override // p509z3.F
    public final void b(p509z3.E e10) {
        q0();
        this.f86971a.b(e10);
    }

    @Override // p509z3.F
    public final void b0(int i10, int i11, int i12) {
        q0();
        this.f86971a.b0(i10, i11, i12);
    }

    @Override // p509z3.F
    public final C7059w c() {
        q0();
        return this.f86971a.c();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void c0(List<C7059w> list) {
        q0();
        super.c0(list);
    }

    public final z3.F.d d() {
        boolean zH = h(16);
        boolean zH2 = h(17);
        int iZ = zH2 ? Z() : 0;
        F3.m.y(iZ >= 0);
        int currentPeriodIndex = zH2 ? getCurrentPeriodIndex() : 0;
        F3.m.y(currentPeriodIndex >= 0);
        if (zH2) {
            p509z3.M currentTimeline = getCurrentTimeline();
            if (!currentTimeline.p()) {
                F3.m.y(iZ < currentTimeline.o());
                z3.M.d dVarM = currentTimeline.m(iZ, new z3.M.d(), 0L);
                F3.m.y(currentPeriodIndex == C3.d0.j(currentPeriodIndex, dVarM.f86545o, dVarM.f86546p));
            }
        }
        long contentPosition = 0;
        C7059w c7059wC = zH ? c() : null;
        long currentPosition = zH ? getCurrentPosition() : 0L;
        if (zH) {
            contentPosition = getContentPosition();
        }
        return new z3.F.d(null, iZ, c7059wC, null, currentPeriodIndex, currentPosition, contentPosition, zH ? getCurrentAdGroupIndex() : -1, zH ? getCurrentAdIndexInAdGroup() : -1);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final boolean d0() {
        q0();
        return super.d0();
    }

    @Override // p509z3.C7055s, p509z3.F
    @Deprecated
    public final void e0(int i10) {
        q0();
        super.e0(i10);
    }

    @Override // p509z3.F
    public final int f() {
        q0();
        return this.f86971a.f();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void f0(i4.g gVar) {
        q0();
        super.f0(gVar);
    }

    public final u4 g() {
        boolean zH = h(16);
        z3.F.d dVarD = d();
        boolean z10 = zH && isPlayingAd();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long contentDuration = com.google.android.exoplayer2.C.TIME_UNSET;
        long duration = zH ? getDuration() : -9223372036854775807L;
        long bufferedPosition = zH ? getBufferedPosition() : 0L;
        int bufferedPercentage = zH ? getBufferedPercentage() : 0;
        long totalBufferedDuration = zH ? getTotalBufferedDuration() : 0L;
        long jK = zH ? K() : -9223372036854775807L;
        if (zH) {
            contentDuration = getContentDuration();
        }
        return new u4(dVarD, z10, jElapsedRealtime, duration, bufferedPosition, bufferedPercentage, totalBufferedDuration, jK, contentDuration, zH ? getContentBufferedPosition() : 0L);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void g0() {
        q0();
        super.g0();
    }

    @Override // p509z3.F
    public final C7043f getAudioAttributes() {
        q0();
        return this.f86971a.getAudioAttributes();
    }

    @Override // p509z3.F
    public final int getBufferedPercentage() {
        q0();
        return this.f86971a.getBufferedPercentage();
    }

    @Override // p509z3.F
    public final long getBufferedPosition() {
        q0();
        return this.f86971a.getBufferedPosition();
    }

    @Override // p509z3.F
    public final long getContentBufferedPosition() {
        q0();
        return this.f86971a.getContentBufferedPosition();
    }

    @Override // p509z3.F
    public final long getContentDuration() {
        q0();
        return this.f86971a.getContentDuration();
    }

    @Override // p509z3.F
    public final long getContentPosition() {
        q0();
        return this.f86971a.getContentPosition();
    }

    @Override // p509z3.F
    public final int getCurrentAdGroupIndex() {
        q0();
        return this.f86971a.getCurrentAdGroupIndex();
    }

    @Override // p509z3.F
    public final int getCurrentAdIndexInAdGroup() {
        q0();
        return this.f86971a.getCurrentAdIndexInAdGroup();
    }

    @Override // p509z3.F
    public final int getCurrentPeriodIndex() {
        q0();
        return this.f86971a.getCurrentPeriodIndex();
    }

    @Override // p509z3.F
    public final long getCurrentPosition() {
        q0();
        return this.f86971a.getCurrentPosition();
    }

    @Override // p509z3.F
    public final p509z3.M getCurrentTimeline() {
        q0();
        return this.f86971a.getCurrentTimeline();
    }

    @Override // p509z3.F
    public final long getDuration() {
        q0();
        return this.f86971a.getDuration();
    }

    @Override // p509z3.F
    public final boolean getPlayWhenReady() {
        q0();
        return this.f86971a.getPlayWhenReady();
    }

    @Override // p509z3.F
    public final p509z3.E getPlaybackParameters() {
        q0();
        return this.f86971a.getPlaybackParameters();
    }

    @Override // p509z3.F
    public final int getPlaybackState() {
        q0();
        return this.f86971a.getPlaybackState();
    }

    @Override // p509z3.F
    public final int getPlaybackSuppressionReason() {
        q0();
        return this.f86971a.getPlaybackSuppressionReason();
    }

    @Override // p509z3.F
    public final int getRepeatMode() {
        q0();
        return this.f86971a.getRepeatMode();
    }

    @Override // p509z3.F
    public final boolean getShuffleModeEnabled() {
        q0();
        return this.f86971a.getShuffleModeEnabled();
    }

    @Override // p509z3.F
    public final long getTotalBufferedDuration() {
        q0();
        return this.f86971a.getTotalBufferedDuration();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final float getVolume() {
        q0();
        return super.getVolume();
    }

    @Override // p509z3.F
    public final boolean h(int i10) {
        q0();
        return this.f86971a.h(i10);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void h0() {
        q0();
        super.h0();
    }

    @Override // p509z3.F
    public final boolean i() {
        q0();
        return this.f86971a.i();
    }

    @Override // p509z3.F
    public final p509z3.y i0() {
        q0();
        return this.f86971a.i0();
    }

    @Override // p509z3.F
    public final boolean isLoading() {
        q0();
        return this.f86971a.isLoading();
    }

    @Override // p509z3.F
    public final boolean isPlaying() {
        q0();
        return this.f86971a.isPlaying();
    }

    @Override // p509z3.F
    public final boolean isPlayingAd() {
        q0();
        return this.f86971a.isPlayingAd();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void j(float f10) {
        q0();
        super.j(f10);
    }

    @Override // p509z3.F
    public final void j0(List list) {
        q0();
        this.f86971a.j0(list);
    }

    @Override // p509z3.F
    public final boolean k() {
        q0();
        return this.f86971a.k();
    }

    @Override // p509z3.F
    public final long k0() {
        q0();
        return this.f86971a.k0();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void l() {
        q0();
        super.l();
    }

    @Override // p509z3.F
    public final boolean l0() {
        q0();
        return this.f86971a.l0();
    }

    @Override // p509z3.F
    public final void m(z3.F.c cVar) {
        q0();
        synchronized (this.f86972b) {
            C7055s.a aVarRemove = this.f86972b.remove(cVar);
            p509z3.F f10 = this.f86971a;
            if (aVarRemove != null) {
                cVar = aVarRemove;
            }
            f10.m(cVar);
        }
    }

    public final C7059w m0() {
        if (h(16)) {
            return c();
        }
        return null;
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void n() {
        q0();
        super.n();
    }

    public final p509z3.M n0() {
        if (h(17)) {
            return getCurrentTimeline();
        }
        return m0() != null ? new a(this) : p509z3.M.f86495a;
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void o(int i10, boolean z10) {
        q0();
        super.o(i10, z10);
    }

    public final p509z3.y o0() {
        return h(18) ? i0() : p509z3.y.f87122L;
    }

    @Override // p509z3.C7055s, p509z3.F
    @Deprecated
    public final void p() {
        q0();
        super.p();
    }

    public final boolean p0() {
        return h(23) && d0();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void pause() {
        q0();
        super.pause();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void play() {
        q0();
        super.play();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void prepare() {
        q0();
        super.prepare();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void q(int i10) {
        q0();
        super.q(i10);
    }

    public final void q0() {
        F3.m.y(Looper.myLooper() == this.f86971a.getApplicationLooper());
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void r(C7059w c7059w) {
        q0();
        super.r(c7059w);
    }

    @Override // p509z3.F
    public final void s(int i10, int i11, List<C7059w> list) {
        q0();
        this.f86971a.s(i10, i11, list);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void seekTo(long j10) {
        q0();
        super.seekTo(j10);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void seekToDefaultPosition(int i10) {
        q0();
        super.seekToDefaultPosition(i10);
    }

    @Override // p509z3.F
    public final void setPlayWhenReady(boolean z10) {
        q0();
        this.f86971a.setPlayWhenReady(z10);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void setRepeatMode(int i10) {
        q0();
        super.setRepeatMode(i10);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void setShuffleModeEnabled(boolean z10) {
        q0();
        super.setShuffleModeEnabled(z10);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void setVideoSurface(Surface surface) {
        q0();
        super.setVideoSurface(surface);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void setVolume(float f10) {
        q0();
        super.setVolume(f10);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void stop() {
        q0();
        super.stop();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void t(int i10) {
        q0();
        super.t(i10);
    }

    @Override // p509z3.F
    public final void v(int i10, int i11) {
        q0();
        this.f86971a.v(i10, i11);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void w() {
        q0();
        super.w();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void x() {
        q0();
        super.x();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void y() {
        q0();
        super.y();
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void z(int i10) {
        q0();
        super.z(i10);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void seekTo(int i10, long j10) {
        q0();
        super.seekTo(i10, j10);
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void seekToDefaultPosition() {
        q0();
        super.seekToDefaultPosition();
    }
}
