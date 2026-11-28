package com.google.android.exoplayer2.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class SimpleSubtitleOutputBuffer extends com.google.android.exoplayer2.text.SubtitleOutputBuffer {
    private final com.google.android.exoplayer2.text.SimpleSubtitleDecoder owner;

    public SimpleSubtitleOutputBuffer(com.google.android.exoplayer2.text.SimpleSubtitleDecoder r1) {
            r0 = this;
            r0.<init>()
            r0.owner = r1
            return
    }

    @Override // com.google.android.exoplayer2.text.SubtitleOutputBuffer, com.google.android.exoplayer2.decoder.OutputBuffer
    public final void release() {
            r1 = this;
            com.google.android.exoplayer2.text.SimpleSubtitleDecoder r0 = r1.owner
            r0.releaseOutputBuffer(r1)
            return
    }
}
