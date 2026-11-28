package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface MediaSourceEventListener {

    /* JADX INFO: compiled from: MusicApp */
    public static final class EventDispatcher {
        private final java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler> listenerAndHandlers;
        public final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId mediaPeriodId;
        private final long mediaTimeOffsetMs;
        public final int windowIndex;

        /* JADX INFO: compiled from: MusicApp */
        public static final class ListenerAndHandler {
            public final android.os.Handler handler;
            public final com.google.android.exoplayer2.source.MediaSourceEventListener listener;

            public ListenerAndHandler(android.os.Handler r1, com.google.android.exoplayer2.source.MediaSourceEventListener r2) {
                    r0 = this;
                    r0.<init>()
                    r0.handler = r1
                    r0.listener = r2
                    return
            }
        }

        public EventDispatcher() {
                r6 = this;
                java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
                r1.<init>()
                r3 = 0
                r4 = 0
                r2 = 0
                r0 = r6
                r0.<init>(r1, r2, r3, r4)
                return
        }

        private EventDispatcher(java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler> r1, int r2, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3, long r4) {
                r0 = this;
                r0.<init>()
                r0.listenerAndHandlers = r1
                r0.windowIndex = r2
                r0.mediaPeriodId = r3
                r0.mediaTimeOffsetMs = r4
                return
        }

        public static /* synthetic */ void a(com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r0, com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
                r0.lambda$mediaPeriodCreated$0(r1, r2)
                return
        }

        private long adjustMediaTime(long r4) {
                r3 = this;
                long r4 = com.google.android.exoplayer2.C.usToMs(r4)
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r2 != 0) goto Le
                return r0
            Le:
                long r0 = r3.mediaTimeOffsetMs
                long r0 = r0 + r4
                return r0
        }

        public static /* synthetic */ void b(com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r0, com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
                r0.lambda$readingStarted$6(r1, r2)
                return
        }

        public static /* synthetic */ void c(com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r0, com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r2) {
                r0.lambda$downstreamFormatChanged$8(r1, r2)
                return
        }

        public static /* synthetic */ void d(com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r0, com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
                r0.lambda$upstreamDiscarded$7(r1, r2, r3)
                return
        }

        public static /* synthetic */ void e(com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r0, com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
                r0.lambda$mediaPeriodReleased$1(r1, r2)
                return
        }

        public static /* synthetic */ void f(com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r0, com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
                r0.lambda$loadCanceled$4(r1, r2, r3)
                return
        }

        public static /* synthetic */ void g(com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r0, com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
                r0.lambda$loadStarted$2(r1, r2, r3)
                return
        }

        public static /* synthetic */ void h(com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r0, com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
                r0.lambda$loadCompleted$3(r1, r2, r3)
                return
        }

        public static /* synthetic */ void i(com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r0, com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3, java.io.IOException r4, boolean r5) {
                r0.lambda$loadError$5(r1, r2, r3, r4, r5)
                return
        }

        private /* synthetic */ void lambda$downstreamFormatChanged$8(com.google.android.exoplayer2.source.MediaSourceEventListener r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
                r1 = this;
                int r0 = r1.windowIndex
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.mediaPeriodId
                r2.onDownstreamFormatChanged(r0, r1, r3)
                return
        }

        private /* synthetic */ void lambda$loadCanceled$4(com.google.android.exoplayer2.source.MediaSourceEventListener r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
                r1 = this;
                int r0 = r1.windowIndex
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.mediaPeriodId
                r2.onLoadCanceled(r0, r1, r3, r4)
                return
        }

        private /* synthetic */ void lambda$loadCompleted$3(com.google.android.exoplayer2.source.MediaSourceEventListener r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
                r1 = this;
                int r0 = r1.windowIndex
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.mediaPeriodId
                r2.onLoadCompleted(r0, r1, r3, r4)
                return
        }

        private /* synthetic */ void lambda$loadError$5(com.google.android.exoplayer2.source.MediaSourceEventListener r8, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r9, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r10, java.io.IOException r11, boolean r12) {
                r7 = this;
                int r1 = r7.windowIndex
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r7.mediaPeriodId
                r0 = r8
                r3 = r9
                r4 = r10
                r5 = r11
                r6 = r12
                r0.onLoadError(r1, r2, r3, r4, r5, r6)
                return
        }

        private /* synthetic */ void lambda$loadStarted$2(com.google.android.exoplayer2.source.MediaSourceEventListener r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
                r1 = this;
                int r0 = r1.windowIndex
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r1.mediaPeriodId
                r2.onLoadStarted(r0, r1, r3, r4)
                return
        }

        private /* synthetic */ void lambda$mediaPeriodCreated$0(com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
                r0 = this;
                int r0 = r0.windowIndex
                r1.onMediaPeriodCreated(r0, r2)
                return
        }

        private /* synthetic */ void lambda$mediaPeriodReleased$1(com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
                r0 = this;
                int r0 = r0.windowIndex
                r1.onMediaPeriodReleased(r0, r2)
                return
        }

        private /* synthetic */ void lambda$readingStarted$6(com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
                r0 = this;
                int r0 = r0.windowIndex
                r1.onReadingStarted(r0, r2)
                return
        }

        private /* synthetic */ void lambda$upstreamDiscarded$7(com.google.android.exoplayer2.source.MediaSourceEventListener r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
                r0 = this;
                int r0 = r0.windowIndex
                r1.onUpstreamDiscarded(r0, r2, r3)
                return
        }

        private void postOrRun(android.os.Handler r2, java.lang.Runnable r3) {
                r1 = this;
                android.os.Looper r1 = r2.getLooper()
                android.os.Looper r0 = android.os.Looper.myLooper()
                if (r1 != r0) goto Le
                r3.run()
                return
            Le:
                r2.post(r3)
                return
        }

        public void addEventListener(android.os.Handler r2, com.google.android.exoplayer2.source.MediaSourceEventListener r3) {
                r1 = this;
                if (r2 == 0) goto L6
                if (r3 == 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r1 = r1.listenerAndHandlers
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r0 = new com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler
                r0.<init>(r2, r3)
                r1.add(r0)
                return
        }

        public void downstreamFormatChanged(int r11, com.google.android.exoplayer2.Format r12, int r13, java.lang.Object r14, long r15) {
                r10 = this;
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r0 = new com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData
                r1 = r15
                long r6 = r10.adjustMediaTime(r1)
                r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r1 = 1
                r2 = r11
                r3 = r12
                r4 = r13
                r5 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6, r8)
                r10.downstreamFormatChanged(r0)
                return
        }

        public void downstreamFormatChanged(com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r6) {
                r5 = this;
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r0 = r5.listenerAndHandlers
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L20
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler) r1
                com.google.android.exoplayer2.source.MediaSourceEventListener r2 = r1.listener
                android.os.Handler r1 = r1.handler
                J4.F1 r3 = new J4.F1
                r4 = 1
                r3.<init>(r5, r2, r6, r4)
                r5.postOrRun(r1, r3)
                goto L6
            L20:
                return
        }

        public void loadCanceled(com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r5, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r6) {
                r4 = this;
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r0 = r4.listenerAndHandlers
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1f
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler) r1
                com.google.android.exoplayer2.source.MediaSourceEventListener r2 = r1.listener
                android.os.Handler r1 = r1.handler
                com.google.android.exoplayer2.source.f r3 = new com.google.android.exoplayer2.source.f
                r3.<init>(r4, r2, r5, r6)
                r4.postOrRun(r1, r3)
                goto L6
            L1f:
                return
        }

        public void loadCanceled(com.google.android.exoplayer2.upstream.DataSpec r11, android.net.Uri r12, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r13, int r14, int r15, com.google.android.exoplayer2.Format r16, int r17, java.lang.Object r18, long r19, long r21, long r23, long r25, long r27) {
                r10 = this;
                com.google.android.exoplayer2.source.MediaSourceEventListener$LoadEventInfo r0 = new com.google.android.exoplayer2.source.MediaSourceEventListener$LoadEventInfo
                r1 = r11
                r2 = r12
                r3 = r13
                r4 = r23
                r6 = r25
                r8 = r27
                r0.<init>(r1, r2, r3, r4, r6, r8)
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r11 = new com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData
                r12 = r19
                long r12 = r10.adjustMediaTime(r12)
                r1 = r21
                long r1 = r10.adjustMediaTime(r1)
                r19 = r11
                r25 = r12
                r20 = r14
                r21 = r15
                r22 = r16
                r23 = r17
                r24 = r18
                r27 = r1
                r19.<init>(r20, r21, r22, r23, r24, r25, r27)
                r10.loadCanceled(r0, r11)
                return
        }

        public void loadCanceled(com.google.android.exoplayer2.upstream.DataSpec r20, android.net.Uri r21, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r22, int r23, long r24, long r26, long r28) {
                r19 = this;
                r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r5 = -1
                r6 = 0
                r7 = 0
                r8 = 0
                r0 = r19
                r1 = r20
                r2 = r21
                r3 = r22
                r4 = r23
                r13 = r24
                r15 = r26
                r17 = r28
                r0.loadCanceled(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17)
                return
        }

        public void loadCompleted(com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r5, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r6) {
                r4 = this;
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r0 = r4.listenerAndHandlers
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1f
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler) r1
                com.google.android.exoplayer2.source.MediaSourceEventListener r2 = r1.listener
                android.os.Handler r1 = r1.handler
                com.google.android.exoplayer2.source.c r3 = new com.google.android.exoplayer2.source.c
                r3.<init>(r4, r2, r5, r6)
                r4.postOrRun(r1, r3)
                goto L6
            L1f:
                return
        }

        public void loadCompleted(com.google.android.exoplayer2.upstream.DataSpec r11, android.net.Uri r12, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r13, int r14, int r15, com.google.android.exoplayer2.Format r16, int r17, java.lang.Object r18, long r19, long r21, long r23, long r25, long r27) {
                r10 = this;
                com.google.android.exoplayer2.source.MediaSourceEventListener$LoadEventInfo r0 = new com.google.android.exoplayer2.source.MediaSourceEventListener$LoadEventInfo
                r1 = r11
                r2 = r12
                r3 = r13
                r4 = r23
                r6 = r25
                r8 = r27
                r0.<init>(r1, r2, r3, r4, r6, r8)
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r11 = new com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData
                r12 = r19
                long r12 = r10.adjustMediaTime(r12)
                r1 = r21
                long r1 = r10.adjustMediaTime(r1)
                r19 = r11
                r25 = r12
                r20 = r14
                r21 = r15
                r22 = r16
                r23 = r17
                r24 = r18
                r27 = r1
                r19.<init>(r20, r21, r22, r23, r24, r25, r27)
                r10.loadCompleted(r0, r11)
                return
        }

        public void loadCompleted(com.google.android.exoplayer2.upstream.DataSpec r20, android.net.Uri r21, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r22, int r23, long r24, long r26, long r28) {
                r19 = this;
                r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r5 = -1
                r6 = 0
                r7 = 0
                r8 = 0
                r0 = r19
                r1 = r20
                r2 = r21
                r3 = r22
                r4 = r23
                r13 = r24
                r15 = r26
                r17 = r28
                r0.loadCompleted(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17)
                return
        }

        public void loadError(com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r11, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r12, java.io.IOException r13, boolean r14) {
                r10 = this;
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r0 = r10.listenerAndHandlers
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L25
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler) r1
                com.google.android.exoplayer2.source.MediaSourceEventListener r4 = r1.listener
                android.os.Handler r1 = r1.handler
                I3.r0 r2 = new I3.r0
                r9 = 1
                r3 = r10
                r5 = r11
                r6 = r12
                r7 = r13
                r8 = r14
                r2.<init>(r3, r4, r5, r6, r7, r8, r9)
                r3.postOrRun(r1, r2)
                goto L6
            L25:
                return
        }

        public void loadError(com.google.android.exoplayer2.upstream.DataSpec r11, android.net.Uri r12, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r13, int r14, int r15, com.google.android.exoplayer2.Format r16, int r17, java.lang.Object r18, long r19, long r21, long r23, long r25, long r27, java.io.IOException r29, boolean r30) {
                r10 = this;
                com.google.android.exoplayer2.source.MediaSourceEventListener$LoadEventInfo r0 = new com.google.android.exoplayer2.source.MediaSourceEventListener$LoadEventInfo
                r1 = r11
                r2 = r12
                r3 = r13
                r4 = r23
                r6 = r25
                r8 = r27
                r0.<init>(r1, r2, r3, r4, r6, r8)
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r11 = new com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData
                r12 = r19
                long r12 = r10.adjustMediaTime(r12)
                r1 = r21
                long r1 = r10.adjustMediaTime(r1)
                r19 = r11
                r25 = r12
                r20 = r14
                r21 = r15
                r22 = r16
                r23 = r17
                r24 = r18
                r27 = r1
                r19.<init>(r20, r21, r22, r23, r24, r25, r27)
                r13 = r19
                r11 = r29
                r12 = r30
                r10.loadError(r0, r13, r11, r12)
                return
        }

        public void loadError(com.google.android.exoplayer2.upstream.DataSpec r22, android.net.Uri r23, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r24, int r25, long r26, long r28, long r30, java.io.IOException r32, boolean r33) {
                r21 = this;
                r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r5 = -1
                r6 = 0
                r7 = 0
                r8 = 0
                r0 = r21
                r1 = r22
                r2 = r23
                r3 = r24
                r4 = r25
                r13 = r26
                r15 = r28
                r17 = r30
                r19 = r32
                r20 = r33
                r0.loadError(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17, r19, r20)
                return
        }

        public void loadStarted(com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r5, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r6) {
                r4 = this;
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r0 = r4.listenerAndHandlers
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1f
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler) r1
                com.google.android.exoplayer2.source.MediaSourceEventListener r2 = r1.listener
                android.os.Handler r1 = r1.handler
                com.google.android.exoplayer2.source.e r3 = new com.google.android.exoplayer2.source.e
                r3.<init>(r4, r2, r5, r6)
                r4.postOrRun(r1, r3)
                goto L6
            L1f:
                return
        }

        public void loadStarted(com.google.android.exoplayer2.upstream.DataSpec r12, int r13, int r14, com.google.android.exoplayer2.Format r15, int r16, java.lang.Object r17, long r18, long r20, long r22) {
                r11 = this;
                com.google.android.exoplayer2.source.MediaSourceEventListener$LoadEventInfo r0 = new com.google.android.exoplayer2.source.MediaSourceEventListener$LoadEventInfo
                android.net.Uri r2 = r12.uri
                java.util.Map r3 = java.util.Collections.EMPTY_MAP
                r6 = 0
                r8 = 0
                r1 = r12
                r4 = r22
                r0.<init>(r1, r2, r3, r4, r6, r8)
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r1 = new com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData
                r2 = r18
                long r7 = r11.adjustMediaTime(r2)
                r2 = r20
                long r9 = r11.adjustMediaTime(r2)
                r2 = r13
                r3 = r14
                r4 = r15
                r5 = r16
                r6 = r17
                r1.<init>(r2, r3, r4, r5, r6, r7, r9)
                r11.loadStarted(r0, r1)
                return
        }

        public void loadStarted(com.google.android.exoplayer2.upstream.DataSpec r14, int r15, long r16) {
                r13 = this;
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r3 = -1
                r4 = 0
                r5 = 0
                r6 = 0
                r0 = r13
                r1 = r14
                r2 = r15
                r11 = r16
                r0.loadStarted(r1, r2, r3, r4, r5, r6, r7, r9, r11)
                return
        }

        public void mediaPeriodCreated() {
                r6 = this;
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r6.mediaPeriodId
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r0
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r1 = r6.listenerAndHandlers
                java.util.Iterator r1 = r1.iterator()
            Le:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L28
                java.lang.Object r2 = r1.next()
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r2 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler) r2
                com.google.android.exoplayer2.source.MediaSourceEventListener r3 = r2.listener
                android.os.Handler r2 = r2.handler
                com.google.android.exoplayer2.source.d r4 = new com.google.android.exoplayer2.source.d
                r5 = 0
                r4.<init>(r6, r3, r0, r5)
                r6.postOrRun(r2, r4)
                goto Le
            L28:
                return
        }

        public void mediaPeriodReleased() {
                r6 = this;
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r6.mediaPeriodId
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r0
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r1 = r6.listenerAndHandlers
                java.util.Iterator r1 = r1.iterator()
            Le:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L28
                java.lang.Object r2 = r1.next()
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r2 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler) r2
                com.google.android.exoplayer2.source.MediaSourceEventListener r3 = r2.listener
                android.os.Handler r2 = r2.handler
                Ak.k r4 = new Ak.k
                r5 = 1
                r4.<init>(r6, r3, r0, r5)
                r6.postOrRun(r2, r4)
                goto Le
            L28:
                return
        }

        public void readingStarted() {
                r6 = this;
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r6.mediaPeriodId
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r0
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r1 = r6.listenerAndHandlers
                java.util.Iterator r1 = r1.iterator()
            Le:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L28
                java.lang.Object r2 = r1.next()
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r2 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler) r2
                com.google.android.exoplayer2.source.MediaSourceEventListener r3 = r2.listener
                android.os.Handler r2 = r2.handler
                J4.I2 r4 = new J4.I2
                r5 = 1
                r4.<init>(r6, r3, r0, r5)
                r6.postOrRun(r2, r4)
                goto Le
            L28:
                return
        }

        public void removeEventListener(com.google.android.exoplayer2.source.MediaSourceEventListener r4) {
                r3 = this;
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r0 = r3.listenerAndHandlers
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1c
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler) r1
                com.google.android.exoplayer2.source.MediaSourceEventListener r2 = r1.listener
                if (r2 != r4) goto L6
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r2 = r3.listenerAndHandlers
                r2.remove(r1)
                goto L6
            L1c:
                return
        }

        public void upstreamDiscarded(int r11, long r12, long r14) {
                r10 = this;
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r0 = new com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData
                long r6 = r10.adjustMediaTime(r12)
                long r8 = r10.adjustMediaTime(r14)
                r1 = 1
                r3 = 0
                r4 = 3
                r5 = 0
                r2 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r8)
                r10.upstreamDiscarded(r0)
                return
        }

        public void upstreamDiscarded(com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r6) {
                r5 = this;
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r5.mediaPeriodId
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r0
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r1 = r5.listenerAndHandlers
                java.util.Iterator r1 = r1.iterator()
            Le:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L27
                java.lang.Object r2 = r1.next()
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler r2 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.ListenerAndHandler) r2
                com.google.android.exoplayer2.source.MediaSourceEventListener r3 = r2.listener
                android.os.Handler r2 = r2.handler
                com.google.android.exoplayer2.source.g r4 = new com.google.android.exoplayer2.source.g
                r4.<init>(r5, r3, r0, r6)
                r5.postOrRun(r2, r4)
                goto Le
            L27:
                return
        }

        public com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher withParameters(int r7, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r8, long r9) {
                r6 = this;
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = new com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher
                java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler> r1 = r6.listenerAndHandlers
                r2 = r7
                r3 = r8
                r4 = r9
                r0.<init>(r1, r2, r3, r4)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class LoadEventInfo {
        public final long bytesLoaded;
        public final com.google.android.exoplayer2.upstream.DataSpec dataSpec;
        public final long elapsedRealtimeMs;
        public final long loadDurationMs;
        public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> responseHeaders;
        public final android.net.Uri uri;

        public LoadEventInfo(com.google.android.exoplayer2.upstream.DataSpec r1, android.net.Uri r2, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r3, long r4, long r6, long r8) {
                r0 = this;
                r0.<init>()
                r0.dataSpec = r1
                r0.uri = r2
                r0.responseHeaders = r3
                r0.elapsedRealtimeMs = r4
                r0.loadDurationMs = r6
                r0.bytesLoaded = r8
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaLoadData {
        public final int dataType;
        public final long mediaEndTimeMs;
        public final long mediaStartTimeMs;
        public final com.google.android.exoplayer2.Format trackFormat;
        public final java.lang.Object trackSelectionData;
        public final int trackSelectionReason;
        public final int trackType;

        public MediaLoadData(int r1, int r2, com.google.android.exoplayer2.Format r3, int r4, java.lang.Object r5, long r6, long r8) {
                r0 = this;
                r0.<init>()
                r0.dataType = r1
                r0.trackType = r2
                r0.trackFormat = r3
                r0.trackSelectionReason = r4
                r0.trackSelectionData = r5
                r0.mediaStartTimeMs = r6
                r0.mediaEndTimeMs = r8
                return
        }
    }

    default void onDownstreamFormatChanged(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r0 = this;
            return
    }

    default void onLoadCanceled(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
            r0 = this;
            return
    }

    default void onLoadCompleted(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
            r0 = this;
            return
    }

    default void onLoadError(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4, java.io.IOException r5, boolean r6) {
            r0 = this;
            return
    }

    default void onLoadStarted(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
            r0 = this;
            return
    }

    default void onMediaPeriodCreated(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            return
    }

    default void onMediaPeriodReleased(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            return
    }

    default void onReadingStarted(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            return
    }

    default void onUpstreamDiscarded(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
            r0 = this;
            return
    }
}
