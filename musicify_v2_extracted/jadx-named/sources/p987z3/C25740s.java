package p987z3;

import android.os.Looper;
import android.view.Surface;
import java.util.IdentityHashMap;
import java.util.List;
import p025B3.C0229a;
import p025B3.C0231c;
import p196J4.BinderC2721i4;

/* JADX INFO: renamed from: z3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C25740s implements InterfaceC25705F {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25705F f88906a;

    /* JADX INFO: renamed from: b */
    public final IdentityHashMap<InterfaceC25705F.c, a> f88907b = new IdentityHashMap<>();

    /* JADX INFO: renamed from: z3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC25705F.c {

        /* JADX INFO: renamed from: a */
        public final C25740s f88908a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC25705F.c f88909b;

        public a(C25740s c25740s, InterfaceC25705F.c cVar) {
            this.f88908a = c25740s;
            this.f88909b = cVar;
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onAudioAttributesChanged(C25727f c25727f) {
            this.f88909b.onAudioAttributesChanged(c25727f);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onAudioSessionIdChanged(int i10) {
            this.f88909b.onAudioSessionIdChanged(i10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onAvailableCommandsChanged(InterfaceC25705F.a aVar) {
            this.f88909b.onAvailableCommandsChanged(aVar);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onCues(List<C0229a> list) {
            this.f88909b.onCues(list);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onDeviceInfoChanged(C25736o c25736o) {
            this.f88909b.onDeviceInfoChanged(c25736o);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onDeviceVolumeChanged(int i10, boolean z10) {
            this.f88909b.onDeviceVolumeChanged(i10, z10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onEvents(InterfaceC25705F interfaceC25705F, InterfaceC25705F.b bVar) {
            this.f88909b.onEvents(this.f88908a, bVar);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onIsLoadingChanged(boolean z10) {
            this.f88909b.onIsLoadingChanged(z10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onIsPlayingChanged(boolean z10) {
            this.f88909b.onIsPlayingChanged(z10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onLoadingChanged(boolean z10) {
            this.f88909b.onIsLoadingChanged(z10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMaxSeekToPreviousPositionChanged(long j10) {
            this.f88909b.onMaxSeekToPreviousPositionChanged(j10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaItemTransition(C25744w c25744w, int i10) {
            this.f88909b.onMediaItemTransition(c25744w, i10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaMetadataChanged(C25746y c25746y) {
            this.f88909b.onMediaMetadataChanged(c25746y);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onMetadata(C25747z c25747z) {
            this.f88909b.onMetadata(c25747z);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlayWhenReadyChanged(boolean z10, int i10) {
            this.f88909b.onPlayWhenReadyChanged(z10, i10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlaybackParametersChanged(C25704E c25704e) {
            this.f88909b.onPlaybackParametersChanged(c25704e);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlaybackStateChanged(int i10) {
            this.f88909b.onPlaybackStateChanged(i10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlaybackSuppressionReasonChanged(int i10) {
            this.f88909b.onPlaybackSuppressionReasonChanged(i10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlayerError(C25703D c25703d) {
            this.f88909b.onPlayerError(c25703d);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlayerErrorChanged(C25703D c25703d) {
            this.f88909b.onPlayerErrorChanged(c25703d);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlayerStateChanged(boolean z10, int i10) {
            this.f88909b.onPlayerStateChanged(z10, i10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPlaylistMetadataChanged(C25746y c25746y) {
            this.f88909b.onPlaylistMetadataChanged(c25746y);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPositionDiscontinuity(int i10) {
            this.f88909b.onPositionDiscontinuity(i10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onRenderedFirstFrame() {
            this.f88909b.onRenderedFirstFrame();
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onRepeatModeChanged(int i10) {
            this.f88909b.onRepeatModeChanged(i10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onSeekBackIncrementChanged(long j10) {
            this.f88909b.onSeekBackIncrementChanged(j10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onSeekForwardIncrementChanged(long j10) {
            this.f88909b.onSeekForwardIncrementChanged(j10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onShuffleModeEnabledChanged(boolean z10) {
            this.f88909b.onShuffleModeEnabledChanged(z10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onSkipSilenceEnabledChanged(boolean z10) {
            this.f88909b.onSkipSilenceEnabledChanged(z10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onSurfaceSizeChanged(int i10, int i11) {
            this.f88909b.onSurfaceSizeChanged(i10, i11);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onTimelineChanged(AbstractC25712M abstractC25712M, int i10) {
            this.f88909b.onTimelineChanged(abstractC25712M, i10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onTrackSelectionParametersChanged(C25715P c25715p) {
            this.f88909b.onTrackSelectionParametersChanged(c25715p);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onTracksChanged(C25716Q c25716q) {
            this.f88909b.onTracksChanged(c25716q);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onVideoSizeChanged(C25721W c25721w) {
            this.f88909b.onVideoSizeChanged(c25721w);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onVolumeChanged(float f10) {
            this.f88909b.onVolumeChanged(f10);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onCues(C0231c c0231c) {
            this.f88909b.onCues(c0231c);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onPositionDiscontinuity(InterfaceC25705F.d dVar, InterfaceC25705F.d dVar2, int i10) {
            this.f88909b.onPositionDiscontinuity(dVar, dVar2, i10);
        }
    }

    public C25740s(InterfaceC25705F interfaceC25705F) {
        this.f88906a = interfaceC25705F;
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: C */
    public C0231c mo4072C() {
        return this.f88906a.mo4072C();
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: D */
    public void mo4073D(boolean z10) {
        this.f88906a.mo4073D(z10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: E */
    public void mo4074E(C25746y c25746y) {
        this.f88906a.mo4074E(c25746y);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: F */
    public void mo4075F() {
        this.f88906a.mo4075F();
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: G */
    public void mo4076G() {
        this.f88906a.mo4076G();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: H */
    public C25715P mo4077H() {
        return this.f88906a.mo4077H();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: I */
    public void mo4078I() {
        this.f88906a.mo4078I();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: M */
    public void mo4082M(C25715P c25715p) {
        this.f88906a.mo4082M(c25715p);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: P */
    public void mo4085P(C25744w c25744w, int i10) {
        this.f88906a.mo4085P(c25744w, i10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: R */
    public void mo4087R(int i10, int i11) {
        this.f88906a.mo4087R(i10, i11);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: S */
    public void mo4088S(C25744w c25744w) {
        this.f88906a.mo4088S(c25744w);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: W */
    public void mo4092W(C25744w c25744w, long j10) {
        this.f88906a.mo4092W(c25744w, j10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: a0 */
    public void mo4097a0(int i10, int i11) {
        this.f88906a.mo4097a0(i10, i11);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: c0 */
    public void mo4101c0(List<C25744w> list) {
        this.f88906a.mo4101c0(list);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: d0 */
    public boolean mo4103d0() {
        return this.f88906a.mo4103d0();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: e */
    public final boolean mo4104e() {
        return this.f88906a.mo4104e();
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: e0 */
    public void mo4105e0(int i10) {
        this.f88906a.mo4105e0(i10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: f0 */
    public void mo4107f0(BinderC2721i4.g gVar) {
        this.f88906a.mo4107f0(gVar);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: g0 */
    public void mo4109g0() {
        this.f88906a.mo4109g0();
    }

    @Override // p987z3.InterfaceC25705F
    public final Looper getApplicationLooper() {
        return this.f88906a.getApplicationLooper();
    }

    @Override // p987z3.InterfaceC25705F
    public float getVolume() {
        return this.f88906a.getVolume();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: h0 */
    public void mo4111h0() {
        this.f88906a.mo4111h0();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: j */
    public void mo4114j(float f10) {
        this.f88906a.mo4114j(f10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: l */
    public void mo4118l() {
        this.f88906a.mo4118l();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: n */
    public void mo4122n() {
        this.f88906a.mo4122n();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: o */
    public void mo4124o(int i10, boolean z10) {
        this.f88906a.mo4124o(i10, z10);
    }

    @Override // p987z3.InterfaceC25705F
    @Deprecated
    /* JADX INFO: renamed from: p */
    public void mo4125p() {
        this.f88906a.mo4125p();
    }

    @Override // p987z3.InterfaceC25705F
    public void pause() {
        this.f88906a.pause();
    }

    @Override // p987z3.InterfaceC25705F
    public void play() {
        this.f88906a.play();
    }

    @Override // p987z3.InterfaceC25705F
    public void prepare() {
        this.f88906a.prepare();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: q */
    public void mo4127q(int i10) {
        this.f88906a.mo4127q(i10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: r */
    public void mo4129r(C25744w c25744w) {
        this.f88906a.mo4129r(c25744w);
    }

    @Override // p987z3.InterfaceC25705F
    public void seekTo(long j10) {
        this.f88906a.seekTo(j10);
    }

    @Override // p987z3.InterfaceC25705F
    public void seekToDefaultPosition() {
        this.f88906a.seekToDefaultPosition();
    }

    @Override // p987z3.InterfaceC25705F
    public void setRepeatMode(int i10) {
        this.f88906a.setRepeatMode(i10);
    }

    @Override // p987z3.InterfaceC25705F
    public void setShuffleModeEnabled(boolean z10) {
        this.f88906a.setShuffleModeEnabled(z10);
    }

    @Override // p987z3.InterfaceC25705F
    public void setVideoSurface(Surface surface) {
        this.f88906a.setVideoSurface(surface);
    }

    @Override // p987z3.InterfaceC25705F
    public void setVolume(float f10) {
        this.f88906a.setVolume(f10);
    }

    @Override // p987z3.InterfaceC25705F
    public void stop() {
        this.f88906a.stop();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: t */
    public void mo4132t(int i10) {
        this.f88906a.mo4132t(i10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: u */
    public final void mo4133u(C25727f c25727f, boolean z10) {
        this.f88906a.mo4133u(c25727f, z10);
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: w */
    public void mo4135w() {
        this.f88906a.mo4135w();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: x */
    public void mo4136x() {
        this.f88906a.mo4136x();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: y */
    public void mo4137y() {
        this.f88906a.mo4137y();
    }

    @Override // p987z3.InterfaceC25705F
    /* JADX INFO: renamed from: z */
    public void mo4138z(int i10) {
        this.f88906a.mo4138z(i10);
    }

    @Override // p987z3.InterfaceC25705F
    public void seekTo(int i10, long j10) {
        this.f88906a.seekTo(i10, j10);
    }

    @Override // p987z3.InterfaceC25705F
    public void seekToDefaultPosition(int i10) {
        this.f88906a.seekToDefaultPosition(i10);
    }
}
