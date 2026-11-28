package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4808r0 extends java.util.concurrent.TimeoutException {
    @Override // java.lang.Throwable
    public final synchronized java.lang.Throwable fillInStackTrace() {
            r1 = this;
            monitor-enter(r1)
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]     // Catch: java.lang.Throwable -> L9
            r1.setStackTrace(r0)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return r1
        L9:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r0
    }
}
