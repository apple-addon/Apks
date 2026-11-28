package J4;

import C3.C1005x;
import C3.InterfaceC0997o;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class B implements p509z3.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3.M.d f7994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f7996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f7997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f7998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D f8001h;

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        p509z3.Q A();

        boolean B();

        B3.c C();

        void D(boolean z10);

        void E(p509z3.y yVar);

        void F();

        void G();

        p509z3.P H();

        void I();

        int J();

        long K();

        z3.F.a L();

        void M(p509z3.P p8);

        long N();

        p509z3.W O();

        void P(C7059w c7059w, int i10);

        C7052o Q();

        void R(int i10, int i11);

        void S(C7059w c7059w);

        void T(List<C7059w> list, int i10, long j10);

        long U();

        void V(int i10, List<C7059w> list);

        void W(C7059w c7059w, long j10);

        p509z3.y X();

        void Y(z3.F.c cVar);

        int Z();

        p509z3.D a();

        void a0(int i10, int i11);

        void b(p509z3.E e10);

        void b0(int i10, int i11, int i12);

        void c0(List<C7059w> list);

        boolean d0();

        void e0(int i10);

        void f0(i4.g gVar);

        void g0();

        C7043f getAudioAttributes();

        int getBufferedPercentage();

        long getBufferedPosition();

        long getContentBufferedPosition();

        long getContentDuration();

        long getContentPosition();

        int getCurrentAdGroupIndex();

        int getCurrentAdIndexInAdGroup();

        int getCurrentPeriodIndex();

        long getCurrentPosition();

        p509z3.M getCurrentTimeline();

        long getDuration();

        boolean getPlayWhenReady();

        p509z3.E getPlaybackParameters();

        int getPlaybackState();

        int getPlaybackSuppressionReason();

        int getRepeatMode();

        boolean getShuffleModeEnabled();

        long getTotalBufferedDuration();

        float getVolume();

        void h0();

        p509z3.y i0();

        boolean isLoading();

        boolean isPlaying();

        boolean isPlayingAd();

        void j(float f10);

        void j0(List list);

        boolean k();

        long k0();

        void l();

        s4 l0();

        void m(z3.F.c cVar);

        Bundle m0();

        void n();

        void n0();

        void o(int i10, boolean z10);

        Uf.E<C1394f> o0();

        void p();

        Zf.q<v4> p0(r4 r4Var, Bundle bundle);

        void pause();

        void play();

        void prepare();

        void q(int i10);

        Bundle q0();

        void r(C7059w c7059w);

        void release();

        void s(int i10, int i11, List<C7059w> list);

        void seekTo(int i10, long j10);

        void seekTo(long j10);

        void seekToDefaultPosition();

        void seekToDefaultPosition(int i10);

        void setPlayWhenReady(boolean z10);

        void setRepeatMode(int i10);

        void setShuffleModeEnabled(boolean z10);

        void setVideoSurface(Surface surface);

        void setVolume(float f10);

        void stop();

        void t(int i10);

        void u(C7043f c7043f, boolean z10);

        void v(int i10, int i11);

        void w();

        void x();

        void y();

        void z(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a();
    }

    public B(Context context, w4 w4Var, Bundle bundle, a aVar, Looper looper, D d10, C1389e c1389e) {
        F3.m.u(context, "context must not be null");
        F3.m.u(w4Var, "token must not be null");
        C1005x.f("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + C3.d0.f1724e + "]");
        this.f7994a = new z3.M.d();
        this.f7999f = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f7997d = aVar;
        this.f7998e = new Handler(looper);
        this.f8001h = d10;
        b bVarD = d(context, w4Var, bundle, looper, c1389e);
        this.f7996c = bVarD;
        bVarD.n0();
    }

    public static void o0(Zf.q qVar) {
        if (qVar.cancel(false)) {
            return;
        }
        try {
            ((B) Zf.m.i1(qVar)).release();
        } catch (CancellationException | ExecutionException e10) {
            C1005x.h("MediaController future failed (so we couldn't release it)", e10);
        }
    }

    @Override // p509z3.F
    public final p509z3.Q A() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.A() : p509z3.Q.f86674b;
    }

    @Override // p509z3.F
    public final boolean B() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() && bVar.B();
    }

    @Override // p509z3.F
    public final B3.c C() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.C() : B3.c.f869d;
    }

    @Override // p509z3.F
    @Deprecated
    public final void D(boolean z10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.D(z10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // p509z3.F
    public final void E(p509z3.y yVar) {
        r0();
        F3.m.u(yVar, "playlistMetadata must not be null");
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.E(yVar);
        } else {
            C1005x.g("The controller is not connected. Ignoring setPlaylistMetadata().");
        }
    }

    @Override // p509z3.F
    public final void F() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.F();
        } else {
            C1005x.g("The controller is not connected. Ignoring mute().");
        }
    }

    @Override // p509z3.F
    @Deprecated
    public final void G() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.G();
        } else {
            C1005x.g("The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // p509z3.F
    public final p509z3.P H() {
        r0();
        b bVar = this.f7996c;
        return !bVar.k() ? p509z3.P.f86559J : bVar.H();
    }

    @Override // p509z3.F
    public final void I() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.I();
        } else {
            C1005x.g("The controller is not connected. Ignoring seekToNext().");
        }
    }

    @Override // p509z3.F
    public final int J() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.J();
        }
        return 0;
    }

    @Override // p509z3.F
    public final long K() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.K() : com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // p509z3.F
    public final z3.F.a L() {
        r0();
        b bVar = this.f7996c;
        return !bVar.k() ? z3.F.a.f86457b : bVar.L();
    }

    @Override // p509z3.F
    public final void M(p509z3.P p8) {
        r0();
        b bVar = this.f7996c;
        if (!bVar.k()) {
            C1005x.g("The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        bVar.M(p8);
    }

    @Override // p509z3.F
    public final long N() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.N();
        }
        return 0L;
    }

    @Override // p509z3.F
    public final p509z3.W O() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.O() : p509z3.W.f86688d;
    }

    @Override // p509z3.F
    public final void P(C7059w c7059w, int i10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.P(c7059w, i10);
        } else {
            C1005x.g("The controller is not connected. Ignoring replaceMediaItem().");
        }
    }

    @Override // p509z3.F
    public final C7052o Q() {
        r0();
        b bVar = this.f7996c;
        return !bVar.k() ? C7052o.f86807e : bVar.Q();
    }

    @Override // p509z3.F
    public final void R(int i10, int i11) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.R(i10, i11);
        } else {
            C1005x.g("The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // p509z3.F
    public final void S(C7059w c7059w) {
        r0();
        F3.m.u(c7059w, "mediaItems must not be null");
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.S(c7059w);
        } else {
            C1005x.g("The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // p509z3.F
    public final void T(List<C7059w> list, int i10, long j10) {
        r0();
        F3.m.u(list, "mediaItems must not be null");
        for (int i11 = 0; i11 < list.size(); i11++) {
            F3.m.k(i11, "items must not contain null, index=%s", list.get(i11) != null);
        }
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.T(list, i10, j10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // p509z3.F
    public final long U() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.U();
        }
        return 0L;
    }

    @Override // p509z3.F
    public final void V(int i10, List<C7059w> list) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.V(i10, list);
        } else {
            C1005x.g("The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // p509z3.F
    public final void W(C7059w c7059w, long j10) {
        r0();
        F3.m.u(c7059w, "mediaItems must not be null");
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.W(c7059w, j10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setMediaItem().");
        }
    }

    @Override // p509z3.F
    public final p509z3.y X() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.X() : p509z3.y.f87122L;
    }

    @Override // p509z3.F
    public final void Y(z3.F.c cVar) {
        F3.m.u(cVar, "listener must not be null");
        this.f7996c.Y(cVar);
    }

    @Override // p509z3.F
    public final int Z() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.Z();
        }
        return -1;
    }

    @Override // p509z3.F
    public final p509z3.D a() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.a();
        }
        return null;
    }

    @Override // p509z3.F
    public final void a0(int i10, int i11) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.a0(i10, i11);
        } else {
            C1005x.g("The controller is not connected. Ignoring moveMediaItem().");
        }
    }

    @Override // p509z3.F
    public final void b(p509z3.E e10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.b(e10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setPlaybackParameters().");
        }
    }

    @Override // p509z3.F
    public final void b0(int i10, int i11, int i12) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.b0(i10, i11, i12);
        } else {
            C1005x.g("The controller is not connected. Ignoring moveMediaItems().");
        }
    }

    @Override // p509z3.F
    public final C7059w c() {
        p509z3.M currentTimeline = getCurrentTimeline();
        if (currentTimeline.p()) {
            return null;
        }
        return currentTimeline.m(Z(), this.f7994a, 0L).f86534c;
    }

    @Override // p509z3.F
    public final void c0(List<C7059w> list) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.c0(list);
        } else {
            C1005x.g("The controller is not connected. Ignoring addMediaItems().");
        }
    }

    public b d(Context context, w4 w4Var, Bundle bundle, Looper looper, C1389e c1389e) {
        if (!w4Var.f9097a.B()) {
            return new C1391e1(context, this, w4Var, bundle, looper);
        }
        c1389e.getClass();
        return new C1441o1(context, this, w4Var, bundle, looper, c1389e);
    }

    @Override // p509z3.F
    public final boolean d0() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.d0();
        }
        return false;
    }

    @Override // p509z3.F
    public final boolean e() {
        return false;
    }

    @Override // p509z3.F
    @Deprecated
    public final void e0(int i10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.e0(i10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // p509z3.F
    public final int f() {
        return getCurrentTimeline().o();
    }

    @Override // p509z3.F
    public final void f0(i4.g gVar) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.f0(gVar);
        } else {
            C1005x.g("The controller is not connected. Ignoring setVideoSurfaceHolder().");
        }
    }

    public final Bundle g() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.m0() : Bundle.EMPTY;
    }

    @Override // p509z3.F
    public final void g0() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.g0();
        } else {
            C1005x.g("The controller is not connected. Ignoring seekForward().");
        }
    }

    @Override // p509z3.F
    public final Looper getApplicationLooper() {
        return this.f7998e.getLooper();
    }

    @Override // p509z3.F
    public final C7043f getAudioAttributes() {
        r0();
        b bVar = this.f7996c;
        return !bVar.k() ? C7043f.f86736i : bVar.getAudioAttributes();
    }

    @Override // p509z3.F
    public final int getBufferedPercentage() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getBufferedPercentage();
        }
        return 0;
    }

    @Override // p509z3.F
    public final long getBufferedPosition() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getBufferedPosition();
        }
        return 0L;
    }

    @Override // p509z3.F
    public final long getContentBufferedPosition() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getContentBufferedPosition();
        }
        return 0L;
    }

    @Override // p509z3.F
    public final long getContentDuration() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.getContentDuration() : com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // p509z3.F
    public final long getContentPosition() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getContentPosition();
        }
        return 0L;
    }

    @Override // p509z3.F
    public final int getCurrentAdGroupIndex() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getCurrentAdGroupIndex();
        }
        return -1;
    }

    @Override // p509z3.F
    public final int getCurrentAdIndexInAdGroup() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getCurrentAdIndexInAdGroup();
        }
        return -1;
    }

    @Override // p509z3.F
    public final int getCurrentPeriodIndex() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getCurrentPeriodIndex();
        }
        return -1;
    }

    @Override // p509z3.F
    public final long getCurrentPosition() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // p509z3.F
    public final p509z3.M getCurrentTimeline() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.getCurrentTimeline() : p509z3.M.f86495a;
    }

    @Override // p509z3.F
    public final long getDuration() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.getDuration() : com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // p509z3.F
    public final boolean getPlayWhenReady() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() && bVar.getPlayWhenReady();
    }

    @Override // p509z3.F
    public final p509z3.E getPlaybackParameters() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.getPlaybackParameters() : p509z3.E.f86451d;
    }

    @Override // p509z3.F
    public final int getPlaybackState() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getPlaybackState();
        }
        return 1;
    }

    @Override // p509z3.F
    public final int getPlaybackSuppressionReason() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getPlaybackSuppressionReason();
        }
        return 0;
    }

    @Override // p509z3.F
    public final int getRepeatMode() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getRepeatMode();
        }
        return 0;
    }

    @Override // p509z3.F
    public final boolean getShuffleModeEnabled() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() && bVar.getShuffleModeEnabled();
    }

    @Override // p509z3.F
    public final long getTotalBufferedDuration() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getTotalBufferedDuration();
        }
        return 0L;
    }

    @Override // p509z3.F
    public final float getVolume() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.getVolume();
        }
        return 1.0f;
    }

    @Override // p509z3.F
    public final boolean h(int i10) {
        return L().a(i10);
    }

    @Override // p509z3.F
    public final void h0() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.h0();
        } else {
            C1005x.g("The controller is not connected. Ignoring seekBack().");
        }
    }

    @Override // p509z3.F
    public final boolean i() {
        r0();
        p509z3.M currentTimeline = getCurrentTimeline();
        return !currentTimeline.p() && currentTimeline.m(Z(), this.f7994a, 0L).f86541j;
    }

    @Override // p509z3.F
    public final p509z3.y i0() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() ? bVar.i0() : p509z3.y.f87122L;
    }

    @Override // p509z3.F
    public final boolean isLoading() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() && bVar.isLoading();
    }

    @Override // p509z3.F
    public final boolean isPlaying() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() && bVar.isPlaying();
    }

    @Override // p509z3.F
    public final boolean isPlayingAd() {
        r0();
        b bVar = this.f7996c;
        return bVar.k() && bVar.isPlayingAd();
    }

    @Override // p509z3.F
    public final void j(float f10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.j(f10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setPlaybackSpeed().");
        }
    }

    @Override // p509z3.F
    public final void j0(List list) {
        r0();
        F3.m.u(list, "mediaItems must not be null");
        for (int i10 = 0; i10 < list.size(); i10++) {
            F3.m.k(i10, "items must not contain null, index=%s", list.get(i10) != null);
        }
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.j0(list);
        } else {
            C1005x.g("The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // p509z3.F
    public final boolean k() {
        r0();
        p509z3.M currentTimeline = getCurrentTimeline();
        return !currentTimeline.p() && currentTimeline.m(Z(), this.f7994a, 0L).f86540i;
    }

    @Override // p509z3.F
    public final long k0() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            return bVar.k0();
        }
        return 0L;
    }

    @Override // p509z3.F
    public final void l() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.l();
        } else {
            C1005x.g("The controller is not connected. Ignoring clearMediaItems().");
        }
    }

    @Override // p509z3.F
    public final boolean l0() {
        r0();
        p509z3.M currentTimeline = getCurrentTimeline();
        return !currentTimeline.p() && currentTimeline.m(Z(), this.f7994a, 0L).a();
    }

    @Override // p509z3.F
    public final void m(z3.F.c cVar) {
        r0();
        F3.m.u(cVar, "listener must not be null");
        this.f7996c.m(cVar);
    }

    public final void m0() {
        F3.m.y(Looper.myLooper() == this.f7998e.getLooper());
        F3.m.y(!this.f8000g);
        this.f8000g = true;
        D d10 = this.f8001h;
        d10.f8027k = true;
        T t9 = d10.f8026j;
        if (t9 != 0) {
            d10.l(t9);
        }
    }

    @Override // p509z3.F
    public final void n() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.n();
        } else {
            C1005x.g("The controller is not connected. Ignoring seekToPreviousMediaItem().");
        }
    }

    public final void n0(InterfaceC0997o<a> interfaceC0997o) {
        F3.m.y(Looper.myLooper() == this.f7998e.getLooper());
        interfaceC0997o.accept(this.f7997d);
    }

    @Override // p509z3.F
    public final void o(int i10, boolean z10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.o(i10, z10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // p509z3.F
    @Deprecated
    public final void p() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.p();
        } else {
            C1005x.g("The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    public final void p0(Runnable runnable) {
        C3.d0.S(this.f7998e, runnable);
    }

    @Override // p509z3.F
    public final void pause() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.pause();
        } else {
            C1005x.g("The controller is not connected. Ignoring pause().");
        }
    }

    @Override // p509z3.F
    public final void play() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.play();
        } else {
            C1005x.g("The controller is not connected. Ignoring play().");
        }
    }

    @Override // p509z3.F
    public final void prepare() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.prepare();
        } else {
            C1005x.g("The controller is not connected. Ignoring prepare().");
        }
    }

    @Override // p509z3.F
    public final void q(int i10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.q(i10);
        } else {
            C1005x.g("The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    public final Zf.q<v4> q0(r4 r4Var, Bundle bundle) {
        r0();
        F3.m.m("command must be a custom command", r4Var.f8989a == 0);
        b bVar = this.f7996c;
        return bVar.k() ? bVar.p0(r4Var, bundle) : F9.i.e(-100);
    }

    @Override // p509z3.F
    public final void r(C7059w c7059w) {
        r0();
        F3.m.u(c7059w, "mediaItems must not be null");
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.r(c7059w);
        } else {
            C1005x.g("The controller is not connected. Ignoring setMediaItem().");
        }
    }

    public final void r0() {
        F3.m.x("MediaController method is called from a wrong thread. See javadoc of MediaController for details.", Looper.myLooper() == this.f7998e.getLooper());
    }

    public final void release() {
        String str;
        r0();
        if (this.f7995b) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Release ");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" [AndroidXMedia3/1.10.1] [");
        sb2.append(C3.d0.f1724e);
        sb2.append("] [");
        HashSet<String> hashSet = p509z3.x.f87120a;
        synchronized (p509z3.x.class) {
            str = p509z3.x.f87121b;
        }
        sb2.append(str);
        sb2.append("]");
        C1005x.f(sb2.toString());
        this.f7995b = true;
        this.f7998e.removeCallbacksAndMessages(null);
        try {
            this.f7996c.release();
        } catch (Exception e10) {
            C1005x.c("Exception while releasing impl", e10);
        }
        if (this.f8000g) {
            F3.m.y(Looper.myLooper() == this.f7998e.getLooper());
            this.f7997d.l(this);
        } else {
            this.f8000g = true;
            D d10 = this.f8001h;
            d10.getClass();
            d10.m(new SecurityException("Session rejected the connection request."));
        }
    }

    @Override // p509z3.F
    public final void s(int i10, int i11, List<C7059w> list) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.s(i10, i11, list);
        } else {
            C1005x.g("The controller is not connected. Ignoring replaceMediaItems().");
        }
    }

    @Override // p509z3.F
    public final void seekTo(long j10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.seekTo(j10);
        } else {
            C1005x.g("The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.seekToDefaultPosition();
        } else {
            C1005x.g("The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // p509z3.F
    public final void setPlayWhenReady(boolean z10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.setPlayWhenReady(z10);
        }
    }

    @Override // p509z3.F
    public final void setRepeatMode(int i10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.setRepeatMode(i10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setRepeatMode().");
        }
    }

    @Override // p509z3.F
    public final void setShuffleModeEnabled(boolean z10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.setShuffleModeEnabled(z10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setShuffleMode().");
        }
    }

    @Override // p509z3.F
    public final void setVideoSurface(Surface surface) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.setVideoSurface(surface);
        } else {
            C1005x.g("The controller is not connected. Ignoring setVideoSurface().");
        }
    }

    @Override // p509z3.F
    public final void setVolume(float f10) {
        r0();
        F3.m.m("volume must be between 0 and 1", f10 >= 0.0f && f10 <= 1.0f);
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.setVolume(f10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setVolume().");
        }
    }

    @Override // p509z3.F
    public final void stop() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.stop();
        } else {
            C1005x.g("The controller is not connected. Ignoring stop().");
        }
    }

    @Override // p509z3.F
    public final void t(int i10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.t(i10);
        } else {
            C1005x.g("The controller is not connected. Ignoring removeMediaItem().");
        }
    }

    @Override // p509z3.F
    public final void u(C7043f c7043f, boolean z10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.u(c7043f, z10);
        } else {
            C1005x.g("The controller is not connected. Ignoring setAudioAttributes().");
        }
    }

    @Override // p509z3.F
    public final void v(int i10, int i11) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.v(i10, i11);
        } else {
            C1005x.g("The controller is not connected. Ignoring removeMediaItems().");
        }
    }

    @Override // p509z3.F
    public final void w() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.w();
        } else {
            C1005x.g("The controller is not connected. Ignoring seekToPrevious().");
        }
    }

    @Override // p509z3.F
    public final void x() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.x();
        } else {
            C1005x.g("The controller is not connected. Ignoring unmute().");
        }
    }

    @Override // p509z3.F
    public final void y() {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.y();
        } else {
            C1005x.g("The controller is not connected. Ignoring seekToNextMediaItem().");
        }
    }

    @Override // p509z3.F
    public final void z(int i10) {
        r0();
        b bVar = this.f7996c;
        if (bVar.k()) {
            bVar.z(i10);
        } else {
            C1005x.g("The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // p509z3.F
    public final void seekTo(int i10, long j10) {
        r0();
        b bVar = this.f7996c;
        if (!bVar.k()) {
            C1005x.g("The controller is not connected. Ignoring seekTo().");
        } else {
            bVar.seekTo(i10, j10);
        }
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition(int i10) {
        r0();
        b bVar = this.f7996c;
        if (!bVar.k()) {
            C1005x.g("The controller is not connected. Ignoring seekTo().");
        } else {
            bVar.seekToDefaultPosition(i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        static Zf.o m() {
            return F9.i.e(-6);
        }

        default Zf.q<v4> i(B b10, r4 r4Var, Bundle bundle) {
            return F9.i.e(-6);
        }

        default void j() {
        }

        default void y() {
        }

        default void l(B b10) {
        }

        default void u(B b10, Bundle bundle) {
        }
    }
}
