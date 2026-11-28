package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.PlaybackParameters;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface AudioSink {
    public static final long CURRENT_POSITION_NOT_SET = Long.MIN_VALUE;

    /* JADX INFO: compiled from: MusicApp */
    public static final class ConfigurationException extends Exception {
        public ConfigurationException(Throwable th2) {
            super(th2);
        }

        public ConfigurationException(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InitializationException extends Exception {
        public final int audioTrackState;

        /* JADX WARN: Illegal instructions before constructor call */
        public InitializationException(int i10, int i11, int i12, int i13) {
            StringBuilder sbD = A.e.d("AudioTrack init failed: ", i10, ", Config(", i11, ", ");
            sbD.append(i12);
            sbD.append(", ");
            sbD.append(i13);
            sbD.append(")");
            super(sbD.toString());
            this.audioTrackState = i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onAudioSessionId(int i10);

        void onDeviceWithLowerSampleRate(int i10, int i11);

        void onPositionDiscontinuity();

        void onUnderrun(int i10, long j10, long j11);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class WriteException extends Exception {
        public final int errorCode;

        public WriteException(int i10) {
            super(F9.c.a(i10, "AudioTrack write failed: "));
            this.errorCode = i10;
        }
    }

    void configure(int i10, int i11, int i12, int i13, int[] iArr, int i14, int i15) throws ConfigurationException;

    void disableTunneling();

    void enableTunnelingV21(int i10);

    void flush();

    long getCurrentPositionUs(boolean z10);

    PlaybackParameters getPlaybackParameters();

    boolean handleBuffer(ByteBuffer byteBuffer, long j10) throws WriteException, InitializationException;

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEnded();

    void pause();

    void play();

    void playToEndOfStream() throws WriteException;

    void reset();

    void setAudioAttributes(AudioAttributes audioAttributes);

    void setAudioSessionId(int i10);

    void setAuxEffectInfo(AuxEffectInfo auxEffectInfo);

    void setListener(Listener listener);

    void setPlaybackParameters(PlaybackParameters playbackParameters);

    void setVolume(float f10);

    boolean supportsOutput(int i10, int i11);
}
