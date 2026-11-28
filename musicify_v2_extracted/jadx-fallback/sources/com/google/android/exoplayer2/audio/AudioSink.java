package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface AudioSink {
    public static final long CURRENT_POSITION_NOT_SET = Long.MIN_VALUE;

    /* JADX INFO: compiled from: MusicApp */
    public static final class ConfigurationException extends java.lang.Exception {
        public ConfigurationException(java.lang.String r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public ConfigurationException(java.lang.Throwable r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InitializationException extends java.lang.Exception {
        public final int audioTrackState;

        public InitializationException(int r4, int r5, int r6, int r7) {
                r3 = this;
                java.lang.String r0 = "AudioTrack init failed: "
                java.lang.String r1 = ", Config("
                java.lang.String r2 = ", "
                java.lang.StringBuilder r5 = A.e.d(r0, r4, r1, r5, r2)
                r5.append(r6)
                r5.append(r2)
                r5.append(r7)
                java.lang.String r6 = ")"
                r5.append(r6)
                java.lang.String r5 = r5.toString()
                r3.<init>(r5)
                r3.audioTrackState = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onAudioSessionId(int r1);

        void onDeviceWithLowerSampleRate(int r1, int r2);

        void onPositionDiscontinuity();

        void onUnderrun(int r1, long r2, long r4);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class WriteException extends java.lang.Exception {
        public final int errorCode;

        public WriteException(int r2) {
                r1 = this;
                java.lang.String r0 = "AudioTrack write failed: "
                java.lang.String r0 = F9.c.a(r2, r0)
                r1.<init>(r0)
                r1.errorCode = r2
                return
        }
    }

    void configure(int r1, int r2, int r3, int r4, int[] r5, int r6, int r7) throws com.google.android.exoplayer2.audio.AudioSink.ConfigurationException;

    void disableTunneling();

    void enableTunnelingV21(int r1);

    void flush();

    long getCurrentPositionUs(boolean r1);

    com.google.android.exoplayer2.PlaybackParameters getPlaybackParameters();

    boolean handleBuffer(java.nio.ByteBuffer r1, long r2) throws com.google.android.exoplayer2.audio.AudioSink.InitializationException, com.google.android.exoplayer2.audio.AudioSink.WriteException;

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEnded();

    void pause();

    void play();

    void playToEndOfStream() throws com.google.android.exoplayer2.audio.AudioSink.WriteException;

    void reset();

    void setAudioAttributes(com.google.android.exoplayer2.audio.AudioAttributes r1);

    void setAudioSessionId(int r1);

    void setAuxEffectInfo(com.google.android.exoplayer2.audio.AuxEffectInfo r1);

    void setListener(com.google.android.exoplayer2.audio.AudioSink.Listener r1);

    void setPlaybackParameters(com.google.android.exoplayer2.PlaybackParameters r1);

    void setVolume(float r1);

    boolean supportsOutput(int r1, int r2);
}
