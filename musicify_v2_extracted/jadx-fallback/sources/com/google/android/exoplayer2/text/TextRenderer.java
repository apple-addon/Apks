package com.google.android.exoplayer2.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TextRenderer extends com.google.android.exoplayer2.BaseRenderer implements android.os.Handler.Callback {
    private static final int MSG_UPDATE_OUTPUT = 0;
    private static final int REPLACEMENT_STATE_NONE = 0;
    private static final int REPLACEMENT_STATE_SIGNAL_END_OF_STREAM = 1;
    private static final int REPLACEMENT_STATE_WAIT_END_OF_STREAM = 2;
    private com.google.android.exoplayer2.text.SubtitleDecoder decoder;
    private final com.google.android.exoplayer2.text.SubtitleDecoderFactory decoderFactory;
    private final com.google.android.exoplayer2.appleextersion.DecoderInputBufferProcessor decoderInputBufferProcessor;
    private int decoderReplacementState;
    private final com.google.android.exoplayer2.FormatHolder formatHolder;
    private boolean inputStreamEnded;
    private com.google.android.exoplayer2.text.SubtitleInputBuffer nextInputBuffer;
    private com.google.android.exoplayer2.text.SubtitleOutputBuffer nextSubtitle;
    private int nextSubtitleEventIndex;
    private final com.google.android.exoplayer2.text.TextOutput output;
    private final android.os.Handler outputHandler;
    private boolean outputStreamEnded;
    private com.google.android.exoplayer2.Format streamFormat;
    private com.google.android.exoplayer2.text.SubtitleOutputBuffer subtitle;

    public TextRenderer(com.google.android.exoplayer2.text.TextOutput r2, android.os.Looper r3) {
            r1 = this;
            com.google.android.exoplayer2.text.SubtitleDecoderFactory r0 = com.google.android.exoplayer2.text.SubtitleDecoderFactory.DEFAULT
            r1.<init>(r2, r3, r0)
            return
    }

    public TextRenderer(com.google.android.exoplayer2.text.TextOutput r2, android.os.Looper r3, com.google.android.exoplayer2.text.SubtitleDecoderFactory r4) {
            r1 = this;
            r0 = 3
            r1.<init>(r0)
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.text.TextOutput r2 = (com.google.android.exoplayer2.text.TextOutput) r2
            r1.output = r2
            r2 = 0
            if (r3 != 0) goto L11
            r3 = r2
            goto L15
        L11:
            android.os.Handler r3 = com.google.android.exoplayer2.util.Util.createHandler(r3, r1)
        L15:
            r1.outputHandler = r3
            r1.decoderFactory = r4
            com.google.android.exoplayer2.FormatHolder r3 = new com.google.android.exoplayer2.FormatHolder
            r3.<init>()
            r1.formatHolder = r3
            r1.decoderInputBufferProcessor = r2
            return
    }

    public TextRenderer(com.google.android.exoplayer2.text.TextOutput r2, android.os.Looper r3, com.google.android.exoplayer2.text.SubtitleDecoderFactory r4, com.google.android.exoplayer2.drm.appledrm.DrmManager r5, com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper r6) {
            r1 = this;
            r0 = 3
            r1.<init>(r0)
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.text.TextOutput r2 = (com.google.android.exoplayer2.text.TextOutput) r2
            r1.output = r2
            if (r3 != 0) goto L10
            r2 = 0
            goto L14
        L10:
            android.os.Handler r2 = com.google.android.exoplayer2.util.Util.createHandler(r3, r1)
        L14:
            r1.outputHandler = r2
            r1.decoderFactory = r4
            com.google.android.exoplayer2.FormatHolder r2 = new com.google.android.exoplayer2.FormatHolder
            r2.<init>()
            r1.formatHolder = r2
            com.google.android.exoplayer2.appleextersion.DecoderInputBufferProcessor r2 = new com.google.android.exoplayer2.appleextersion.DecoderInputBufferProcessor
            r2.<init>(r6, r5)
            r1.decoderInputBufferProcessor = r2
            return
    }

    private void clearOutput() {
            r1 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.updateOutput(r0)
            return
    }

    private long getNextEventTime() {
            r2 = this;
            int r0 = r2.nextSubtitleEventIndex
            r1 = -1
            if (r0 == r1) goto L17
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r1 = r2.subtitle
            int r1 = r1.getEventTimeCount()
            if (r0 < r1) goto Le
            goto L17
        Le:
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r0 = r2.subtitle
            int r2 = r2.nextSubtitleEventIndex
            long r0 = r0.getEventTime(r2)
            return r0
        L17:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            return r0
    }

    private void invokeUpdateOutputInternal(java.util.List<com.google.android.exoplayer2.text.Cue> r1) {
            r0 = this;
            com.google.android.exoplayer2.text.TextOutput r0 = r0.output
            r0.onCues(r1)
            return
    }

    private void releaseBuffers() {
            r2 = this;
            r0 = 0
            r2.nextInputBuffer = r0
            r1 = -1
            r2.nextSubtitleEventIndex = r1
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r1 = r2.subtitle
            if (r1 == 0) goto Lf
            r1.release()
            r2.subtitle = r0
        Lf:
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r1 = r2.nextSubtitle
            if (r1 == 0) goto L18
            r1.release()
            r2.nextSubtitle = r0
        L18:
            return
    }

    private void releaseDecoder() {
            r1 = this;
            r1.releaseBuffers()
            com.google.android.exoplayer2.text.SubtitleDecoder r0 = r1.decoder
            r0.release()
            r0 = 0
            r1.decoder = r0
            r0 = 0
            r1.decoderReplacementState = r0
            return
    }

    private void replaceDecoder() {
            r2 = this;
            r2.releaseDecoder()
            com.google.android.exoplayer2.text.SubtitleDecoderFactory r0 = r2.decoderFactory
            com.google.android.exoplayer2.Format r1 = r2.streamFormat
            com.google.android.exoplayer2.text.SubtitleDecoder r0 = r0.createDecoder(r1)
            r2.decoder = r0
            return
    }

    private void updateOutput(java.util.List<com.google.android.exoplayer2.text.Cue> r2) {
            r1 = this;
            android.os.Handler r0 = r1.outputHandler
            if (r0 == 0) goto Ld
            r1 = 0
            android.os.Message r1 = r0.obtainMessage(r1, r2)
            r1.sendToTarget()
            return
        Ld:
            r1.invokeUpdateOutputInternal(r2)
            return
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r2) {
            r1 = this;
            int r0 = r2.what
            if (r0 != 0) goto Ld
            java.lang.Object r2 = r2.obj
            java.util.List r2 = (java.util.List) r2
            r1.invokeUpdateOutputInternal(r2)
            r1 = 1
            return r1
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
            r0 = this;
            boolean r0 = r0.outputStreamEnded
            return r0
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onDisabled() {
            r1 = this;
            com.google.android.exoplayer2.appleextersion.DecoderInputBufferProcessor r0 = r1.decoderInputBufferProcessor
            if (r0 == 0) goto L7
            r0.release()
        L7:
            r0 = 0
            r1.streamFormat = r0
            r1.clearOutput()
            r1.releaseDecoder()
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onPositionReset(long r1, boolean r3) {
            r0 = this;
            r0.clearOutput()
            r1 = 0
            r0.inputStreamEnded = r1
            r0.outputStreamEnded = r1
            int r1 = r0.decoderReplacementState
            if (r1 == 0) goto L10
            r0.replaceDecoder()
            return
        L10:
            r0.releaseBuffers()
            com.google.android.exoplayer2.text.SubtitleDecoder r0 = r0.decoder
            r0.flush()
            return
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStreamChanged(com.google.android.exoplayer2.Format[] r1, long r2) {
            r0 = this;
            r2 = 0
            r1 = r1[r2]
            r0.streamFormat = r1
            com.google.android.exoplayer2.text.SubtitleDecoder r2 = r0.decoder
            if (r2 == 0) goto Ld
            r1 = 1
            r0.decoderReplacementState = r1
            return
        Ld:
            com.google.android.exoplayer2.text.SubtitleDecoderFactory r2 = r0.decoderFactory
            com.google.android.exoplayer2.text.SubtitleDecoder r1 = r2.createDecoder(r1)
            r0.decoder = r1
            return
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long r9, long r11) throws com.google.android.exoplayer2.ExoPlaybackException {
            r8 = this;
            boolean r11 = r8.outputStreamEnded
            if (r11 == 0) goto L6
            goto L12e
        L6:
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r11 = r8.nextSubtitle
            if (r11 != 0) goto L22
            com.google.android.exoplayer2.text.SubtitleDecoder r11 = r8.decoder
            r11.setPositionUs(r9)
            com.google.android.exoplayer2.text.SubtitleDecoder r11 = r8.decoder     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L1a
            java.lang.Object r11 = r11.dequeueOutputBuffer()     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L1a
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r11 = (com.google.android.exoplayer2.text.SubtitleOutputBuffer) r11     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L1a
            r8.nextSubtitle = r11     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> L1a
            goto L22
        L1a:
            r9 = move-exception
            com.google.android.exoplayer2.Format r10 = r8.streamFormat
            com.google.android.exoplayer2.ExoPlaybackException r8 = r8.createRendererException(r9, r10)
            throw r8
        L22:
            int r11 = r8.getState()
            r12 = 2
            if (r11 == r12) goto L2b
            goto L12e
        L2b:
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r11 = r8.subtitle
            r0 = 0
            r1 = 1
            if (r11 == 0) goto L45
            long r2 = r8.getNextEventTime()
            r11 = r0
        L36:
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 > 0) goto L46
            int r11 = r8.nextSubtitleEventIndex
            int r11 = r11 + r1
            r8.nextSubtitleEventIndex = r11
            long r2 = r8.getNextEventTime()
            r11 = r1
            goto L36
        L45:
            r11 = r0
        L46:
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r2 = r8.nextSubtitle
            r3 = 0
            if (r2 == 0) goto L8a
            boolean r2 = r2.isEndOfStream()
            if (r2 == 0) goto L6e
            if (r11 != 0) goto L8a
            long r4 = r8.getNextEventTime()
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 != 0) goto L8a
            int r2 = r8.decoderReplacementState
            if (r2 != r12) goto L68
            r8.replaceDecoder()
            goto L8a
        L68:
            r8.releaseBuffers()
            r8.outputStreamEnded = r1
            goto L8a
        L6e:
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r2 = r8.nextSubtitle
            long r4 = r2.timeUs
            int r2 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r2 > 0) goto L8a
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r11 = r8.subtitle
            if (r11 == 0) goto L7d
            r11.release()
        L7d:
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r11 = r8.nextSubtitle
            r8.subtitle = r11
            r8.nextSubtitle = r3
            int r11 = r11.getNextEventTimeIndex(r9)
            r8.nextSubtitleEventIndex = r11
            r11 = r1
        L8a:
            if (r11 == 0) goto L95
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r11 = r8.subtitle
            java.util.List r9 = r11.getCues(r9)
            r8.updateOutput(r9)
        L95:
            int r9 = r8.decoderReplacementState
            if (r9 != r12) goto L9b
            goto L12e
        L9b:
            boolean r9 = r8.inputStreamEnded     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r9 != 0) goto L12e
            com.google.android.exoplayer2.text.SubtitleInputBuffer r9 = r8.nextInputBuffer     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r9 != 0) goto Lb4
            com.google.android.exoplayer2.text.SubtitleDecoder r9 = r8.decoder     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            java.lang.Object r9 = r9.dequeueInputBuffer()     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            com.google.android.exoplayer2.text.SubtitleInputBuffer r9 = (com.google.android.exoplayer2.text.SubtitleInputBuffer) r9     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r8.nextInputBuffer = r9     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r9 != 0) goto Lb4
            goto L12e
        Lb1:
            r9 = move-exception
            goto L12f
        Lb4:
            int r9 = r8.decoderReplacementState     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r10 = 4
            if (r9 != r1) goto Lca
            com.google.android.exoplayer2.text.SubtitleInputBuffer r9 = r8.nextInputBuffer     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r9.setFlags(r10)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            com.google.android.exoplayer2.text.SubtitleDecoder r9 = r8.decoder     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            com.google.android.exoplayer2.text.SubtitleInputBuffer r10 = r8.nextInputBuffer     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r9.queueInputBuffer(r10)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r8.nextInputBuffer = r3     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r8.decoderReplacementState = r12     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            return
        Lca:
            com.google.android.exoplayer2.FormatHolder r9 = r8.formatHolder     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            com.google.android.exoplayer2.text.SubtitleInputBuffer r11 = r8.nextInputBuffer     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            int r9 = r8.readSource(r9, r11, r0)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r11 = -4
            if (r9 != r11) goto L12b
            com.google.android.exoplayer2.text.SubtitleInputBuffer r2 = r8.nextInputBuffer     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            boolean r2 = r2.isEndOfStream()     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r2 == 0) goto Le0
            r8.inputStreamEnded = r1     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            goto L120
        Le0:
            if (r9 != r11) goto L113
            com.google.android.exoplayer2.text.SubtitleInputBuffer r9 = r8.nextInputBuffer     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r9 == 0) goto L113
            com.google.android.exoplayer2.appleextersion.DecoderInputBufferProcessor r11 = r8.decoderInputBufferProcessor     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r11 == 0) goto L113
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r9.appCryptoInfo     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            boolean r4 = r8.inputStreamEnded     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r4 != 0) goto L113
            byte[] r4 = r2.data1     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r4 == 0) goto Lf7
            int r4 = r4.length     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r4 > 0) goto Lfe
        Lf7:
            byte[] r2 = r2.data2     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r2 == 0) goto L113
            int r2 = r2.length     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r2 <= 0) goto L113
        Lfe:
            r11.process(r9)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1 java.lang.Throwable -> L102
            goto L113
        L102:
            r9 = move-exception
            int r11 = r8.getIndex()     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            com.google.android.exoplayer2.FormatHolder r12 = r8.formatHolder     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            if (r12 != 0) goto L10c
            goto L10e
        L10c:
            com.google.android.exoplayer2.Format r3 = r12.format     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
        L10e:
            com.google.android.exoplayer2.ExoPlaybackException r9 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r9, r11, r3, r10)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            throw r9     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
        L113:
            com.google.android.exoplayer2.text.SubtitleInputBuffer r9 = r8.nextInputBuffer     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            com.google.android.exoplayer2.FormatHolder r10 = r8.formatHolder     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            com.google.android.exoplayer2.Format r10 = r10.format     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            long r10 = r10.subsampleOffsetUs     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r9.subsampleOffsetUs = r10     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r9.flip()     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
        L120:
            com.google.android.exoplayer2.text.SubtitleDecoder r9 = r8.decoder     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            com.google.android.exoplayer2.text.SubtitleInputBuffer r10 = r8.nextInputBuffer     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r9.queueInputBuffer(r10)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            r8.nextInputBuffer = r3     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Lb1
            goto L9b
        L12b:
            r10 = -3
            if (r9 != r10) goto L9b
        L12e:
            return
        L12f:
            com.google.android.exoplayer2.Format r10 = r8.streamFormat
            com.google.android.exoplayer2.ExoPlaybackException r8 = r8.createRendererException(r9, r10)
            throw r8
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int supportsFormat(com.google.android.exoplayer2.Format r1) {
            r0 = this;
            com.google.android.exoplayer2.text.SubtitleDecoderFactory r0 = r0.decoderFactory
            boolean r0 = r0.supportsFormat(r1)
            if (r0 == 0) goto L19
            r0 = 0
            com.google.android.exoplayer2.drm.DrmInitData r1 = r1.drmInitData
            boolean r0 = com.google.android.exoplayer2.BaseRenderer.supportsFormatDrm(r0, r1)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            int r0 = com.google.android.exoplayer2.RendererCapabilities.create(r0)
            return r0
        L19:
            java.lang.String r0 = r1.sampleMimeType
            boolean r0 = com.google.android.exoplayer2.util.MimeTypes.isText(r0)
            if (r0 == 0) goto L27
            r0 = 1
            int r0 = com.google.android.exoplayer2.RendererCapabilities.create(r0)
            return r0
        L27:
            r0 = 0
            int r0 = com.google.android.exoplayer2.RendererCapabilities.create(r0)
            return r0
    }
}
