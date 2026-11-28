package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class CompositeMediaSource<T> extends com.google.android.exoplayer2.source.BaseMediaSource {
    private final java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener> childSources;
    private android.os.Handler eventHandler;
    private com.google.android.exoplayer2.upstream.TransferListener mediaTransferListener;

    /* JADX INFO: compiled from: MusicApp */
    public final class ForwardingEventListener implements com.google.android.exoplayer2.source.MediaSourceEventListener {
        private com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher eventDispatcher;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final T f52542id;
        final /* synthetic */ com.google.android.exoplayer2.source.CompositeMediaSource this$0;

        public ForwardingEventListener(com.google.android.exoplayer2.source.CompositeMediaSource r2, T r3) {
                r1 = this;
                r1.this$0 = r2
                r1.<init>()
                r0 = 0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = r2.createEventDispatcher(r0)
                r1.eventDispatcher = r2
                r1.f52542id = r3
                return
        }

        private boolean maybeUpdateEventDispatcher(int r4, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r5) {
                r3 = this;
                if (r5 == 0) goto Le
                com.google.android.exoplayer2.source.CompositeMediaSource r0 = r3.this$0
                T r1 = r3.f52542id
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = r0.getMediaPeriodIdForChildMediaPeriodId(r1, r5)
                if (r5 != 0) goto Lf
                r3 = 0
                return r3
            Le:
                r5 = 0
            Lf:
                com.google.android.exoplayer2.source.CompositeMediaSource r0 = r3.this$0
                T r1 = r3.f52542id
                int r4 = r0.getWindowIndexForChildWindowIndex(r1, r4)
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r3.eventDispatcher
                int r1 = r0.windowIndex
                if (r1 != r4) goto L25
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.mediaPeriodId
                boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r5)
                if (r0 != 0) goto L2f
            L25:
                com.google.android.exoplayer2.source.CompositeMediaSource r0 = r3.this$0
                r1 = 0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r4 = r0.createEventDispatcher(r4, r5, r1)
                r3.eventDispatcher = r4
            L2f:
                r3 = 1
                return r3
        }

        private com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData maybeUpdateMediaLoadData(com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r15) {
                r14 = this;
                com.google.android.exoplayer2.source.CompositeMediaSource r0 = r14.this$0
                T r1 = r14.f52542id
                long r2 = r15.mediaStartTimeMs
                long r10 = r0.getMediaTimeForChildMediaTime(r1, r2)
                com.google.android.exoplayer2.source.CompositeMediaSource r0 = r14.this$0
                T r14 = r14.f52542id
                long r1 = r15.mediaEndTimeMs
                long r12 = r0.getMediaTimeForChildMediaTime(r14, r1)
                long r0 = r15.mediaStartTimeMs
                int r14 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r14 != 0) goto L21
                long r0 = r15.mediaEndTimeMs
                int r14 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
                if (r14 != 0) goto L21
                return r15
            L21:
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r4 = new com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData
                int r5 = r15.dataType
                int r6 = r15.trackType
                com.google.android.exoplayer2.Format r7 = r15.trackFormat
                int r8 = r15.trackSelectionReason
                java.lang.Object r9 = r15.trackSelectionData
                r4.<init>(r5, r6, r7, r8, r9, r10, r12)
                return r4
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onDownstreamFormatChanged(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
                r0 = this;
                boolean r1 = r0.maybeUpdateEventDispatcher(r1, r2)
                if (r1 == 0) goto Lf
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = r0.eventDispatcher
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r0 = r0.maybeUpdateMediaLoadData(r3)
                r1.downstreamFormatChanged(r0)
            Lf:
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadCanceled(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
                r0 = this;
                boolean r1 = r0.maybeUpdateEventDispatcher(r1, r2)
                if (r1 == 0) goto Lf
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = r0.eventDispatcher
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r0 = r0.maybeUpdateMediaLoadData(r4)
                r1.loadCanceled(r3, r0)
            Lf:
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadCompleted(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
                r0 = this;
                boolean r1 = r0.maybeUpdateEventDispatcher(r1, r2)
                if (r1 == 0) goto Lf
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = r0.eventDispatcher
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r0 = r0.maybeUpdateMediaLoadData(r4)
                r1.loadCompleted(r3, r0)
            Lf:
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadError(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4, java.io.IOException r5, boolean r6) {
                r0 = this;
                boolean r1 = r0.maybeUpdateEventDispatcher(r1, r2)
                if (r1 == 0) goto Lf
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = r0.eventDispatcher
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r0 = r0.maybeUpdateMediaLoadData(r4)
                r1.loadError(r3, r0, r5, r6)
            Lf:
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadStarted(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo r3, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r4) {
                r0 = this;
                boolean r1 = r0.maybeUpdateEventDispatcher(r1, r2)
                if (r1 == 0) goto Lf
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = r0.eventDispatcher
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r0 = r0.maybeUpdateMediaLoadData(r4)
                r1.loadStarted(r3, r0)
            Lf:
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onMediaPeriodCreated(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
                r0 = this;
                boolean r1 = r0.maybeUpdateEventDispatcher(r1, r2)
                if (r1 == 0) goto L1d
                com.google.android.exoplayer2.source.CompositeMediaSource r1 = r0.this$0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = r0.eventDispatcher
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.mediaPeriodId
                java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r2
                boolean r1 = r1.shouldDispatchCreateOrReleaseEvent(r2)
                if (r1 == 0) goto L1d
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.eventDispatcher
                r0.mediaPeriodCreated()
            L1d:
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onMediaPeriodReleased(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
                r0 = this;
                boolean r1 = r0.maybeUpdateEventDispatcher(r1, r2)
                if (r1 == 0) goto L1d
                com.google.android.exoplayer2.source.CompositeMediaSource r1 = r0.this$0
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = r0.eventDispatcher
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = r2.mediaPeriodId
                java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r2 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r2
                boolean r1 = r1.shouldDispatchCreateOrReleaseEvent(r2)
                if (r1 == 0) goto L1d
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.eventDispatcher
                r0.mediaPeriodReleased()
            L1d:
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onReadingStarted(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
                r0 = this;
                boolean r1 = r0.maybeUpdateEventDispatcher(r1, r2)
                if (r1 == 0) goto Lb
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.eventDispatcher
                r0.readingStarted()
            Lb:
                return
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onUpstreamDiscarded(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData r3) {
                r0 = this;
                boolean r1 = r0.maybeUpdateEventDispatcher(r1, r2)
                if (r1 == 0) goto Lf
                com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = r0.eventDispatcher
                com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r0 = r0.maybeUpdateMediaLoadData(r3)
                r1.upstreamDiscarded(r0)
            Lf:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaSourceAndListener {
        public final com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller caller;
        public final com.google.android.exoplayer2.source.MediaSourceEventListener eventListener;
        public final com.google.android.exoplayer2.source.MediaSource mediaSource;

        public MediaSourceAndListener(com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r2, com.google.android.exoplayer2.source.MediaSourceEventListener r3) {
                r0 = this;
                r0.<init>()
                r0.mediaSource = r1
                r0.caller = r2
                r0.eventListener = r3
                return
        }
    }

    public CompositeMediaSource() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.childSources = r0
            return
    }

    public static /* synthetic */ void a(com.google.android.exoplayer2.source.CompositeMediaSource r0, java.lang.Object r1, com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.Timeline r3) {
            r0.lambda$prepareChildSource$0(r1, r2, r3)
            return
    }

    private /* synthetic */ void lambda$prepareChildSource$0(java.lang.Object r1, com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.Timeline r3) {
            r0 = this;
            r0.onChildSourceInfoRefreshed(r1, r2, r3)
            return
    }

    public final void disableChildSource(T r1) {
            r0 = this;
            java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener> r0 = r0.childSources
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r0 = (com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener) r0
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r0 = (com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener) r0
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSource
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r0 = r0.caller
            r1.disable(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void disableInternal() {
            r2 = this;
            java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener> r2 = r2.childSources
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r2.next()
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r0 = (com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener) r0
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSource
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r0 = r0.caller
            r1.disable(r0)
            goto La
        L1e:
            return
    }

    public final void enableChildSource(T r1) {
            r0 = this;
            java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener> r0 = r0.childSources
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r0 = (com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener) r0
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r0 = (com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener) r0
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSource
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r0 = r0.caller
            r1.enable(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void enableInternal() {
            r2 = this;
            java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener> r2 = r2.childSources
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r2.next()
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r0 = (com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener) r0
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSource
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r0 = r0.caller
            r1.enable(r0)
            goto La
        L1e:
            return
    }

    public com.google.android.exoplayer2.source.MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(T r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2) {
            r0 = this;
            return r2
    }

    public long getMediaTimeForChildMediaTime(T r1, long r2) {
            r0 = this;
            return r2
    }

    public int getWindowIndexForChildWindowIndex(T r1, int r2) {
            r0 = this;
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r1 = this;
            java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener> r1 = r1.childSources
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r1.next()
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r0 = (com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener) r0
            com.google.android.exoplayer2.source.MediaSource r0 = r0.mediaSource
            r0.maybeThrowSourceInfoRefreshError()
            goto La
        L1c:
            return
    }

    public abstract void onChildSourceInfoRefreshed(T r1, com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.Timeline r3);

    public final void prepareChildSource(T r5, com.google.android.exoplayer2.source.MediaSource r6) {
            r4 = this;
            java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener> r0 = r4.childSources
            boolean r0 = r0.containsKey(r5)
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            com.google.android.exoplayer2.source.a r0 = new com.google.android.exoplayer2.source.a
            r0.<init>(r4, r5)
            com.google.android.exoplayer2.source.CompositeMediaSource$ForwardingEventListener r1 = new com.google.android.exoplayer2.source.CompositeMediaSource$ForwardingEventListener
            r1.<init>(r4, r5)
            java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener> r2 = r4.childSources
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r3 = new com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener
            r3.<init>(r6, r0, r1)
            r2.put(r5, r3)
            android.os.Handler r5 = r4.eventHandler
            java.lang.Object r5 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r5)
            android.os.Handler r5 = (android.os.Handler) r5
            r6.addEventListener(r5, r1)
            com.google.android.exoplayer2.upstream.TransferListener r5 = r4.mediaTransferListener
            r6.prepareSource(r0, r5)
            boolean r4 = r4.isEnabled()
            if (r4 != 0) goto L38
            r6.disable(r0)
        L38:
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            r0.mediaTransferListener = r1
            android.os.Handler r1 = new android.os.Handler
            r1.<init>()
            r0.eventHandler = r1
            return
    }

    public final void releaseChildSource(T r2) {
            r1 = this;
            java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener> r1 = r1.childSources
            java.lang.Object r1 = r1.remove(r2)
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r1 = (com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener) r1
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r1 = (com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener) r1
            com.google.android.exoplayer2.source.MediaSource r2 = r1.mediaSource
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r0 = r1.caller
            r2.releaseSource(r0)
            com.google.android.exoplayer2.source.MediaSource r2 = r1.mediaSource
            com.google.android.exoplayer2.source.MediaSourceEventListener r1 = r1.eventListener
            r2.removeEventListener(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
            r4 = this;
            java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener> r0 = r4.childSources
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener r1 = (com.google.android.exoplayer2.source.CompositeMediaSource.MediaSourceAndListener) r1
            com.google.android.exoplayer2.source.MediaSource r2 = r1.mediaSource
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r3 = r1.caller
            r2.releaseSource(r3)
            com.google.android.exoplayer2.source.MediaSource r2 = r1.mediaSource
            com.google.android.exoplayer2.source.MediaSourceEventListener r1 = r1.eventListener
            r2.removeEventListener(r1)
            goto La
        L25:
            java.util.HashMap<T, com.google.android.exoplayer2.source.CompositeMediaSource$MediaSourceAndListener> r4 = r4.childSources
            r4.clear()
            return
    }

    public boolean shouldDispatchCreateOrReleaseEvent(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1) {
            r0 = this;
            r0 = 1
            return r0
    }
}
