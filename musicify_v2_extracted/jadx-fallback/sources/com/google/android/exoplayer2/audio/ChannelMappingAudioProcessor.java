package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ChannelMappingAudioProcessor extends com.google.android.exoplayer2.audio.BaseAudioProcessor {
    private int[] outputChannels;
    private int[] pendingOutputChannels;

    public ChannelMappingAudioProcessor() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat onConfigure(com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat r8) throws com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException {
            r7 = this;
            int[] r7 = r7.pendingOutputChannels
            if (r7 != 0) goto L7
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r7 = com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat.NOT_SET
            return r7
        L7:
            int r0 = r8.encoding
            r1 = 2
            if (r0 != r1) goto L3d
            int r0 = r8.channelCount
            int r2 = r7.length
            r3 = 0
            r4 = 1
            if (r0 == r2) goto L15
            r0 = r4
            goto L16
        L15:
            r0 = r3
        L16:
            r2 = r3
        L17:
            int r5 = r7.length
            if (r2 >= r5) goto L2f
            r5 = r7[r2]
            int r6 = r8.channelCount
            if (r5 >= r6) goto L29
            if (r5 == r2) goto L24
            r5 = r4
            goto L25
        L24:
            r5 = r3
        L25:
            r0 = r0 | r5
            int r2 = r2 + 1
            goto L17
        L29:
            com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException r7 = new com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException
            r7.<init>(r8)
            throw r7
        L2f:
            if (r0 == 0) goto L3a
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r0 = new com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat
            int r8 = r8.sampleRate
            int r7 = r7.length
            r0.<init>(r8, r7, r1)
            return r0
        L3a:
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r7 = com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat.NOT_SET
            return r7
        L3d:
            com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException r7 = new com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException
            r7.<init>(r8)
            throw r7
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public void onFlush() {
            r1 = this;
            int[] r0 = r1.pendingOutputChannels
            r1.outputChannels = r0
            return
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public void onReset() {
            r1 = this;
            r0 = 0
            r1.outputChannels = r0
            r1.pendingOutputChannels = r0
            return
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(java.nio.ByteBuffer r8) {
            r7 = this;
            int[] r0 = r7.outputChannels
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            int[] r0 = (int[]) r0
            int r1 = r8.position()
            int r2 = r8.limit()
            int r3 = r2 - r1
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r4 = r7.inputAudioFormat
            int r4 = r4.bytesPerFrame
            int r3 = r3 / r4
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r4 = r7.outputAudioFormat
            int r4 = r4.bytesPerFrame
            int r3 = r3 * r4
            java.nio.ByteBuffer r3 = r7.replaceOutputBuffer(r3)
        L20:
            if (r1 >= r2) goto L3b
            int r4 = r0.length
            r5 = 0
        L24:
            if (r5 >= r4) goto L35
            r6 = r0[r5]
            int r6 = r6 * 2
            int r6 = r6 + r1
            short r6 = r8.getShort(r6)
            r3.putShort(r6)
            int r5 = r5 + 1
            goto L24
        L35:
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r4 = r7.inputAudioFormat
            int r4 = r4.bytesPerFrame
            int r1 = r1 + r4
            goto L20
        L3b:
            r8.position(r2)
            r3.flip()
            return
    }

    public void setChannelMap(int[] r1) {
            r0 = this;
            r0.pendingOutputChannels = r1
            return
    }
}
