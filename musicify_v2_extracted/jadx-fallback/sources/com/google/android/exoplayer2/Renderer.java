package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Renderer extends com.google.android.exoplayer2.PlayerMessage.Target {
    public static final int STATE_DISABLED = 0;
    public static final int STATE_ENABLED = 1;
    public static final int STATE_STARTED = 2;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface State {
    }

    void disable();

    void enable(com.google.android.exoplayer2.RendererConfiguration r1, com.google.android.exoplayer2.Format[] r2, com.google.android.exoplayer2.source.SampleStream r3, long r4, long r6, boolean r8, long r9) throws com.google.android.exoplayer2.ExoPlaybackException;

    com.google.android.exoplayer2.RendererCapabilities getCapabilities();

    com.google.android.exoplayer2.util.MediaClock getMediaClock();

    long getReadingPositionUs();

    int getState();

    com.google.android.exoplayer2.source.SampleStream getStream();

    int getTrackType();

    boolean hasReadStreamToEnd();

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void maybeThrowStreamError() throws java.io.IOException;

    void render(long r1, long r3) throws com.google.android.exoplayer2.ExoPlaybackException;

    void replaceStream(com.google.android.exoplayer2.Format[] r1, com.google.android.exoplayer2.source.SampleStream r2, long r3) throws com.google.android.exoplayer2.ExoPlaybackException;

    void reset();

    void resetPosition(long r1) throws com.google.android.exoplayer2.ExoPlaybackException;

    void setCurrentStreamFinal();

    void setIndex(int r1);

    default void setOperatingRate(float r1) throws com.google.android.exoplayer2.ExoPlaybackException {
            r0 = this;
            return
    }

    void start() throws com.google.android.exoplayer2.ExoPlaybackException;

    void stop() throws com.google.android.exoplayer2.ExoPlaybackException;
}
