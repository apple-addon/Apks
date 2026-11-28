package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseRenderer implements com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities {
    private com.google.android.exoplayer2.RendererConfiguration configuration;
    private final com.google.android.exoplayer2.FormatHolder formatHolder;
    private int index;
    private long readingPositionUs;
    private int state;
    private com.google.android.exoplayer2.source.SampleStream stream;
    private com.google.android.exoplayer2.Format[] streamFormats;
    private boolean streamIsFinal;
    private long streamOffsetUs;
    private boolean throwRendererExceptionIsExecuting;
    private final int trackType;

    public BaseRenderer(int r3) {
            r2 = this;
            r2.<init>()
            r2.trackType = r3
            com.google.android.exoplayer2.FormatHolder r3 = new com.google.android.exoplayer2.FormatHolder
            r3.<init>()
            r2.formatHolder = r3
            r0 = -9223372036854775808
            r2.readingPositionUs = r0
            return
    }

    public static boolean supportsFormatDrm(com.google.android.exoplayer2.drm.DrmSessionManager<?> r0, com.google.android.exoplayer2.drm.DrmInitData r1) {
            if (r1 != 0) goto L4
            r0 = 1
            return r0
        L4:
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            boolean r0 = r0.canAcquireSession(r1)
            return r0
    }

    public final com.google.android.exoplayer2.ExoPlaybackException createRendererException(java.lang.Exception r3, com.google.android.exoplayer2.Format r4) {
            r2 = this;
            if (r4 == 0) goto L1b
            boolean r0 = r2.throwRendererExceptionIsExecuting
            if (r0 != 0) goto L1b
            r0 = 1
            r2.throwRendererExceptionIsExecuting = r0
            r0 = 0
            int r1 = r2.supportsFormat(r4)     // Catch: java.lang.Throwable -> L15 com.google.android.exoplayer2.ExoPlaybackException -> L19
            int r1 = com.google.android.exoplayer2.RendererCapabilities.getFormatSupport(r1)     // Catch: java.lang.Throwable -> L15 com.google.android.exoplayer2.ExoPlaybackException -> L19
            r2.throwRendererExceptionIsExecuting = r0
            goto L1c
        L15:
            r3 = move-exception
            r2.throwRendererExceptionIsExecuting = r0
            throw r3
        L19:
            r2.throwRendererExceptionIsExecuting = r0
        L1b:
            r1 = 4
        L1c:
            int r2 = r2.getIndex()
            com.google.android.exoplayer2.ExoPlaybackException r2 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r3, r2, r4, r1)
            return r2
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
            com.google.android.exoplayer2.FormatHolder r0 = r3.formatHolder
            r0.clear()
            r3.state = r1
            r0 = 0
            r3.stream = r0
            r3.streamFormats = r0
            r3.streamIsFinal = r1
            r3.onDisabled()
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void enable(com.google.android.exoplayer2.RendererConfiguration r3, com.google.android.exoplayer2.Format[] r4, com.google.android.exoplayer2.source.SampleStream r5, long r6, long r8, boolean r10, long r11) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            int r0 = r2.state
            r1 = 1
            if (r0 != 0) goto L7
            r0 = r1
            goto L8
        L7:
            r0 = 0
        L8:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r2.configuration = r3
            r2.state = r1
            r2.onEnabled(r10)
            r2.invalidatePeriodId(r5, r6)
            r2.replaceStream(r4, r5, r11)
            r2.onPositionReset(r8, r10)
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

    public final com.google.android.exoplayer2.FormatHolder getFormatHolder() {
            r1 = this;
            com.google.android.exoplayer2.FormatHolder r0 = r1.formatHolder
            r0.clear()
            com.google.android.exoplayer2.FormatHolder r1 = r1.formatHolder
            return r1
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
    public final long getReadingPositionUs() {
            r2 = this;
            long r0 = r2.readingPositionUs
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

    public final com.google.android.exoplayer2.Format[] getStreamFormats() {
            r0 = this;
            com.google.android.exoplayer2.Format[] r0 = r0.streamFormats
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public final int getTrackType() {
            r0 = this;
            int r0 = r0.trackType
            return r0
    }

    public final <T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> com.google.android.exoplayer2.drm.DrmSession<T> getUpdatedSourceDrmSession(com.google.android.exoplayer2.Format r3, com.google.android.exoplayer2.Format r4, com.google.android.exoplayer2.drm.DrmSessionManager<T> r5, com.google.android.exoplayer2.drm.DrmSession<T> r6) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            com.google.android.exoplayer2.drm.DrmInitData r0 = r4.drmInitData
            r1 = 0
            if (r3 != 0) goto L7
            r3 = r1
            goto L9
        L7:
            com.google.android.exoplayer2.drm.DrmInitData r3 = r3.drmInitData
        L9:
            boolean r3 = com.google.android.exoplayer2.util.Util.areEqual(r0, r3)
            if (r3 == 0) goto L10
            return r6
        L10:
            com.google.android.exoplayer2.drm.DrmInitData r3 = r4.drmInitData
            if (r3 == 0) goto L33
            if (r5 == 0) goto L27
            android.os.Looper r2 = android.os.Looper.myLooper()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            android.os.Looper r2 = (android.os.Looper) r2
            com.google.android.exoplayer2.drm.DrmInitData r3 = r4.drmInitData
            com.google.android.exoplayer2.drm.DrmSession r1 = r5.acquireSession(r2, r3)
            goto L33
        L27:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r5 = "Media requires a DrmSessionManager"
            r3.<init>(r5)
            com.google.android.exoplayer2.ExoPlaybackException r2 = r2.createRendererException(r3, r4)
            throw r2
        L33:
            if (r6 == 0) goto L38
            r6.release()
        L38:
            return r1
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int r1, java.lang.Object r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean hasReadStreamToEnd() {
            r4 = this;
            long r0 = r4.readingPositionUs
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto La
            r4 = 1
            return r4
        La:
            r4 = 0
            return r4
    }

    public void invalidatePeriodId(com.google.android.exoplayer2.source.SampleStream r1, long r2) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean isCurrentStreamFinal() {
            r0 = this;
            boolean r0 = r0.streamIsFinal
            return r0
    }

    public final boolean isSourceReady() {
            r1 = this;
            boolean r0 = r1.hasReadStreamToEnd()
            if (r0 == 0) goto L9
            boolean r1 = r1.streamIsFinal
            return r1
        L9:
            com.google.android.exoplayer2.source.SampleStream r1 = r1.stream
            if (r1 == 0) goto L15
            boolean r1 = r1.isReady()
            if (r1 == 0) goto L15
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void maybeThrowStreamError() throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.SampleStream r0 = r0.stream
            r0.maybeThrowError()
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

    public void onStreamChanged(com.google.android.exoplayer2.Format[] r1, long r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    public final int readSource(com.google.android.exoplayer2.FormatHolder r5, com.google.android.exoplayer2.decoder.DecoderInputBuffer r6, boolean r7) {
            r4 = this;
            com.google.android.exoplayer2.source.SampleStream r0 = r4.stream
            int r7 = r0.readData(r5, r6, r7)
            r0 = -4
            if (r7 != r0) goto L2a
            boolean r5 = r6.isEndOfStream()
            if (r5 == 0) goto L1a
            r5 = -9223372036854775808
            r4.readingPositionUs = r5
            boolean r4 = r4.streamIsFinal
            if (r4 == 0) goto L18
            return r0
        L18:
            r4 = -3
            return r4
        L1a:
            long r0 = r6.timeUs
            long r2 = r4.streamOffsetUs
            long r0 = r0 + r2
            r6.timeUs = r0
            long r5 = r4.readingPositionUs
            long r5 = java.lang.Math.max(r5, r0)
            r4.readingPositionUs = r5
            return r7
        L2a:
            r6 = -5
            if (r7 != r6) goto L43
            com.google.android.exoplayer2.Format r6 = r5.format
            long r0 = r6.subsampleOffsetUs
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L43
            long r2 = r4.streamOffsetUs
            long r0 = r0 + r2
            com.google.android.exoplayer2.Format r4 = r6.copyWithSubsampleOffsetUs(r0)
            r5.format = r4
        L43:
            return r7
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void replaceStream(com.google.android.exoplayer2.Format[] r2, com.google.android.exoplayer2.source.SampleStream r3, long r4) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            boolean r0 = r1.streamIsFinal
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.stream = r3
            r1.readingPositionUs = r4
            r1.streamFormats = r2
            r1.streamOffsetUs = r4
            r1.onStreamChanged(r2, r4)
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
            com.google.android.exoplayer2.FormatHolder r0 = r1.formatHolder
            r0.clear()
            r1.onReset()
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final void resetPosition(long r2) throws com.google.android.exoplayer2.ExoPlaybackException {
            r1 = this;
            r0 = 0
            r1.streamIsFinal = r0
            r1.readingPositionUs = r2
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

    public int skipSource(long r4) {
            r3 = this;
            com.google.android.exoplayer2.source.SampleStream r0 = r3.stream
            long r1 = r3.streamOffsetUs
            long r4 = r4 - r1
            int r3 = r0.skipData(r4)
            return r3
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
    public int supportsMixedMimeTypeAdaptation() throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            r0 = 0
            return r0
    }
}
