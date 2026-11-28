package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class FloatResamplingAudioProcessor extends com.google.android.exoplayer2.audio.BaseAudioProcessor {
    private static final int FLOAT_NAN_AS_INT = 0;
    private static final double PCM_32_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR = 4.656612875245797E-10d;

    static {
            r0 = 2143289344(0x7fc00000, float:NaN)
            int r0 = java.lang.Float.floatToIntBits(r0)
            com.google.android.exoplayer2.audio.FloatResamplingAudioProcessor.FLOAT_NAN_AS_INT = r0
            return
    }

    public FloatResamplingAudioProcessor() {
            r0 = this;
            r0.<init>()
            return
    }

    private static void writePcm32BitFloat(int r4, java.nio.ByteBuffer r5) {
            r0 = 4467570830353629184(0x3e00000000200000, double:4.656612875245797E-10)
            double r2 = (double) r4
            double r2 = r2 * r0
            float r4 = (float) r2
            int r4 = java.lang.Float.floatToIntBits(r4)
            int r0 = com.google.android.exoplayer2.audio.FloatResamplingAudioProcessor.FLOAT_NAN_AS_INT
            if (r4 != r0) goto L15
            r4 = 0
            int r4 = java.lang.Float.floatToIntBits(r4)
        L15:
            r5.putInt(r4)
            return
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat onConfigure(com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat r3) throws com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException {
            r2 = this;
            int r2 = r3.encoding
            boolean r2 = com.google.android.exoplayer2.util.Util.isEncodingHighResolutionIntegerPcm(r2)
            if (r2 == 0) goto L1e
            int r2 = r3.encoding
            boolean r2 = com.google.android.exoplayer2.util.Util.isEncodingHighResolutionIntegerPcm(r2)
            if (r2 == 0) goto L1b
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r2 = new com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat
            int r0 = r3.sampleRate
            int r3 = r3.channelCount
            r1 = 4
            r2.<init>(r0, r3, r1)
            return r2
        L1b:
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r2 = com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat.NOT_SET
            return r2
        L1e:
            com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException r2 = new com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException
            r2.<init>(r3)
            throw r2
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(java.nio.ByteBuffer r5) {
            r4 = this;
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = r4.inputAudioFormat
            int r0 = r0.encoding
            boolean r0 = com.google.android.exoplayer2.util.Util.isEncodingHighResolutionIntegerPcm(r0)
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = r4.inputAudioFormat
            int r0 = r0.encoding
            r1 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 != r1) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            int r1 = r5.position()
            int r2 = r5.limit()
            int r3 = r2 - r1
            if (r0 == 0) goto L23
            goto L27
        L23:
            int r3 = r3 / 3
            int r3 = r3 * 4
        L27:
            java.nio.ByteBuffer r4 = r4.replaceOutputBuffer(r3)
            if (r0 == 0) goto L5c
        L2d:
            if (r1 >= r2) goto L82
            byte r0 = r5.get(r1)
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r3 = r1 + 1
            byte r3 = r5.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 8
            r0 = r0 | r3
            int r3 = r1 + 2
            byte r3 = r5.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 16
            r0 = r0 | r3
            int r3 = r1 + 3
            byte r3 = r5.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            r0 = r0 | r3
            writePcm32BitFloat(r0, r4)
            int r1 = r1 + 4
            goto L2d
        L5c:
            if (r1 >= r2) goto L82
            byte r0 = r5.get(r1)
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 8
            int r3 = r1 + 1
            byte r3 = r5.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 16
            r0 = r0 | r3
            int r3 = r1 + 2
            byte r3 = r5.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            r0 = r0 | r3
            writePcm32BitFloat(r0, r4)
            int r1 = r1 + 3
            goto L5c
        L82:
            int r0 = r5.limit()
            r5.position(r0)
            r4.flip()
            return
    }
}
