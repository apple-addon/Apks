package p399ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.apple.android.music.playback.renderer.SVAudioCodec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.renderer.javanative.SVAudioDecoderJNI f76168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.ArrayList<com.apple.android.music.renderer.javanative.SVBuffer> f76169b;

    public a(int r2) {
            r1 = this;
            r1.<init>()
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = new com.apple.android.music.renderer.javanative.SVAudioDecoderJNI
            r0.<init>(r2)
            r1.f76168a = r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f76169b = r2
            return
    }

    public static com.apple.android.music.renderer.javanative.SVAudioDecoderJNI.AudioFormatDescription a(com.google.android.exoplayer2.Format r3) {
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI$AudioFormatDescription r0 = new com.apple.android.music.renderer.javanative.SVAudioDecoderJNI$AudioFormatDescription
            r0.<init>()
            int r1 = r3.pcmEncoding
            long r1 = (long) r1
            r0.format(r1)
            int r1 = r3.sampleRate
            long r1 = (long) r1
            r0.sampleRate(r1)
            r1 = 4096(0x1000, double:2.0237E-320)
            r0.framesPerPacket(r1)
            int r3 = r3.channelCount
            long r1 = (long) r3
            r0.numberOfChannels(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int bitsPerChannel() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            int r0 = r0.bitsPerChannel()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void bufferConsumed(int r1) {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L7
            r0.bufferConsumed(r1)
        L7:
            return
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final com.apple.android.music.renderer.javanative.SVBuffer bufferToBeRendered() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            com.apple.android.music.renderer.javanative.SVBuffer r0 = r0.bufferToBeRendered()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void clearOutputBuffers() {
            r1 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r1.f76168a
            if (r0 == 0) goto Lc
            r0.clearOutputBuffers()
            java.util.ArrayList<com.apple.android.music.renderer.javanative.SVBuffer> r1 = r1.f76169b
            r1.clear()
        Lc:
            return
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void destroy() {
            r1 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r1.f76168a
            if (r0 == 0) goto La
            r0.deallocate()
            r0 = 0
            r1.f76168a = r0
        La:
            return
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final com.apple.android.music.renderer.javanative.SVError discardData() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            com.apple.android.music.renderer.javanative.SVError r0 = r0.discardData()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int enqueueAudioConfigurationChange(com.google.android.exoplayer2.Format r8, int r9, java.nio.ByteBuffer r10) {
            r7 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r7.f76168a
            if (r0 == 0) goto L18
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI$AudioFormatDescription r3 = a(r8)
            com.apple.android.music.renderer.javanative.SVAudioDecoderConfig$SVAudioDecoderConfigSRef r6 = com.apple.android.music.renderer.javanative.SVAudioDecoderConfig.SVAudioDecoderConfigSRef.create(r9, r10)
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r1 = r7.f76168a
            java.lang.String r2 = r8.sampleMimeType
            r4 = 0
            r1.enqueueAudioConfigChange(r2, r3, r4, r6)
            r6.deallocate()
        L18:
            r7 = 0
            return r7
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void enqueueDecryptData(int r9, byte[] r10, byte[] r11, boolean r12, int r13) {
            r8 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r8.f76168a
            if (r0 == 0) goto L17
            r8 = 0
            if (r10 == 0) goto La
            int r1 = r10.length
            r3 = r1
            goto Lb
        La:
            r3 = r8
        Lb:
            if (r11 == 0) goto Le
            int r8 = r11.length
        Le:
            r5 = r8
            r1 = r9
            r2 = r10
            r4 = r11
            r6 = r12
            r7 = r13
            r0.enqueueDecryptionData(r1, r2, r3, r4, r5, r6, r7)
        L17:
            return
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void enqueueDecryptDataReplacement(int r13, byte[] r14, byte[] r15, byte[] r16, byte[] r17, boolean r18, int r19) {
            r12 = this;
            r6 = r16
            r8 = r17
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r12.f76168a
            if (r0 != 0) goto L9
            return
        L9:
            r12 = 0
            if (r14 == 0) goto Lf
            int r1 = r14.length
            r3 = r1
            goto L10
        Lf:
            r3 = r12
        L10:
            if (r15 == 0) goto L15
            int r1 = r15.length
            r5 = r1
            goto L16
        L15:
            r5 = r12
        L16:
            if (r6 == 0) goto L1b
            int r1 = r6.length
            r7 = r1
            goto L1c
        L1b:
            r7 = r12
        L1c:
            if (r8 == 0) goto L1f
            int r12 = r8.length
        L1f:
            r9 = r12
            r1 = r13
            r2 = r14
            r4 = r15
            r10 = r18
            r11 = r19
            r0.enqueueDecryptionDataReplacement(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int enqueueSample(int r10, long r11, long r13, java.nio.ByteBuffer r15, boolean r16) {
            r9 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r1 = r9.f76168a
            if (r1 == 0) goto L1c
            int r7 = r15.position()
            r1 = 0
            r15.position(r1)
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r9.f76168a
            r1 = r10
            r2 = r11
            r4 = r13
            r6 = r15
            r8 = r16
            int r0 = r0.enqueueSample(r1, r2, r4, r6, r7, r8)
            r15.position(r7)
            return r0
        L1c:
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int framesPerPacket() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            int r0 = r0.framesPerPacket()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final boolean hasPendingData() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            boolean r0 = r0.hasPendingData()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final com.apple.android.music.renderer.javanative.SVError init(com.google.android.exoplayer2.Format r3, java.nio.ByteBuffer r4) {
            r2 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r2.f76168a
            if (r0 == 0) goto L19
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI$AudioFormatDescription r0 = a(r3)
            r1 = 0
            com.apple.android.music.renderer.javanative.SVAudioDecoderConfig$SVAudioDecoderConfigSRef r4 = com.apple.android.music.renderer.javanative.SVAudioDecoderConfig.SVAudioDecoderConfigSRef.create(r4, r1, r1)
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r2 = r2.f76168a
            java.lang.String r3 = r3.sampleMimeType
            com.apple.android.music.renderer.javanative.SVError r2 = r2.init(r3, r0, r4)
            r4.deallocate()
            return r2
        L19:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final java.lang.String name() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.name()
            return r0
        L9:
            java.lang.String r0 = "null"
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int numberOfChannels() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            int r0 = r0.numberOfChannels()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int outputFormat() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            int r0 = r0.outputFormat()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final com.apple.android.music.renderer.javanative.SVError pause() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            com.apple.android.music.renderer.javanative.SVError r0 = r0.pause()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final boolean registerOutputBuffers(java.nio.ByteBuffer... r5) {
            r4 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r4.f76168a
            r1 = 0
            if (r0 == 0) goto L38
            if (r5 == 0) goto L38
            int r0 = r5.length
            if (r0 <= 0) goto L38
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2 = r1
        L10:
            int r3 = r5.length
            if (r1 >= r3) goto L2e
            com.apple.android.music.renderer.javanative.SVBuffer r2 = new com.apple.android.music.renderer.javanative.SVBuffer
            r3 = r5[r1]
            r2.<init>(r1, r3)
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r3 = r4.f76168a
            boolean r3 = r3.registerOutputBuffer(r2)
            if (r3 != 0) goto L27
            r2.deallocate()
            r2 = r3
            goto L2e
        L27:
            r0.add(r2)
            int r1 = r1 + 1
            r2 = r3
            goto L10
        L2e:
            java.util.ArrayList<com.apple.android.music.renderer.javanative.SVBuffer> r5 = r4.f76169b
            if (r5 == 0) goto L35
            r5.clear()
        L35:
            r4.f76169b = r0
            return r2
        L38:
            return r1
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final boolean requiresOutputBuffers() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            boolean r0 = r0.requiresOutputBuffers()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final com.apple.android.music.renderer.javanative.SVError reset() {
            r1 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r1.f76168a
            if (r0 == 0) goto L9
            com.apple.android.music.renderer.javanative.SVError r0 = r0.reset()
            goto La
        L9:
            r0 = 0
        La:
            java.util.ArrayList<com.apple.android.music.renderer.javanative.SVBuffer> r1 = r1.f76169b
            r1.clear()
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int samplingRate() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            int r0 = r0.samplingRate()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final void setObserver(com.apple.android.music.playback.renderer.SVAudioRendererObserver r1) {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            com.apple.android.music.renderer.javanative.SVFuseAudioDecoderObserver$SVAudioDecoderObserverPtr r1 = r1.getObserverJNIPtr()
            r0.setObserver(r1)
            return
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final com.apple.android.music.renderer.javanative.SVError start() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            com.apple.android.music.renderer.javanative.SVError r0 = r0.start()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final int state() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            int r0 = r0.state()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.renderer.SVAudioCodec
    public final com.apple.android.music.renderer.javanative.SVError stop() {
            r0 = this;
            com.apple.android.music.renderer.javanative.SVAudioDecoderJNI r0 = r0.f76168a
            if (r0 == 0) goto L9
            com.apple.android.music.renderer.javanative.SVError r0 = r0.stop()
            return r0
        L9:
            r0 = 0
            return r0
    }
}
