package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class DefaultMediaClock implements com.google.android.exoplayer2.util.MediaClock {
    private boolean isUsingStandaloneClock;
    private final com.google.android.exoplayer2.DefaultMediaClock.PlaybackParameterListener listener;
    private com.google.android.exoplayer2.util.MediaClock rendererClock;
    private com.google.android.exoplayer2.Renderer rendererClockSource;
    private final com.google.android.exoplayer2.util.StandaloneMediaClock standaloneClock;
    private boolean standaloneClockIsStarted;

    /* JADX INFO: compiled from: MusicApp */
    public interface PlaybackParameterListener {
        void onPlaybackParametersChanged(com.google.android.exoplayer2.PlaybackParameters r1);
    }

    public DefaultMediaClock(com.google.android.exoplayer2.DefaultMediaClock.PlaybackParameterListener r1, com.google.android.exoplayer2.util.Clock r2) {
            r0 = this;
            r0.<init>()
            r0.listener = r1
            com.google.android.exoplayer2.util.StandaloneMediaClock r1 = new com.google.android.exoplayer2.util.StandaloneMediaClock
            r1.<init>(r2)
            r0.standaloneClock = r1
            r1 = 1
            r0.isUsingStandaloneClock = r1
            return
    }

    private boolean shouldUseStandaloneClock(boolean r2) {
            r1 = this;
            com.google.android.exoplayer2.Renderer r0 = r1.rendererClockSource
            if (r0 == 0) goto L1f
            boolean r0 = r0.isEnded()
            if (r0 != 0) goto L1f
            com.google.android.exoplayer2.Renderer r0 = r1.rendererClockSource
            boolean r0 = r0.isReady()
            if (r0 != 0) goto L1d
            if (r2 != 0) goto L1f
            com.google.android.exoplayer2.Renderer r1 = r1.rendererClockSource
            boolean r1 = r1.hasReadStreamToEnd()
            if (r1 == 0) goto L1d
            goto L1f
        L1d:
            r1 = 0
            return r1
        L1f:
            r1 = 1
            return r1
    }

    private void syncClocks(boolean r5) {
            r4 = this;
            boolean r5 = r4.shouldUseStandaloneClock(r5)
            if (r5 == 0) goto L13
            r5 = 1
            r4.isUsingStandaloneClock = r5
            boolean r5 = r4.standaloneClockIsStarted
            if (r5 == 0) goto L5a
            com.google.android.exoplayer2.util.StandaloneMediaClock r4 = r4.standaloneClock
            r4.start()
            return
        L13:
            com.google.android.exoplayer2.util.MediaClock r5 = r4.rendererClock
            long r0 = r5.getPositionUs()
            boolean r5 = r4.isUsingStandaloneClock
            if (r5 == 0) goto L39
            com.google.android.exoplayer2.util.StandaloneMediaClock r5 = r4.standaloneClock
            long r2 = r5.getPositionUs()
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 >= 0) goto L2d
            com.google.android.exoplayer2.util.StandaloneMediaClock r4 = r4.standaloneClock
            r4.stop()
            return
        L2d:
            r5 = 0
            r4.isUsingStandaloneClock = r5
            boolean r5 = r4.standaloneClockIsStarted
            if (r5 == 0) goto L39
            com.google.android.exoplayer2.util.StandaloneMediaClock r5 = r4.standaloneClock
            r5.start()
        L39:
            com.google.android.exoplayer2.util.StandaloneMediaClock r5 = r4.standaloneClock
            r5.resetPosition(r0)
            com.google.android.exoplayer2.util.MediaClock r5 = r4.rendererClock
            com.google.android.exoplayer2.PlaybackParameters r5 = r5.getPlaybackParameters()
            com.google.android.exoplayer2.util.StandaloneMediaClock r0 = r4.standaloneClock
            com.google.android.exoplayer2.PlaybackParameters r0 = r0.getPlaybackParameters()
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L5a
            com.google.android.exoplayer2.util.StandaloneMediaClock r0 = r4.standaloneClock
            r0.setPlaybackParameters(r5)
            com.google.android.exoplayer2.DefaultMediaClock$PlaybackParameterListener r4 = r4.listener
            r4.onPlaybackParametersChanged(r5)
        L5a:
            return
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public com.google.android.exoplayer2.PlaybackParameters getPlaybackParameters() {
            r1 = this;
            com.google.android.exoplayer2.util.MediaClock r0 = r1.rendererClock
            if (r0 == 0) goto L9
            com.google.android.exoplayer2.PlaybackParameters r1 = r0.getPlaybackParameters()
            return r1
        L9:
            com.google.android.exoplayer2.util.StandaloneMediaClock r1 = r1.standaloneClock
            com.google.android.exoplayer2.PlaybackParameters r1 = r1.getPlaybackParameters()
            return r1
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public long getPositionUs() {
            r2 = this;
            boolean r0 = r2.isUsingStandaloneClock
            if (r0 == 0) goto Lb
            com.google.android.exoplayer2.util.StandaloneMediaClock r2 = r2.standaloneClock
            long r0 = r2.getPositionUs()
            return r0
        Lb:
            com.google.android.exoplayer2.util.MediaClock r2 = r2.rendererClock
            long r0 = r2.getPositionUs()
            return r0
    }

    public void onRendererDisabled(com.google.android.exoplayer2.Renderer r2) {
            r1 = this;
            com.google.android.exoplayer2.Renderer r0 = r1.rendererClockSource
            if (r2 != r0) goto Lc
            r2 = 0
            r1.rendererClock = r2
            r1.rendererClockSource = r2
            r2 = 1
            r1.isUsingStandaloneClock = r2
        Lc:
            return
    }

    public void onRendererEnabled(com.google.android.exoplayer2.Renderer r3) throws com.google.android.exoplayer2.ExoPlaybackException {
            r2 = this;
            com.google.android.exoplayer2.util.MediaClock r0 = r3.getMediaClock()
            if (r0 == 0) goto L1a
            com.google.android.exoplayer2.util.MediaClock r1 = r2.rendererClock
            if (r0 == r1) goto L1a
            if (r1 == 0) goto Ld
            return
        Ld:
            r2.rendererClock = r0
            r2.rendererClockSource = r3
            com.google.android.exoplayer2.util.StandaloneMediaClock r2 = r2.standaloneClock
            com.google.android.exoplayer2.PlaybackParameters r2 = r2.getPlaybackParameters()
            r0.setPlaybackParameters(r2)
        L1a:
            return
    }

    public void resetPosition(long r1) {
            r0 = this;
            com.google.android.exoplayer2.util.StandaloneMediaClock r0 = r0.standaloneClock
            r0.resetPosition(r1)
            return
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    public void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r2) {
            r1 = this;
            com.google.android.exoplayer2.util.MediaClock r0 = r1.rendererClock
            if (r0 == 0) goto Ld
            r0.setPlaybackParameters(r2)
            com.google.android.exoplayer2.util.MediaClock r2 = r1.rendererClock
            com.google.android.exoplayer2.PlaybackParameters r2 = r2.getPlaybackParameters()
        Ld:
            com.google.android.exoplayer2.util.StandaloneMediaClock r1 = r1.standaloneClock
            r1.setPlaybackParameters(r2)
            return
    }

    public void start() {
            r1 = this;
            r0 = 1
            r1.standaloneClockIsStarted = r0
            com.google.android.exoplayer2.util.StandaloneMediaClock r1 = r1.standaloneClock
            r1.start()
            return
    }

    public void stop() {
            r1 = this;
            r0 = 0
            r1.standaloneClockIsStarted = r0
            com.google.android.exoplayer2.util.StandaloneMediaClock r1 = r1.standaloneClock
            r1.stop()
            return
    }

    public long syncAndGetPositionUs(boolean r1) {
            r0 = this;
            r0.syncClocks(r1)
            long r0 = r0.getPositionUs()
            return r0
    }
}
