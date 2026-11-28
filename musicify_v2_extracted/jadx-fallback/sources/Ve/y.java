package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24223c;

    public y(Ve.z r2, Ve.k r3) {
            r1 = this;
            r0 = 0
            r1.f24221a = r0
            r1.<init>()
            r1.f24222b = r3
            java.util.Objects.requireNonNull(r2)
            r1.f24223c = r2
            return
    }

    public /* synthetic */ y(com.google.android.gms.internal.cast.Z r2, N4.l r3) {
            r1 = this;
            r0 = 1
            r1.f24221a = r0
            r1.<init>()
            r1.f24222b = r2
            r1.f24223c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f24221a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f24222b
            com.google.android.gms.internal.cast.Z r0 = (com.google.android.gms.internal.cast.Z) r0
            java.lang.Object r2 = r2.f24223c
            N4.l r2 = (N4.l) r2
            r0.N3(r2)
            return
        L11:
            java.lang.Object r0 = r2.f24223c
            Ve.z r0 = (Ve.z) r0
            java.lang.Object r1 = r0.f24225b
            monitor-enter(r1)
            Ve.g r0 = r0.f24226c     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L2a
            java.lang.Object r2 = r2.f24222b     // Catch: java.lang.Throwable -> L28
            Ve.k r2 = (Ve.k) r2     // Catch: java.lang.Throwable -> L28
            java.lang.Object r2 = r2.k()     // Catch: java.lang.Throwable -> L28
            r0.onSuccess(r2)     // Catch: java.lang.Throwable -> L28
            goto L2a
        L28:
            r2 = move-exception
            goto L2c
        L2a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L28
            return
        L2c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L28
            throw r2
    }
}
