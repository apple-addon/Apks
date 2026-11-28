package com.google.android.exoplayer2.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface VideoRendererEventListener {

    /* JADX INFO: compiled from: MusicApp */
    public static final class EventDispatcher {
        private final android.os.Handler handler;
        private final com.google.android.exoplayer2.video.VideoRendererEventListener listener;

        public EventDispatcher(android.os.Handler r1, com.google.android.exoplayer2.video.VideoRendererEventListener r2) {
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

        public static /* synthetic */ void a(com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher r0, com.google.android.exoplayer2.decoder.DecoderCounters r1) {
                r0.lambda$disabled$6(r1)
                return
        }

        public static /* synthetic */ void b(com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher r0, int r1, long r2) {
                r0.lambda$droppedFrames$3(r1, r2)
                return
        }

        public static /* synthetic */ void c(com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher r0, android.view.Surface r1) {
                r0.lambda$renderedFirstFrame$5(r1)
                return
        }

        public static /* synthetic */ void d(com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher r0, com.google.android.exoplayer2.decoder.DecoderCounters r1) {
                r0.lambda$enabled$0(r1)
                return
        }

        public static /* synthetic */ void e(com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher r0, java.lang.String r1, long r2, long r4) {
                r0.lambda$decoderInitialized$1(r1, r2, r4)
                return
        }

        public static /* synthetic */ void f(com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher r0, int r1, int r2, int r3, float r4) {
                r0.lambda$videoSizeChanged$4(r1, r2, r3, r4)
                return
        }

        public static /* synthetic */ void g(com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher r0, com.google.android.exoplayer2.Format r1) {
                r0.lambda$inputFormatChanged$2(r1)
                return
        }

        private /* synthetic */ void lambda$decoderInitialized$1(java.lang.String r7, long r8, long r10) {
                r6 = this;
                com.google.android.exoplayer2.video.VideoRendererEventListener r6 = r6.listener
                java.lang.Object r6 = com.google.android.exoplayer2.util.Util.castNonNull(r6)
                r0 = r6
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r1 = r7
                r2 = r8
                r4 = r10
                r0.onVideoDecoderInitialized(r1, r2, r4)
                return
        }

        private /* synthetic */ void lambda$disabled$6(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
                r0 = this;
                r1.ensureUpdated()
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onVideoDisabled(r1)
                return
        }

        private /* synthetic */ void lambda$droppedFrames$3(int r1, long r2) {
                r0 = this;
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onDroppedFrames(r1, r2)
                return
        }

        private /* synthetic */ void lambda$enabled$0(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
                r0 = this;
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onVideoEnabled(r1)
                return
        }

        private /* synthetic */ void lambda$inputFormatChanged$2(com.google.android.exoplayer2.Format r1) {
                r0 = this;
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onVideoInputFormatChanged(r1)
                return
        }

        private /* synthetic */ void lambda$renderedFirstFrame$5(android.view.Surface r1) {
                r0 = this;
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onRenderedFirstFrame(r1)
                return
        }

        private /* synthetic */ void lambda$videoSizeChanged$4(int r1, int r2, int r3, float r4) {
                r0 = this;
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = r0.listener
                java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
                com.google.android.exoplayer2.video.VideoRendererEventListener r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener) r0
                r0.onVideoSizeChanged(r1, r2, r3, r4)
                return
        }

        public void decoderInitialized(java.lang.String r9, long r10, long r12) {
                r8 = this;
                android.os.Handler r0 = r8.handler
                if (r0 == 0) goto L10
                com.google.android.exoplayer2.video.c r1 = new com.google.android.exoplayer2.video.c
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
                X3.B r1 = new X3.B
                r2 = 2
                r1.<init>(r3, r2, r4)
                r0.post(r1)
            L10:
                return
        }

        public void droppedFrames(int r3, long r4) {
                r2 = this;
                android.os.Handler r0 = r2.handler
                if (r0 == 0) goto Lc
                com.google.android.exoplayer2.video.b r1 = new com.google.android.exoplayer2.video.b
                r1.<init>(r2, r3, r4)
                r0.post(r1)
            Lc:
                return
        }

        public void enabled(com.google.android.exoplayer2.decoder.DecoderCounters r3) {
                r2 = this;
                android.os.Handler r0 = r2.handler
                if (r0 == 0) goto Lc
                com.google.android.exoplayer2.video.d r1 = new com.google.android.exoplayer2.video.d
                r1.<init>(r2, r3)
                r0.post(r1)
            Lc:
                return
        }

        public void inputFormatChanged(java.lang.Object r3, com.google.android.exoplayer2.Format r4) {
                r2 = this;
                android.os.Handler r3 = r2.handler
                if (r3 == 0) goto Ld
                J4.g r0 = new J4.g
                r1 = 1
                r0.<init>(r2, r1, r4)
                r3.post(r0)
            Ld:
                return
        }

        public void renderedFirstFrame(android.view.Surface r4) {
                r3 = this;
                android.os.Handler r0 = r3.handler
                if (r0 == 0) goto Ld
                com.apple.android.music.listennow.k r1 = new com.apple.android.music.listennow.k
                r2 = 1
                r1.<init>(r3, r2, r4)
                r0.post(r1)
            Ld:
                return
        }

        public void videoSizeChanged(int r8, int r9, int r10, float r11) {
                r7 = this;
                android.os.Handler r0 = r7.handler
                if (r0 == 0) goto L11
                com.google.android.exoplayer2.video.a r1 = new com.google.android.exoplayer2.video.a
                r2 = r7
                r3 = r8
                r4 = r9
                r5 = r10
                r6 = r11
                r1.<init>(r2, r3, r4, r5, r6)
                r0.post(r1)
            L11:
                return
        }
    }

    default void onDroppedFrames(int r1, long r2) {
            r0 = this;
            return
    }

    default void onRenderedFirstFrame(android.view.Surface r1) {
            r0 = this;
            return
    }

    default void onVideoDecoderInitialized(java.lang.String r1, long r2, long r4) {
            r0 = this;
            return
    }

    default void onVideoDisabled(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
            r0 = this;
            return
    }

    default void onVideoEnabled(com.google.android.exoplayer2.decoder.DecoderCounters r1) {
            r0 = this;
            return
    }

    default void onVideoInputFormatChanged(com.google.android.exoplayer2.Format r1) {
            r0 = this;
            return
    }

    default void onVideoSizeChanged(int r1, int r2, int r3, float r4) {
            r0 = this;
            return
    }
}
