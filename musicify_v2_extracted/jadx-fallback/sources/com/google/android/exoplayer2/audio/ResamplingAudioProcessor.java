package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ResamplingAudioProcessor extends com.google.android.exoplayer2.audio.BaseAudioProcessor {
    public ResamplingAudioProcessor() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    public com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat onConfigure(com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat r3) throws com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException {
            r2 = this;
            int r2 = r3.encoding
            r0 = 3
            r1 = 2
            if (r2 == r0) goto L1b
            if (r2 == r1) goto L1b
            r0 = 268435456(0x10000000, float:2.524355E-29)
            if (r2 == r0) goto L1b
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            if (r2 == r0) goto L1b
            r0 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 != r0) goto L15
            goto L1b
        L15:
            com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException r2 = new com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException
            r2.<init>(r3)
            throw r2
        L1b:
            if (r2 == r1) goto L27
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r2 = new com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat
            int r0 = r3.sampleRate
            int r3 = r3.channelCount
            r2.<init>(r0, r3, r1)
            return r2
        L27:
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r2 = com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat.NOT_SET
            return r2
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(java.nio.ByteBuffer r9) {
            r8 = this;
            int r0 = r9.position()
            int r1 = r9.limit()
            int r2 = r1 - r0
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r3 = r8.inputAudioFormat
            int r3 = r3.encoding
            r4 = 805306368(0x30000000, float:4.656613E-10)
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            r6 = 268435456(0x10000000, float:2.524355E-29)
            r7 = 3
            if (r3 == r7) goto L28
            if (r3 == r6) goto L2a
            if (r3 == r5) goto L26
            if (r3 != r4) goto L20
            int r2 = r2 / 2
            goto L2a
        L20:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L26:
            int r2 = r2 / 3
        L28:
            int r2 = r2 * 2
        L2a:
            java.nio.ByteBuffer r2 = r8.replaceOutputBuffer(r2)
            com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat r8 = r8.inputAudioFormat
            int r8 = r8.encoding
            if (r8 == r7) goto L83
            if (r8 == r6) goto L6e
            if (r8 == r5) goto L57
            if (r8 != r4) goto L51
        L3a:
            if (r0 >= r1) goto L98
            int r8 = r0 + 2
            byte r8 = r9.get(r8)
            r2.put(r8)
            int r8 = r0 + 3
            byte r8 = r9.get(r8)
            r2.put(r8)
            int r0 = r0 + 4
            goto L3a
        L51:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L57:
            if (r0 >= r1) goto L98
            int r8 = r0 + 1
            byte r8 = r9.get(r8)
            r2.put(r8)
            int r8 = r0 + 2
            byte r8 = r9.get(r8)
            r2.put(r8)
            int r0 = r0 + 3
            goto L57
        L6e:
            if (r0 >= r1) goto L98
            int r8 = r0 + 1
            byte r8 = r9.get(r8)
            r2.put(r8)
            byte r8 = r9.get(r0)
            r2.put(r8)
            int r0 = r0 + 2
            goto L6e
        L83:
            if (r0 >= r1) goto L98
            r8 = 0
            r2.put(r8)
            byte r8 = r9.get(r0)
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 + (-128)
            byte r8 = (byte) r8
            r2.put(r8)
            int r0 = r0 + 1
            goto L83
        L98:
            int r8 = r9.limit()
            r9.position(r8)
            r2.flip()
            return
    }
}
