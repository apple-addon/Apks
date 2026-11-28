package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class IdGenerator {
    private final java.nio.ByteBuffer buffer;
    private final java.security.SecureRandom secureRandom;

    public IdGenerator() {
            r1 = this;
            r1.<init>()
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            r1.secureRandom = r0
            r0 = 8
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            r1.buffer = r0
            return
    }

    public synchronized long generateId() {
            r5 = this;
            monitor-enter(r5)
            r0 = 0
            r2 = r0
        L4:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto L1e
            java.security.SecureRandom r2 = r5.secureRandom     // Catch: java.lang.Throwable -> L1b
            java.nio.ByteBuffer r3 = r5.buffer     // Catch: java.lang.Throwable -> L1b
            byte[] r3 = r3.array()     // Catch: java.lang.Throwable -> L1b
            r2.nextBytes(r3)     // Catch: java.lang.Throwable -> L1b
            java.nio.ByteBuffer r2 = r5.buffer     // Catch: java.lang.Throwable -> L1b
            r3 = 0
            long r2 = r2.getLong(r3)     // Catch: java.lang.Throwable -> L1b
            goto L4
        L1b:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1b
            throw r0
        L1e:
            monitor-exit(r5)
            return r2
    }
}
