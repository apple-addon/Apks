package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC4637l0 extends com.google.android.gms.internal.measurement.AbstractBinderC4658o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<android.os.Bundle> f53805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f53806g;

    public BinderC4637l0() {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.measurement.api.internal.IBundleReceiver"
            r1.<init>(r0)
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.f53805f = r0
            return
    }

    public static <T> T j1(android.os.Bundle r1, java.lang.Class<T> r2) {
            if (r1 == 0) goto Lf
            java.lang.String r0 = "r"
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto Lf
            java.lang.Object r1 = r2.cast(r1)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final android.os.Bundle A(long r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference<android.os.Bundle> r0 = r2.f53805f
            monitor-enter(r0)
            boolean r1 = r2.f53806g     // Catch: java.lang.Throwable -> Ld
            if (r1 != 0) goto L12
            java.util.concurrent.atomic.AtomicReference<android.os.Bundle> r1 = r2.f53805f     // Catch: java.lang.Throwable -> Ld java.lang.InterruptedException -> Lf
            r1.wait(r3)     // Catch: java.lang.Throwable -> Ld java.lang.InterruptedException -> Lf
            goto L12
        Ld:
            r2 = move-exception
            goto L1c
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            r2 = 0
            return r2
        L12:
            java.util.concurrent.atomic.AtomicReference<android.os.Bundle> r2 = r2.f53805f     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> Ld
            android.os.Bundle r2 = (android.os.Bundle) r2     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return r2
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4665p0
    public final void o(android.os.Bundle r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference<android.os.Bundle> r0 = r2.f53805f
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference<android.os.Bundle> r1 = r2.f53805f     // Catch: java.lang.Throwable -> L14
            r1.set(r3)     // Catch: java.lang.Throwable -> L14
            r3 = 1
            r2.f53806g = r3     // Catch: java.lang.Throwable -> L14
            java.util.concurrent.atomic.AtomicReference<android.os.Bundle> r2 = r2.f53805f     // Catch: java.lang.Throwable -> L12
            r2.notify()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r2 = move-exception
            goto L1b
        L14:
            r3 = move-exception
            java.util.concurrent.atomic.AtomicReference<android.os.Bundle> r2 = r2.f53805f     // Catch: java.lang.Throwable -> L12
            r2.notify()     // Catch: java.lang.Throwable -> L12
            throw r3     // Catch: java.lang.Throwable -> L12
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r2
    }
}
