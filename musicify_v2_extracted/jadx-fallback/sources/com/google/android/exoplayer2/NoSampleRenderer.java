package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class NoSampleRenderer implements com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities {
    private com.google.android.exoplayer2.RendererConfiguration configuration;
    private int index;
    private int state;
    private com.google.android.exoplayer2.source.SampleStream stream;
    private boolean streamIsFinal;

    public NoSampleRenderer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void disable() {
            r3 = this;
            int r0 = r3.state
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L7
            goto L8
        L7:
            r2 = r1
        L8:
            com.google.android.exoplayer2.util.Assertions.checkState(r2)
            r3.state = r1
            r0 = 0
            r3.stream = r0
            r3.streamIsFinal = r1
            r3.onDisabled()
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void enable(com.google.android.exoplayer2.RendererConfiguration r1, com.google.android.exoplayer2.Format[] r2, com.google.android.exoplayer2.source.SampleStream r3, long r4, long r6, boolean r8, long r9) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            int r4 = r0.state
            r5 = 1
            if (r4 != 0) goto L7
            r4 = r5
            goto L8
        L7:
            r4 = 0
        L8:
            com.google.android.exoplayer2.util.Assertions.checkState(r4)
            r0.configuration = r1
            r0.state = r5
            r0.onEnabled(r8)
            r0.replaceStream(r2, r3, r9)
            r0.onPositionReset(r6, r8)
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final com.google.android.exoplayer2.RendererCapabilities getCapabilities() {
            r0 = this;
            return r0
    }

    public final com.google.android.exoplayer2.RendererConfiguration getConfiguration() {
            r0 = this;
            com.google.android.exoplayer2.RendererConfiguration r0 = r0.configuration
            return r0
    }

    public final int getIndex() {
            r0 = this;
            int r0 = r0.index
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public com.google.android.exoplayer2.util.MediaClock getMediaClock() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public long getReadingPositionUs() {
            r2 = this;
            r0 = -9223372036854775808
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final int getState() {
            r0 = this;
            int r0 = r0.state
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final com.google.android.exoplayer2.source.SampleStream getStream() {
            r0 = this;
            com.google.android.exoplayer2.source.SampleStream r0 = r0.stream
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public final int getTrackType() {
            r0 = this;
            r0 = 6
            return r0
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int r1, java.lang.Object r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean hasReadStreamToEnd() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean isCurrentStreamFinal() {
            r0 = this;
            boolean r0 = r0.streamIsFinal
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void maybeThrowStreamError() throws java.io.IOException {
            r0 = this;
            return
    }

    public void onDisabled() {
            r0 = this;
            return
    }

    public void onEnabled(boolean r1) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    public void onPositionReset(long r1, boolean r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    public void onRendererOffsetChanged(long r1) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    public void onReset() {
            r0 = this;
            return
    }

    public void onStarted() throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    public void onStopped() throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void replaceStream(com.google.android.exoplayer2.Format[] r1, com.google.android.exoplayer2.source.SampleStream r2, long r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            boolean r1 = r0.streamIsFinal
            r1 = r1 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r1)
            r0.stream = r2
            r0.onRendererOffsetChanged(r3)
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void reset() {
            r1 = this;
            int r0 = r1.state
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.onReset()
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void resetPosition(long r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            r0 = 0
            r1.streamIsFinal = r0
            r1.onPositionReset(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void setCurrentStreamFinal() {
            r1 = this;
            r0 = 1
            r1.streamIsFinal = r0
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void setIndex(int r1) {
            r0 = this;
            r0.index = r1
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void start() throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            int r0 = r2.state
            r1 = 1
            if (r0 != r1) goto L6
            goto L7
        L6:
            r1 = 0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkState(r1)
            r0 = 2
            r2.state = r0
            r2.onStarted()
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void stop() throws com.google.android.exoplayer2.ExoPlaybackException {
            r3 = this;
            int r0 = r3.state
            r1 = 2
            r2 = 1
            if (r0 != r1) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = 0
        L9:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r3.state = r2
            r3.onStopped()
            return
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int supportsFormat(com.google.android.exoplayer2.Format r1) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            r0 = 0
            int r0 = com.google.android.exoplayer2.RendererCapabilities.create(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int supportsMixedMimeTypeAdaptation() throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            r0 = 0
            return r0
    }
}
