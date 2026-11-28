package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class PlayerMessage {
    private boolean deleteAfterDelivery;
    private android.os.Handler handler;
    private boolean isCanceled;
    private boolean isDelivered;
    private boolean isProcessed;
    private boolean isSent;
    private java.lang.Object payload;
    private long positionMs;
    private final com.google.android.exoplayer2.PlayerMessage.Sender sender;
    private final com.google.android.exoplayer2.PlayerMessage.Target target;
    private final com.google.android.exoplayer2.Timeline timeline;
    private int type;
    private int windowIndex;

    /* JADX INFO: compiled from: MusicApp */
    public interface Sender {
        void sendMessage(com.google.android.exoplayer2.PlayerMessage r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Target {
        void handleMessage(int r1, java.lang.Object r2) throws com.google.android.exoplayer2.ExoPlaybackException;
    }

    public PlayerMessage(com.google.android.exoplayer2.PlayerMessage.Sender r1, com.google.android.exoplayer2.PlayerMessage.Target r2, com.google.android.exoplayer2.Timeline r3, int r4, android.os.Handler r5) {
            r0 = this;
            r0.<init>()
            r0.sender = r1
            r0.target = r2
            r0.timeline = r3
            r0.handler = r5
            r0.windowIndex = r4
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.positionMs = r1
            r1 = 1
            r0.deleteAfterDelivery = r1
            return
    }

    public synchronized boolean blockUntilDelivered() throws java.lang.InterruptedException {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.isSent     // Catch: java.lang.Throwable -> L24
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L24
            android.os.Handler r0 = r2.handler     // Catch: java.lang.Throwable -> L24
            android.os.Looper r0 = r0.getLooper()     // Catch: java.lang.Throwable -> L24
            java.lang.Thread r0 = r0.getThread()     // Catch: java.lang.Throwable -> L24
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L24
            if (r0 == r1) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L24
        L1c:
            boolean r0 = r2.isProcessed     // Catch: java.lang.Throwable -> L24
            if (r0 != 0) goto L26
            r2.wait()     // Catch: java.lang.Throwable -> L24
            goto L1c
        L24:
            r0 = move-exception
            goto L2a
        L26:
            boolean r0 = r2.isDelivered     // Catch: java.lang.Throwable -> L24
            monitor-exit(r2)
            return r0
        L2a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            throw r0
    }

    public synchronized boolean blockUntilDelivered(long r2) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            r1 = this;
            monitor-enter(r1)
            com.google.android.exoplayer2.util.Clock r0 = com.google.android.exoplayer2.util.Clock.DEFAULT     // Catch: java.lang.Throwable -> L9
            boolean r2 = r1.blockUntilDelivered(r2, r0)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return r2
        L9:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r2
    }

    public synchronized boolean blockUntilDelivered(long r6, com.google.android.exoplayer2.util.Clock r8) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.isSent     // Catch: java.lang.Throwable -> L35
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L35
            android.os.Handler r0 = r5.handler     // Catch: java.lang.Throwable -> L35
            android.os.Looper r0 = r0.getLooper()     // Catch: java.lang.Throwable -> L35
            java.lang.Thread r0 = r0.getThread()     // Catch: java.lang.Throwable -> L35
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L35
            if (r0 == r1) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L35
            long r0 = r8.elapsedRealtime()     // Catch: java.lang.Throwable -> L35
            long r0 = r0 + r6
        L21:
            boolean r2 = r5.isProcessed     // Catch: java.lang.Throwable -> L35
            if (r2 != 0) goto L37
            r3 = 0
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L37
            r5.wait(r6)     // Catch: java.lang.Throwable -> L35
            long r6 = r8.elapsedRealtime()     // Catch: java.lang.Throwable -> L35
            long r6 = r0 - r6
            goto L21
        L35:
            r6 = move-exception
            goto L45
        L37:
            if (r2 == 0) goto L3d
            boolean r6 = r5.isDelivered     // Catch: java.lang.Throwable -> L35
            monitor-exit(r5)
            return r6
        L3d:
            java.util.concurrent.TimeoutException r6 = new java.util.concurrent.TimeoutException     // Catch: java.lang.Throwable -> L35
            java.lang.String r7 = "Message delivery timed out."
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L35
            throw r6     // Catch: java.lang.Throwable -> L35
        L45:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L35
            throw r6
    }

    public synchronized com.google.android.exoplayer2.PlayerMessage cancel() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.isSent     // Catch: java.lang.Throwable -> Lf
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> Lf
            r0 = 1
            r1.isCanceled = r0     // Catch: java.lang.Throwable -> Lf
            r0 = 0
            r1.markAsProcessed(r0)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)
            return r1
        Lf:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    public boolean getDeleteAfterDelivery() {
            r0 = this;
            boolean r0 = r0.deleteAfterDelivery
            return r0
    }

    public android.os.Handler getHandler() {
            r0 = this;
            android.os.Handler r0 = r0.handler
            return r0
    }

    public java.lang.Object getPayload() {
            r0 = this;
            java.lang.Object r0 = r0.payload
            return r0
    }

    public long getPositionMs() {
            r2 = this;
            long r0 = r2.positionMs
            return r0
    }

    public com.google.android.exoplayer2.PlayerMessage.Target getTarget() {
            r0 = this;
            com.google.android.exoplayer2.PlayerMessage$Target r0 = r0.target
            return r0
    }

    public com.google.android.exoplayer2.Timeline getTimeline() {
            r0 = this;
            com.google.android.exoplayer2.Timeline r0 = r0.timeline
            return r0
    }

    public int getType() {
            r0 = this;
            int r0 = r0.type
            return r0
    }

    public int getWindowIndex() {
            r0 = this;
            int r0 = r0.windowIndex
            return r0
    }

    public synchronized boolean isCanceled() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.isCanceled     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    public synchronized void markAsProcessed(boolean r2) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.isDelivered     // Catch: java.lang.Throwable -> Le
            r2 = r2 | r0
            r1.isDelivered = r2     // Catch: java.lang.Throwable -> Le
            r2 = 1
            r1.isProcessed = r2     // Catch: java.lang.Throwable -> Le
            r1.notifyAll()     // Catch: java.lang.Throwable -> Le
            monitor-exit(r1)
            return
        Le:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    public com.google.android.exoplayer2.PlayerMessage send() {
            r6 = this;
            boolean r0 = r6.isSent
            r1 = 1
            r0 = r0 ^ r1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            long r2 = r6.positionMs
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L17
            boolean r0 = r6.deleteAfterDelivery
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
        L17:
            r6.isSent = r1
            com.google.android.exoplayer2.PlayerMessage$Sender r0 = r6.sender
            r0.sendMessage(r6)
            return r6
    }

    public com.google.android.exoplayer2.PlayerMessage setDeleteAfterDelivery(boolean r2) {
            r1 = this;
            boolean r0 = r1.isSent
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.deleteAfterDelivery = r2
            return r1
    }

    public com.google.android.exoplayer2.PlayerMessage setHandler(android.os.Handler r2) {
            r1 = this;
            boolean r0 = r1.isSent
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.handler = r2
            return r1
    }

    public com.google.android.exoplayer2.PlayerMessage setPayload(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r1.isSent
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.payload = r2
            return r1
    }

    public com.google.android.exoplayer2.PlayerMessage setPosition(int r5, long r6) {
            r4 = this;
            boolean r0 = r4.isSent
            r1 = 1
            r0 = r0 ^ r1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 == 0) goto L11
            goto L12
        L11:
            r1 = 0
        L12:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r1)
            if (r5 < 0) goto L2c
            com.google.android.exoplayer2.Timeline r0 = r4.timeline
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L27
            com.google.android.exoplayer2.Timeline r0 = r4.timeline
            int r0 = r0.getWindowCount()
            if (r5 >= r0) goto L2c
        L27:
            r4.windowIndex = r5
            r4.positionMs = r6
            return r4
        L2c:
            com.google.android.exoplayer2.IllegalSeekPositionException r0 = new com.google.android.exoplayer2.IllegalSeekPositionException
            com.google.android.exoplayer2.Timeline r4 = r4.timeline
            r0.<init>(r4, r5, r6)
            throw r0
    }

    public com.google.android.exoplayer2.PlayerMessage setPosition(long r2) {
            r1 = this;
            boolean r0 = r1.isSent
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.positionMs = r2
            return r1
    }

    public com.google.android.exoplayer2.PlayerMessage setType(int r2) {
            r1 = this;
            boolean r0 = r1.isSent
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.type = r2
            return r1
    }
}
