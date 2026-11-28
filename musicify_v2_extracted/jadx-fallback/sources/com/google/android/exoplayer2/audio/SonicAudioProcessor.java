package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SonicAudioProcessor implements com.google.android.exoplayer2.audio.AudioProcessor {
    private static final float CLOSE_THRESHOLD = 0.01f;
    public static final float MAXIMUM_PITCH = 8.0f;
    public static final float MAXIMUM_SPEED = 8.0f;
    public static final float MINIMUM_PITCH = 0.1f;
    public static final float MINIMUM_SPEED = 0.1f;
    private static final int MIN_BYTES_FOR_SPEEDUP_CALCULATION = 1024;
    public static final int SAMPLE_RATE_NO_CHANGE = -1;
    private java.nio.ByteBuffer buffer;
    private com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat inputAudioFormat;
    private long inputBytes;
    private boolean inputEnded;
    private com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat outputAudioFormat;
    private java.nio.ByteBuffer outputBuffer;
    private long outputBytes;
    private com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat pendingInputAudioFormat;
    private com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat pendingOutputAudioFormat;
    private int pendingOutputSampleRate;
    private boolean pendingSonicRecreation;
    private float pitch;
    private java.nio.ShortBuffer shortBuffer;
    private com.google.android.exoplayer2.audio.Sonic sonic;
    private float speed;

    public SonicAudioProcessor() {
            r2 = this;
            r2.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.speed = r0
            r2.pitch = r0
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat.NOT_SET
            r2.pendingInputAudioFormat = r0
            r2.pendingOutputAudioFormat = r0
            r2.inputAudioFormat = r0
            r2.outputAudioFormat = r0
            java.nio.ByteBuffer r0 = com.google.android.exoplayer2.audio.AudioProcessor.EMPTY_BUFFER
            r2.buffer = r0
            java.nio.ShortBuffer r1 = r0.asShortBuffer()
            r2.shortBuffer = r1
            r2.outputBuffer = r0
            r0 = -1
            r2.pendingOutputSampleRate = r0
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat configure(com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat r4) throws com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException {
            r3 = this;
            int r0 = r4.encoding
            r1 = 2
            if (r0 != r1) goto L1b
            int r0 = r3.pendingOutputSampleRate
            r2 = -1
            if (r0 != r2) goto Lc
            int r0 = r4.sampleRate
        Lc:
            r3.pendingInputAudioFormat = r4
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r2 = new com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat
            int r4 = r4.channelCount
            r2.<init>(r0, r4, r1)
            r3.pendingOutputAudioFormat = r2
            r4 = 1
            r3.pendingSonicRecreation = r4
            return r2
        L1b:
            com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException r3 = new com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException
            r3.<init>(r4)
            throw r3
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
            r9 = this;
            boolean r0 = r9.isActive()
            if (r0 == 0) goto L2b
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = r9.pendingInputAudioFormat
            r9.inputAudioFormat = r0
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r1 = r9.pendingOutputAudioFormat
            r9.outputAudioFormat = r1
            boolean r2 = r9.pendingSonicRecreation
            if (r2 == 0) goto L24
            com.google.android.exoplayer2.audio.Sonic r3 = new com.google.android.exoplayer2.audio.Sonic
            int r4 = r0.sampleRate
            int r5 = r0.channelCount
            float r6 = r9.speed
            float r7 = r9.pitch
            int r8 = r1.sampleRate
            r3.<init>(r4, r5, r6, r7, r8)
            r9.sonic = r3
            goto L2b
        L24:
            com.google.android.exoplayer2.audio.Sonic r0 = r9.sonic
            if (r0 == 0) goto L2b
            r0.flush()
        L2b:
            java.nio.ByteBuffer r0 = com.google.android.exoplayer2.audio.AudioProcessor.EMPTY_BUFFER
            r9.outputBuffer = r0
            r0 = 0
            r9.inputBytes = r0
            r9.outputBytes = r0
            r0 = 0
            r9.inputEnded = r0
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public java.nio.ByteBuffer getOutput() {
            r2 = this;
            java.nio.ByteBuffer r0 = r2.outputBuffer
            java.nio.ByteBuffer r1 = com.google.android.exoplayer2.audio.AudioProcessor.EMPTY_BUFFER
            r2.outputBuffer = r1
            return r0
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
            r3 = this;
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = r3.pendingOutputAudioFormat
            int r0 = r0.sampleRate
            r1 = -1
            if (r0 == r1) goto L2e
            float r0 = r3.speed
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            r2 = 1008981770(0x3c23d70a, float:0.01)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L2c
            float r0 = r3.pitch
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L2c
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = r3.pendingOutputAudioFormat
            int r0 = r0.sampleRate
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r3 = r3.pendingInputAudioFormat
            int r3 = r3.sampleRate
            if (r0 == r3) goto L2e
        L2c:
            r3 = 1
            return r3
        L2e:
            r3 = 0
            return r3
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
            r1 = this;
            boolean r0 = r1.inputEnded
            if (r0 == 0) goto L10
            com.google.android.exoplayer2.audio.Sonic r1 = r1.sonic
            if (r1 == 0) goto Le
            int r1 = r1.getOutputSize()
            if (r1 != 0) goto L10
        Le:
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueEndOfStream() {
            r1 = this;
            com.google.android.exoplayer2.audio.Sonic r0 = r1.sonic
            if (r0 == 0) goto L7
            r0.queueEndOfStream()
        L7:
            r0 = 1
            r1.inputEnded = r0
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(java.nio.ByteBuffer r8) {
            r7 = this;
            com.google.android.exoplayer2.audio.Sonic r0 = r7.sonic
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.audio.Sonic r0 = (com.google.android.exoplayer2.audio.Sonic) r0
            boolean r1 = r8.hasRemaining()
            if (r1 == 0) goto L27
            java.nio.ShortBuffer r1 = r8.asShortBuffer()
            int r2 = r8.remaining()
            long r3 = r7.inputBytes
            long r5 = (long) r2
            long r3 = r3 + r5
            r7.inputBytes = r3
            r0.queueInput(r1)
            int r1 = r8.position()
            int r1 = r1 + r2
            r8.position(r1)
        L27:
            int r8 = r0.getOutputSize()
            if (r8 <= 0) goto L68
            java.nio.ByteBuffer r1 = r7.buffer
            int r1 = r1.capacity()
            if (r1 >= r8) goto L4a
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocateDirect(r8)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r1 = r1.order(r2)
            r7.buffer = r1
            java.nio.ShortBuffer r1 = r1.asShortBuffer()
            r7.shortBuffer = r1
            goto L54
        L4a:
            java.nio.ByteBuffer r1 = r7.buffer
            r1.clear()
            java.nio.ShortBuffer r1 = r7.shortBuffer
            r1.clear()
        L54:
            java.nio.ShortBuffer r1 = r7.shortBuffer
            r0.getOutput(r1)
            long r0 = r7.outputBytes
            long r2 = (long) r8
            long r0 = r0 + r2
            r7.outputBytes = r0
            java.nio.ByteBuffer r0 = r7.buffer
            r0.limit(r8)
            java.nio.ByteBuffer r8 = r7.buffer
            r7.outputBuffer = r8
        L68:
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.speed = r0
            r3.pitch = r0
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat.NOT_SET
            r3.pendingInputAudioFormat = r0
            r3.pendingOutputAudioFormat = r0
            r3.inputAudioFormat = r0
            r3.outputAudioFormat = r0
            java.nio.ByteBuffer r0 = com.google.android.exoplayer2.audio.AudioProcessor.EMPTY_BUFFER
            r3.buffer = r0
            java.nio.ShortBuffer r1 = r0.asShortBuffer()
            r3.shortBuffer = r1
            r3.outputBuffer = r0
            r0 = -1
            r3.pendingOutputSampleRate = r0
            r0 = 0
            r3.pendingSonicRecreation = r0
            r1 = 0
            r3.sonic = r1
            r1 = 0
            r3.inputBytes = r1
            r3.outputBytes = r1
            r3.inputEnded = r0
            return
    }

    public long scaleDurationForSpeedup(long r9) {
            r8 = this;
            long r4 = r8.outputBytes
            r0 = 1024(0x400, double:5.06E-321)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L29
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = r8.outputAudioFormat
            int r0 = r0.sampleRate
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r1 = r8.inputAudioFormat
            int r1 = r1.sampleRate
            if (r0 != r1) goto L1a
            long r2 = r8.inputBytes
            r0 = r9
            long r8 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r0, r2, r4)
            return r8
        L1a:
            r6 = r9
            r9 = r0
            r10 = r1
            r0 = r6
            long r2 = r8.inputBytes
            long r8 = (long) r9
            long r2 = r2 * r8
            long r8 = (long) r10
            long r4 = r4 * r8
            long r8 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r0, r2, r4)
            return r8
        L29:
            r0 = r9
            float r8 = r8.speed
            double r8 = (double) r8
            double r0 = (double) r0
            double r8 = r8 * r0
            long r8 = (long) r8
            return r8
    }

    public void setOutputSampleRateHz(int r1) {
            r0 = this;
            r0.pendingOutputSampleRate = r1
            return
    }

    public float setPitch(float r3) {
            r2 = this;
            r0 = 1036831949(0x3dcccccd, float:0.1)
            r1 = 1090519040(0x41000000, float:8.0)
            float r3 = com.google.android.exoplayer2.util.Util.constrainValue(r3, r0, r1)
            float r0 = r2.pitch
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L14
            r2.pitch = r3
            r0 = 1
            r2.pendingSonicRecreation = r0
        L14:
            return r3
    }

    public float setSpeed(float r3) {
            r2 = this;
            r0 = 1036831949(0x3dcccccd, float:0.1)
            r1 = 1090519040(0x41000000, float:8.0)
            float r3 = com.google.android.exoplayer2.util.Util.constrainValue(r3, r0, r1)
            float r0 = r2.speed
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L14
            r2.speed = r3
            r0 = 1
            r2.pendingSonicRecreation = r0
        L14:
            return r3
    }
}
