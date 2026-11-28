package com.google.android.exoplayer2.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class SimpleSubtitleDecoder extends com.google.android.exoplayer2.decoder.SimpleDecoder<com.google.android.exoplayer2.text.SubtitleInputBuffer, com.google.android.exoplayer2.text.SubtitleOutputBuffer, com.google.android.exoplayer2.text.SubtitleDecoderException> implements com.google.android.exoplayer2.text.SubtitleDecoder {
    private final java.lang.String name;

    public SimpleSubtitleDecoder(java.lang.String r3) {
            r2 = this;
            r0 = 2
            com.google.android.exoplayer2.text.SubtitleInputBuffer[] r1 = new com.google.android.exoplayer2.text.SubtitleInputBuffer[r0]
            com.google.android.exoplayer2.text.SubtitleOutputBuffer[] r0 = new com.google.android.exoplayer2.text.SubtitleOutputBuffer[r0]
            r2.<init>(r1, r0)
            r2.name = r3
            r3 = 1024(0x400, float:1.435E-42)
            r2.setInitialInputBufferSize(r3)
            return
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.decoder.DecoderInputBuffer createInputBuffer() {
            r0 = this;
            com.google.android.exoplayer2.text.SubtitleInputBuffer r0 = r0.createInputBuffer()
            return r0
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    public final com.google.android.exoplayer2.text.SubtitleInputBuffer createInputBuffer() {
            r0 = this;
            com.google.android.exoplayer2.text.SubtitleInputBuffer r0 = new com.google.android.exoplayer2.text.SubtitleInputBuffer
            r0.<init>()
            return r0
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.decoder.OutputBuffer createOutputBuffer() {
            r0 = this;
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r0 = r0.createOutputBuffer()
            return r0
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    public final com.google.android.exoplayer2.text.SubtitleOutputBuffer createOutputBuffer() {
            r1 = this;
            com.google.android.exoplayer2.text.SimpleSubtitleOutputBuffer r0 = new com.google.android.exoplayer2.text.SimpleSubtitleOutputBuffer
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    public final com.google.android.exoplayer2.text.SubtitleDecoderException createUnexpectedDecodeException(java.lang.Throwable r2) {
            r1 = this;
            com.google.android.exoplayer2.text.SubtitleDecoderException r1 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r0 = "Unexpected decode error"
            r1.<init>(r0, r2)
            return r1
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    public /* bridge */ /* synthetic */ java.lang.Exception createUnexpectedDecodeException(java.lang.Throwable r1) {
            r0 = this;
            com.google.android.exoplayer2.text.SubtitleDecoderException r0 = r0.createUnexpectedDecodeException(r1)
            return r0
    }

    public abstract com.google.android.exoplayer2.text.Subtitle decode(byte[] r1, int r2, int r3, boolean r4) throws com.google.android.exoplayer2.text.SubtitleDecoderException;

    public final com.google.android.exoplayer2.text.SubtitleDecoderException decode(com.google.android.exoplayer2.text.SubtitleInputBuffer r10, com.google.android.exoplayer2.text.SubtitleOutputBuffer r11, boolean r12) {
            r9 = this;
            java.nio.ByteBuffer r0 = r10.data     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            byte[] r1 = r0.array()     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            int r2 = r0.arrayOffset()     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            int r0 = r0.limit()     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            com.google.android.exoplayer2.text.Subtitle r6 = r9.decode(r1, r2, r0, r12)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            long r4 = r10.timeUs     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            long r7 = r10.subsampleOffsetUs     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            r3 = r11
            r3.setContent(r4, r6, r7)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.clearFlag(r9)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L27
            r9 = 0
            return r9
        L27:
            r0 = move-exception
            r9 = r0
            return r9
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    public /* bridge */ /* synthetic */ java.lang.Exception decode(com.google.android.exoplayer2.decoder.DecoderInputBuffer r1, com.google.android.exoplayer2.decoder.OutputBuffer r2, boolean r3) {
            r0 = this;
            com.google.android.exoplayer2.text.SubtitleInputBuffer r1 = (com.google.android.exoplayer2.text.SubtitleInputBuffer) r1
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r2 = (com.google.android.exoplayer2.text.SubtitleOutputBuffer) r2
            com.google.android.exoplayer2.text.SubtitleDecoderException r0 = r0.decode(r1, r2, r3)
            return r0
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    public /* bridge */ /* synthetic */ void releaseOutputBuffer(com.google.android.exoplayer2.decoder.OutputBuffer r1) {
            r0 = this;
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r1 = (com.google.android.exoplayer2.text.SubtitleOutputBuffer) r1
            r0.releaseOutputBuffer(r1)
            return
    }

    public final void releaseOutputBuffer(com.google.android.exoplayer2.text.SubtitleOutputBuffer r1) {
            r0 = this;
            super.releaseOutputBuffer(r1)
            return
    }

    @Override // com.google.android.exoplayer2.text.SubtitleDecoder
    public void setPositionUs(long r1) {
            r0 = this;
            return
    }
}
