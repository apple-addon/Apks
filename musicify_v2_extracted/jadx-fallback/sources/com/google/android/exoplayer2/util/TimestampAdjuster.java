package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TimestampAdjuster {
    public static final long DO_NOT_OFFSET = Long.MAX_VALUE;
    private static final long MAX_PTS_PLUS_ONE = 8589934592L;
    private long firstSampleTimestampUs;
    private volatile long lastSampleTimestampUs;
    private long timestampOffsetUs;

    public TimestampAdjuster(long r3) {
            r2 = this;
            r2.<init>()
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.lastSampleTimestampUs = r0
            r2.setFirstSampleTimestampUs(r3)
            return
    }

    public static long ptsToUs(long r2) {
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 * r0
            r0 = 90000(0x15f90, double:4.4466E-319)
            long r2 = r2 / r0
            return r2
    }

    public static long usToPts(long r2) {
            r0 = 90000(0x15f90, double:4.4466E-319)
            long r2 = r2 * r0
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 / r0
            return r2
    }

    public long adjustSampleTimestamp(long r5) {
            r4 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            return r0
        La:
            long r2 = r4.lastSampleTimestampUs
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L13
            r4.lastSampleTimestampUs = r5
            goto L28
        L13:
            long r0 = r4.firstSampleTimestampUs
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            long r0 = r0 - r5
            r4.timestampOffsetUs = r0
        L21:
            monitor-enter(r4)
            r4.lastSampleTimestampUs = r5     // Catch: java.lang.Throwable -> L2c
            r4.notifyAll()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2c
        L28:
            long r0 = r4.timestampOffsetUs
            long r5 = r5 + r0
            return r5
        L2c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2c
            throw r5
    }

    public long adjustTsTimestamp(long r9) {
            r8 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            return r0
        La:
            long r2 = r8.lastSampleTimestampUs
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L3d
            long r0 = r8.lastSampleTimestampUs
            long r0 = usToPts(r0)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            long r2 = r2 + r0
            r4 = 8589934592(0x200000000, double:4.243991582E-314)
            long r2 = r2 / r4
            r6 = 1
            long r6 = r2 - r6
            long r6 = r6 * r4
            long r6 = r6 + r9
            long r2 = r2 * r4
            long r2 = r2 + r9
            long r9 = r6 - r0
            long r9 = java.lang.Math.abs(r9)
            long r0 = r2 - r0
            long r0 = java.lang.Math.abs(r0)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 >= 0) goto L3c
            r9 = r6
            goto L3d
        L3c:
            r9 = r2
        L3d:
            long r9 = ptsToUs(r9)
            long r8 = r8.adjustSampleTimestamp(r9)
            return r8
    }

    public long getFirstSampleTimestampUs() {
            r2 = this;
            long r0 = r2.firstSampleTimestampUs
            return r0
    }

    public long getLastAdjustedTimestampUs() {
            r6 = this;
            long r0 = r6.lastSampleTimestampUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L11
            long r0 = r6.lastSampleTimestampUs
            long r2 = r6.timestampOffsetUs
            long r0 = r0 + r2
            return r0
        L11:
            long r0 = r6.firstSampleTimestampUs
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 == 0) goto L1d
            return r0
        L1d:
            return r2
    }

    public long getTimestampOffsetUs() {
            r4 = this;
            long r0 = r4.firstSampleTimestampUs
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Le
            r0 = 0
            return r0
        Le:
            long r0 = r4.lastSampleTimestampUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L1a
            return r2
        L1a:
            long r0 = r4.timestampOffsetUs
            return r0
    }

    public void reset() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.lastSampleTimestampUs = r0
            return
    }

    public synchronized void setFirstSampleTimestampUs(long r5) {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.lastSampleTimestampUs     // Catch: java.lang.Throwable -> L16
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L16
            r4.firstSampleTimestampUs = r5     // Catch: java.lang.Throwable -> L16
            monitor-exit(r4)
            return
        L16:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L16
            throw r5
    }

    public synchronized void waitUntilInitialized() throws java.lang.InterruptedException {
            r4 = this;
            monitor-enter(r4)
        L1:
            long r0 = r4.lastSampleTimestampUs     // Catch: java.lang.Throwable -> L10
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L12
            r4.wait()     // Catch: java.lang.Throwable -> L10
            goto L1
        L10:
            r0 = move-exception
            goto L14
        L12:
            monitor-exit(r4)
            return
        L14:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L10
            throw r0
    }
}
