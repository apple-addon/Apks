package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class PriorityTaskManager {
    private int highestPriority;
    private final java.lang.Object lock;
    private final java.util.PriorityQueue<java.lang.Integer> queue;

    /* JADX INFO: compiled from: MusicApp */
    public static class PriorityTooLowException extends java.io.IOException {
        public PriorityTooLowException(int r4, int r5) {
                r3 = this;
                java.lang.String r0 = "Priority too low [priority="
                java.lang.String r1 = ", highest="
                java.lang.String r2 = "]"
                java.lang.String r4 = B3.b.a(r0, r4, r1, r5, r2)
                r3.<init>(r4)
                return
        }
    }

    public PriorityTaskManager() {
            r3 = this;
            r3.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.lock = r0
            java.util.PriorityQueue r0 = new java.util.PriorityQueue
            r1 = 10
            java.util.Comparator r2 = java.util.Collections.reverseOrder()
            r0.<init>(r1, r2)
            r3.queue = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.highestPriority = r0
            return
    }

    public void add(int r4) {
            r3 = this;
            java.lang.Object r0 = r3.lock
            monitor-enter(r0)
            java.util.PriorityQueue<java.lang.Integer> r1 = r3.queue     // Catch: java.lang.Throwable -> L16
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L16
            r1.add(r2)     // Catch: java.lang.Throwable -> L16
            int r1 = r3.highestPriority     // Catch: java.lang.Throwable -> L16
            int r4 = java.lang.Math.max(r1, r4)     // Catch: java.lang.Throwable -> L16
            r3.highestPriority = r4     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return
        L16:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r3
    }

    public void proceed(int r3) throws java.lang.InterruptedException {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
        L3:
            int r1 = r2.highestPriority     // Catch: java.lang.Throwable -> Ld
            if (r1 == r3) goto Lf
            java.lang.Object r1 = r2.lock     // Catch: java.lang.Throwable -> Ld
            r1.wait()     // Catch: java.lang.Throwable -> Ld
            goto L3
        Ld:
            r2 = move-exception
            goto L11
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return
        L11:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }

    public boolean proceedNonBlocking(int r2) {
            r1 = this;
            java.lang.Object r0 = r1.lock
            monitor-enter(r0)
            int r1 = r1.highestPriority     // Catch: java.lang.Throwable -> Lc
            if (r1 != r2) goto L9
            r1 = 1
            goto La
        L9:
            r1 = 0
        La:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r1
    }

    public void proceedOrThrow(int r3) throws com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            int r1 = r2.highestPriority     // Catch: java.lang.Throwable -> L9
            if (r1 != r3) goto Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return
        L9:
            r2 = move-exception
            goto L13
        Lb:
            com.google.android.exoplayer2.util.PriorityTaskManager$PriorityTooLowException r1 = new com.google.android.exoplayer2.util.PriorityTaskManager$PriorityTooLowException     // Catch: java.lang.Throwable -> L9
            int r2 = r2.highestPriority     // Catch: java.lang.Throwable -> L9
            r1.<init>(r3, r2)     // Catch: java.lang.Throwable -> L9
            throw r1     // Catch: java.lang.Throwable -> L9
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r2
    }

    public void remove(int r3) {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            java.util.PriorityQueue<java.lang.Integer> r1 = r2.queue     // Catch: java.lang.Throwable -> L32
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L32
            r1.remove(r3)     // Catch: java.lang.Throwable -> L32
            java.util.PriorityQueue<java.lang.Integer> r3 = r2.queue     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L17
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L29
        L17:
            java.util.PriorityQueue<java.lang.Integer> r3 = r2.queue     // Catch: java.lang.Throwable -> L32
            java.lang.Object r3 = r3.peek()     // Catch: java.lang.Throwable -> L32
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r3 = com.google.android.exoplayer2.util.Util.castNonNull(r3)     // Catch: java.lang.Throwable -> L32
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> L32
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L32
        L29:
            r2.highestPriority = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r2 = r2.lock     // Catch: java.lang.Throwable -> L32
            r2.notifyAll()     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return
        L32:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r2
    }
}
