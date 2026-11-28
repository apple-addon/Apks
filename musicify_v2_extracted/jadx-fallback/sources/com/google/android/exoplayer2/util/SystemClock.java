package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class SystemClock implements com.google.android.exoplayer2.util.Clock {
    public SystemClock() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.util.Clock
    public com.google.android.exoplayer2.util.HandlerWrapper createHandler(android.os.Looper r2, android.os.Handler.Callback r3) {
            r1 = this;
            com.google.android.exoplayer2.util.SystemHandlerWrapper r1 = new com.google.android.exoplayer2.util.SystemHandlerWrapper
            android.os.Handler r0 = new android.os.Handler
            r0.<init>(r2, r3)
            r1.<init>(r0)
            return r1
    }

    @Override // com.google.android.exoplayer2.util.Clock
    public long elapsedRealtime() {
            r2 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            return r0
    }

    @Override // com.google.android.exoplayer2.util.Clock
    public void sleep(long r1) {
            r0 = this;
            android.os.SystemClock.sleep(r1)
            return
    }

    @Override // com.google.android.exoplayer2.util.Clock
    public long uptimeMillis() {
            r2 = this;
            long r0 = android.os.SystemClock.uptimeMillis()
            return r0
    }
}
