package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U<V> implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.Y<V> f54037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0<? extends V> f54038b;

    public U(com.google.android.gms.internal.play_billing.Y r1, com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0 r2) {
            r0 = this;
            r0.<init>()
            r0.f54037a = r1
            r0.f54038b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            com.google.android.gms.internal.play_billing.Y<V> r0 = r3.f54037a
            java.lang.Object r0 = r0.f54097a
            if (r0 == r3) goto L7
            goto L1c
        L7:
            com.google.android.gms.internal.play_billing.p0<? extends V> r0 = r3.f54038b
            com.google.android.gms.internal.play_billing.Y<V> r1 = r3.f54037a
            java.lang.Object r0 = com.google.android.gms.internal.play_billing.Y.g(r0)
            com.google.android.gms.internal.play_billing.Z r2 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            boolean r0 = r2.f(r1, r3, r0)
            if (r0 == 0) goto L1c
            com.google.android.gms.internal.play_billing.Y<V> r3 = r3.f54037a
            com.google.android.gms.internal.play_billing.Y.j(r3)
        L1c:
            return
    }
}
