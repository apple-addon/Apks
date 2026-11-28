package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface AudioRendererEventListener {

    /* JADX INFO: compiled from: MusicApp */
    public static final class EventDispatcher {
        private final android.os.Handler handler;
        private final com.google.android.exoplayer2.audio.AudioRendererEventListener listener;

        public EventDispatcher(android.os.Handler r1, com.google.android.exoplayer2.audio.AudioRendererEventListener r2) {
                r0 = this;
                r0.<init>()
                if (r2 == 0) goto Lc
                java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
                android.os.Handler r1 = (android.os.Handler) r1
                goto Ld
            Lc:
                r1 = 0
            Ld:
                r0.handler = r1
                r0.listener = r2
                return
        }

        public static /* synthetic */ void a(com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher r0, java.lang.Object r1, com.google.android.exoplayer2.Format r2) {
                r0.lambda$inputFormatChanged$2(r1, r2)
                return
        }

        public static /* synthetic */ void b(com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher r0, int r1, int r2) {
                r0.lambda$onDeviceWithLowerSampleRate$8(r1, r2)
                return
        }

        public static /* synthetic */ void c(com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher r0) {
                r0.lambda$filledFirstDecodedBuffer$7()
                return
        }

        public static /* synthetic */ void d(com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher r0, int r1, long r2, long r4) {
                r0.lambda$audioTrackUnderrun$3(r1, r2, r4)
                return
        }

        public static /* synthetic */ void e(com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher r0, com.google.android.exoplayer2.decoder.DecoderCounters r1) {
                r0.lambda$disabled$4(r1)
                return
        }

        public static /* synthetic */ void f(com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher r0) {
                r0.lambda$renderedFirstFrame$6()
                return
        }

        public static /* synthetic */ void g(com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher r0, com.google.android.exoplayer2.decoder.DecoderCounters r1) {
                r0.lambda$enabled$0(r1)
                return
        }

        public static /* synthetic */ void h(com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher r0, int r1) {
                r0.lambda$audioSessionId$5(r1)
                return
        }

        public static /* synthetic */ void i(com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher r0, java.lang.String r1, long r2, long r4) {
                r0.lambda$decoderInitialized$1(r1, r2, r4)
                return
        }

        private /* synthetic */ void lambda$audioSessionId$5(int r1) {
                r0 = this;
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r0.onAudioSessionId(r1)
                return
        }

        private /* synthetic */ void lambda$audioTrackUnderrun$3(int r7, long r8, long r10) {
                r6 = this;
                com.google.android.exoplayer2.audio.AudioRendererEventListener r6 = r6.listener
                java.lang.Object r6 = com.google.android.exoplayer2.util.Util.castNonNull(r6)
                r0 = r6
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r1 = r7
                r2 = r8
                r4 = r10
                r0.onAudioSinkUnderrun(r1, r2, r4)
                return
        }

        private /* synthetic */ void lambda$decoderInitialized$1(java.lang.String r7, long r8, long r10) {
                r6 = this;
                com.google.android.exoplayer2.audio.AudioRendererEventListener r6 = r6.listener
                java.lang.Object r6 = com.google.android.exoplayer2.util.Util.castNonNull(r6)
                r0 = r6
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r1 = r7
                r2 = r8
                r4 = r10
                r0.onAudioDecoderInitialized(r1, r2, r4)
                return
        }

        private /* synthetic */ void lambda$disabled$4(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
                r0 = this;
                r1.ensureUpdated()
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r0.onAudioDisabled(r1)
                return
        }

        private /* synthetic */ void lambda$enabled$0(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
                r0 = this;
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r0.onAudioEnabled(r1)
                return
        }

        private /* synthetic */ void lambda$filledFirstDecodedBuffer$7() {
                r0 = this;
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r0.onFilledFirstDecodedBuffer()
                return
        }

        private /* synthetic */ void lambda$inputFormatChanged$2(java.lang.Object r1, com.google.android.exoplayer2.Format r2) {
                r0 = this;
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r0.onAudioInputFormatChanged(r1, r2)
                return
        }

        private /* synthetic */ void lambda$onDeviceWithLowerSampleRate$8(int r1, int r2) {
                r0 = this;
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r0.onDeviceWithLowerSampleRate(r1, r2)
                return
        }

        private /* synthetic */ void lambda$renderedFirstFrame$6() {
                r0 = this;
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.audio.AudioRendererEventListener r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener) r0
                r0.onRenderedAudioFirstFrame()
                return
        }

        public void audioSessionId(int r3) {
                r2 = this;
                android.os.Handler r0 = r2.handler
                if (r0 == 0) goto Lc
                com.google.android.exoplayer2.audio.c r1 = new com.google.android.exoplayer2.audio.c
                r1.<init>(r2, r3)
                r0.post(r1)
            Lc:
                return
        }

        public void audioTrackUnderrun(int r9, long r10, long r12) {
                r8 = this;
                android.os.Handler r0 = r8.handler
                if (r0 == 0) goto L10
                com.google.android.exoplayer2.audio.d r1 = new com.google.android.exoplayer2.audio.d
                r2 = r8
                r3 = r9
                r4 = r10
                r6 = r12
                r1.<init>(r2, r3, r4, r6)
                r0.post(r1)
            L10:
                return
        }

        public void decoderInitialized(java.lang.String r9, long r10, long r12) {
                r8 = this;
                android.os.Handler r0 = r8.handler
                if (r0 == 0) goto L10
                com.google.android.exoplayer2.audio.b r1 = new com.google.android.exoplayer2.audio.b
                r2 = r8
                r3 = r9
                r4 = r10
                r6 = r12
                r1.<init>(r2, r3, r4, r6)
                r0.post(r1)
            L10:
                return
        }

        public void disabled(com.google.android.exoplayer2.decoder.DecoderCounters r4) {
                r3 = this;
                r4.ensureUpdated()
                android.os.Handler r0 = r3.handler
                if (r0 == 0) goto L10
                J4.O1 r1 = new J4.O1
                r2 = 1
                r1.<init>(r3, r2, r4)
                r0.post(r1)
            L10:
                return
        }

        public void enabled(com.google.android.exoplayer2.decoder.DecoderCounters r4) {
                r3 = this;
                android.os.Handler r0 = r3.handler
                if (r0 == 0) goto Ld
                C3.k0 r1 = new C3.k0
                r2 = 2
                r1.<init>(r3, r2, r4)
                r0.post(r1)
            Ld:
                return
        }

        public void filledFirstDecodedBuffer() {
                r3 = this;
                android.os.Handler r0 = r3.handler
                if (r0 == 0) goto Ld
                A3.b r1 = new A3.b
                r2 = 5
                r1.<init>(r3, r2)
                r0.post(r1)
            Ld:
                return
        }

        public void inputFormatChanged(java.lang.Object r4, com.google.android.exoplayer2.Format r5) {
                r3 = this;
                android.os.Handler r0 = r3.handler
                if (r0 == 0) goto Ld
                J6.j r1 = new J6.j
                r2 = 1
                r1.<init>(r3, r4, r5, r2)
                r0.post(r1)
            Ld:
                return
        }

        public void onDeviceWithLowerSampleRate(int r3, int r4) {
                r2 = this;
                android.os.Handler r0 = r2.handler
                if (r0 == 0) goto Lc
                com.google.android.exoplayer2.audio.a r1 = new com.google.android.exoplayer2.audio.a
                r1.<init>(r2, r3, r4)
                r0.post(r1)
            Lc:
                return
        }

        public void renderedFirstFrame() {
                r3 = this;
                android.os.Handler r0 = r3.handler
                if (r0 == 0) goto Ld
                I3.y r1 = new I3.y
                r2 = 4
                r1.<init>(r3, r2)
                r0.post(r1)
            Ld:
                return
        }
    }

    default void onAudioDecoderInitialized(java.lang.String r1, long r2, long r4) {
            r0 = this;
            return
    }

    default void onAudioDisabled(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
            r0 = this;
            return
    }

    default void onAudioEnabled(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
            r0 = this;
            return
    }

    default void onAudioInputFormatChanged(java.lang.Object r1, com.google.android.exoplayer2.Format r2) {
            r0 = this;
            return
    }

    default void onAudioSessionId(int r1) {
            r0 = this;
            return
    }

    default void onAudioSinkUnderrun(int r1, long r2, long r4) {
            r0 = this;
            return
    }

    default void onDeviceWithLowerSampleRate(int r1, int r2) {
            r0 = this;
            return
    }

    default void onFilledFirstDecodedBuffer() {
            r0 = this;
            return
    }

    default void onRenderedAudioFirstFrame() {
            r0 = this;
            return
    }
}
