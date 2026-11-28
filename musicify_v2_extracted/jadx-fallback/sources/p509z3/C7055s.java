package p509z3;

/* JADX INFO: renamed from: z3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C7055s implements p509z3.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p509z3.F f86971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.IdentityHashMap<z3.F.c, p509z3.C7055s.a> f86972b;

    /* JADX INFO: renamed from: z3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.C7055s f86973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z3.F.c f86974b;

        public a(p509z3.C7055s r1, z3.F.c r2) {
                r0 = this;
                r0.<init>()
                r0.f86973a = r1
                r0.f86974b = r2
                return
        }

        @Override // z3.F.c
        public final void onAudioAttributesChanged(p509z3.C7043f r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onAudioAttributesChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onAudioSessionIdChanged(int r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onAudioSessionIdChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onAvailableCommandsChanged(z3.F.a r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onAvailableCommandsChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onCues(B3.c r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onCues(r1)
                return
        }

        @Override // z3.F.c
        public final void onCues(java.util.List<B3.a> r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onCues(r1)
                return
        }

        @Override // z3.F.c
        public final void onDeviceInfoChanged(p509z3.C7052o r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onDeviceInfoChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onDeviceVolumeChanged(int r1, boolean r2) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onDeviceVolumeChanged(r1, r2)
                return
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F r1, z3.F.b r2) {
                r0 = this;
                z3.F$c r1 = r0.f86974b
                z3.s r0 = r0.f86973a
                r1.onEvents(r0, r2)
                return
        }

        @Override // z3.F.c
        public final void onIsLoadingChanged(boolean r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onIsLoadingChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onIsPlayingChanged(boolean r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onIsPlayingChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onLoadingChanged(boolean r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onIsLoadingChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onMaxSeekToPreviousPositionChanged(long r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onMaxSeekToPreviousPositionChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onMediaItemTransition(p509z3.C7059w r1, int r2) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onMediaItemTransition(r1, r2)
                return
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onMediaMetadataChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onMetadata(p509z3.z r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onMetadata(r1)
                return
        }

        @Override // z3.F.c
        public final void onPlayWhenReadyChanged(boolean r1, int r2) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onPlayWhenReadyChanged(r1, r2)
                return
        }

        @Override // z3.F.c
        public final void onPlaybackParametersChanged(p509z3.E r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onPlaybackParametersChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onPlaybackStateChanged(int r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onPlaybackStateChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onPlaybackSuppressionReasonChanged(int r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onPlaybackSuppressionReasonChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onPlayerError(p509z3.D r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onPlayerError(r1)
                return
        }

        @Override // z3.F.c
        public final void onPlayerErrorChanged(p509z3.D r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onPlayerErrorChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onPlayerStateChanged(boolean r1, int r2) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onPlayerStateChanged(r1, r2)
                return
        }

        @Override // z3.F.c
        public final void onPlaylistMetadataChanged(p509z3.y r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onPlaylistMetadataChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onPositionDiscontinuity(int r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onPositionDiscontinuity(r1)
                return
        }

        @Override // z3.F.c
        public final void onPositionDiscontinuity(z3.F.d r1, z3.F.d r2, int r3) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onPositionDiscontinuity(r1, r2, r3)
                return
        }

        @Override // z3.F.c
        public final void onRenderedFirstFrame() {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onRenderedFirstFrame()
                return
        }

        @Override // z3.F.c
        public final void onRepeatModeChanged(int r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onRepeatModeChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onSeekBackIncrementChanged(long r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onSeekBackIncrementChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onSeekForwardIncrementChanged(long r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onSeekForwardIncrementChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onShuffleModeEnabledChanged(boolean r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onShuffleModeEnabledChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onSkipSilenceEnabledChanged(boolean r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onSkipSilenceEnabledChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onSurfaceSizeChanged(int r1, int r2) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onSurfaceSizeChanged(r1, r2)
                return
        }

        @Override // z3.F.c
        public final void onTimelineChanged(p509z3.M r1, int r2) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onTimelineChanged(r1, r2)
                return
        }

        @Override // z3.F.c
        public final void onTrackSelectionParametersChanged(p509z3.P r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onTrackSelectionParametersChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onTracksChanged(p509z3.Q r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onTracksChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onVideoSizeChanged(r1)
                return
        }

        @Override // z3.F.c
        public final void onVolumeChanged(float r1) {
                r0 = this;
                z3.F$c r0 = r0.f86974b
                r0.onVolumeChanged(r1)
                return
        }
    }

    public C7055s(p509z3.F r2) {
            r1 = this;
            r1.<init>()
            java.util.IdentityHashMap r0 = new java.util.IdentityHashMap
            r0.<init>()
            r1.f86972b = r0
            r1.f86971a = r2
            return
    }

    @Override // p509z3.F
    public B3.c C() {
            r0 = this;
            z3.F r0 = r0.f86971a
            B3.c r0 = r0.C()
            return r0
    }

    @Override // p509z3.F
    @java.lang.Deprecated
    public void D(boolean r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.D(r1)
            return
    }

    @Override // p509z3.F
    public void E(p509z3.y r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.E(r1)
            return
    }

    @Override // p509z3.F
    public void F() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.F()
            return
    }

    @Override // p509z3.F
    @java.lang.Deprecated
    public void G() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.G()
            return
    }

    @Override // p509z3.F
    public p509z3.P H() {
            r0 = this;
            z3.F r0 = r0.f86971a
            z3.P r0 = r0.H()
            return r0
    }

    @Override // p509z3.F
    public void I() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.I()
            return
    }

    @Override // p509z3.F
    public void M(p509z3.P r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.M(r1)
            return
    }

    @Override // p509z3.F
    public void P(p509z3.C7059w r1, int r2) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.P(r1, r2)
            return
    }

    @Override // p509z3.F
    public void R(int r1, int r2) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.R(r1, r2)
            return
    }

    @Override // p509z3.F
    public void S(p509z3.C7059w r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.S(r1)
            return
    }

    @Override // p509z3.F
    public void W(p509z3.C7059w r1, long r2) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.W(r1, r2)
            return
    }

    @Override // p509z3.F
    public void a0(int r1, int r2) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.a0(r1, r2)
            return
    }

    @Override // p509z3.F
    public void c0(java.util.List<p509z3.C7059w> r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.c0(r1)
            return
    }

    @Override // p509z3.F
    public boolean d0() {
            r0 = this;
            z3.F r0 = r0.f86971a
            boolean r0 = r0.d0()
            return r0
    }

    @Override // p509z3.F
    public final boolean e() {
            r0 = this;
            z3.F r0 = r0.f86971a
            boolean r0 = r0.e()
            return r0
    }

    @Override // p509z3.F
    @java.lang.Deprecated
    public void e0(int r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.e0(r1)
            return
    }

    @Override // p509z3.F
    public void f0(J4.i4.g r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.f0(r1)
            return
    }

    @Override // p509z3.F
    public void g0() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.g0()
            return
    }

    @Override // p509z3.F
    public final android.os.Looper getApplicationLooper() {
            r0 = this;
            z3.F r0 = r0.f86971a
            android.os.Looper r0 = r0.getApplicationLooper()
            return r0
    }

    @Override // p509z3.F
    public float getVolume() {
            r0 = this;
            z3.F r0 = r0.f86971a
            float r0 = r0.getVolume()
            return r0
    }

    @Override // p509z3.F
    public void h0() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.h0()
            return
    }

    @Override // p509z3.F
    public void j(float r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.j(r1)
            return
    }

    @Override // p509z3.F
    public void l() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.l()
            return
    }

    @Override // p509z3.F
    public void n() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.n()
            return
    }

    @Override // p509z3.F
    public void o(int r1, boolean r2) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.o(r1, r2)
            return
    }

    @Override // p509z3.F
    @java.lang.Deprecated
    public void p() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.p()
            return
    }

    @Override // p509z3.F
    public void pause() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.pause()
            return
    }

    @Override // p509z3.F
    public void play() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.play()
            return
    }

    @Override // p509z3.F
    public void prepare() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.prepare()
            return
    }

    @Override // p509z3.F
    public void q(int r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.q(r1)
            return
    }

    @Override // p509z3.F
    public void r(p509z3.C7059w r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.r(r1)
            return
    }

    @Override // p509z3.F
    public void seekTo(int r1, long r2) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.seekTo(r1, r2)
            return
    }

    @Override // p509z3.F
    public void seekTo(long r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.seekTo(r1)
            return
    }

    @Override // p509z3.F
    public void seekToDefaultPosition() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.seekToDefaultPosition()
            return
    }

    @Override // p509z3.F
    public void seekToDefaultPosition(int r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.seekToDefaultPosition(r1)
            return
    }

    @Override // p509z3.F
    public void setRepeatMode(int r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.setRepeatMode(r1)
            return
    }

    @Override // p509z3.F
    public void setShuffleModeEnabled(boolean r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.setShuffleModeEnabled(r1)
            return
    }

    @Override // p509z3.F
    public void setVideoSurface(android.view.Surface r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.setVideoSurface(r1)
            return
    }

    @Override // p509z3.F
    public void setVolume(float r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.setVolume(r1)
            return
    }

    @Override // p509z3.F
    public void stop() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.stop()
            return
    }

    @Override // p509z3.F
    public void t(int r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.t(r1)
            return
    }

    @Override // p509z3.F
    public final void u(p509z3.C7043f r1, boolean r2) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.u(r1, r2)
            return
    }

    @Override // p509z3.F
    public void w() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.w()
            return
    }

    @Override // p509z3.F
    public void x() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.x()
            return
    }

    @Override // p509z3.F
    public void y() {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.y()
            return
    }

    @Override // p509z3.F
    public void z(int r1) {
            r0 = this;
            z3.F r0 = r0.f86971a
            r0.z(r1)
            return
    }
}
