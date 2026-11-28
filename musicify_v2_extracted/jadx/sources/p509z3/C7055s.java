package p509z3;

import B3.c;
import J4.i4;
import android.os.Looper;
import android.view.Surface;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: renamed from: z3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C7055s implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f86971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IdentityHashMap<F.c, a> f86972b = new IdentityHashMap<>();

    /* JADX INFO: renamed from: z3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C7055s f86973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F.c f86974b;

        public a(C7055s c7055s, F.c cVar) {
            this.f86973a = c7055s;
            this.f86974b = cVar;
        }

        @Override // z3.F.c
        public final void onAudioAttributesChanged(C7043f c7043f) {
            this.f86974b.onAudioAttributesChanged(c7043f);
        }

        @Override // z3.F.c
        public final void onAudioSessionIdChanged(int i10) {
            this.f86974b.onAudioSessionIdChanged(i10);
        }

        @Override // z3.F.c
        public final void onAvailableCommandsChanged(F.a aVar) {
            this.f86974b.onAvailableCommandsChanged(aVar);
        }

        @Override // z3.F.c
        public final void onCues(List<B3.a> list) {
            this.f86974b.onCues(list);
        }

        @Override // z3.F.c
        public final void onDeviceInfoChanged(C7052o c7052o) {
            this.f86974b.onDeviceInfoChanged(c7052o);
        }

        @Override // z3.F.c
        public final void onDeviceVolumeChanged(int i10, boolean z10) {
            this.f86974b.onDeviceVolumeChanged(i10, z10);
        }

        @Override // z3.F.c
        public final void onEvents(F f10, F.b bVar) {
            this.f86974b.onEvents(this.f86973a, bVar);
        }

        @Override // z3.F.c
        public final void onIsLoadingChanged(boolean z10) {
            this.f86974b.onIsLoadingChanged(z10);
        }

        @Override // z3.F.c
        public final void onIsPlayingChanged(boolean z10) {
            this.f86974b.onIsPlayingChanged(z10);
        }

        @Override // z3.F.c
        public final void onLoadingChanged(boolean z10) {
            this.f86974b.onIsLoadingChanged(z10);
        }

        @Override // z3.F.c
        public final void onMaxSeekToPreviousPositionChanged(long j10) {
            this.f86974b.onMaxSeekToPreviousPositionChanged(j10);
        }

        @Override // z3.F.c
        public final void onMediaItemTransition(C7059w c7059w, int i10) {
            this.f86974b.onMediaItemTransition(c7059w, i10);
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(y yVar) {
            this.f86974b.onMediaMetadataChanged(yVar);
        }

        @Override // z3.F.c
        public final void onMetadata(z zVar) {
            this.f86974b.onMetadata(zVar);
        }

        @Override // z3.F.c
        public final void onPlayWhenReadyChanged(boolean z10, int i10) {
            this.f86974b.onPlayWhenReadyChanged(z10, i10);
        }

        @Override // z3.F.c
        public final void onPlaybackParametersChanged(E e10) {
            this.f86974b.onPlaybackParametersChanged(e10);
        }

        @Override // z3.F.c
        public final void onPlaybackStateChanged(int i10) {
            this.f86974b.onPlaybackStateChanged(i10);
        }

        @Override // z3.F.c
        public final void onPlaybackSuppressionReasonChanged(int i10) {
            this.f86974b.onPlaybackSuppressionReasonChanged(i10);
        }

        @Override // z3.F.c
        public final void onPlayerError(D d10) {
            this.f86974b.onPlayerError(d10);
        }

        @Override // z3.F.c
        public final void onPlayerErrorChanged(D d10) {
            this.f86974b.onPlayerErrorChanged(d10);
        }

        @Override // z3.F.c
        public final void onPlayerStateChanged(boolean z10, int i10) {
            this.f86974b.onPlayerStateChanged(z10, i10);
        }

        @Override // z3.F.c
        public final void onPlaylistMetadataChanged(y yVar) {
            this.f86974b.onPlaylistMetadataChanged(yVar);
        }

        @Override // z3.F.c
        public final void onPositionDiscontinuity(int i10) {
            this.f86974b.onPositionDiscontinuity(i10);
        }

        @Override // z3.F.c
        public final void onRenderedFirstFrame() {
            this.f86974b.onRenderedFirstFrame();
        }

        @Override // z3.F.c
        public final void onRepeatModeChanged(int i10) {
            this.f86974b.onRepeatModeChanged(i10);
        }

        @Override // z3.F.c
        public final void onSeekBackIncrementChanged(long j10) {
            this.f86974b.onSeekBackIncrementChanged(j10);
        }

        @Override // z3.F.c
        public final void onSeekForwardIncrementChanged(long j10) {
            this.f86974b.onSeekForwardIncrementChanged(j10);
        }

        @Override // z3.F.c
        public final void onShuffleModeEnabledChanged(boolean z10) {
            this.f86974b.onShuffleModeEnabledChanged(z10);
        }

        @Override // z3.F.c
        public final void onSkipSilenceEnabledChanged(boolean z10) {
            this.f86974b.onSkipSilenceEnabledChanged(z10);
        }

        @Override // z3.F.c
        public final void onSurfaceSizeChanged(int i10, int i11) {
            this.f86974b.onSurfaceSizeChanged(i10, i11);
        }

        @Override // z3.F.c
        public final void onTimelineChanged(M m10, int i10) {
            this.f86974b.onTimelineChanged(m10, i10);
        }

        @Override // z3.F.c
        public final void onTrackSelectionParametersChanged(P p8) {
            this.f86974b.onTrackSelectionParametersChanged(p8);
        }

        @Override // z3.F.c
        public final void onTracksChanged(Q q2) {
            this.f86974b.onTracksChanged(q2);
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(W w) {
            this.f86974b.onVideoSizeChanged(w);
        }

        @Override // z3.F.c
        public final void onVolumeChanged(float f10) {
            this.f86974b.onVolumeChanged(f10);
        }

        @Override // z3.F.c
        public final void onCues(c cVar) {
            this.f86974b.onCues(cVar);
        }

        @Override // z3.F.c
        public final void onPositionDiscontinuity(F.d dVar, F.d dVar2, int i10) {
            this.f86974b.onPositionDiscontinuity(dVar, dVar2, i10);
        }
    }

    public C7055s(F f10) {
        this.f86971a = f10;
    }

    @Override // p509z3.F
    public c C() {
        return this.f86971a.C();
    }

    @Override // p509z3.F
    @Deprecated
    public void D(boolean z10) {
        this.f86971a.D(z10);
    }

    @Override // p509z3.F
    public void E(y yVar) {
        this.f86971a.E(yVar);
    }

    @Override // p509z3.F
    public void F() {
        this.f86971a.F();
    }

    @Override // p509z3.F
    @Deprecated
    public void G() {
        this.f86971a.G();
    }

    @Override // p509z3.F
    public P H() {
        return this.f86971a.H();
    }

    @Override // p509z3.F
    public void I() {
        this.f86971a.I();
    }

    @Override // p509z3.F
    public void M(P p8) {
        this.f86971a.M(p8);
    }

    @Override // p509z3.F
    public void P(C7059w c7059w, int i10) {
        this.f86971a.P(c7059w, i10);
    }

    @Override // p509z3.F
    public void R(int i10, int i11) {
        this.f86971a.R(i10, i11);
    }

    @Override // p509z3.F
    public void S(C7059w c7059w) {
        this.f86971a.S(c7059w);
    }

    @Override // p509z3.F
    public void W(C7059w c7059w, long j10) {
        this.f86971a.W(c7059w, j10);
    }

    @Override // p509z3.F
    public void a0(int i10, int i11) {
        this.f86971a.a0(i10, i11);
    }

    @Override // p509z3.F
    public void c0(List<C7059w> list) {
        this.f86971a.c0(list);
    }

    @Override // p509z3.F
    public boolean d0() {
        return this.f86971a.d0();
    }

    @Override // p509z3.F
    public final boolean e() {
        return this.f86971a.e();
    }

    @Override // p509z3.F
    @Deprecated
    public void e0(int i10) {
        this.f86971a.e0(i10);
    }

    @Override // p509z3.F
    public void f0(i4.g gVar) {
        this.f86971a.f0(gVar);
    }

    @Override // p509z3.F
    public void g0() {
        this.f86971a.g0();
    }

    @Override // p509z3.F
    public final Looper getApplicationLooper() {
        return this.f86971a.getApplicationLooper();
    }

    @Override // p509z3.F
    public float getVolume() {
        return this.f86971a.getVolume();
    }

    @Override // p509z3.F
    public void h0() {
        this.f86971a.h0();
    }

    @Override // p509z3.F
    public void j(float f10) {
        this.f86971a.j(f10);
    }

    @Override // p509z3.F
    public void l() {
        this.f86971a.l();
    }

    @Override // p509z3.F
    public void n() {
        this.f86971a.n();
    }

    @Override // p509z3.F
    public void o(int i10, boolean z10) {
        this.f86971a.o(i10, z10);
    }

    @Override // p509z3.F
    @Deprecated
    public void p() {
        this.f86971a.p();
    }

    @Override // p509z3.F
    public void pause() {
        this.f86971a.pause();
    }

    @Override // p509z3.F
    public void play() {
        this.f86971a.play();
    }

    @Override // p509z3.F
    public void prepare() {
        this.f86971a.prepare();
    }

    @Override // p509z3.F
    public void q(int i10) {
        this.f86971a.q(i10);
    }

    @Override // p509z3.F
    public void r(C7059w c7059w) {
        this.f86971a.r(c7059w);
    }

    @Override // p509z3.F
    public void seekTo(long j10) {
        this.f86971a.seekTo(j10);
    }

    @Override // p509z3.F
    public void seekToDefaultPosition() {
        this.f86971a.seekToDefaultPosition();
    }

    @Override // p509z3.F
    public void setRepeatMode(int i10) {
        this.f86971a.setRepeatMode(i10);
    }

    @Override // p509z3.F
    public void setShuffleModeEnabled(boolean z10) {
        this.f86971a.setShuffleModeEnabled(z10);
    }

    @Override // p509z3.F
    public void setVideoSurface(Surface surface) {
        this.f86971a.setVideoSurface(surface);
    }

    @Override // p509z3.F
    public void setVolume(float f10) {
        this.f86971a.setVolume(f10);
    }

    @Override // p509z3.F
    public void stop() {
        this.f86971a.stop();
    }

    @Override // p509z3.F
    public void t(int i10) {
        this.f86971a.t(i10);
    }

    @Override // p509z3.F
    public final void u(C7043f c7043f, boolean z10) {
        this.f86971a.u(c7043f, z10);
    }

    @Override // p509z3.F
    public void w() {
        this.f86971a.w();
    }

    @Override // p509z3.F
    public void x() {
        this.f86971a.x();
    }

    @Override // p509z3.F
    public void y() {
        this.f86971a.y();
    }

    @Override // p509z3.F
    public void z(int i10) {
        this.f86971a.z(i10);
    }

    @Override // p509z3.F
    public void seekTo(int i10, long j10) {
        this.f86971a.seekTo(i10, j10);
    }

    @Override // p509z3.F
    public void seekToDefaultPosition(int i10) {
        this.f86971a.seekToDefaultPosition(i10);
    }
}
