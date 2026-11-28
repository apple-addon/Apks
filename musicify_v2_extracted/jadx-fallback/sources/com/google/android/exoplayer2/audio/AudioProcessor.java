package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface AudioProcessor {
    public static final java.nio.ByteBuffer EMPTY_BUFFER = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class AudioFormat {
        public static final com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat NOT_SET = null;
        public final int bytesPerFrame;
        public final int channelCount;
        public final int encoding;
        public final int sampleRate;

        static {
                com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = new com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat
                r1 = -1
                r0.<init>(r1, r1, r1)
                com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat.NOT_SET = r0
                return
        }

        public AudioFormat(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.sampleRate = r1
                r0.channelCount = r2
                r0.encoding = r3
                boolean r1 = com.google.android.exoplayer2.util.Util.isEncodingLinearPcm(r3)
                if (r1 == 0) goto L14
                int r1 = com.google.android.exoplayer2.util.Util.getPcmFrameSize(r3, r2)
                goto L15
            L14:
                r1 = -1
            L15:
                r0.bytesPerFrame = r1
                return
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AudioFormat[sampleRate="
                r0.<init>(r1)
                int r1 = r2.sampleRate
                r0.append(r1)
                java.lang.String r1 = ", channelCount="
                r0.append(r1)
                int r1 = r2.channelCount
                r0.append(r1)
                java.lang.String r1 = ", encoding="
                r0.append(r1)
                int r2 = r2.encoding
                r1 = 93
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class UnhandledAudioFormatException extends java.lang.Exception {
        public UnhandledAudioFormatException(com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat r3) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Unhandled format: "
                r0.<init>(r1)
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r2.<init>(r3)
                return
        }
    }

    static {
            r0 = 0
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocateDirect(r0)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r0 = r0.order(r1)
            com.google.android.exoplayer2.audio.AudioProcessor.EMPTY_BUFFER = r0
            return
    }

    com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat configure(com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat r1) throws com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException;

    void flush();

    java.nio.ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(java.nio.ByteBuffer r1);

    void reset();
}
