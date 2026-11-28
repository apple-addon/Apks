package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseMediaSource implements com.google.android.exoplayer2.source.MediaSource {
    private final java.util.HashSet<com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller> enabledMediaSourceCallers;
    private final com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher eventDispatcher;
    private android.os.Looper looper;
    private final java.util.ArrayList<com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller> mediaSourceCallers;
    private com.google.android.exoplayer2.Timeline timeline;

    public BaseMediaSource() {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 1
            r0.<init>(r1)
            r2.mediaSourceCallers = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>(r1)
            r2.enabledMediaSourceCallers = r0
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = new com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher
            r0.<init>()
            r2.eventDispatcher = r0
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public final void addEventListener(android.os.Handler r1, com.google.android.exoplayer2.source.MediaSourceEventListener r2) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.eventDispatcher
            r0.addEventListener(r1, r2)
            return
    }

    public final com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher createEventDispatcher(int r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2, long r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.eventDispatcher
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.withParameters(r1, r2, r3)
            return r0
    }

    public final com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher createEventDispatcher(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r4) {
            r3 = this;
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r3 = r3.eventDispatcher
            r0 = 0
            r1 = 0
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r3 = r3.withParameters(r0, r4, r1)
            return r3
    }

    public final com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher createEventDispatcher(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r3, long r4) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L5
            r1 = 1
            goto L6
        L5:
            r1 = r0
        L6:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = r2.eventDispatcher
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r2 = r2.withParameters(r0, r3, r4)
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public final void disable(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r3) {
            r2 = this;
            java.util.HashSet<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r0 = r2.enabledMediaSourceCallers
            boolean r0 = r0.isEmpty()
            java.util.HashSet<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r1 = r2.enabledMediaSourceCallers
            r1.remove(r3)
            if (r0 != 0) goto L18
            java.util.HashSet<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r3 = r2.enabledMediaSourceCallers
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L18
            r2.disableInternal()
        L18:
            return
    }

    public void disableInternal() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public final void enable(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r3) {
            r2 = this;
            android.os.Looper r0 = r2.looper
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            java.util.HashSet<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r0 = r2.enabledMediaSourceCallers
            boolean r0 = r0.isEmpty()
            java.util.HashSet<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r1 = r2.enabledMediaSourceCallers
            r1.add(r3)
            if (r0 == 0) goto L15
            r2.enableInternal()
        L15:
            return
    }

    public void enableInternal() {
            r0 = this;
            return
    }

    public final boolean isEnabled() {
            r0 = this;
            java.util.HashSet<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r0 = r0.enabledMediaSourceCallers
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public final void prepareSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r4, com.google.android.exoplayer2.upstream.TransferListener r5) {
            r3 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = r3.looper
            if (r1 == 0) goto Ld
            if (r1 != r0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            goto Le
        Ld:
            r1 = 1
        Le:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
            com.google.android.exoplayer2.Timeline r1 = r3.timeline
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r2 = r3.mediaSourceCallers
            r2.add(r4)
            android.os.Looper r2 = r3.looper
            if (r2 != 0) goto L27
            r3.looper = r0
            java.util.HashSet<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r0 = r3.enabledMediaSourceCallers
            r0.add(r4)
            r3.prepareSourceInternal(r5)
            return
        L27:
            if (r1 == 0) goto L2f
            r3.enable(r4)
            r4.onSourceInfoRefreshed(r3, r1)
        L2f:
            return
    }

    public abstract void prepareSourceInternal(com.google.android.exoplayer2.upstream.TransferListener r1);

    public final void refreshSourceInfo(com.google.android.exoplayer2.Timeline r3) {
            r2 = this;
            r2.timeline = r3
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r0 = r2.mediaSourceCallers
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L18
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r1 = (com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller) r1
            r1.onSourceInfoRefreshed(r2, r3)
            goto L8
        L18:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public final void releaseSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r2) {
            r1 = this;
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r0 = r1.mediaSourceCallers
            r0.remove(r2)
            java.util.ArrayList<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r0 = r1.mediaSourceCallers
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1b
            r2 = 0
            r1.looper = r2
            r1.timeline = r2
            java.util.HashSet<com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller> r2 = r1.enabledMediaSourceCallers
            r2.clear()
            r1.releaseSourceInternal()
            return
        L1b:
            r1.disable(r2)
            return
    }

    public abstract void releaseSourceInternal();

    @Override // com.google.android.exoplayer2.source.MediaSource
    public final void removeEventListener(com.google.android.exoplayer2.source.MediaSourceEventListener r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r0.eventDispatcher
            r0.removeEventListener(r1)
            return
    }
}
